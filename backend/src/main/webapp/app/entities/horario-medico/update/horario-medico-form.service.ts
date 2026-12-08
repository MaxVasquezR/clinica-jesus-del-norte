import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IHorarioMedico, NewHorarioMedico } from '../horario-medico.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IHorarioMedico for edit and NewHorarioMedicoFormGroupInput for create.
 */
type HorarioMedicoFormGroupInput = IHorarioMedico | PartialWithRequiredKeyOf<NewHorarioMedico>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IHorarioMedico | NewHorarioMedico> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type HorarioMedicoFormRawValue = FormValueOf<IHorarioMedico>;

type NewHorarioMedicoFormRawValue = FormValueOf<NewHorarioMedico>;

type HorarioMedicoFormDefaults = Pick<NewHorarioMedico, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type HorarioMedicoFormGroupContent = {
  id: FormControl<HorarioMedicoFormRawValue['id'] | NewHorarioMedico['id']>;
  diaSemana: FormControl<HorarioMedicoFormRawValue['diaSemana']>;
  horaInicio: FormControl<HorarioMedicoFormRawValue['horaInicio']>;
  horaFin: FormControl<HorarioMedicoFormRawValue['horaFin']>;
  duracionCitaMinutos: FormControl<HorarioMedicoFormRawValue['duracionCitaMinutos']>;
  consultorio: FormControl<HorarioMedicoFormRawValue['consultorio']>;
  activo: FormControl<HorarioMedicoFormRawValue['activo']>;
  fechaCreacion: FormControl<HorarioMedicoFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<HorarioMedicoFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<HorarioMedicoFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<HorarioMedicoFormRawValue['usuarioActualizacion']>;
  medico: FormControl<HorarioMedicoFormRawValue['medico']>;
};

export type HorarioMedicoFormGroup = FormGroup<HorarioMedicoFormGroupContent>;

@Service()
export class HorarioMedicoFormService {
  createHorarioMedicoFormGroup(horarioMedico?: HorarioMedicoFormGroupInput): HorarioMedicoFormGroup {
    const horarioMedicoRawValue = this.convertHorarioMedicoToHorarioMedicoRawValue({
      ...this.getFormDefaults(),
      ...(horarioMedico ?? { id: null }),
    });

    return new FormGroup<HorarioMedicoFormGroupContent>({
      id: new FormControl(
        { value: horarioMedicoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      diaSemana: new FormControl(horarioMedicoRawValue.diaSemana, {
        validators: [Validators.required],
      }),
      horaInicio: new FormControl(horarioMedicoRawValue.horaInicio, {
        validators: [
          Validators.required,
          Validators.pattern('^([01][0-9]|2[0-3]):[0-5][0-9]$'), // NOSONAR
        ],
      }),
      horaFin: new FormControl(horarioMedicoRawValue.horaFin, {
        validators: [
          Validators.required,
          Validators.pattern('^([01][0-9]|2[0-3]):[0-5][0-9]$'), // NOSONAR
        ],
      }),
      duracionCitaMinutos: new FormControl(horarioMedicoRawValue.duracionCitaMinutos, {
        validators: [Validators.required, Validators.min(5), Validators.max(240)],
      }),
      consultorio: new FormControl(horarioMedicoRawValue.consultorio, {
        validators: [Validators.maxLength(20)],
      }),
      activo: new FormControl(horarioMedicoRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(horarioMedicoRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(horarioMedicoRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(horarioMedicoRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(horarioMedicoRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      medico: new FormControl(horarioMedicoRawValue.medico, {
        validators: [Validators.required],
      }),
    });
  }

  getHorarioMedico(form: HorarioMedicoFormGroup): IHorarioMedico | NewHorarioMedico {
    return this.convertHorarioMedicoRawValueToHorarioMedico(form.getRawValue());
  }

  resetForm(form: HorarioMedicoFormGroup, horarioMedico: HorarioMedicoFormGroupInput): void {
    const horarioMedicoRawValue = this.convertHorarioMedicoToHorarioMedicoRawValue({ ...this.getFormDefaults(), ...horarioMedico });
    form.reset({
      ...horarioMedicoRawValue,
      id: { value: horarioMedicoRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): HorarioMedicoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertHorarioMedicoRawValueToHorarioMedico(
    rawHorarioMedico: HorarioMedicoFormRawValue | NewHorarioMedicoFormRawValue,
  ): IHorarioMedico | NewHorarioMedico {
    return {
      ...rawHorarioMedico,
      fechaCreacion: dayjs(rawHorarioMedico.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawHorarioMedico.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertHorarioMedicoToHorarioMedicoRawValue(
    horarioMedico: IHorarioMedico | (Partial<NewHorarioMedico> & HorarioMedicoFormDefaults),
  ): HorarioMedicoFormRawValue | PartialWithRequiredKeyOf<NewHorarioMedicoFormRawValue> {
    return {
      ...horarioMedico,
      fechaCreacion: horarioMedico.fechaCreacion ? horarioMedico.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: horarioMedico.fechaActualizacion ? horarioMedico.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

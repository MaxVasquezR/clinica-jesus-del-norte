import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IAtencionMedica, NewAtencionMedica } from '../atencion-medica.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAtencionMedica for edit and NewAtencionMedicaFormGroupInput for create.
 */
type AtencionMedicaFormGroupInput = IAtencionMedica | PartialWithRequiredKeyOf<NewAtencionMedica>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAtencionMedica | NewAtencionMedica> = Omit<
  T,
  'fechaHoraInicio' | 'fechaHoraFin' | 'fechaCreacion' | 'fechaActualizacion'
> & {
  fechaHoraInicio?: string | null;
  fechaHoraFin?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type AtencionMedicaFormRawValue = FormValueOf<IAtencionMedica>;

type NewAtencionMedicaFormRawValue = FormValueOf<NewAtencionMedica>;

type AtencionMedicaFormDefaults = Pick<
  NewAtencionMedica,
  'id' | 'fechaHoraInicio' | 'fechaHoraFin' | 'fechaCreacion' | 'fechaActualizacion'
>;

type AtencionMedicaFormGroupContent = {
  id: FormControl<AtencionMedicaFormRawValue['id'] | NewAtencionMedica['id']>;
  fechaHoraInicio: FormControl<AtencionMedicaFormRawValue['fechaHoraInicio']>;
  fechaHoraFin: FormControl<AtencionMedicaFormRawValue['fechaHoraFin']>;
  evolucion: FormControl<AtencionMedicaFormRawValue['evolucion']>;
  tratamiento: FormControl<AtencionMedicaFormRawValue['tratamiento']>;
  estado: FormControl<AtencionMedicaFormRawValue['estado']>;
  fechaCreacion: FormControl<AtencionMedicaFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<AtencionMedicaFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<AtencionMedicaFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<AtencionMedicaFormRawValue['usuarioActualizacion']>;
  cita: FormControl<AtencionMedicaFormRawValue['cita']>;
};

export type AtencionMedicaFormGroup = FormGroup<AtencionMedicaFormGroupContent>;

@Service()
export class AtencionMedicaFormService {
  createAtencionMedicaFormGroup(atencionMedica?: AtencionMedicaFormGroupInput): AtencionMedicaFormGroup {
    const atencionMedicaRawValue = this.convertAtencionMedicaToAtencionMedicaRawValue({
      ...this.getFormDefaults(),
      ...(atencionMedica ?? { id: null }),
    });

    return new FormGroup<AtencionMedicaFormGroupContent>({
      id: new FormControl(
        { value: atencionMedicaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      fechaHoraInicio: new FormControl(atencionMedicaRawValue.fechaHoraInicio, {
        validators: [Validators.required],
      }),
      fechaHoraFin: new FormControl(atencionMedicaRawValue.fechaHoraFin),
      evolucion: new FormControl(atencionMedicaRawValue.evolucion, {
        validators: [Validators.maxLength(1000)],
      }),
      tratamiento: new FormControl(atencionMedicaRawValue.tratamiento, {
        validators: [Validators.maxLength(1000)],
      }),
      estado: new FormControl(atencionMedicaRawValue.estado, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(atencionMedicaRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(atencionMedicaRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(atencionMedicaRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(atencionMedicaRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      cita: new FormControl(atencionMedicaRawValue.cita, {
        validators: [Validators.required],
      }),
    });
  }

  getAtencionMedica(form: AtencionMedicaFormGroup): IAtencionMedica | NewAtencionMedica {
    return this.convertAtencionMedicaRawValueToAtencionMedica(form.getRawValue());
  }

  resetForm(form: AtencionMedicaFormGroup, atencionMedica: AtencionMedicaFormGroupInput): void {
    const atencionMedicaRawValue = this.convertAtencionMedicaToAtencionMedicaRawValue({ ...this.getFormDefaults(), ...atencionMedica });
    form.reset({
      ...atencionMedicaRawValue,
      id: { value: atencionMedicaRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AtencionMedicaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHoraInicio: currentTime,
      fechaHoraFin: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertAtencionMedicaRawValueToAtencionMedica(
    rawAtencionMedica: AtencionMedicaFormRawValue | NewAtencionMedicaFormRawValue,
  ): IAtencionMedica | NewAtencionMedica {
    return {
      ...rawAtencionMedica,
      fechaHoraInicio: dayjs(rawAtencionMedica.fechaHoraInicio, DATE_TIME_FORMAT),
      fechaHoraFin: dayjs(rawAtencionMedica.fechaHoraFin, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawAtencionMedica.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawAtencionMedica.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertAtencionMedicaToAtencionMedicaRawValue(
    atencionMedica: IAtencionMedica | (Partial<NewAtencionMedica> & AtencionMedicaFormDefaults),
  ): AtencionMedicaFormRawValue | PartialWithRequiredKeyOf<NewAtencionMedicaFormRawValue> {
    return {
      ...atencionMedica,
      fechaHoraInicio: atencionMedica.fechaHoraInicio ? atencionMedica.fechaHoraInicio.format(DATE_TIME_FORMAT) : undefined,
      fechaHoraFin: atencionMedica.fechaHoraFin ? atencionMedica.fechaHoraFin.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: atencionMedica.fechaCreacion ? atencionMedica.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: atencionMedica.fechaActualizacion ? atencionMedica.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

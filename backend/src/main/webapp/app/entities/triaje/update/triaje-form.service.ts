import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { ITriaje, NewTriaje } from '../triaje.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITriaje for edit and NewTriajeFormGroupInput for create.
 */
type TriajeFormGroupInput = ITriaje | PartialWithRequiredKeyOf<NewTriaje>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ITriaje | NewTriaje> = Omit<T, 'fechaHoraTriaje' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHoraTriaje?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type TriajeFormRawValue = FormValueOf<ITriaje>;

type NewTriajeFormRawValue = FormValueOf<NewTriaje>;

type TriajeFormDefaults = Pick<NewTriaje, 'id' | 'fechaHoraTriaje' | 'fechaCreacion' | 'fechaActualizacion'>;

type TriajeFormGroupContent = {
  id: FormControl<TriajeFormRawValue['id'] | NewTriaje['id']>;
  fechaHoraTriaje: FormControl<TriajeFormRawValue['fechaHoraTriaje']>;
  sintomas: FormControl<TriajeFormRawValue['sintomas']>;
  presionArterial: FormControl<TriajeFormRawValue['presionArterial']>;
  frecuenciaCardiaca: FormControl<TriajeFormRawValue['frecuenciaCardiaca']>;
  frecuenciaRespiratoria: FormControl<TriajeFormRawValue['frecuenciaRespiratoria']>;
  saturacionOxigeno: FormControl<TriajeFormRawValue['saturacionOxigeno']>;
  temperatura: FormControl<TriajeFormRawValue['temperatura']>;
  pesoKg: FormControl<TriajeFormRawValue['pesoKg']>;
  tallaCm: FormControl<TriajeFormRawValue['tallaCm']>;
  prioridad: FormControl<TriajeFormRawValue['prioridad']>;
  fechaCreacion: FormControl<TriajeFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<TriajeFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<TriajeFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<TriajeFormRawValue['usuarioActualizacion']>;
  cita: FormControl<TriajeFormRawValue['cita']>;
};

export type TriajeFormGroup = FormGroup<TriajeFormGroupContent>;

@Service()
export class TriajeFormService {
  createTriajeFormGroup(triaje?: TriajeFormGroupInput): TriajeFormGroup {
    const triajeRawValue = this.convertTriajeToTriajeRawValue({
      ...this.getFormDefaults(),
      ...(triaje ?? { id: null }),
    });

    return new FormGroup<TriajeFormGroupContent>({
      id: new FormControl(
        { value: triajeRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      fechaHoraTriaje: new FormControl(triajeRawValue.fechaHoraTriaje, {
        validators: [Validators.required],
      }),
      sintomas: new FormControl(triajeRawValue.sintomas, {
        validators: [Validators.maxLength(500)],
      }),
      presionArterial: new FormControl(triajeRawValue.presionArterial, {
        validators: [
          Validators.maxLength(20),
          Validators.pattern('^[0-9]{2,3}[/][0-9]{2,3}$'), // NOSONAR
        ],
      }),
      frecuenciaCardiaca: new FormControl(triajeRawValue.frecuenciaCardiaca, {
        validators: [Validators.min(30), Validators.max(250)],
      }),
      frecuenciaRespiratoria: new FormControl(triajeRawValue.frecuenciaRespiratoria, {
        validators: [Validators.min(5), Validators.max(70)],
      }),
      saturacionOxigeno: new FormControl(triajeRawValue.saturacionOxigeno, {
        validators: [Validators.min(0), Validators.max(100)],
      }),
      temperatura: new FormControl(triajeRawValue.temperatura, {
        validators: [Validators.min(30), Validators.max(45)],
      }),
      pesoKg: new FormControl(triajeRawValue.pesoKg, {
        validators: [Validators.min(1), Validators.max(300)],
      }),
      tallaCm: new FormControl(triajeRawValue.tallaCm, {
        validators: [Validators.min(30), Validators.max(250)],
      }),
      prioridad: new FormControl(triajeRawValue.prioridad, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(triajeRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(triajeRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(triajeRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(triajeRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      cita: new FormControl(triajeRawValue.cita, {
        validators: [Validators.required],
      }),
    });
  }

  getTriaje(form: TriajeFormGroup): ITriaje | NewTriaje {
    return this.convertTriajeRawValueToTriaje(form.getRawValue());
  }

  resetForm(form: TriajeFormGroup, triaje: TriajeFormGroupInput): void {
    const triajeRawValue = this.convertTriajeToTriajeRawValue({ ...this.getFormDefaults(), ...triaje });
    form.reset({
      ...triajeRawValue,
      id: { value: triajeRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): TriajeFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHoraTriaje: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertTriajeRawValueToTriaje(rawTriaje: TriajeFormRawValue | NewTriajeFormRawValue): ITriaje | NewTriaje {
    return {
      ...rawTriaje,
      fechaHoraTriaje: dayjs(rawTriaje.fechaHoraTriaje, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawTriaje.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawTriaje.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertTriajeToTriajeRawValue(
    triaje: ITriaje | (Partial<NewTriaje> & TriajeFormDefaults),
  ): TriajeFormRawValue | PartialWithRequiredKeyOf<NewTriajeFormRawValue> {
    return {
      ...triaje,
      fechaHoraTriaje: triaje.fechaHoraTriaje ? triaje.fechaHoraTriaje.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: triaje.fechaCreacion ? triaje.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: triaje.fechaActualizacion ? triaje.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

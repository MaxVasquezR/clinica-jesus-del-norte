import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IHistorialCita, NewHistorialCita } from '../historial-cita.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IHistorialCita for edit and NewHistorialCitaFormGroupInput for create.
 */
type HistorialCitaFormGroupInput = IHistorialCita | PartialWithRequiredKeyOf<NewHistorialCita>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IHistorialCita | NewHistorialCita> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type HistorialCitaFormRawValue = FormValueOf<IHistorialCita>;

type NewHistorialCitaFormRawValue = FormValueOf<NewHistorialCita>;

type HistorialCitaFormDefaults = Pick<NewHistorialCita, 'id' | 'fechaCreacion' | 'fechaActualizacion'>;

type HistorialCitaFormGroupContent = {
  id: FormControl<HistorialCitaFormRawValue['id'] | NewHistorialCita['id']>;
  estadoAnterior: FormControl<HistorialCitaFormRawValue['estadoAnterior']>;
  estadoNuevo: FormControl<HistorialCitaFormRawValue['estadoNuevo']>;
  observacion: FormControl<HistorialCitaFormRawValue['observacion']>;
  fechaCreacion: FormControl<HistorialCitaFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<HistorialCitaFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<HistorialCitaFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<HistorialCitaFormRawValue['usuarioActualizacion']>;
  cita: FormControl<HistorialCitaFormRawValue['cita']>;
};

export type HistorialCitaFormGroup = FormGroup<HistorialCitaFormGroupContent>;

@Service()
export class HistorialCitaFormService {
  createHistorialCitaFormGroup(historialCita?: HistorialCitaFormGroupInput): HistorialCitaFormGroup {
    const historialCitaRawValue = this.convertHistorialCitaToHistorialCitaRawValue({
      ...this.getFormDefaults(),
      ...(historialCita ?? { id: null }),
    });

    return new FormGroup<HistorialCitaFormGroupContent>({
      id: new FormControl(
        { value: historialCitaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      estadoAnterior: new FormControl(historialCitaRawValue.estadoAnterior),
      estadoNuevo: new FormControl(historialCitaRawValue.estadoNuevo, {
        validators: [Validators.required],
      }),
      observacion: new FormControl(historialCitaRawValue.observacion, {
        validators: [Validators.maxLength(500)],
      }),
      fechaCreacion: new FormControl(historialCitaRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(historialCitaRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(historialCitaRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(historialCitaRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      cita: new FormControl(historialCitaRawValue.cita, {
        validators: [Validators.required],
      }),
    });
  }

  getHistorialCita(form: HistorialCitaFormGroup): IHistorialCita | NewHistorialCita {
    return this.convertHistorialCitaRawValueToHistorialCita(form.getRawValue());
  }

  resetForm(form: HistorialCitaFormGroup, historialCita: HistorialCitaFormGroupInput): void {
    const historialCitaRawValue = this.convertHistorialCitaToHistorialCitaRawValue({ ...this.getFormDefaults(), ...historialCita });
    form.reset({
      ...historialCitaRawValue,
      id: { value: historialCitaRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): HistorialCitaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertHistorialCitaRawValueToHistorialCita(
    rawHistorialCita: HistorialCitaFormRawValue | NewHistorialCitaFormRawValue,
  ): IHistorialCita | NewHistorialCita {
    return {
      ...rawHistorialCita,
      fechaCreacion: dayjs(rawHistorialCita.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawHistorialCita.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertHistorialCitaToHistorialCitaRawValue(
    historialCita: IHistorialCita | (Partial<NewHistorialCita> & HistorialCitaFormDefaults),
  ): HistorialCitaFormRawValue | PartialWithRequiredKeyOf<NewHistorialCitaFormRawValue> {
    return {
      ...historialCita,
      fechaCreacion: historialCita.fechaCreacion ? historialCita.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: historialCita.fechaActualizacion ? historialCita.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

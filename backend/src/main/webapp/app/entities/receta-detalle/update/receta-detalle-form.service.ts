import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IRecetaDetalle, NewRecetaDetalle } from '../receta-detalle.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRecetaDetalle for edit and NewRecetaDetalleFormGroupInput for create.
 */
type RecetaDetalleFormGroupInput = IRecetaDetalle | PartialWithRequiredKeyOf<NewRecetaDetalle>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRecetaDetalle | NewRecetaDetalle> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type RecetaDetalleFormRawValue = FormValueOf<IRecetaDetalle>;

type NewRecetaDetalleFormRawValue = FormValueOf<NewRecetaDetalle>;

type RecetaDetalleFormDefaults = Pick<NewRecetaDetalle, 'id' | 'fechaCreacion' | 'fechaActualizacion'>;

type RecetaDetalleFormGroupContent = {
  id: FormControl<RecetaDetalleFormRawValue['id'] | NewRecetaDetalle['id']>;
  medicamento: FormControl<RecetaDetalleFormRawValue['medicamento']>;
  dosis: FormControl<RecetaDetalleFormRawValue['dosis']>;
  frecuencia: FormControl<RecetaDetalleFormRawValue['frecuencia']>;
  duracionDias: FormControl<RecetaDetalleFormRawValue['duracionDias']>;
  indicaciones: FormControl<RecetaDetalleFormRawValue['indicaciones']>;
  fechaCreacion: FormControl<RecetaDetalleFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<RecetaDetalleFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<RecetaDetalleFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<RecetaDetalleFormRawValue['usuarioActualizacion']>;
  atencion: FormControl<RecetaDetalleFormRawValue['atencion']>;
};

export type RecetaDetalleFormGroup = FormGroup<RecetaDetalleFormGroupContent>;

@Service()
export class RecetaDetalleFormService {
  createRecetaDetalleFormGroup(recetaDetalle?: RecetaDetalleFormGroupInput): RecetaDetalleFormGroup {
    const recetaDetalleRawValue = this.convertRecetaDetalleToRecetaDetalleRawValue({
      ...this.getFormDefaults(),
      ...(recetaDetalle ?? { id: null }),
    });

    return new FormGroup<RecetaDetalleFormGroupContent>({
      id: new FormControl(
        { value: recetaDetalleRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      medicamento: new FormControl(recetaDetalleRawValue.medicamento, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      dosis: new FormControl(recetaDetalleRawValue.dosis, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      frecuencia: new FormControl(recetaDetalleRawValue.frecuencia, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      duracionDias: new FormControl(recetaDetalleRawValue.duracionDias, {
        validators: [Validators.required, Validators.min(1), Validators.max(365)],
      }),
      indicaciones: new FormControl(recetaDetalleRawValue.indicaciones, {
        validators: [Validators.maxLength(500)],
      }),
      fechaCreacion: new FormControl(recetaDetalleRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(recetaDetalleRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(recetaDetalleRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(recetaDetalleRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      atencion: new FormControl(recetaDetalleRawValue.atencion, {
        validators: [Validators.required],
      }),
    });
  }

  getRecetaDetalle(form: RecetaDetalleFormGroup): IRecetaDetalle | NewRecetaDetalle {
    return this.convertRecetaDetalleRawValueToRecetaDetalle(form.getRawValue());
  }

  resetForm(form: RecetaDetalleFormGroup, recetaDetalle: RecetaDetalleFormGroupInput): void {
    const recetaDetalleRawValue = this.convertRecetaDetalleToRecetaDetalleRawValue({ ...this.getFormDefaults(), ...recetaDetalle });
    form.reset({
      ...recetaDetalleRawValue,
      id: { value: recetaDetalleRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): RecetaDetalleFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertRecetaDetalleRawValueToRecetaDetalle(
    rawRecetaDetalle: RecetaDetalleFormRawValue | NewRecetaDetalleFormRawValue,
  ): IRecetaDetalle | NewRecetaDetalle {
    return {
      ...rawRecetaDetalle,
      fechaCreacion: dayjs(rawRecetaDetalle.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawRecetaDetalle.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertRecetaDetalleToRecetaDetalleRawValue(
    recetaDetalle: IRecetaDetalle | (Partial<NewRecetaDetalle> & RecetaDetalleFormDefaults),
  ): RecetaDetalleFormRawValue | PartialWithRequiredKeyOf<NewRecetaDetalleFormRawValue> {
    return {
      ...recetaDetalle,
      fechaCreacion: recetaDetalle.fechaCreacion ? recetaDetalle.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: recetaDetalle.fechaActualizacion ? recetaDetalle.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

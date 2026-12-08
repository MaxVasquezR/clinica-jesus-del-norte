import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { ICie10, NewCie10 } from '../cie-10.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICie10 for edit and NewCie10FormGroupInput for create.
 */
type Cie10FormGroupInput = ICie10 | PartialWithRequiredKeyOf<NewCie10>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICie10 | NewCie10> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type Cie10FormRawValue = FormValueOf<ICie10>;

type NewCie10FormRawValue = FormValueOf<NewCie10>;

type Cie10FormDefaults = Pick<NewCie10, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type Cie10FormGroupContent = {
  id: FormControl<Cie10FormRawValue['id'] | NewCie10['id']>;
  codigo: FormControl<Cie10FormRawValue['codigo']>;
  descripcion: FormControl<Cie10FormRawValue['descripcion']>;
  activo: FormControl<Cie10FormRawValue['activo']>;
  fechaCreacion: FormControl<Cie10FormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<Cie10FormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<Cie10FormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<Cie10FormRawValue['usuarioActualizacion']>;
};

export type Cie10FormGroup = FormGroup<Cie10FormGroupContent>;

@Service()
export class Cie10FormService {
  createCie10FormGroup(cie10?: Cie10FormGroupInput): Cie10FormGroup {
    const cie10RawValue = this.convertCie10ToCie10RawValue({
      ...this.getFormDefaults(),
      ...(cie10 ?? { id: null }),
    });

    return new FormGroup<Cie10FormGroupContent>({
      id: new FormControl(
        { value: cie10RawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(cie10RawValue.codigo, {
        validators: [
          Validators.required,
          Validators.pattern('^[A-Z][0-9]{2}([.][0-9A-Z]{1,4})?$'), // NOSONAR
        ],
      }),
      descripcion: new FormControl(cie10RawValue.descripcion, {
        validators: [Validators.required, Validators.maxLength(300)],
      }),
      activo: new FormControl(cie10RawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(cie10RawValue.fechaCreacion),
      usuarioCreacion: new FormControl(cie10RawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(cie10RawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(cie10RawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
    });
  }

  getCie10(form: Cie10FormGroup): ICie10 | NewCie10 {
    return this.convertCie10RawValueToCie10(form.getRawValue());
  }

  resetForm(form: Cie10FormGroup, cie10: Cie10FormGroupInput): void {
    const cie10RawValue = this.convertCie10ToCie10RawValue({ ...this.getFormDefaults(), ...cie10 });
    form.reset({
      ...cie10RawValue,
      id: { value: cie10RawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): Cie10FormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertCie10RawValueToCie10(rawCie10: Cie10FormRawValue | NewCie10FormRawValue): ICie10 | NewCie10 {
    return {
      ...rawCie10,
      fechaCreacion: dayjs(rawCie10.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawCie10.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertCie10ToCie10RawValue(
    cie10: ICie10 | (Partial<NewCie10> & Cie10FormDefaults),
  ): Cie10FormRawValue | PartialWithRequiredKeyOf<NewCie10FormRawValue> {
    return {
      ...cie10,
      fechaCreacion: cie10.fechaCreacion ? cie10.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: cie10.fechaActualizacion ? cie10.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IAseguradora, NewAseguradora } from '../aseguradora.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAseguradora for edit and NewAseguradoraFormGroupInput for create.
 */
type AseguradoraFormGroupInput = IAseguradora | PartialWithRequiredKeyOf<NewAseguradora>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAseguradora | NewAseguradora> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type AseguradoraFormRawValue = FormValueOf<IAseguradora>;

type NewAseguradoraFormRawValue = FormValueOf<NewAseguradora>;

type AseguradoraFormDefaults = Pick<NewAseguradora, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type AseguradoraFormGroupContent = {
  id: FormControl<AseguradoraFormRawValue['id'] | NewAseguradora['id']>;
  nombre: FormControl<AseguradoraFormRawValue['nombre']>;
  activo: FormControl<AseguradoraFormRawValue['activo']>;
  fechaCreacion: FormControl<AseguradoraFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<AseguradoraFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<AseguradoraFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<AseguradoraFormRawValue['usuarioActualizacion']>;
};

export type AseguradoraFormGroup = FormGroup<AseguradoraFormGroupContent>;

@Service()
export class AseguradoraFormService {
  createAseguradoraFormGroup(aseguradora?: AseguradoraFormGroupInput): AseguradoraFormGroup {
    const aseguradoraRawValue = this.convertAseguradoraToAseguradoraRawValue({
      ...this.getFormDefaults(),
      ...(aseguradora ?? { id: null }),
    });

    return new FormGroup<AseguradoraFormGroupContent>({
      id: new FormControl(
        { value: aseguradoraRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(aseguradoraRawValue.nombre, {
        validators: [Validators.required, Validators.minLength(2), Validators.maxLength(100)],
      }),
      activo: new FormControl(aseguradoraRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(aseguradoraRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(aseguradoraRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(aseguradoraRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(aseguradoraRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
    });
  }

  getAseguradora(form: AseguradoraFormGroup): IAseguradora | NewAseguradora {
    return this.convertAseguradoraRawValueToAseguradora(form.getRawValue());
  }

  resetForm(form: AseguradoraFormGroup, aseguradora: AseguradoraFormGroupInput): void {
    const aseguradoraRawValue = this.convertAseguradoraToAseguradoraRawValue({ ...this.getFormDefaults(), ...aseguradora });
    form.reset({
      ...aseguradoraRawValue,
      id: { value: aseguradoraRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AseguradoraFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertAseguradoraRawValueToAseguradora(
    rawAseguradora: AseguradoraFormRawValue | NewAseguradoraFormRawValue,
  ): IAseguradora | NewAseguradora {
    return {
      ...rawAseguradora,
      fechaCreacion: dayjs(rawAseguradora.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawAseguradora.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertAseguradoraToAseguradoraRawValue(
    aseguradora: IAseguradora | (Partial<NewAseguradora> & AseguradoraFormDefaults),
  ): AseguradoraFormRawValue | PartialWithRequiredKeyOf<NewAseguradoraFormRawValue> {
    return {
      ...aseguradora,
      fechaCreacion: aseguradora.fechaCreacion ? aseguradora.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: aseguradora.fechaActualizacion ? aseguradora.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IRol, NewRol } from '../rol.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRol for edit and NewRolFormGroupInput for create.
 */
type RolFormGroupInput = IRol | PartialWithRequiredKeyOf<NewRol>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRol | NewRol> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type RolFormRawValue = FormValueOf<IRol>;

type NewRolFormRawValue = FormValueOf<NewRol>;

type RolFormDefaults = Pick<NewRol, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type RolFormGroupContent = {
  id: FormControl<RolFormRawValue['id'] | NewRol['id']>;
  nombre: FormControl<RolFormRawValue['nombre']>;
  descripcion: FormControl<RolFormRawValue['descripcion']>;
  activo: FormControl<RolFormRawValue['activo']>;
  fechaCreacion: FormControl<RolFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<RolFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<RolFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<RolFormRawValue['usuarioActualizacion']>;
};

export type RolFormGroup = FormGroup<RolFormGroupContent>;

@Service()
export class RolFormService {
  createRolFormGroup(rol?: RolFormGroupInput): RolFormGroup {
    const rolRawValue = this.convertRolToRolRawValue({
      ...this.getFormDefaults(),
      ...(rol ?? { id: null }),
    });

    return new FormGroup<RolFormGroupContent>({
      id: new FormControl(
        { value: rolRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(rolRawValue.nombre, {
        validators: [Validators.required],
      }),
      descripcion: new FormControl(rolRawValue.descripcion, {
        validators: [Validators.maxLength(200)],
      }),
      activo: new FormControl(rolRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(rolRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(rolRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(rolRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(rolRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
    });
  }

  getRol(form: RolFormGroup): IRol | NewRol {
    return this.convertRolRawValueToRol(form.getRawValue());
  }

  resetForm(form: RolFormGroup, rol: RolFormGroupInput): void {
    const rolRawValue = this.convertRolToRolRawValue({ ...this.getFormDefaults(), ...rol });
    form.reset({
      ...rolRawValue,
      id: { value: rolRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): RolFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertRolRawValueToRol(rawRol: RolFormRawValue | NewRolFormRawValue): IRol | NewRol {
    return {
      ...rawRol,
      fechaCreacion: dayjs(rawRol.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawRol.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertRolToRolRawValue(
    rol: IRol | (Partial<NewRol> & RolFormDefaults),
  ): RolFormRawValue | PartialWithRequiredKeyOf<NewRolFormRawValue> {
    return {
      ...rol,
      fechaCreacion: rol.fechaCreacion ? rol.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: rol.fechaActualizacion ? rol.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

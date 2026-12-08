import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IEspecialidad, NewEspecialidad } from '../especialidad.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEspecialidad for edit and NewEspecialidadFormGroupInput for create.
 */
type EspecialidadFormGroupInput = IEspecialidad | PartialWithRequiredKeyOf<NewEspecialidad>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IEspecialidad | NewEspecialidad> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type EspecialidadFormRawValue = FormValueOf<IEspecialidad>;

type NewEspecialidadFormRawValue = FormValueOf<NewEspecialidad>;

type EspecialidadFormDefaults = Pick<NewEspecialidad, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type EspecialidadFormGroupContent = {
  id: FormControl<EspecialidadFormRawValue['id'] | NewEspecialidad['id']>;
  nombre: FormControl<EspecialidadFormRawValue['nombre']>;
  descripcion: FormControl<EspecialidadFormRawValue['descripcion']>;
  precioBase: FormControl<EspecialidadFormRawValue['precioBase']>;
  activo: FormControl<EspecialidadFormRawValue['activo']>;
  fechaCreacion: FormControl<EspecialidadFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<EspecialidadFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<EspecialidadFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<EspecialidadFormRawValue['usuarioActualizacion']>;
};

export type EspecialidadFormGroup = FormGroup<EspecialidadFormGroupContent>;

@Service()
export class EspecialidadFormService {
  createEspecialidadFormGroup(especialidad?: EspecialidadFormGroupInput): EspecialidadFormGroup {
    const especialidadRawValue = this.convertEspecialidadToEspecialidadRawValue({
      ...this.getFormDefaults(),
      ...(especialidad ?? { id: null }),
    });

    return new FormGroup<EspecialidadFormGroupContent>({
      id: new FormControl(
        { value: especialidadRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(especialidadRawValue.nombre, {
        validators: [Validators.required, Validators.minLength(3), Validators.maxLength(100)],
      }),
      descripcion: new FormControl(especialidadRawValue.descripcion, {
        validators: [Validators.maxLength(300)],
      }),
      precioBase: new FormControl(especialidadRawValue.precioBase, {
        validators: [Validators.required, Validators.min(0), Validators.max(99999)],
      }),
      activo: new FormControl(especialidadRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(especialidadRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(especialidadRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(especialidadRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(especialidadRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
    });
  }

  getEspecialidad(form: EspecialidadFormGroup): IEspecialidad | NewEspecialidad {
    return this.convertEspecialidadRawValueToEspecialidad(form.getRawValue());
  }

  resetForm(form: EspecialidadFormGroup, especialidad: EspecialidadFormGroupInput): void {
    const especialidadRawValue = this.convertEspecialidadToEspecialidadRawValue({ ...this.getFormDefaults(), ...especialidad });
    form.reset({
      ...especialidadRawValue,
      id: { value: especialidadRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EspecialidadFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertEspecialidadRawValueToEspecialidad(
    rawEspecialidad: EspecialidadFormRawValue | NewEspecialidadFormRawValue,
  ): IEspecialidad | NewEspecialidad {
    return {
      ...rawEspecialidad,
      fechaCreacion: dayjs(rawEspecialidad.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawEspecialidad.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertEspecialidadToEspecialidadRawValue(
    especialidad: IEspecialidad | (Partial<NewEspecialidad> & EspecialidadFormDefaults),
  ): EspecialidadFormRawValue | PartialWithRequiredKeyOf<NewEspecialidadFormRawValue> {
    return {
      ...especialidad,
      fechaCreacion: especialidad.fechaCreacion ? especialidad.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: especialidad.fechaActualizacion ? especialidad.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

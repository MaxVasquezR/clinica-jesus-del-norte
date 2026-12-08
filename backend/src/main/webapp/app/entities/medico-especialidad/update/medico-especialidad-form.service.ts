import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IMedicoEspecialidad, NewMedicoEspecialidad } from '../medico-especialidad.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMedicoEspecialidad for edit and NewMedicoEspecialidadFormGroupInput for create.
 */
type MedicoEspecialidadFormGroupInput = IMedicoEspecialidad | PartialWithRequiredKeyOf<NewMedicoEspecialidad>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMedicoEspecialidad | NewMedicoEspecialidad> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type MedicoEspecialidadFormRawValue = FormValueOf<IMedicoEspecialidad>;

type NewMedicoEspecialidadFormRawValue = FormValueOf<NewMedicoEspecialidad>;

type MedicoEspecialidadFormDefaults = Pick<NewMedicoEspecialidad, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type MedicoEspecialidadFormGroupContent = {
  id: FormControl<MedicoEspecialidadFormRawValue['id'] | NewMedicoEspecialidad['id']>;
  activo: FormControl<MedicoEspecialidadFormRawValue['activo']>;
  fechaCreacion: FormControl<MedicoEspecialidadFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<MedicoEspecialidadFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<MedicoEspecialidadFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<MedicoEspecialidadFormRawValue['usuarioActualizacion']>;
  medico: FormControl<MedicoEspecialidadFormRawValue['medico']>;
  especialidad: FormControl<MedicoEspecialidadFormRawValue['especialidad']>;
};

export type MedicoEspecialidadFormGroup = FormGroup<MedicoEspecialidadFormGroupContent>;

@Service()
export class MedicoEspecialidadFormService {
  createMedicoEspecialidadFormGroup(medicoEspecialidad?: MedicoEspecialidadFormGroupInput): MedicoEspecialidadFormGroup {
    const medicoEspecialidadRawValue = this.convertMedicoEspecialidadToMedicoEspecialidadRawValue({
      ...this.getFormDefaults(),
      ...(medicoEspecialidad ?? { id: null }),
    });

    return new FormGroup<MedicoEspecialidadFormGroupContent>({
      id: new FormControl(
        { value: medicoEspecialidadRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      activo: new FormControl(medicoEspecialidadRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(medicoEspecialidadRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(medicoEspecialidadRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(medicoEspecialidadRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(medicoEspecialidadRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      medico: new FormControl(medicoEspecialidadRawValue.medico, {
        validators: [Validators.required],
      }),
      especialidad: new FormControl(medicoEspecialidadRawValue.especialidad, {
        validators: [Validators.required],
      }),
    });
  }

  getMedicoEspecialidad(form: MedicoEspecialidadFormGroup): IMedicoEspecialidad | NewMedicoEspecialidad {
    return this.convertMedicoEspecialidadRawValueToMedicoEspecialidad(form.getRawValue());
  }

  resetForm(form: MedicoEspecialidadFormGroup, medicoEspecialidad: MedicoEspecialidadFormGroupInput): void {
    const medicoEspecialidadRawValue = this.convertMedicoEspecialidadToMedicoEspecialidadRawValue({
      ...this.getFormDefaults(),
      ...medicoEspecialidad,
    });
    form.reset({
      ...medicoEspecialidadRawValue,
      id: { value: medicoEspecialidadRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): MedicoEspecialidadFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertMedicoEspecialidadRawValueToMedicoEspecialidad(
    rawMedicoEspecialidad: MedicoEspecialidadFormRawValue | NewMedicoEspecialidadFormRawValue,
  ): IMedicoEspecialidad | NewMedicoEspecialidad {
    return {
      ...rawMedicoEspecialidad,
      fechaCreacion: dayjs(rawMedicoEspecialidad.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawMedicoEspecialidad.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertMedicoEspecialidadToMedicoEspecialidadRawValue(
    medicoEspecialidad: IMedicoEspecialidad | (Partial<NewMedicoEspecialidad> & MedicoEspecialidadFormDefaults),
  ): MedicoEspecialidadFormRawValue | PartialWithRequiredKeyOf<NewMedicoEspecialidadFormRawValue> {
    return {
      ...medicoEspecialidad,
      fechaCreacion: medicoEspecialidad.fechaCreacion ? medicoEspecialidad.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: medicoEspecialidad.fechaActualizacion
        ? medicoEspecialidad.fechaActualizacion.format(DATE_TIME_FORMAT)
        : undefined,
    };
  }
}

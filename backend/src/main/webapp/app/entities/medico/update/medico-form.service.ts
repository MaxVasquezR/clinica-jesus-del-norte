import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IMedico, NewMedico } from '../medico.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMedico for edit and NewMedicoFormGroupInput for create.
 */
type MedicoFormGroupInput = IMedico | PartialWithRequiredKeyOf<NewMedico>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMedico | NewMedico> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type MedicoFormRawValue = FormValueOf<IMedico>;

type NewMedicoFormRawValue = FormValueOf<NewMedico>;

type MedicoFormDefaults = Pick<NewMedico, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type MedicoFormGroupContent = {
  id: FormControl<MedicoFormRawValue['id'] | NewMedico['id']>;
  codigoColegiatura: FormControl<MedicoFormRawValue['codigoColegiatura']>;
  rne: FormControl<MedicoFormRawValue['rne']>;
  activo: FormControl<MedicoFormRawValue['activo']>;
  fechaCreacion: FormControl<MedicoFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<MedicoFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<MedicoFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<MedicoFormRawValue['usuarioActualizacion']>;
  persona: FormControl<MedicoFormRawValue['persona']>;
};

export type MedicoFormGroup = FormGroup<MedicoFormGroupContent>;

@Service()
export class MedicoFormService {
  createMedicoFormGroup(medico?: MedicoFormGroupInput): MedicoFormGroup {
    const medicoRawValue = this.convertMedicoToMedicoRawValue({
      ...this.getFormDefaults(),
      ...(medico ?? { id: null }),
    });

    return new FormGroup<MedicoFormGroupContent>({
      id: new FormControl(
        { value: medicoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigoColegiatura: new FormControl(medicoRawValue.codigoColegiatura, {
        validators: [Validators.required, Validators.minLength(3), Validators.maxLength(20)],
      }),
      rne: new FormControl(medicoRawValue.rne, {
        validators: [Validators.maxLength(30)],
      }),
      activo: new FormControl(medicoRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(medicoRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(medicoRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(medicoRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(medicoRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      persona: new FormControl(medicoRawValue.persona, {
        validators: [Validators.required],
      }),
    });
  }

  getMedico(form: MedicoFormGroup): IMedico | NewMedico {
    return this.convertMedicoRawValueToMedico(form.getRawValue());
  }

  resetForm(form: MedicoFormGroup, medico: MedicoFormGroupInput): void {
    const medicoRawValue = this.convertMedicoToMedicoRawValue({ ...this.getFormDefaults(), ...medico });
    form.reset({
      ...medicoRawValue,
      id: { value: medicoRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): MedicoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertMedicoRawValueToMedico(rawMedico: MedicoFormRawValue | NewMedicoFormRawValue): IMedico | NewMedico {
    return {
      ...rawMedico,
      fechaCreacion: dayjs(rawMedico.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawMedico.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertMedicoToMedicoRawValue(
    medico: IMedico | (Partial<NewMedico> & MedicoFormDefaults),
  ): MedicoFormRawValue | PartialWithRequiredKeyOf<NewMedicoFormRawValue> {
    return {
      ...medico,
      fechaCreacion: medico.fechaCreacion ? medico.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: medico.fechaActualizacion ? medico.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

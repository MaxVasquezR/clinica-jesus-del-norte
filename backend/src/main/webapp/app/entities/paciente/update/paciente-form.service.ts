import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IPaciente, NewPaciente } from '../paciente.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPaciente for edit and NewPacienteFormGroupInput for create.
 */
type PacienteFormGroupInput = IPaciente | PartialWithRequiredKeyOf<NewPaciente>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPaciente | NewPaciente> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type PacienteFormRawValue = FormValueOf<IPaciente>;

type NewPacienteFormRawValue = FormValueOf<NewPaciente>;

type PacienteFormDefaults = Pick<NewPaciente, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type PacienteFormGroupContent = {
  id: FormControl<PacienteFormRawValue['id'] | NewPaciente['id']>;
  codigoPaciente: FormControl<PacienteFormRawValue['codigoPaciente']>;
  numeroPoliza: FormControl<PacienteFormRawValue['numeroPoliza']>;
  alergias: FormControl<PacienteFormRawValue['alergias']>;
  activo: FormControl<PacienteFormRawValue['activo']>;
  fechaCreacion: FormControl<PacienteFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<PacienteFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<PacienteFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<PacienteFormRawValue['usuarioActualizacion']>;
  persona: FormControl<PacienteFormRawValue['persona']>;
  aseguradora: FormControl<PacienteFormRawValue['aseguradora']>;
};

export type PacienteFormGroup = FormGroup<PacienteFormGroupContent>;

@Service()
export class PacienteFormService {
  createPacienteFormGroup(paciente?: PacienteFormGroupInput): PacienteFormGroup {
    const pacienteRawValue = this.convertPacienteToPacienteRawValue({
      ...this.getFormDefaults(),
      ...(paciente ?? { id: null }),
    });

    return new FormGroup<PacienteFormGroupContent>({
      id: new FormControl(
        { value: pacienteRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigoPaciente: new FormControl(pacienteRawValue.codigoPaciente, {
        validators: [
          Validators.required,
          Validators.pattern('^PAC-[0-9]{4}-[0-9]{4}$'), // NOSONAR
        ],
      }),
      numeroPoliza: new FormControl(pacienteRawValue.numeroPoliza, {
        validators: [Validators.maxLength(40)],
      }),
      alergias: new FormControl(pacienteRawValue.alergias, {
        validators: [Validators.maxLength(500)],
      }),
      activo: new FormControl(pacienteRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(pacienteRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(pacienteRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(pacienteRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(pacienteRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      persona: new FormControl(pacienteRawValue.persona, {
        validators: [Validators.required],
      }),
      aseguradora: new FormControl(pacienteRawValue.aseguradora),
    });
  }

  getPaciente(form: PacienteFormGroup): IPaciente | NewPaciente {
    return this.convertPacienteRawValueToPaciente(form.getRawValue());
  }

  resetForm(form: PacienteFormGroup, paciente: PacienteFormGroupInput): void {
    const pacienteRawValue = this.convertPacienteToPacienteRawValue({ ...this.getFormDefaults(), ...paciente });
    form.reset({
      ...pacienteRawValue,
      id: { value: pacienteRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PacienteFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertPacienteRawValueToPaciente(rawPaciente: PacienteFormRawValue | NewPacienteFormRawValue): IPaciente | NewPaciente {
    return {
      ...rawPaciente,
      fechaCreacion: dayjs(rawPaciente.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawPaciente.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertPacienteToPacienteRawValue(
    paciente: IPaciente | (Partial<NewPaciente> & PacienteFormDefaults),
  ): PacienteFormRawValue | PartialWithRequiredKeyOf<NewPacienteFormRawValue> {
    return {
      ...paciente,
      fechaCreacion: paciente.fechaCreacion ? paciente.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: paciente.fechaActualizacion ? paciente.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

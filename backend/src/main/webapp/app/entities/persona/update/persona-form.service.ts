import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IPersona, NewPersona } from '../persona.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPersona for edit and NewPersonaFormGroupInput for create.
 */
type PersonaFormGroupInput = IPersona | PartialWithRequiredKeyOf<NewPersona>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPersona | NewPersona> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type PersonaFormRawValue = FormValueOf<IPersona>;

type NewPersonaFormRawValue = FormValueOf<NewPersona>;

type PersonaFormDefaults = Pick<NewPersona, 'id' | 'fechaCreacion' | 'fechaActualizacion'>;

type PersonaFormGroupContent = {
  id: FormControl<PersonaFormRawValue['id'] | NewPersona['id']>;
  tipoDocumento: FormControl<PersonaFormRawValue['tipoDocumento']>;
  numeroDocumento: FormControl<PersonaFormRawValue['numeroDocumento']>;
  nombres: FormControl<PersonaFormRawValue['nombres']>;
  apellidos: FormControl<PersonaFormRawValue['apellidos']>;
  fechaNacimiento: FormControl<PersonaFormRawValue['fechaNacimiento']>;
  sexo: FormControl<PersonaFormRawValue['sexo']>;
  telefono: FormControl<PersonaFormRawValue['telefono']>;
  email: FormControl<PersonaFormRawValue['email']>;
  direccion: FormControl<PersonaFormRawValue['direccion']>;
  fechaCreacion: FormControl<PersonaFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<PersonaFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<PersonaFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<PersonaFormRawValue['usuarioActualizacion']>;
};

export type PersonaFormGroup = FormGroup<PersonaFormGroupContent>;

@Service()
export class PersonaFormService {
  createPersonaFormGroup(persona?: PersonaFormGroupInput): PersonaFormGroup {
    const personaRawValue = this.convertPersonaToPersonaRawValue({
      ...this.getFormDefaults(),
      ...(persona ?? { id: null }),
    });

    return new FormGroup<PersonaFormGroupContent>({
      id: new FormControl(
        { value: personaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      tipoDocumento: new FormControl(personaRawValue.tipoDocumento, {
        validators: [Validators.required],
      }),
      numeroDocumento: new FormControl(personaRawValue.numeroDocumento, {
        validators: [Validators.required, Validators.minLength(5), Validators.maxLength(15)],
      }),
      nombres: new FormControl(personaRawValue.nombres, {
        validators: [Validators.required, Validators.minLength(2), Validators.maxLength(100)],
      }),
      apellidos: new FormControl(personaRawValue.apellidos, {
        validators: [Validators.required, Validators.minLength(2), Validators.maxLength(100)],
      }),
      fechaNacimiento: new FormControl(personaRawValue.fechaNacimiento),
      sexo: new FormControl(personaRawValue.sexo),
      telefono: new FormControl(personaRawValue.telefono, {
        validators: [
          Validators.maxLength(20),
          Validators.pattern('^[+]?[0-9]{7,15}$'), // NOSONAR
        ],
      }),
      email: new FormControl(personaRawValue.email, {
        validators: [
          Validators.maxLength(120),
          Validators.pattern('^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$'), // NOSONAR
        ],
      }),
      direccion: new FormControl(personaRawValue.direccion, {
        validators: [Validators.maxLength(200)],
      }),
      fechaCreacion: new FormControl(personaRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(personaRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(personaRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(personaRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
    });
  }

  getPersona(form: PersonaFormGroup): IPersona | NewPersona {
    return this.convertPersonaRawValueToPersona(form.getRawValue());
  }

  resetForm(form: PersonaFormGroup, persona: PersonaFormGroupInput): void {
    const personaRawValue = this.convertPersonaToPersonaRawValue({ ...this.getFormDefaults(), ...persona });
    form.reset({
      ...personaRawValue,
      id: { value: personaRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PersonaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertPersonaRawValueToPersona(rawPersona: PersonaFormRawValue | NewPersonaFormRawValue): IPersona | NewPersona {
    return {
      ...rawPersona,
      fechaCreacion: dayjs(rawPersona.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawPersona.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertPersonaToPersonaRawValue(
    persona: IPersona | (Partial<NewPersona> & PersonaFormDefaults),
  ): PersonaFormRawValue | PartialWithRequiredKeyOf<NewPersonaFormRawValue> {
    return {
      ...persona,
      fechaCreacion: persona.fechaCreacion ? persona.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: persona.fechaActualizacion ? persona.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

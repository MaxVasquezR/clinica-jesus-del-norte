import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IUsuario, NewUsuario } from '../usuario.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IUsuario for edit and NewUsuarioFormGroupInput for create.
 */
type UsuarioFormGroupInput = IUsuario | PartialWithRequiredKeyOf<NewUsuario>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IUsuario | NewUsuario> = Omit<
  T,
  'bloqueadoHasta' | 'ultimoAcceso' | 'refreshTokenExpira' | 'fechaCreacion' | 'fechaActualizacion'
> & {
  bloqueadoHasta?: string | null;
  ultimoAcceso?: string | null;
  refreshTokenExpira?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type UsuarioFormRawValue = FormValueOf<IUsuario>;

type NewUsuarioFormRawValue = FormValueOf<NewUsuario>;

type UsuarioFormDefaults = Pick<
  NewUsuario,
  'id' | 'activo' | 'bloqueadoHasta' | 'ultimoAcceso' | 'refreshTokenExpira' | 'fechaCreacion' | 'fechaActualizacion'
>;

type UsuarioFormGroupContent = {
  id: FormControl<UsuarioFormRawValue['id'] | NewUsuario['id']>;
  username: FormControl<UsuarioFormRawValue['username']>;
  contrasenaHash: FormControl<UsuarioFormRawValue['contrasenaHash']>;
  activo: FormControl<UsuarioFormRawValue['activo']>;
  intentosFallidos: FormControl<UsuarioFormRawValue['intentosFallidos']>;
  bloqueadoHasta: FormControl<UsuarioFormRawValue['bloqueadoHasta']>;
  ultimoAcceso: FormControl<UsuarioFormRawValue['ultimoAcceso']>;
  refreshTokenHash: FormControl<UsuarioFormRawValue['refreshTokenHash']>;
  refreshTokenExpira: FormControl<UsuarioFormRawValue['refreshTokenExpira']>;
  fechaCreacion: FormControl<UsuarioFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<UsuarioFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<UsuarioFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<UsuarioFormRawValue['usuarioActualizacion']>;
  persona: FormControl<UsuarioFormRawValue['persona']>;
  rol: FormControl<UsuarioFormRawValue['rol']>;
};

export type UsuarioFormGroup = FormGroup<UsuarioFormGroupContent>;

@Service()
export class UsuarioFormService {
  createUsuarioFormGroup(usuario?: UsuarioFormGroupInput): UsuarioFormGroup {
    const usuarioRawValue = this.convertUsuarioToUsuarioRawValue({
      ...this.getFormDefaults(),
      ...(usuario ?? { id: null }),
    });

    return new FormGroup<UsuarioFormGroupContent>({
      id: new FormControl(
        { value: usuarioRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      username: new FormControl(usuarioRawValue.username, {
        validators: [Validators.required, Validators.minLength(4), Validators.maxLength(50)],
      }),
      contrasenaHash: new FormControl(usuarioRawValue.contrasenaHash, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      activo: new FormControl(usuarioRawValue.activo, {
        validators: [Validators.required],
      }),
      intentosFallidos: new FormControl(usuarioRawValue.intentosFallidos, {
        validators: [Validators.required, Validators.min(0)],
      }),
      bloqueadoHasta: new FormControl(usuarioRawValue.bloqueadoHasta),
      ultimoAcceso: new FormControl(usuarioRawValue.ultimoAcceso),
      refreshTokenHash: new FormControl(usuarioRawValue.refreshTokenHash, {
        validators: [Validators.maxLength(100)],
      }),
      refreshTokenExpira: new FormControl(usuarioRawValue.refreshTokenExpira),
      fechaCreacion: new FormControl(usuarioRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(usuarioRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(usuarioRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(usuarioRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      persona: new FormControl(usuarioRawValue.persona, {
        validators: [Validators.required],
      }),
      rol: new FormControl(usuarioRawValue.rol, {
        validators: [Validators.required],
      }),
    });
  }

  getUsuario(form: UsuarioFormGroup): IUsuario | NewUsuario {
    return this.convertUsuarioRawValueToUsuario(form.getRawValue());
  }

  resetForm(form: UsuarioFormGroup, usuario: UsuarioFormGroupInput): void {
    const usuarioRawValue = this.convertUsuarioToUsuarioRawValue({ ...this.getFormDefaults(), ...usuario });
    form.reset({
      ...usuarioRawValue,
      id: { value: usuarioRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): UsuarioFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      bloqueadoHasta: currentTime,
      ultimoAcceso: currentTime,
      refreshTokenExpira: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertUsuarioRawValueToUsuario(rawUsuario: UsuarioFormRawValue | NewUsuarioFormRawValue): IUsuario | NewUsuario {
    return {
      ...rawUsuario,
      bloqueadoHasta: dayjs(rawUsuario.bloqueadoHasta, DATE_TIME_FORMAT),
      ultimoAcceso: dayjs(rawUsuario.ultimoAcceso, DATE_TIME_FORMAT),
      refreshTokenExpira: dayjs(rawUsuario.refreshTokenExpira, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawUsuario.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawUsuario.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertUsuarioToUsuarioRawValue(
    usuario: IUsuario | (Partial<NewUsuario> & UsuarioFormDefaults),
  ): UsuarioFormRawValue | PartialWithRequiredKeyOf<NewUsuarioFormRawValue> {
    return {
      ...usuario,
      bloqueadoHasta: usuario.bloqueadoHasta ? usuario.bloqueadoHasta.format(DATE_TIME_FORMAT) : undefined,
      ultimoAcceso: usuario.ultimoAcceso ? usuario.ultimoAcceso.format(DATE_TIME_FORMAT) : undefined,
      refreshTokenExpira: usuario.refreshTokenExpira ? usuario.refreshTokenExpira.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: usuario.fechaCreacion ? usuario.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: usuario.fechaActualizacion ? usuario.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

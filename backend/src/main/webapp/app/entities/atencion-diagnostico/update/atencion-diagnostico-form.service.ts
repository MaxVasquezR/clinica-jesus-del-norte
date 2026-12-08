import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IAtencionDiagnostico, NewAtencionDiagnostico } from '../atencion-diagnostico.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAtencionDiagnostico for edit and NewAtencionDiagnosticoFormGroupInput for create.
 */
type AtencionDiagnosticoFormGroupInput = IAtencionDiagnostico | PartialWithRequiredKeyOf<NewAtencionDiagnostico>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAtencionDiagnostico | NewAtencionDiagnostico> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type AtencionDiagnosticoFormRawValue = FormValueOf<IAtencionDiagnostico>;

type NewAtencionDiagnosticoFormRawValue = FormValueOf<NewAtencionDiagnostico>;

type AtencionDiagnosticoFormDefaults = Pick<NewAtencionDiagnostico, 'id' | 'principal' | 'fechaCreacion' | 'fechaActualizacion'>;

type AtencionDiagnosticoFormGroupContent = {
  id: FormControl<AtencionDiagnosticoFormRawValue['id'] | NewAtencionDiagnostico['id']>;
  principal: FormControl<AtencionDiagnosticoFormRawValue['principal']>;
  observacion: FormControl<AtencionDiagnosticoFormRawValue['observacion']>;
  fechaCreacion: FormControl<AtencionDiagnosticoFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<AtencionDiagnosticoFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<AtencionDiagnosticoFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<AtencionDiagnosticoFormRawValue['usuarioActualizacion']>;
  cie10: FormControl<AtencionDiagnosticoFormRawValue['cie10']>;
  atencion: FormControl<AtencionDiagnosticoFormRawValue['atencion']>;
};

export type AtencionDiagnosticoFormGroup = FormGroup<AtencionDiagnosticoFormGroupContent>;

@Service()
export class AtencionDiagnosticoFormService {
  createAtencionDiagnosticoFormGroup(atencionDiagnostico?: AtencionDiagnosticoFormGroupInput): AtencionDiagnosticoFormGroup {
    const atencionDiagnosticoRawValue = this.convertAtencionDiagnosticoToAtencionDiagnosticoRawValue({
      ...this.getFormDefaults(),
      ...(atencionDiagnostico ?? { id: null }),
    });

    return new FormGroup<AtencionDiagnosticoFormGroupContent>({
      id: new FormControl(
        { value: atencionDiagnosticoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      principal: new FormControl(atencionDiagnosticoRawValue.principal, {
        validators: [Validators.required],
      }),
      observacion: new FormControl(atencionDiagnosticoRawValue.observacion, {
        validators: [Validators.maxLength(500)],
      }),
      fechaCreacion: new FormControl(atencionDiagnosticoRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(atencionDiagnosticoRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(atencionDiagnosticoRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(atencionDiagnosticoRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      cie10: new FormControl(atencionDiagnosticoRawValue.cie10, {
        validators: [Validators.required],
      }),
      atencion: new FormControl(atencionDiagnosticoRawValue.atencion, {
        validators: [Validators.required],
      }),
    });
  }

  getAtencionDiagnostico(form: AtencionDiagnosticoFormGroup): IAtencionDiagnostico | NewAtencionDiagnostico {
    return this.convertAtencionDiagnosticoRawValueToAtencionDiagnostico(form.getRawValue());
  }

  resetForm(form: AtencionDiagnosticoFormGroup, atencionDiagnostico: AtencionDiagnosticoFormGroupInput): void {
    const atencionDiagnosticoRawValue = this.convertAtencionDiagnosticoToAtencionDiagnosticoRawValue({
      ...this.getFormDefaults(),
      ...atencionDiagnostico,
    });
    form.reset({
      ...atencionDiagnosticoRawValue,
      id: { value: atencionDiagnosticoRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): AtencionDiagnosticoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      principal: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertAtencionDiagnosticoRawValueToAtencionDiagnostico(
    rawAtencionDiagnostico: AtencionDiagnosticoFormRawValue | NewAtencionDiagnosticoFormRawValue,
  ): IAtencionDiagnostico | NewAtencionDiagnostico {
    return {
      ...rawAtencionDiagnostico,
      fechaCreacion: dayjs(rawAtencionDiagnostico.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawAtencionDiagnostico.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertAtencionDiagnosticoToAtencionDiagnosticoRawValue(
    atencionDiagnostico: IAtencionDiagnostico | (Partial<NewAtencionDiagnostico> & AtencionDiagnosticoFormDefaults),
  ): AtencionDiagnosticoFormRawValue | PartialWithRequiredKeyOf<NewAtencionDiagnosticoFormRawValue> {
    return {
      ...atencionDiagnostico,
      fechaCreacion: atencionDiagnostico.fechaCreacion ? atencionDiagnostico.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: atencionDiagnostico.fechaActualizacion
        ? atencionDiagnostico.fechaActualizacion.format(DATE_TIME_FORMAT)
        : undefined,
    };
  }
}

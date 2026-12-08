import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IPagoTransaccion, NewPagoTransaccion } from '../pago-transaccion.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPagoTransaccion for edit and NewPagoTransaccionFormGroupInput for create.
 */
type PagoTransaccionFormGroupInput = IPagoTransaccion | PartialWithRequiredKeyOf<NewPagoTransaccion>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPagoTransaccion | NewPagoTransaccion> = Omit<T, 'fechaHoraPago' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHoraPago?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type PagoTransaccionFormRawValue = FormValueOf<IPagoTransaccion>;

type NewPagoTransaccionFormRawValue = FormValueOf<NewPagoTransaccion>;

type PagoTransaccionFormDefaults = Pick<NewPagoTransaccion, 'id' | 'fechaHoraPago' | 'fechaCreacion' | 'fechaActualizacion'>;

type PagoTransaccionFormGroupContent = {
  id: FormControl<PagoTransaccionFormRawValue['id'] | NewPagoTransaccion['id']>;
  codigoTransaccion: FormControl<PagoTransaccionFormRawValue['codigoTransaccion']>;
  montoTotal: FormControl<PagoTransaccionFormRawValue['montoTotal']>;
  metodoPago: FormControl<PagoTransaccionFormRawValue['metodoPago']>;
  estadoPago: FormControl<PagoTransaccionFormRawValue['estadoPago']>;
  numeroOperacion: FormControl<PagoTransaccionFormRawValue['numeroOperacion']>;
  tipoComprobante: FormControl<PagoTransaccionFormRawValue['tipoComprobante']>;
  numeroComprobante: FormControl<PagoTransaccionFormRawValue['numeroComprobante']>;
  rucCliente: FormControl<PagoTransaccionFormRawValue['rucCliente']>;
  razonSocialCliente: FormControl<PagoTransaccionFormRawValue['razonSocialCliente']>;
  motivoAnulacion: FormControl<PagoTransaccionFormRawValue['motivoAnulacion']>;
  fechaHoraPago: FormControl<PagoTransaccionFormRawValue['fechaHoraPago']>;
  fechaCreacion: FormControl<PagoTransaccionFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<PagoTransaccionFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<PagoTransaccionFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<PagoTransaccionFormRawValue['usuarioActualizacion']>;
  cita: FormControl<PagoTransaccionFormRawValue['cita']>;
};

export type PagoTransaccionFormGroup = FormGroup<PagoTransaccionFormGroupContent>;

@Service()
export class PagoTransaccionFormService {
  createPagoTransaccionFormGroup(pagoTransaccion?: PagoTransaccionFormGroupInput): PagoTransaccionFormGroup {
    const pagoTransaccionRawValue = this.convertPagoTransaccionToPagoTransaccionRawValue({
      ...this.getFormDefaults(),
      ...(pagoTransaccion ?? { id: null }),
    });

    return new FormGroup<PagoTransaccionFormGroupContent>({
      id: new FormControl(
        { value: pagoTransaccionRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigoTransaccion: new FormControl(pagoTransaccionRawValue.codigoTransaccion, {
        validators: [
          Validators.required,
          Validators.pattern('^TXN-[0-9]{8}-[0-9]{5}$'), // NOSONAR
        ],
      }),
      montoTotal: new FormControl(pagoTransaccionRawValue.montoTotal, {
        validators: [Validators.required, Validators.min(0), Validators.max(99999)],
      }),
      metodoPago: new FormControl(pagoTransaccionRawValue.metodoPago, {
        validators: [Validators.required],
      }),
      estadoPago: new FormControl(pagoTransaccionRawValue.estadoPago, {
        validators: [Validators.required],
      }),
      numeroOperacion: new FormControl(pagoTransaccionRawValue.numeroOperacion, {
        validators: [Validators.maxLength(40)],
      }),
      tipoComprobante: new FormControl(pagoTransaccionRawValue.tipoComprobante, {
        validators: [Validators.required],
      }),
      numeroComprobante: new FormControl(pagoTransaccionRawValue.numeroComprobante, {
        validators: [
          Validators.required,
          Validators.pattern('^[BF][0-9]{3}-[0-9]{6,8}$'), // NOSONAR
        ],
      }),
      rucCliente: new FormControl(pagoTransaccionRawValue.rucCliente, {
        validators: [
          Validators.pattern('^(10|15|17|20)[0-9]{9}$'), // NOSONAR
        ],
      }),
      razonSocialCliente: new FormControl(pagoTransaccionRawValue.razonSocialCliente, {
        validators: [Validators.maxLength(150)],
      }),
      motivoAnulacion: new FormControl(pagoTransaccionRawValue.motivoAnulacion, {
        validators: [Validators.maxLength(300)],
      }),
      fechaHoraPago: new FormControl(pagoTransaccionRawValue.fechaHoraPago, {
        validators: [Validators.required],
      }),
      fechaCreacion: new FormControl(pagoTransaccionRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(pagoTransaccionRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(pagoTransaccionRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(pagoTransaccionRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      cita: new FormControl(pagoTransaccionRawValue.cita, {
        validators: [Validators.required],
      }),
    });
  }

  getPagoTransaccion(form: PagoTransaccionFormGroup): IPagoTransaccion | NewPagoTransaccion {
    return this.convertPagoTransaccionRawValueToPagoTransaccion(form.getRawValue());
  }

  resetForm(form: PagoTransaccionFormGroup, pagoTransaccion: PagoTransaccionFormGroupInput): void {
    const pagoTransaccionRawValue = this.convertPagoTransaccionToPagoTransaccionRawValue({ ...this.getFormDefaults(), ...pagoTransaccion });
    form.reset({
      ...pagoTransaccionRawValue,
      id: { value: pagoTransaccionRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PagoTransaccionFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHoraPago: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertPagoTransaccionRawValueToPagoTransaccion(
    rawPagoTransaccion: PagoTransaccionFormRawValue | NewPagoTransaccionFormRawValue,
  ): IPagoTransaccion | NewPagoTransaccion {
    return {
      ...rawPagoTransaccion,
      fechaHoraPago: dayjs(rawPagoTransaccion.fechaHoraPago, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawPagoTransaccion.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawPagoTransaccion.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertPagoTransaccionToPagoTransaccionRawValue(
    pagoTransaccion: IPagoTransaccion | (Partial<NewPagoTransaccion> & PagoTransaccionFormDefaults),
  ): PagoTransaccionFormRawValue | PartialWithRequiredKeyOf<NewPagoTransaccionFormRawValue> {
    return {
      ...pagoTransaccion,
      fechaHoraPago: pagoTransaccion.fechaHoraPago ? pagoTransaccion.fechaHoraPago.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: pagoTransaccion.fechaCreacion ? pagoTransaccion.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: pagoTransaccion.fechaActualizacion ? pagoTransaccion.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

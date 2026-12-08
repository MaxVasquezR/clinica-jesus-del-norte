import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../pago-transaccion.test-samples';

import { PagoTransaccionFormService } from './pago-transaccion-form.service';

describe('PagoTransaccion Form Service', () => {
  let service: PagoTransaccionFormService;

  beforeEach(() => {
    service = TestBed.inject(PagoTransaccionFormService);
  });

  describe('Service methods', () => {
    describe('createPagoTransaccionFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPagoTransaccionFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigoTransaccion: expect.any(Object),
            montoTotal: expect.any(Object),
            metodoPago: expect.any(Object),
            estadoPago: expect.any(Object),
            numeroOperacion: expect.any(Object),
            tipoComprobante: expect.any(Object),
            numeroComprobante: expect.any(Object),
            rucCliente: expect.any(Object),
            razonSocialCliente: expect.any(Object),
            motivoAnulacion: expect.any(Object),
            fechaHoraPago: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });

      it('passing IPagoTransaccion should create a new form with FormGroup', () => {
        const formGroup = service.createPagoTransaccionFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigoTransaccion: expect.any(Object),
            montoTotal: expect.any(Object),
            metodoPago: expect.any(Object),
            estadoPago: expect.any(Object),
            numeroOperacion: expect.any(Object),
            tipoComprobante: expect.any(Object),
            numeroComprobante: expect.any(Object),
            rucCliente: expect.any(Object),
            razonSocialCliente: expect.any(Object),
            motivoAnulacion: expect.any(Object),
            fechaHoraPago: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });
    });

    describe('getPagoTransaccion', () => {
      it('should return NewPagoTransaccion for default PagoTransaccion initial value', () => {
        const formGroup = service.createPagoTransaccionFormGroup(sampleWithNewData);

        const pagoTransaccion = service.getPagoTransaccion(formGroup);

        expect(pagoTransaccion).toMatchObject(sampleWithNewData);
      });

      it('should return NewPagoTransaccion for empty PagoTransaccion initial value', () => {
        const formGroup = service.createPagoTransaccionFormGroup();

        const pagoTransaccion = service.getPagoTransaccion(formGroup);

        expect(pagoTransaccion).toMatchObject({});
      });

      it('should return IPagoTransaccion', () => {
        const formGroup = service.createPagoTransaccionFormGroup(sampleWithRequiredData);

        const pagoTransaccion = service.getPagoTransaccion(formGroup);

        expect(pagoTransaccion).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPagoTransaccion should not enable id FormControl', () => {
        const formGroup = service.createPagoTransaccionFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPagoTransaccion should disable id FormControl', () => {
        const formGroup = service.createPagoTransaccionFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

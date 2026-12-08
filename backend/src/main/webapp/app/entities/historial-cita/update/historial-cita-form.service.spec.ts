import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../historial-cita.test-samples';

import { HistorialCitaFormService } from './historial-cita-form.service';

describe('HistorialCita Form Service', () => {
  let service: HistorialCitaFormService;

  beforeEach(() => {
    service = TestBed.inject(HistorialCitaFormService);
  });

  describe('Service methods', () => {
    describe('createHistorialCitaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createHistorialCitaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            estadoAnterior: expect.any(Object),
            estadoNuevo: expect.any(Object),
            observacion: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });

      it('passing IHistorialCita should create a new form with FormGroup', () => {
        const formGroup = service.createHistorialCitaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            estadoAnterior: expect.any(Object),
            estadoNuevo: expect.any(Object),
            observacion: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });
    });

    describe('getHistorialCita', () => {
      it('should return NewHistorialCita for default HistorialCita initial value', () => {
        const formGroup = service.createHistorialCitaFormGroup(sampleWithNewData);

        const historialCita = service.getHistorialCita(formGroup);

        expect(historialCita).toMatchObject(sampleWithNewData);
      });

      it('should return NewHistorialCita for empty HistorialCita initial value', () => {
        const formGroup = service.createHistorialCitaFormGroup();

        const historialCita = service.getHistorialCita(formGroup);

        expect(historialCita).toMatchObject({});
      });

      it('should return IHistorialCita', () => {
        const formGroup = service.createHistorialCitaFormGroup(sampleWithRequiredData);

        const historialCita = service.getHistorialCita(formGroup);

        expect(historialCita).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IHistorialCita should not enable id FormControl', () => {
        const formGroup = service.createHistorialCitaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewHistorialCita should disable id FormControl', () => {
        const formGroup = service.createHistorialCitaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

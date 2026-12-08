import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../triaje.test-samples';

import { TriajeFormService } from './triaje-form.service';

describe('Triaje Form Service', () => {
  let service: TriajeFormService;

  beforeEach(() => {
    service = TestBed.inject(TriajeFormService);
  });

  describe('Service methods', () => {
    describe('createTriajeFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTriajeFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fechaHoraTriaje: expect.any(Object),
            sintomas: expect.any(Object),
            presionArterial: expect.any(Object),
            frecuenciaCardiaca: expect.any(Object),
            frecuenciaRespiratoria: expect.any(Object),
            saturacionOxigeno: expect.any(Object),
            temperatura: expect.any(Object),
            pesoKg: expect.any(Object),
            tallaCm: expect.any(Object),
            prioridad: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });

      it('passing ITriaje should create a new form with FormGroup', () => {
        const formGroup = service.createTriajeFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fechaHoraTriaje: expect.any(Object),
            sintomas: expect.any(Object),
            presionArterial: expect.any(Object),
            frecuenciaCardiaca: expect.any(Object),
            frecuenciaRespiratoria: expect.any(Object),
            saturacionOxigeno: expect.any(Object),
            temperatura: expect.any(Object),
            pesoKg: expect.any(Object),
            tallaCm: expect.any(Object),
            prioridad: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });
    });

    describe('getTriaje', () => {
      it('should return NewTriaje for default Triaje initial value', () => {
        const formGroup = service.createTriajeFormGroup(sampleWithNewData);

        const triaje = service.getTriaje(formGroup);

        expect(triaje).toMatchObject(sampleWithNewData);
      });

      it('should return NewTriaje for empty Triaje initial value', () => {
        const formGroup = service.createTriajeFormGroup();

        const triaje = service.getTriaje(formGroup);

        expect(triaje).toMatchObject({});
      });

      it('should return ITriaje', () => {
        const formGroup = service.createTriajeFormGroup(sampleWithRequiredData);

        const triaje = service.getTriaje(formGroup);

        expect(triaje).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITriaje should not enable id FormControl', () => {
        const formGroup = service.createTriajeFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTriaje should disable id FormControl', () => {
        const formGroup = service.createTriajeFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

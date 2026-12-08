import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../cie-10.test-samples';

import { Cie10FormService } from './cie-10-form.service';

describe('Cie10 Form Service', () => {
  let service: Cie10FormService;

  beforeEach(() => {
    service = TestBed.inject(Cie10FormService);
  });

  describe('Service methods', () => {
    describe('createCie10FormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCie10FormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            descripcion: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
          }),
        );
      });

      it('passing ICie10 should create a new form with FormGroup', () => {
        const formGroup = service.createCie10FormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigo: expect.any(Object),
            descripcion: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
          }),
        );
      });
    });

    describe('getCie10', () => {
      it('should return NewCie10 for default Cie10 initial value', () => {
        const formGroup = service.createCie10FormGroup(sampleWithNewData);

        const cie10 = service.getCie10(formGroup);

        expect(cie10).toMatchObject(sampleWithNewData);
      });

      it('should return NewCie10 for empty Cie10 initial value', () => {
        const formGroup = service.createCie10FormGroup();

        const cie10 = service.getCie10(formGroup);

        expect(cie10).toMatchObject({});
      });

      it('should return ICie10', () => {
        const formGroup = service.createCie10FormGroup(sampleWithRequiredData);

        const cie10 = service.getCie10(formGroup);

        expect(cie10).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICie10 should not enable id FormControl', () => {
        const formGroup = service.createCie10FormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCie10 should disable id FormControl', () => {
        const formGroup = service.createCie10FormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

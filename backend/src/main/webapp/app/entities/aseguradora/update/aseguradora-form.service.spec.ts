import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../aseguradora.test-samples';

import { AseguradoraFormService } from './aseguradora-form.service';

describe('Aseguradora Form Service', () => {
  let service: AseguradoraFormService;

  beforeEach(() => {
    service = TestBed.inject(AseguradoraFormService);
  });

  describe('Service methods', () => {
    describe('createAseguradoraFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAseguradoraFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
          }),
        );
      });

      it('passing IAseguradora should create a new form with FormGroup', () => {
        const formGroup = service.createAseguradoraFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
          }),
        );
      });
    });

    describe('getAseguradora', () => {
      it('should return NewAseguradora for default Aseguradora initial value', () => {
        const formGroup = service.createAseguradoraFormGroup(sampleWithNewData);

        const aseguradora = service.getAseguradora(formGroup);

        expect(aseguradora).toMatchObject(sampleWithNewData);
      });

      it('should return NewAseguradora for empty Aseguradora initial value', () => {
        const formGroup = service.createAseguradoraFormGroup();

        const aseguradora = service.getAseguradora(formGroup);

        expect(aseguradora).toMatchObject({});
      });

      it('should return IAseguradora', () => {
        const formGroup = service.createAseguradoraFormGroup(sampleWithRequiredData);

        const aseguradora = service.getAseguradora(formGroup);

        expect(aseguradora).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAseguradora should not enable id FormControl', () => {
        const formGroup = service.createAseguradoraFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAseguradora should disable id FormControl', () => {
        const formGroup = service.createAseguradoraFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

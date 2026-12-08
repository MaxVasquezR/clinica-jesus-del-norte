import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../atencion-diagnostico.test-samples';

import { AtencionDiagnosticoFormService } from './atencion-diagnostico-form.service';

describe('AtencionDiagnostico Form Service', () => {
  let service: AtencionDiagnosticoFormService;

  beforeEach(() => {
    service = TestBed.inject(AtencionDiagnosticoFormService);
  });

  describe('Service methods', () => {
    describe('createAtencionDiagnosticoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            principal: expect.any(Object),
            observacion: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cie10: expect.any(Object),
            atencion: expect.any(Object),
          }),
        );
      });

      it('passing IAtencionDiagnostico should create a new form with FormGroup', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            principal: expect.any(Object),
            observacion: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cie10: expect.any(Object),
            atencion: expect.any(Object),
          }),
        );
      });
    });

    describe('getAtencionDiagnostico', () => {
      it('should return NewAtencionDiagnostico for default AtencionDiagnostico initial value', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup(sampleWithNewData);

        const atencionDiagnostico = service.getAtencionDiagnostico(formGroup);

        expect(atencionDiagnostico).toMatchObject(sampleWithNewData);
      });

      it('should return NewAtencionDiagnostico for empty AtencionDiagnostico initial value', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup();

        const atencionDiagnostico = service.getAtencionDiagnostico(formGroup);

        expect(atencionDiagnostico).toMatchObject({});
      });

      it('should return IAtencionDiagnostico', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup(sampleWithRequiredData);

        const atencionDiagnostico = service.getAtencionDiagnostico(formGroup);

        expect(atencionDiagnostico).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAtencionDiagnostico should not enable id FormControl', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAtencionDiagnostico should disable id FormControl', () => {
        const formGroup = service.createAtencionDiagnosticoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

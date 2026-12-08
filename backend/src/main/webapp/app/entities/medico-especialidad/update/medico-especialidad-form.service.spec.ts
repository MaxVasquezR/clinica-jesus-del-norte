import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../medico-especialidad.test-samples';

import { MedicoEspecialidadFormService } from './medico-especialidad-form.service';

describe('MedicoEspecialidad Form Service', () => {
  let service: MedicoEspecialidadFormService;

  beforeEach(() => {
    service = TestBed.inject(MedicoEspecialidadFormService);
  });

  describe('Service methods', () => {
    describe('createMedicoEspecialidadFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            medico: expect.any(Object),
            especialidad: expect.any(Object),
          }),
        );
      });

      it('passing IMedicoEspecialidad should create a new form with FormGroup', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            medico: expect.any(Object),
            especialidad: expect.any(Object),
          }),
        );
      });
    });

    describe('getMedicoEspecialidad', () => {
      it('should return NewMedicoEspecialidad for default MedicoEspecialidad initial value', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup(sampleWithNewData);

        const medicoEspecialidad = service.getMedicoEspecialidad(formGroup);

        expect(medicoEspecialidad).toMatchObject(sampleWithNewData);
      });

      it('should return NewMedicoEspecialidad for empty MedicoEspecialidad initial value', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup();

        const medicoEspecialidad = service.getMedicoEspecialidad(formGroup);

        expect(medicoEspecialidad).toMatchObject({});
      });

      it('should return IMedicoEspecialidad', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup(sampleWithRequiredData);

        const medicoEspecialidad = service.getMedicoEspecialidad(formGroup);

        expect(medicoEspecialidad).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IMedicoEspecialidad should not enable id FormControl', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewMedicoEspecialidad should disable id FormControl', () => {
        const formGroup = service.createMedicoEspecialidadFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

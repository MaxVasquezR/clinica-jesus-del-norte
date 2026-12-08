import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../receta-detalle.test-samples';

import { RecetaDetalleFormService } from './receta-detalle-form.service';

describe('RecetaDetalle Form Service', () => {
  let service: RecetaDetalleFormService;

  beforeEach(() => {
    service = TestBed.inject(RecetaDetalleFormService);
  });

  describe('Service methods', () => {
    describe('createRecetaDetalleFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createRecetaDetalleFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            medicamento: expect.any(Object),
            dosis: expect.any(Object),
            frecuencia: expect.any(Object),
            duracionDias: expect.any(Object),
            indicaciones: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            atencion: expect.any(Object),
          }),
        );
      });

      it('passing IRecetaDetalle should create a new form with FormGroup', () => {
        const formGroup = service.createRecetaDetalleFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            medicamento: expect.any(Object),
            dosis: expect.any(Object),
            frecuencia: expect.any(Object),
            duracionDias: expect.any(Object),
            indicaciones: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            atencion: expect.any(Object),
          }),
        );
      });
    });

    describe('getRecetaDetalle', () => {
      it('should return NewRecetaDetalle for default RecetaDetalle initial value', () => {
        const formGroup = service.createRecetaDetalleFormGroup(sampleWithNewData);

        const recetaDetalle = service.getRecetaDetalle(formGroup);

        expect(recetaDetalle).toMatchObject(sampleWithNewData);
      });

      it('should return NewRecetaDetalle for empty RecetaDetalle initial value', () => {
        const formGroup = service.createRecetaDetalleFormGroup();

        const recetaDetalle = service.getRecetaDetalle(formGroup);

        expect(recetaDetalle).toMatchObject({});
      });

      it('should return IRecetaDetalle', () => {
        const formGroup = service.createRecetaDetalleFormGroup(sampleWithRequiredData);

        const recetaDetalle = service.getRecetaDetalle(formGroup);

        expect(recetaDetalle).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IRecetaDetalle should not enable id FormControl', () => {
        const formGroup = service.createRecetaDetalleFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewRecetaDetalle should disable id FormControl', () => {
        const formGroup = service.createRecetaDetalleFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

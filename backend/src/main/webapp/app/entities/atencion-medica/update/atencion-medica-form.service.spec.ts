import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../atencion-medica.test-samples';

import { AtencionMedicaFormService } from './atencion-medica-form.service';

describe('AtencionMedica Form Service', () => {
  let service: AtencionMedicaFormService;

  beforeEach(() => {
    service = TestBed.inject(AtencionMedicaFormService);
  });

  describe('Service methods', () => {
    describe('createAtencionMedicaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAtencionMedicaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fechaHoraInicio: expect.any(Object),
            fechaHoraFin: expect.any(Object),
            evolucion: expect.any(Object),
            tratamiento: expect.any(Object),
            estado: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });

      it('passing IAtencionMedica should create a new form with FormGroup', () => {
        const formGroup = service.createAtencionMedicaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fechaHoraInicio: expect.any(Object),
            fechaHoraFin: expect.any(Object),
            evolucion: expect.any(Object),
            tratamiento: expect.any(Object),
            estado: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            cita: expect.any(Object),
          }),
        );
      });
    });

    describe('getAtencionMedica', () => {
      it('should return NewAtencionMedica for default AtencionMedica initial value', () => {
        const formGroup = service.createAtencionMedicaFormGroup(sampleWithNewData);

        const atencionMedica = service.getAtencionMedica(formGroup);

        expect(atencionMedica).toMatchObject(sampleWithNewData);
      });

      it('should return NewAtencionMedica for empty AtencionMedica initial value', () => {
        const formGroup = service.createAtencionMedicaFormGroup();

        const atencionMedica = service.getAtencionMedica(formGroup);

        expect(atencionMedica).toMatchObject({});
      });

      it('should return IAtencionMedica', () => {
        const formGroup = service.createAtencionMedicaFormGroup(sampleWithRequiredData);

        const atencionMedica = service.getAtencionMedica(formGroup);

        expect(atencionMedica).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAtencionMedica should not enable id FormControl', () => {
        const formGroup = service.createAtencionMedicaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAtencionMedica should disable id FormControl', () => {
        const formGroup = service.createAtencionMedicaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

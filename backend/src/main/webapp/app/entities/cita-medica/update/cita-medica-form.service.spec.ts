import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../cita-medica.test-samples';

import { CitaMedicaFormService } from './cita-medica-form.service';

describe('CitaMedica Form Service', () => {
  let service: CitaMedicaFormService;

  beforeEach(() => {
    service = TestBed.inject(CitaMedicaFormService);
  });

  describe('Service methods', () => {
    describe('createCitaMedicaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCitaMedicaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigoCita: expect.any(Object),
            fechaHoraCita: expect.any(Object),
            motivoConsulta: expect.any(Object),
            precioConsulta: expect.any(Object),
            estado: expect.any(Object),
            fechaHoraLlegada: expect.any(Object),
            observacionCancelacion: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            paciente: expect.any(Object),
            medico: expect.any(Object),
            especialidad: expect.any(Object),
          }),
        );
      });

      it('passing ICitaMedica should create a new form with FormGroup', () => {
        const formGroup = service.createCitaMedicaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codigoCita: expect.any(Object),
            fechaHoraCita: expect.any(Object),
            motivoConsulta: expect.any(Object),
            precioConsulta: expect.any(Object),
            estado: expect.any(Object),
            fechaHoraLlegada: expect.any(Object),
            observacionCancelacion: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            paciente: expect.any(Object),
            medico: expect.any(Object),
            especialidad: expect.any(Object),
          }),
        );
      });
    });

    describe('getCitaMedica', () => {
      it('should return NewCitaMedica for default CitaMedica initial value', () => {
        const formGroup = service.createCitaMedicaFormGroup(sampleWithNewData);

        const citaMedica = service.getCitaMedica(formGroup);

        expect(citaMedica).toMatchObject(sampleWithNewData);
      });

      it('should return NewCitaMedica for empty CitaMedica initial value', () => {
        const formGroup = service.createCitaMedicaFormGroup();

        const citaMedica = service.getCitaMedica(formGroup);

        expect(citaMedica).toMatchObject({});
      });

      it('should return ICitaMedica', () => {
        const formGroup = service.createCitaMedicaFormGroup(sampleWithRequiredData);

        const citaMedica = service.getCitaMedica(formGroup);

        expect(citaMedica).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICitaMedica should not enable id FormControl', () => {
        const formGroup = service.createCitaMedicaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCitaMedica should disable id FormControl', () => {
        const formGroup = service.createCitaMedicaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

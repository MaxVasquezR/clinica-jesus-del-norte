import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../horario-medico.test-samples';

import { HorarioMedicoFormService } from './horario-medico-form.service';

describe('HorarioMedico Form Service', () => {
  let service: HorarioMedicoFormService;

  beforeEach(() => {
    service = TestBed.inject(HorarioMedicoFormService);
  });

  describe('Service methods', () => {
    describe('createHorarioMedicoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createHorarioMedicoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            diaSemana: expect.any(Object),
            horaInicio: expect.any(Object),
            horaFin: expect.any(Object),
            duracionCitaMinutos: expect.any(Object),
            consultorio: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            medico: expect.any(Object),
          }),
        );
      });

      it('passing IHorarioMedico should create a new form with FormGroup', () => {
        const formGroup = service.createHorarioMedicoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            diaSemana: expect.any(Object),
            horaInicio: expect.any(Object),
            horaFin: expect.any(Object),
            duracionCitaMinutos: expect.any(Object),
            consultorio: expect.any(Object),
            activo: expect.any(Object),
            fechaCreacion: expect.any(Object),
            usuarioCreacion: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            usuarioActualizacion: expect.any(Object),
            medico: expect.any(Object),
          }),
        );
      });
    });

    describe('getHorarioMedico', () => {
      it('should return NewHorarioMedico for default HorarioMedico initial value', () => {
        const formGroup = service.createHorarioMedicoFormGroup(sampleWithNewData);

        const horarioMedico = service.getHorarioMedico(formGroup);

        expect(horarioMedico).toMatchObject(sampleWithNewData);
      });

      it('should return NewHorarioMedico for empty HorarioMedico initial value', () => {
        const formGroup = service.createHorarioMedicoFormGroup();

        const horarioMedico = service.getHorarioMedico(formGroup);

        expect(horarioMedico).toMatchObject({});
      });

      it('should return IHorarioMedico', () => {
        const formGroup = service.createHorarioMedicoFormGroup(sampleWithRequiredData);

        const horarioMedico = service.getHorarioMedico(formGroup);

        expect(horarioMedico).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IHorarioMedico should not enable id FormControl', () => {
        const formGroup = service.createHorarioMedicoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewHorarioMedico should disable id FormControl', () => {
        const formGroup = service.createHorarioMedicoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

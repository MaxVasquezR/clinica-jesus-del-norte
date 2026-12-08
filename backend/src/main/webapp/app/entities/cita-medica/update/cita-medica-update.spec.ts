import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEspecialidad } from 'app/entities/especialidad/especialidad.model';
import { EspecialidadService } from 'app/entities/especialidad/service/especialidad.service';
import { IMedico } from 'app/entities/medico/medico.model';
import { MedicoService } from 'app/entities/medico/service/medico.service';
import { IPaciente } from 'app/entities/paciente/paciente.model';
import { PacienteService } from 'app/entities/paciente/service/paciente.service';
import { ICitaMedica } from '../cita-medica.model';
import { CitaMedicaService } from '../service/cita-medica.service';

import { CitaMedicaFormService } from './cita-medica-form.service';
import { CitaMedicaUpdate } from './cita-medica-update';

describe('CitaMedica Management Update Component', () => {
  let comp: CitaMedicaUpdate;
  let fixture: ComponentFixture<CitaMedicaUpdate>;
  let activatedRoute: ActivatedRoute;
  let citaMedicaFormService: CitaMedicaFormService;
  let citaMedicaService: CitaMedicaService;
  let pacienteService: PacienteService;
  let medicoService: MedicoService;
  let especialidadService: EspecialidadService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideTranslateService(),
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(CitaMedicaUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    citaMedicaFormService = TestBed.inject(CitaMedicaFormService);
    citaMedicaService = TestBed.inject(CitaMedicaService);
    pacienteService = TestBed.inject(PacienteService);
    medicoService = TestBed.inject(MedicoService);
    especialidadService = TestBed.inject(EspecialidadService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Paciente query and add missing value', () => {
      const citaMedica: ICitaMedica = { id: 2073 };
      const paciente: IPaciente = { id: 25847 };
      citaMedica.paciente = paciente;

      const pacienteCollection: IPaciente[] = [{ id: 25847 }];
      vi.spyOn(pacienteService, 'query').mockReturnValue(of(new HttpResponse({ body: pacienteCollection })));
      const additionalPacientes = [paciente];
      const expectedCollection: IPaciente[] = [...additionalPacientes, ...pacienteCollection];
      vi.spyOn(pacienteService, 'addPacienteToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ citaMedica });
      comp.ngOnInit();

      expect(pacienteService.query).toHaveBeenCalled();
      expect(pacienteService.addPacienteToCollectionIfMissing).toHaveBeenCalledWith(
        pacienteCollection,
        ...additionalPacientes.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.pacientesSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Medico query and add missing value', () => {
      const citaMedica: ICitaMedica = { id: 2073 };
      const medico: IMedico = { id: 8043 };
      citaMedica.medico = medico;

      const medicoCollection: IMedico[] = [{ id: 8043 }];
      vi.spyOn(medicoService, 'query').mockReturnValue(of(new HttpResponse({ body: medicoCollection })));
      const additionalMedicos = [medico];
      const expectedCollection: IMedico[] = [...additionalMedicos, ...medicoCollection];
      vi.spyOn(medicoService, 'addMedicoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ citaMedica });
      comp.ngOnInit();

      expect(medicoService.query).toHaveBeenCalled();
      expect(medicoService.addMedicoToCollectionIfMissing).toHaveBeenCalledWith(
        medicoCollection,
        ...additionalMedicos.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.medicosSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Especialidad query and add missing value', () => {
      const citaMedica: ICitaMedica = { id: 2073 };
      const especialidad: IEspecialidad = { id: 9300 };
      citaMedica.especialidad = especialidad;

      const especialidadCollection: IEspecialidad[] = [{ id: 9300 }];
      vi.spyOn(especialidadService, 'query').mockReturnValue(of(new HttpResponse({ body: especialidadCollection })));
      const additionalEspecialidads = [especialidad];
      const expectedCollection: IEspecialidad[] = [...additionalEspecialidads, ...especialidadCollection];
      vi.spyOn(especialidadService, 'addEspecialidadToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ citaMedica });
      comp.ngOnInit();

      expect(especialidadService.query).toHaveBeenCalled();
      expect(especialidadService.addEspecialidadToCollectionIfMissing).toHaveBeenCalledWith(
        especialidadCollection,
        ...additionalEspecialidads.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.especialidadsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const citaMedica: ICitaMedica = { id: 2073 };
      const paciente: IPaciente = { id: 25847 };
      citaMedica.paciente = paciente;
      const medico: IMedico = { id: 8043 };
      citaMedica.medico = medico;
      const especialidad: IEspecialidad = { id: 9300 };
      citaMedica.especialidad = especialidad;

      activatedRoute.data = of({ citaMedica });
      comp.ngOnInit();

      expect(comp.pacientesSharedCollection()).toContainEqual(paciente);
      expect(comp.medicosSharedCollection()).toContainEqual(medico);
      expect(comp.especialidadsSharedCollection()).toContainEqual(especialidad);
      expect(comp.citaMedica).toEqual(citaMedica);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICitaMedica>();
      const citaMedica = { id: 1957 };
      vi.spyOn(citaMedicaFormService, 'getCitaMedica').mockReturnValue(citaMedica);
      vi.spyOn(citaMedicaService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ citaMedica });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(citaMedica);
      saveSubject.complete();

      // THEN
      expect(citaMedicaFormService.getCitaMedica).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(citaMedicaService.update).toHaveBeenCalledWith(expect.objectContaining(citaMedica));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICitaMedica>();
      const citaMedica = { id: 1957 };
      vi.spyOn(citaMedicaFormService, 'getCitaMedica').mockReturnValue({ id: null });
      vi.spyOn(citaMedicaService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ citaMedica: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(citaMedica);
      saveSubject.complete();

      // THEN
      expect(citaMedicaFormService.getCitaMedica).toHaveBeenCalled();
      expect(citaMedicaService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ICitaMedica>();
      const citaMedica = { id: 1957 };
      vi.spyOn(citaMedicaService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ citaMedica });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(citaMedicaService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('comparePaciente', () => {
      it('should forward to pacienteService', () => {
        const entity = { id: 25847 };
        const entity2 = { id: 1591 };
        vi.spyOn(pacienteService, 'comparePaciente');
        comp.comparePaciente(entity, entity2);
        expect(pacienteService.comparePaciente).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareMedico', () => {
      it('should forward to medicoService', () => {
        const entity = { id: 8043 };
        const entity2 = { id: 19813 };
        vi.spyOn(medicoService, 'compareMedico');
        comp.compareMedico(entity, entity2);
        expect(medicoService.compareMedico).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareEspecialidad', () => {
      it('should forward to especialidadService', () => {
        const entity = { id: 9300 };
        const entity2 = { id: 20529 };
        vi.spyOn(especialidadService, 'compareEspecialidad');
        comp.compareEspecialidad(entity, entity2);
        expect(especialidadService.compareEspecialidad).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAseguradora } from 'app/entities/aseguradora/aseguradora.model';
import { AseguradoraService } from 'app/entities/aseguradora/service/aseguradora.service';
import { IPersona } from 'app/entities/persona/persona.model';
import { PersonaService } from 'app/entities/persona/service/persona.service';
import { IPaciente } from '../paciente.model';
import { PacienteService } from '../service/paciente.service';

import { PacienteFormService } from './paciente-form.service';
import { PacienteUpdate } from './paciente-update';

describe('Paciente Management Update Component', () => {
  let comp: PacienteUpdate;
  let fixture: ComponentFixture<PacienteUpdate>;
  let activatedRoute: ActivatedRoute;
  let pacienteFormService: PacienteFormService;
  let pacienteService: PacienteService;
  let personaService: PersonaService;
  let aseguradoraService: AseguradoraService;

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

    fixture = TestBed.createComponent(PacienteUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    pacienteFormService = TestBed.inject(PacienteFormService);
    pacienteService = TestBed.inject(PacienteService);
    personaService = TestBed.inject(PersonaService);
    aseguradoraService = TestBed.inject(AseguradoraService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call persona query and add missing value', () => {
      const paciente: IPaciente = { id: 1591 };
      const persona: IPersona = { id: 7855 };
      paciente.persona = persona;

      const personaCollection: IPersona[] = [{ id: 7855 }];
      vi.spyOn(personaService, 'query').mockReturnValue(of(new HttpResponse({ body: personaCollection })));
      const expectedCollection: IPersona[] = [persona, ...personaCollection];
      vi.spyOn(personaService, 'addPersonaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ paciente });
      comp.ngOnInit();

      expect(personaService.query).toHaveBeenCalled();
      expect(personaService.addPersonaToCollectionIfMissing).toHaveBeenCalledWith(personaCollection, persona);
      expect(comp.personasCollection()).toEqual(expectedCollection);
    });

    it('should call Aseguradora query and add missing value', () => {
      const paciente: IPaciente = { id: 1591 };
      const aseguradora: IAseguradora = { id: 21453 };
      paciente.aseguradora = aseguradora;

      const aseguradoraCollection: IAseguradora[] = [{ id: 21453 }];
      vi.spyOn(aseguradoraService, 'query').mockReturnValue(of(new HttpResponse({ body: aseguradoraCollection })));
      const additionalAseguradoras = [aseguradora];
      const expectedCollection: IAseguradora[] = [...additionalAseguradoras, ...aseguradoraCollection];
      vi.spyOn(aseguradoraService, 'addAseguradoraToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ paciente });
      comp.ngOnInit();

      expect(aseguradoraService.query).toHaveBeenCalled();
      expect(aseguradoraService.addAseguradoraToCollectionIfMissing).toHaveBeenCalledWith(
        aseguradoraCollection,
        ...additionalAseguradoras.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.aseguradorasSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const paciente: IPaciente = { id: 1591 };
      const persona: IPersona = { id: 7855 };
      paciente.persona = persona;
      const aseguradora: IAseguradora = { id: 21453 };
      paciente.aseguradora = aseguradora;

      activatedRoute.data = of({ paciente });
      comp.ngOnInit();

      expect(comp.personasCollection()).toContainEqual(persona);
      expect(comp.aseguradorasSharedCollection()).toContainEqual(aseguradora);
      expect(comp.paciente).toEqual(paciente);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPaciente>();
      const paciente = { id: 25847 };
      vi.spyOn(pacienteFormService, 'getPaciente').mockReturnValue(paciente);
      vi.spyOn(pacienteService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paciente });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(paciente);
      saveSubject.complete();

      // THEN
      expect(pacienteFormService.getPaciente).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(pacienteService.update).toHaveBeenCalledWith(expect.objectContaining(paciente));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPaciente>();
      const paciente = { id: 25847 };
      vi.spyOn(pacienteFormService, 'getPaciente').mockReturnValue({ id: null });
      vi.spyOn(pacienteService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paciente: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(paciente);
      saveSubject.complete();

      // THEN
      expect(pacienteFormService.getPaciente).toHaveBeenCalled();
      expect(pacienteService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IPaciente>();
      const paciente = { id: 25847 };
      vi.spyOn(pacienteService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ paciente });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(pacienteService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('comparePersona', () => {
      it('should forward to personaService', () => {
        const entity = { id: 7855 };
        const entity2 = { id: 12253 };
        vi.spyOn(personaService, 'comparePersona');
        comp.comparePersona(entity, entity2);
        expect(personaService.comparePersona).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAseguradora', () => {
      it('should forward to aseguradoraService', () => {
        const entity = { id: 21453 };
        const entity2 = { id: 11322 };
        vi.spyOn(aseguradoraService, 'compareAseguradora');
        comp.compareAseguradora(entity, entity2);
        expect(aseguradoraService.compareAseguradora).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

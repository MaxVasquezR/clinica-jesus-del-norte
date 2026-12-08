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
import { IMedicoEspecialidad } from '../medico-especialidad.model';
import { MedicoEspecialidadService } from '../service/medico-especialidad.service';

import { MedicoEspecialidadFormService } from './medico-especialidad-form.service';
import { MedicoEspecialidadUpdate } from './medico-especialidad-update';

describe('MedicoEspecialidad Management Update Component', () => {
  let comp: MedicoEspecialidadUpdate;
  let fixture: ComponentFixture<MedicoEspecialidadUpdate>;
  let activatedRoute: ActivatedRoute;
  let medicoEspecialidadFormService: MedicoEspecialidadFormService;
  let medicoEspecialidadService: MedicoEspecialidadService;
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

    fixture = TestBed.createComponent(MedicoEspecialidadUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    medicoEspecialidadFormService = TestBed.inject(MedicoEspecialidadFormService);
    medicoEspecialidadService = TestBed.inject(MedicoEspecialidadService);
    medicoService = TestBed.inject(MedicoService);
    especialidadService = TestBed.inject(EspecialidadService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Medico query and add missing value', () => {
      const medicoEspecialidad: IMedicoEspecialidad = { id: 14301 };
      const medico: IMedico = { id: 8043 };
      medicoEspecialidad.medico = medico;

      const medicoCollection: IMedico[] = [{ id: 8043 }];
      vi.spyOn(medicoService, 'query').mockReturnValue(of(new HttpResponse({ body: medicoCollection })));
      const additionalMedicos = [medico];
      const expectedCollection: IMedico[] = [...additionalMedicos, ...medicoCollection];
      vi.spyOn(medicoService, 'addMedicoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ medicoEspecialidad });
      comp.ngOnInit();

      expect(medicoService.query).toHaveBeenCalled();
      expect(medicoService.addMedicoToCollectionIfMissing).toHaveBeenCalledWith(
        medicoCollection,
        ...additionalMedicos.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.medicosSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Especialidad query and add missing value', () => {
      const medicoEspecialidad: IMedicoEspecialidad = { id: 14301 };
      const especialidad: IEspecialidad = { id: 9300 };
      medicoEspecialidad.especialidad = especialidad;

      const especialidadCollection: IEspecialidad[] = [{ id: 9300 }];
      vi.spyOn(especialidadService, 'query').mockReturnValue(of(new HttpResponse({ body: especialidadCollection })));
      const additionalEspecialidads = [especialidad];
      const expectedCollection: IEspecialidad[] = [...additionalEspecialidads, ...especialidadCollection];
      vi.spyOn(especialidadService, 'addEspecialidadToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ medicoEspecialidad });
      comp.ngOnInit();

      expect(especialidadService.query).toHaveBeenCalled();
      expect(especialidadService.addEspecialidadToCollectionIfMissing).toHaveBeenCalledWith(
        especialidadCollection,
        ...additionalEspecialidads.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.especialidadsSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const medicoEspecialidad: IMedicoEspecialidad = { id: 14301 };
      const medico: IMedico = { id: 8043 };
      medicoEspecialidad.medico = medico;
      const especialidad: IEspecialidad = { id: 9300 };
      medicoEspecialidad.especialidad = especialidad;

      activatedRoute.data = of({ medicoEspecialidad });
      comp.ngOnInit();

      expect(comp.medicosSharedCollection()).toContainEqual(medico);
      expect(comp.especialidadsSharedCollection()).toContainEqual(especialidad);
      expect(comp.medicoEspecialidad).toEqual(medicoEspecialidad);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IMedicoEspecialidad>();
      const medicoEspecialidad = { id: 11527 };
      vi.spyOn(medicoEspecialidadFormService, 'getMedicoEspecialidad').mockReturnValue(medicoEspecialidad);
      vi.spyOn(medicoEspecialidadService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ medicoEspecialidad });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(medicoEspecialidad);
      saveSubject.complete();

      // THEN
      expect(medicoEspecialidadFormService.getMedicoEspecialidad).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(medicoEspecialidadService.update).toHaveBeenCalledWith(expect.objectContaining(medicoEspecialidad));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IMedicoEspecialidad>();
      const medicoEspecialidad = { id: 11527 };
      vi.spyOn(medicoEspecialidadFormService, 'getMedicoEspecialidad').mockReturnValue({ id: null });
      vi.spyOn(medicoEspecialidadService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ medicoEspecialidad: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(medicoEspecialidad);
      saveSubject.complete();

      // THEN
      expect(medicoEspecialidadFormService.getMedicoEspecialidad).toHaveBeenCalled();
      expect(medicoEspecialidadService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IMedicoEspecialidad>();
      const medicoEspecialidad = { id: 11527 };
      vi.spyOn(medicoEspecialidadService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ medicoEspecialidad });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(medicoEspecialidadService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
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

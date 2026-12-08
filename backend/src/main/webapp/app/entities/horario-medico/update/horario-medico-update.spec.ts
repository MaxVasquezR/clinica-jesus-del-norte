import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IMedico } from 'app/entities/medico/medico.model';
import { MedicoService } from 'app/entities/medico/service/medico.service';
import { IHorarioMedico } from '../horario-medico.model';
import { HorarioMedicoService } from '../service/horario-medico.service';

import { HorarioMedicoFormService } from './horario-medico-form.service';
import { HorarioMedicoUpdate } from './horario-medico-update';

describe('HorarioMedico Management Update Component', () => {
  let comp: HorarioMedicoUpdate;
  let fixture: ComponentFixture<HorarioMedicoUpdate>;
  let activatedRoute: ActivatedRoute;
  let horarioMedicoFormService: HorarioMedicoFormService;
  let horarioMedicoService: HorarioMedicoService;
  let medicoService: MedicoService;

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

    fixture = TestBed.createComponent(HorarioMedicoUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    horarioMedicoFormService = TestBed.inject(HorarioMedicoFormService);
    horarioMedicoService = TestBed.inject(HorarioMedicoService);
    medicoService = TestBed.inject(MedicoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Medico query and add missing value', () => {
      const horarioMedico: IHorarioMedico = { id: 1456 };
      const medico: IMedico = { id: 8043 };
      horarioMedico.medico = medico;

      const medicoCollection: IMedico[] = [{ id: 8043 }];
      vi.spyOn(medicoService, 'query').mockReturnValue(of(new HttpResponse({ body: medicoCollection })));
      const additionalMedicos = [medico];
      const expectedCollection: IMedico[] = [...additionalMedicos, ...medicoCollection];
      vi.spyOn(medicoService, 'addMedicoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ horarioMedico });
      comp.ngOnInit();

      expect(medicoService.query).toHaveBeenCalled();
      expect(medicoService.addMedicoToCollectionIfMissing).toHaveBeenCalledWith(
        medicoCollection,
        ...additionalMedicos.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.medicosSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const horarioMedico: IHorarioMedico = { id: 1456 };
      const medico: IMedico = { id: 8043 };
      horarioMedico.medico = medico;

      activatedRoute.data = of({ horarioMedico });
      comp.ngOnInit();

      expect(comp.medicosSharedCollection()).toContainEqual(medico);
      expect(comp.horarioMedico).toEqual(horarioMedico);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IHorarioMedico>();
      const horarioMedico = { id: 12574 };
      vi.spyOn(horarioMedicoFormService, 'getHorarioMedico').mockReturnValue(horarioMedico);
      vi.spyOn(horarioMedicoService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ horarioMedico });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(horarioMedico);
      saveSubject.complete();

      // THEN
      expect(horarioMedicoFormService.getHorarioMedico).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(horarioMedicoService.update).toHaveBeenCalledWith(expect.objectContaining(horarioMedico));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IHorarioMedico>();
      const horarioMedico = { id: 12574 };
      vi.spyOn(horarioMedicoFormService, 'getHorarioMedico').mockReturnValue({ id: null });
      vi.spyOn(horarioMedicoService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ horarioMedico: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(horarioMedico);
      saveSubject.complete();

      // THEN
      expect(horarioMedicoFormService.getHorarioMedico).toHaveBeenCalled();
      expect(horarioMedicoService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IHorarioMedico>();
      const horarioMedico = { id: 12574 };
      vi.spyOn(horarioMedicoService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ horarioMedico });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(horarioMedicoService.update).toHaveBeenCalled();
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
  });
});

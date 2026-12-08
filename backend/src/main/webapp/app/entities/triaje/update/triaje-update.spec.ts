import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { TriajeService } from '../service/triaje.service';
import { ITriaje } from '../triaje.model';

import { TriajeFormService } from './triaje-form.service';
import { TriajeUpdate } from './triaje-update';

describe('Triaje Management Update Component', () => {
  let comp: TriajeUpdate;
  let fixture: ComponentFixture<TriajeUpdate>;
  let activatedRoute: ActivatedRoute;
  let triajeFormService: TriajeFormService;
  let triajeService: TriajeService;
  let citaMedicaService: CitaMedicaService;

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

    fixture = TestBed.createComponent(TriajeUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    triajeFormService = TestBed.inject(TriajeFormService);
    triajeService = TestBed.inject(TriajeService);
    citaMedicaService = TestBed.inject(CitaMedicaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call cita query and add missing value', () => {
      const triaje: ITriaje = { id: 19636 };
      const cita: ICitaMedica = { id: 1957 };
      triaje.cita = cita;

      const citaCollection: ICitaMedica[] = [{ id: 1957 }];
      vi.spyOn(citaMedicaService, 'query').mockReturnValue(of(new HttpResponse({ body: citaCollection })));
      const expectedCollection: ICitaMedica[] = [cita, ...citaCollection];
      vi.spyOn(citaMedicaService, 'addCitaMedicaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ triaje });
      comp.ngOnInit();

      expect(citaMedicaService.query).toHaveBeenCalled();
      expect(citaMedicaService.addCitaMedicaToCollectionIfMissing).toHaveBeenCalledWith(citaCollection, cita);
      expect(comp.citasCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const triaje: ITriaje = { id: 19636 };
      const cita: ICitaMedica = { id: 1957 };
      triaje.cita = cita;

      activatedRoute.data = of({ triaje });
      comp.ngOnInit();

      expect(comp.citasCollection()).toContainEqual(cita);
      expect(comp.triaje).toEqual(triaje);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ITriaje>();
      const triaje = { id: 15533 };
      vi.spyOn(triajeFormService, 'getTriaje').mockReturnValue(triaje);
      vi.spyOn(triajeService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ triaje });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(triaje);
      saveSubject.complete();

      // THEN
      expect(triajeFormService.getTriaje).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(triajeService.update).toHaveBeenCalledWith(expect.objectContaining(triaje));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ITriaje>();
      const triaje = { id: 15533 };
      vi.spyOn(triajeFormService, 'getTriaje').mockReturnValue({ id: null });
      vi.spyOn(triajeService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ triaje: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(triaje);
      saveSubject.complete();

      // THEN
      expect(triajeFormService.getTriaje).toHaveBeenCalled();
      expect(triajeService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ITriaje>();
      const triaje = { id: 15533 };
      vi.spyOn(triajeService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ triaje });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(triajeService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareCitaMedica', () => {
      it('should forward to citaMedicaService', () => {
        const entity = { id: 1957 };
        const entity2 = { id: 2073 };
        vi.spyOn(citaMedicaService, 'compareCitaMedica');
        comp.compareCitaMedica(entity, entity2);
        expect(citaMedicaService.compareCitaMedica).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

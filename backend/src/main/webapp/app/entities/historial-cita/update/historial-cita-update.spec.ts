import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { IHistorialCita } from '../historial-cita.model';
import { HistorialCitaService } from '../service/historial-cita.service';

import { HistorialCitaFormService } from './historial-cita-form.service';
import { HistorialCitaUpdate } from './historial-cita-update';

describe('HistorialCita Management Update Component', () => {
  let comp: HistorialCitaUpdate;
  let fixture: ComponentFixture<HistorialCitaUpdate>;
  let activatedRoute: ActivatedRoute;
  let historialCitaFormService: HistorialCitaFormService;
  let historialCitaService: HistorialCitaService;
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

    fixture = TestBed.createComponent(HistorialCitaUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    historialCitaFormService = TestBed.inject(HistorialCitaFormService);
    historialCitaService = TestBed.inject(HistorialCitaService);
    citaMedicaService = TestBed.inject(CitaMedicaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call CitaMedica query and add missing value', () => {
      const historialCita: IHistorialCita = { id: 8936 };
      const cita: ICitaMedica = { id: 1957 };
      historialCita.cita = cita;

      const citaMedicaCollection: ICitaMedica[] = [{ id: 1957 }];
      vi.spyOn(citaMedicaService, 'query').mockReturnValue(of(new HttpResponse({ body: citaMedicaCollection })));
      const additionalCitaMedicas = [cita];
      const expectedCollection: ICitaMedica[] = [...additionalCitaMedicas, ...citaMedicaCollection];
      vi.spyOn(citaMedicaService, 'addCitaMedicaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ historialCita });
      comp.ngOnInit();

      expect(citaMedicaService.query).toHaveBeenCalled();
      expect(citaMedicaService.addCitaMedicaToCollectionIfMissing).toHaveBeenCalledWith(
        citaMedicaCollection,
        ...additionalCitaMedicas.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.citaMedicasSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const historialCita: IHistorialCita = { id: 8936 };
      const cita: ICitaMedica = { id: 1957 };
      historialCita.cita = cita;

      activatedRoute.data = of({ historialCita });
      comp.ngOnInit();

      expect(comp.citaMedicasSharedCollection()).toContainEqual(cita);
      expect(comp.historialCita).toEqual(historialCita);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IHistorialCita>();
      const historialCita = { id: 18973 };
      vi.spyOn(historialCitaFormService, 'getHistorialCita').mockReturnValue(historialCita);
      vi.spyOn(historialCitaService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ historialCita });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(historialCita);
      saveSubject.complete();

      // THEN
      expect(historialCitaFormService.getHistorialCita).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(historialCitaService.update).toHaveBeenCalledWith(expect.objectContaining(historialCita));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IHistorialCita>();
      const historialCita = { id: 18973 };
      vi.spyOn(historialCitaFormService, 'getHistorialCita').mockReturnValue({ id: null });
      vi.spyOn(historialCitaService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ historialCita: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(historialCita);
      saveSubject.complete();

      // THEN
      expect(historialCitaFormService.getHistorialCita).toHaveBeenCalled();
      expect(historialCitaService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IHistorialCita>();
      const historialCita = { id: 18973 };
      vi.spyOn(historialCitaService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ historialCita });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(historialCitaService.update).toHaveBeenCalled();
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

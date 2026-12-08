import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { IPagoTransaccion } from '../pago-transaccion.model';
import { PagoTransaccionService } from '../service/pago-transaccion.service';

import { PagoTransaccionFormService } from './pago-transaccion-form.service';
import { PagoTransaccionUpdate } from './pago-transaccion-update';

describe('PagoTransaccion Management Update Component', () => {
  let comp: PagoTransaccionUpdate;
  let fixture: ComponentFixture<PagoTransaccionUpdate>;
  let activatedRoute: ActivatedRoute;
  let pagoTransaccionFormService: PagoTransaccionFormService;
  let pagoTransaccionService: PagoTransaccionService;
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

    fixture = TestBed.createComponent(PagoTransaccionUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    pagoTransaccionFormService = TestBed.inject(PagoTransaccionFormService);
    pagoTransaccionService = TestBed.inject(PagoTransaccionService);
    citaMedicaService = TestBed.inject(CitaMedicaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call CitaMedica query and add missing value', () => {
      const pagoTransaccion: IPagoTransaccion = { id: 18560 };
      const cita: ICitaMedica = { id: 1957 };
      pagoTransaccion.cita = cita;

      const citaMedicaCollection: ICitaMedica[] = [{ id: 1957 }];
      vi.spyOn(citaMedicaService, 'query').mockReturnValue(of(new HttpResponse({ body: citaMedicaCollection })));
      const additionalCitaMedicas = [cita];
      const expectedCollection: ICitaMedica[] = [...additionalCitaMedicas, ...citaMedicaCollection];
      vi.spyOn(citaMedicaService, 'addCitaMedicaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pagoTransaccion });
      comp.ngOnInit();

      expect(citaMedicaService.query).toHaveBeenCalled();
      expect(citaMedicaService.addCitaMedicaToCollectionIfMissing).toHaveBeenCalledWith(
        citaMedicaCollection,
        ...additionalCitaMedicas.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.citaMedicasSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const pagoTransaccion: IPagoTransaccion = { id: 18560 };
      const cita: ICitaMedica = { id: 1957 };
      pagoTransaccion.cita = cita;

      activatedRoute.data = of({ pagoTransaccion });
      comp.ngOnInit();

      expect(comp.citaMedicasSharedCollection()).toContainEqual(cita);
      expect(comp.pagoTransaccion).toEqual(pagoTransaccion);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPagoTransaccion>();
      const pagoTransaccion = { id: 3002 };
      vi.spyOn(pagoTransaccionFormService, 'getPagoTransaccion').mockReturnValue(pagoTransaccion);
      vi.spyOn(pagoTransaccionService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ pagoTransaccion });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(pagoTransaccion);
      saveSubject.complete();

      // THEN
      expect(pagoTransaccionFormService.getPagoTransaccion).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(pagoTransaccionService.update).toHaveBeenCalledWith(expect.objectContaining(pagoTransaccion));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IPagoTransaccion>();
      const pagoTransaccion = { id: 3002 };
      vi.spyOn(pagoTransaccionFormService, 'getPagoTransaccion').mockReturnValue({ id: null });
      vi.spyOn(pagoTransaccionService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ pagoTransaccion: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(pagoTransaccion);
      saveSubject.complete();

      // THEN
      expect(pagoTransaccionFormService.getPagoTransaccion).toHaveBeenCalled();
      expect(pagoTransaccionService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IPagoTransaccion>();
      const pagoTransaccion = { id: 3002 };
      vi.spyOn(pagoTransaccionService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ pagoTransaccion });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(pagoTransaccionService.update).toHaveBeenCalled();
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

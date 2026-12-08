import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { IAtencionMedica } from '../atencion-medica.model';
import { AtencionMedicaService } from '../service/atencion-medica.service';

import { AtencionMedicaFormService } from './atencion-medica-form.service';
import { AtencionMedicaUpdate } from './atencion-medica-update';

describe('AtencionMedica Management Update Component', () => {
  let comp: AtencionMedicaUpdate;
  let fixture: ComponentFixture<AtencionMedicaUpdate>;
  let activatedRoute: ActivatedRoute;
  let atencionMedicaFormService: AtencionMedicaFormService;
  let atencionMedicaService: AtencionMedicaService;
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

    fixture = TestBed.createComponent(AtencionMedicaUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    atencionMedicaFormService = TestBed.inject(AtencionMedicaFormService);
    atencionMedicaService = TestBed.inject(AtencionMedicaService);
    citaMedicaService = TestBed.inject(CitaMedicaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call cita query and add missing value', () => {
      const atencionMedica: IAtencionMedica = { id: 26839 };
      const cita: ICitaMedica = { id: 1957 };
      atencionMedica.cita = cita;

      const citaCollection: ICitaMedica[] = [{ id: 1957 }];
      vi.spyOn(citaMedicaService, 'query').mockReturnValue(of(new HttpResponse({ body: citaCollection })));
      const expectedCollection: ICitaMedica[] = [cita, ...citaCollection];
      vi.spyOn(citaMedicaService, 'addCitaMedicaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ atencionMedica });
      comp.ngOnInit();

      expect(citaMedicaService.query).toHaveBeenCalled();
      expect(citaMedicaService.addCitaMedicaToCollectionIfMissing).toHaveBeenCalledWith(citaCollection, cita);
      expect(comp.citasCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const atencionMedica: IAtencionMedica = { id: 26839 };
      const cita: ICitaMedica = { id: 1957 };
      atencionMedica.cita = cita;

      activatedRoute.data = of({ atencionMedica });
      comp.ngOnInit();

      expect(comp.citasCollection()).toContainEqual(cita);
      expect(comp.atencionMedica).toEqual(atencionMedica);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAtencionMedica>();
      const atencionMedica = { id: 11646 };
      vi.spyOn(atencionMedicaFormService, 'getAtencionMedica').mockReturnValue(atencionMedica);
      vi.spyOn(atencionMedicaService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ atencionMedica });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(atencionMedica);
      saveSubject.complete();

      // THEN
      expect(atencionMedicaFormService.getAtencionMedica).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(atencionMedicaService.update).toHaveBeenCalledWith(expect.objectContaining(atencionMedica));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAtencionMedica>();
      const atencionMedica = { id: 11646 };
      vi.spyOn(atencionMedicaFormService, 'getAtencionMedica').mockReturnValue({ id: null });
      vi.spyOn(atencionMedicaService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ atencionMedica: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(atencionMedica);
      saveSubject.complete();

      // THEN
      expect(atencionMedicaFormService.getAtencionMedica).toHaveBeenCalled();
      expect(atencionMedicaService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IAtencionMedica>();
      const atencionMedica = { id: 11646 };
      vi.spyOn(atencionMedicaService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ atencionMedica });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(atencionMedicaService.update).toHaveBeenCalled();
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

import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAtencionMedica } from 'app/entities/atencion-medica/atencion-medica.model';
import { AtencionMedicaService } from 'app/entities/atencion-medica/service/atencion-medica.service';
import { ICie10 } from 'app/entities/cie-10/cie-10.model';
import { Cie10Service } from 'app/entities/cie-10/service/cie-10.service';
import { IAtencionDiagnostico } from '../atencion-diagnostico.model';
import { AtencionDiagnosticoService } from '../service/atencion-diagnostico.service';

import { AtencionDiagnosticoFormService } from './atencion-diagnostico-form.service';
import { AtencionDiagnosticoUpdate } from './atencion-diagnostico-update';

describe('AtencionDiagnostico Management Update Component', () => {
  let comp: AtencionDiagnosticoUpdate;
  let fixture: ComponentFixture<AtencionDiagnosticoUpdate>;
  let activatedRoute: ActivatedRoute;
  let atencionDiagnosticoFormService: AtencionDiagnosticoFormService;
  let atencionDiagnosticoService: AtencionDiagnosticoService;
  let cie10Service: Cie10Service;
  let atencionMedicaService: AtencionMedicaService;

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

    fixture = TestBed.createComponent(AtencionDiagnosticoUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    atencionDiagnosticoFormService = TestBed.inject(AtencionDiagnosticoFormService);
    atencionDiagnosticoService = TestBed.inject(AtencionDiagnosticoService);
    cie10Service = TestBed.inject(Cie10Service);
    atencionMedicaService = TestBed.inject(AtencionMedicaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Cie10 query and add missing value', () => {
      const atencionDiagnostico: IAtencionDiagnostico = { id: 14108 };
      const cie10: ICie10 = { id: 15178 };
      atencionDiagnostico.cie10 = cie10;

      const cie10Collection: ICie10[] = [{ id: 15178 }];
      vi.spyOn(cie10Service, 'query').mockReturnValue(of(new HttpResponse({ body: cie10Collection })));
      const additionalCie10s = [cie10];
      const expectedCollection: ICie10[] = [...additionalCie10s, ...cie10Collection];
      vi.spyOn(cie10Service, 'addCie10ToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ atencionDiagnostico });
      comp.ngOnInit();

      expect(cie10Service.query).toHaveBeenCalled();
      expect(cie10Service.addCie10ToCollectionIfMissing).toHaveBeenCalledWith(
        cie10Collection,
        ...additionalCie10s.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.cie10sSharedCollection()).toEqual(expectedCollection);
    });

    it('should call AtencionMedica query and add missing value', () => {
      const atencionDiagnostico: IAtencionDiagnostico = { id: 14108 };
      const atencion: IAtencionMedica = { id: 11646 };
      atencionDiagnostico.atencion = atencion;

      const atencionMedicaCollection: IAtencionMedica[] = [{ id: 11646 }];
      vi.spyOn(atencionMedicaService, 'query').mockReturnValue(of(new HttpResponse({ body: atencionMedicaCollection })));
      const additionalAtencionMedicas = [atencion];
      const expectedCollection: IAtencionMedica[] = [...additionalAtencionMedicas, ...atencionMedicaCollection];
      vi.spyOn(atencionMedicaService, 'addAtencionMedicaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ atencionDiagnostico });
      comp.ngOnInit();

      expect(atencionMedicaService.query).toHaveBeenCalled();
      expect(atencionMedicaService.addAtencionMedicaToCollectionIfMissing).toHaveBeenCalledWith(
        atencionMedicaCollection,
        ...additionalAtencionMedicas.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.atencionMedicasSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const atencionDiagnostico: IAtencionDiagnostico = { id: 14108 };
      const cie10: ICie10 = { id: 15178 };
      atencionDiagnostico.cie10 = cie10;
      const atencion: IAtencionMedica = { id: 11646 };
      atencionDiagnostico.atencion = atencion;

      activatedRoute.data = of({ atencionDiagnostico });
      comp.ngOnInit();

      expect(comp.cie10sSharedCollection()).toContainEqual(cie10);
      expect(comp.atencionMedicasSharedCollection()).toContainEqual(atencion);
      expect(comp.atencionDiagnostico).toEqual(atencionDiagnostico);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAtencionDiagnostico>();
      const atencionDiagnostico = { id: 20786 };
      vi.spyOn(atencionDiagnosticoFormService, 'getAtencionDiagnostico').mockReturnValue(atencionDiagnostico);
      vi.spyOn(atencionDiagnosticoService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ atencionDiagnostico });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(atencionDiagnostico);
      saveSubject.complete();

      // THEN
      expect(atencionDiagnosticoFormService.getAtencionDiagnostico).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(atencionDiagnosticoService.update).toHaveBeenCalledWith(expect.objectContaining(atencionDiagnostico));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAtencionDiagnostico>();
      const atencionDiagnostico = { id: 20786 };
      vi.spyOn(atencionDiagnosticoFormService, 'getAtencionDiagnostico').mockReturnValue({ id: null });
      vi.spyOn(atencionDiagnosticoService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ atencionDiagnostico: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(atencionDiagnostico);
      saveSubject.complete();

      // THEN
      expect(atencionDiagnosticoFormService.getAtencionDiagnostico).toHaveBeenCalled();
      expect(atencionDiagnosticoService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IAtencionDiagnostico>();
      const atencionDiagnostico = { id: 20786 };
      vi.spyOn(atencionDiagnosticoService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ atencionDiagnostico });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(atencionDiagnosticoService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareCie10', () => {
      it('should forward to cie10Service', () => {
        const entity = { id: 15178 };
        const entity2 = { id: 22645 };
        vi.spyOn(cie10Service, 'compareCie10');
        comp.compareCie10(entity, entity2);
        expect(cie10Service.compareCie10).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAtencionMedica', () => {
      it('should forward to atencionMedicaService', () => {
        const entity = { id: 11646 };
        const entity2 = { id: 26839 };
        vi.spyOn(atencionMedicaService, 'compareAtencionMedica');
        comp.compareAtencionMedica(entity, entity2);
        expect(atencionMedicaService.compareAtencionMedica).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

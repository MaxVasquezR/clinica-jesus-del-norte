import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAtencionMedica } from 'app/entities/atencion-medica/atencion-medica.model';
import { AtencionMedicaService } from 'app/entities/atencion-medica/service/atencion-medica.service';
import { IRecetaDetalle } from '../receta-detalle.model';
import { RecetaDetalleService } from '../service/receta-detalle.service';

import { RecetaDetalleFormService } from './receta-detalle-form.service';
import { RecetaDetalleUpdate } from './receta-detalle-update';

describe('RecetaDetalle Management Update Component', () => {
  let comp: RecetaDetalleUpdate;
  let fixture: ComponentFixture<RecetaDetalleUpdate>;
  let activatedRoute: ActivatedRoute;
  let recetaDetalleFormService: RecetaDetalleFormService;
  let recetaDetalleService: RecetaDetalleService;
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

    fixture = TestBed.createComponent(RecetaDetalleUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    recetaDetalleFormService = TestBed.inject(RecetaDetalleFormService);
    recetaDetalleService = TestBed.inject(RecetaDetalleService);
    atencionMedicaService = TestBed.inject(AtencionMedicaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call AtencionMedica query and add missing value', () => {
      const recetaDetalle: IRecetaDetalle = { id: 20259 };
      const atencion: IAtencionMedica = { id: 11646 };
      recetaDetalle.atencion = atencion;

      const atencionMedicaCollection: IAtencionMedica[] = [{ id: 11646 }];
      vi.spyOn(atencionMedicaService, 'query').mockReturnValue(of(new HttpResponse({ body: atencionMedicaCollection })));
      const additionalAtencionMedicas = [atencion];
      const expectedCollection: IAtencionMedica[] = [...additionalAtencionMedicas, ...atencionMedicaCollection];
      vi.spyOn(atencionMedicaService, 'addAtencionMedicaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ recetaDetalle });
      comp.ngOnInit();

      expect(atencionMedicaService.query).toHaveBeenCalled();
      expect(atencionMedicaService.addAtencionMedicaToCollectionIfMissing).toHaveBeenCalledWith(
        atencionMedicaCollection,
        ...additionalAtencionMedicas.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.atencionMedicasSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const recetaDetalle: IRecetaDetalle = { id: 20259 };
      const atencion: IAtencionMedica = { id: 11646 };
      recetaDetalle.atencion = atencion;

      activatedRoute.data = of({ recetaDetalle });
      comp.ngOnInit();

      expect(comp.atencionMedicasSharedCollection()).toContainEqual(atencion);
      expect(comp.recetaDetalle).toEqual(recetaDetalle);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IRecetaDetalle>();
      const recetaDetalle = { id: 32061 };
      vi.spyOn(recetaDetalleFormService, 'getRecetaDetalle').mockReturnValue(recetaDetalle);
      vi.spyOn(recetaDetalleService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recetaDetalle });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(recetaDetalle);
      saveSubject.complete();

      // THEN
      expect(recetaDetalleFormService.getRecetaDetalle).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(recetaDetalleService.update).toHaveBeenCalledWith(expect.objectContaining(recetaDetalle));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IRecetaDetalle>();
      const recetaDetalle = { id: 32061 };
      vi.spyOn(recetaDetalleFormService, 'getRecetaDetalle').mockReturnValue({ id: null });
      vi.spyOn(recetaDetalleService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recetaDetalle: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(recetaDetalle);
      saveSubject.complete();

      // THEN
      expect(recetaDetalleFormService.getRecetaDetalle).toHaveBeenCalled();
      expect(recetaDetalleService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IRecetaDetalle>();
      const recetaDetalle = { id: 32061 };
      vi.spyOn(recetaDetalleService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recetaDetalle });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(recetaDetalleService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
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

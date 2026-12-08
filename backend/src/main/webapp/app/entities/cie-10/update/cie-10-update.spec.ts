import { beforeEach, describe, expect, it, vi } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { ICie10 } from '../cie-10.model';
import { Cie10Service } from '../service/cie-10.service';

import { Cie10FormService } from './cie-10-form.service';
import { Cie10Update } from './cie-10-update';

describe('Cie10 Management Update Component', () => {
  let comp: Cie10Update;
  let fixture: ComponentFixture<Cie10Update>;
  let activatedRoute: ActivatedRoute;
  let cie10FormService: Cie10FormService;
  let cie10Service: Cie10Service;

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

    fixture = TestBed.createComponent(Cie10Update);
    activatedRoute = TestBed.inject(ActivatedRoute);
    cie10FormService = TestBed.inject(Cie10FormService);
    cie10Service = TestBed.inject(Cie10Service);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const cie10: ICie10 = { id: 22645 };

      activatedRoute.data = of({ cie10 });
      comp.ngOnInit();

      expect(comp.cie10).toEqual(cie10);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICie10>();
      const cie10 = { id: 15178 };
      vi.spyOn(cie10FormService, 'getCie10').mockReturnValue(cie10);
      vi.spyOn(cie10Service, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ cie10 });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(cie10);
      saveSubject.complete();

      // THEN
      expect(cie10FormService.getCie10).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(cie10Service.update).toHaveBeenCalledWith(expect.objectContaining(cie10));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ICie10>();
      const cie10 = { id: 15178 };
      vi.spyOn(cie10FormService, 'getCie10').mockReturnValue({ id: null });
      vi.spyOn(cie10Service, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ cie10: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(cie10);
      saveSubject.complete();

      // THEN
      expect(cie10FormService.getCie10).toHaveBeenCalled();
      expect(cie10Service.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ICie10>();
      const cie10 = { id: 15178 };
      vi.spyOn(cie10Service, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ cie10 });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(cie10Service.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});

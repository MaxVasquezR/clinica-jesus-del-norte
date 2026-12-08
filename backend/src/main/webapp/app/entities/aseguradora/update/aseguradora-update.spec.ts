import { beforeEach, describe, expect, it, vi } from 'vitest';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { provideTranslateService } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IAseguradora } from '../aseguradora.model';
import { AseguradoraService } from '../service/aseguradora.service';

import { AseguradoraFormService } from './aseguradora-form.service';
import { AseguradoraUpdate } from './aseguradora-update';

describe('Aseguradora Management Update Component', () => {
  let comp: AseguradoraUpdate;
  let fixture: ComponentFixture<AseguradoraUpdate>;
  let activatedRoute: ActivatedRoute;
  let aseguradoraFormService: AseguradoraFormService;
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

    fixture = TestBed.createComponent(AseguradoraUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    aseguradoraFormService = TestBed.inject(AseguradoraFormService);
    aseguradoraService = TestBed.inject(AseguradoraService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const aseguradora: IAseguradora = { id: 11322 };

      activatedRoute.data = of({ aseguradora });
      comp.ngOnInit();

      expect(comp.aseguradora).toEqual(aseguradora);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAseguradora>();
      const aseguradora = { id: 21453 };
      vi.spyOn(aseguradoraFormService, 'getAseguradora').mockReturnValue(aseguradora);
      vi.spyOn(aseguradoraService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ aseguradora });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(aseguradora);
      saveSubject.complete();

      // THEN
      expect(aseguradoraFormService.getAseguradora).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(aseguradoraService.update).toHaveBeenCalledWith(expect.objectContaining(aseguradora));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IAseguradora>();
      const aseguradora = { id: 21453 };
      vi.spyOn(aseguradoraFormService, 'getAseguradora').mockReturnValue({ id: null });
      vi.spyOn(aseguradoraService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ aseguradora: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(aseguradora);
      saveSubject.complete();

      // THEN
      expect(aseguradoraFormService.getAseguradora).toHaveBeenCalled();
      expect(aseguradoraService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IAseguradora>();
      const aseguradora = { id: 21453 };
      vi.spyOn(aseguradoraService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ aseguradora });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(aseguradoraService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});

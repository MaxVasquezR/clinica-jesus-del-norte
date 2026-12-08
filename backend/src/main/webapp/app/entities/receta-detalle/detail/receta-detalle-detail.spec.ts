import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { provideTranslateService } from '@ngx-translate/core';
import { of } from 'rxjs';

import { RecetaDetalleDetail } from './receta-detalle-detail';

describe('RecetaDetalle Management Detail Component', () => {
  let comp: RecetaDetalleDetail;
  let fixture: ComponentFixture<RecetaDetalleDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideTranslateService(),
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./receta-detalle-detail').then(m => m.RecetaDetalleDetail),
              resolve: { recetaDetalle: () => of({ id: 32061 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    });
    const library = TestBed.inject(FaIconLibrary);
    library.addIcons(faArrowLeft);
    library.addIcons(faPencilAlt);
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(RecetaDetalleDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load recetaDetalle on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', RecetaDetalleDetail);

      // THEN
      expect(instance.recetaDetalle()).toEqual(expect.objectContaining({ id: 32061 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      vi.spyOn(globalThis.history, 'back');
      comp.previousState();
      expect(globalThis.history.back).toHaveBeenCalled();
    });
  });
});

import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { provideTranslateService } from '@ngx-translate/core';
import { of } from 'rxjs';

import { PagoTransaccionDetail } from './pago-transaccion-detail';

describe('PagoTransaccion Management Detail Component', () => {
  let comp: PagoTransaccionDetail;
  let fixture: ComponentFixture<PagoTransaccionDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideTranslateService(),
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./pago-transaccion-detail').then(m => m.PagoTransaccionDetail),
              resolve: { pagoTransaccion: () => of({ id: 3002 }) },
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
    fixture = TestBed.createComponent(PagoTransaccionDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load pagoTransaccion on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', PagoTransaccionDetail);

      // THEN
      expect(instance.pagoTransaccion()).toEqual(expect.objectContaining({ id: 3002 }));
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

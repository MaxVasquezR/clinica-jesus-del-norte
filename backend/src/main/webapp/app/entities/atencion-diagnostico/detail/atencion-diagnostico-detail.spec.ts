import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { provideTranslateService } from '@ngx-translate/core';
import { of } from 'rxjs';

import { AtencionDiagnosticoDetail } from './atencion-diagnostico-detail';

describe('AtencionDiagnostico Management Detail Component', () => {
  let comp: AtencionDiagnosticoDetail;
  let fixture: ComponentFixture<AtencionDiagnosticoDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideTranslateService(),
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./atencion-diagnostico-detail').then(m => m.AtencionDiagnosticoDetail),
              resolve: { atencionDiagnostico: () => of({ id: 20786 }) },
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
    fixture = TestBed.createComponent(AtencionDiagnosticoDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load atencionDiagnostico on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', AtencionDiagnosticoDetail);

      // THEN
      expect(instance.atencionDiagnostico()).toEqual(expect.objectContaining({ id: 20786 }));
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

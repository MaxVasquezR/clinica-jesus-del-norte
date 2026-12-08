import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { provideTranslateService } from '@ngx-translate/core';
import { of } from 'rxjs';

import { MedicoEspecialidadDetail } from './medico-especialidad-detail';

describe('MedicoEspecialidad Management Detail Component', () => {
  let comp: MedicoEspecialidadDetail;
  let fixture: ComponentFixture<MedicoEspecialidadDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideTranslateService(),
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./medico-especialidad-detail').then(m => m.MedicoEspecialidadDetail),
              resolve: { medicoEspecialidad: () => of({ id: 11527 }) },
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
    fixture = TestBed.createComponent(MedicoEspecialidadDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load medicoEspecialidad on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', MedicoEspecialidadDetail);

      // THEN
      expect(instance.medicoEspecialidad()).toEqual(expect.objectContaining({ id: 11527 }));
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

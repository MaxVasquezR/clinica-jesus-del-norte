import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize } from 'rxjs';

import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IEspecialidad } from '../especialidad.model';
import { EspecialidadService } from '../service/especialidad.service';

import { EspecialidadFormGroup, EspecialidadFormService } from './especialidad-form.service';

@Component({
  selector: 'jhi-especialidad-update',
  templateUrl: './especialidad-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class EspecialidadUpdate implements OnInit {
  readonly isSaving = signal(false);
  especialidad: IEspecialidad | null = null;

  protected especialidadService = inject(EspecialidadService);
  protected especialidadFormService = inject(EspecialidadFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EspecialidadFormGroup = this.especialidadFormService.createEspecialidadFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ especialidad }) => {
      this.especialidad = especialidad;
      if (especialidad) {
        this.updateForm(especialidad);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const especialidad = this.especialidadFormService.getEspecialidad(this.editForm);
    if (especialidad.id === null) {
      this.subscribeToSaveResponse(this.especialidadService.create(especialidad));
    } else {
      this.subscribeToSaveResponse(this.especialidadService.update(especialidad));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IEspecialidad | null>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving.set(false);
  }

  protected updateForm(especialidad: IEspecialidad): void {
    this.especialidad = especialidad;
    this.especialidadFormService.resetForm(this.editForm, especialidad);
  }
}

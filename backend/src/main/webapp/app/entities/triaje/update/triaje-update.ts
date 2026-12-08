import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslatePipe } from '@ngx-translate/core';
import { Observable, finalize, map } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { PrioridadTriaje } from 'app/entities/enumerations/prioridad-triaje.model';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { TriajeService } from '../service/triaje.service';
import { ITriaje } from '../triaje.model';

import { TriajeFormGroup, TriajeFormService } from './triaje-form.service';

@Component({
  selector: 'jhi-triaje-update',
  templateUrl: './triaje-update.html',
  imports: [TranslateDirective, TranslatePipe, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class TriajeUpdate implements OnInit {
  readonly isSaving = signal(false);
  triaje: ITriaje | null = null;
  prioridadTriajeValues = Object.keys(PrioridadTriaje);

  citasCollection = signal<ICitaMedica[]>([]);

  protected triajeService = inject(TriajeService);
  protected triajeFormService = inject(TriajeFormService);
  protected citaMedicaService = inject(CitaMedicaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TriajeFormGroup = this.triajeFormService.createTriajeFormGroup();

  compareCitaMedica = (o1: ICitaMedica | null, o2: ICitaMedica | null): boolean => this.citaMedicaService.compareCitaMedica(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ triaje }) => {
      this.triaje = triaje;
      if (triaje) {
        this.updateForm(triaje);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const triaje = this.triajeFormService.getTriaje(this.editForm);
    if (triaje.id === null) {
      this.subscribeToSaveResponse(this.triajeService.create(triaje));
    } else {
      this.subscribeToSaveResponse(this.triajeService.update(triaje));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ITriaje | null>): void {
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

  protected updateForm(triaje: ITriaje): void {
    this.triaje = triaje;
    this.triajeFormService.resetForm(this.editForm, triaje);

    this.citasCollection.set(this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(this.citasCollection(), triaje.cita));
  }

  protected loadRelationshipsOptions(): void {
    this.citaMedicaService
      .query({ 'triajeId.specified': 'false' })
      .pipe(map((res: HttpResponse<ICitaMedica[]>) => res.body ?? []))
      .pipe(
        map((citaMedicas: ICitaMedica[]) =>
          this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(citaMedicas, this.triaje?.cita),
        ),
      )
      .subscribe((citaMedicas: ICitaMedica[]) => this.citasCollection.set(citaMedicas));
  }
}

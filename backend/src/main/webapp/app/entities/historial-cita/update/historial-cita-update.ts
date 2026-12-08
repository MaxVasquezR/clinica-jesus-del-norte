import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslatePipe } from '@ngx-translate/core';
import { Observable, finalize, map } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { EstadoCita } from 'app/entities/enumerations/estado-cita.model';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IHistorialCita } from '../historial-cita.model';
import { HistorialCitaService } from '../service/historial-cita.service';

import { HistorialCitaFormGroup, HistorialCitaFormService } from './historial-cita-form.service';

@Component({
  selector: 'jhi-historial-cita-update',
  templateUrl: './historial-cita-update.html',
  imports: [TranslateDirective, TranslatePipe, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class HistorialCitaUpdate implements OnInit {
  readonly isSaving = signal(false);
  historialCita: IHistorialCita | null = null;
  estadoCitaValues = Object.keys(EstadoCita);

  citaMedicasSharedCollection = signal<ICitaMedica[]>([]);

  protected historialCitaService = inject(HistorialCitaService);
  protected historialCitaFormService = inject(HistorialCitaFormService);
  protected citaMedicaService = inject(CitaMedicaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: HistorialCitaFormGroup = this.historialCitaFormService.createHistorialCitaFormGroup();

  compareCitaMedica = (o1: ICitaMedica | null, o2: ICitaMedica | null): boolean => this.citaMedicaService.compareCitaMedica(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ historialCita }) => {
      this.historialCita = historialCita;
      if (historialCita) {
        this.updateForm(historialCita);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const historialCita = this.historialCitaFormService.getHistorialCita(this.editForm);
    if (historialCita.id === null) {
      this.subscribeToSaveResponse(this.historialCitaService.create(historialCita));
    } else {
      this.subscribeToSaveResponse(this.historialCitaService.update(historialCita));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IHistorialCita | null>): void {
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

  protected updateForm(historialCita: IHistorialCita): void {
    this.historialCita = historialCita;
    this.historialCitaFormService.resetForm(this.editForm, historialCita);

    this.citaMedicasSharedCollection.update(citaMedicas =>
      this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(citaMedicas, historialCita.cita),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.citaMedicaService
      .query()
      .pipe(map((res: HttpResponse<ICitaMedica[]>) => res.body ?? []))
      .pipe(
        map((citaMedicas: ICitaMedica[]) =>
          this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(citaMedicas, this.historialCita?.cita),
        ),
      )
      .subscribe((citaMedicas: ICitaMedica[]) => this.citaMedicasSharedCollection.set(citaMedicas));
  }
}

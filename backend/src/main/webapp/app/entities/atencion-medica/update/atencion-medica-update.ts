import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslatePipe } from '@ngx-translate/core';
import { Observable, finalize, map } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { EstadoAtencion } from 'app/entities/enumerations/estado-atencion.model';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IAtencionMedica } from '../atencion-medica.model';
import { AtencionMedicaService } from '../service/atencion-medica.service';

import { AtencionMedicaFormGroup, AtencionMedicaFormService } from './atencion-medica-form.service';

@Component({
  selector: 'jhi-atencion-medica-update',
  templateUrl: './atencion-medica-update.html',
  imports: [TranslateDirective, TranslatePipe, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class AtencionMedicaUpdate implements OnInit {
  readonly isSaving = signal(false);
  atencionMedica: IAtencionMedica | null = null;
  estadoAtencionValues = Object.keys(EstadoAtencion);

  citasCollection = signal<ICitaMedica[]>([]);

  protected atencionMedicaService = inject(AtencionMedicaService);
  protected atencionMedicaFormService = inject(AtencionMedicaFormService);
  protected citaMedicaService = inject(CitaMedicaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AtencionMedicaFormGroup = this.atencionMedicaFormService.createAtencionMedicaFormGroup();

  compareCitaMedica = (o1: ICitaMedica | null, o2: ICitaMedica | null): boolean => this.citaMedicaService.compareCitaMedica(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ atencionMedica }) => {
      this.atencionMedica = atencionMedica;
      if (atencionMedica) {
        this.updateForm(atencionMedica);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const atencionMedica = this.atencionMedicaFormService.getAtencionMedica(this.editForm);
    if (atencionMedica.id === null) {
      this.subscribeToSaveResponse(this.atencionMedicaService.create(atencionMedica));
    } else {
      this.subscribeToSaveResponse(this.atencionMedicaService.update(atencionMedica));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IAtencionMedica | null>): void {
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

  protected updateForm(atencionMedica: IAtencionMedica): void {
    this.atencionMedica = atencionMedica;
    this.atencionMedicaFormService.resetForm(this.editForm, atencionMedica);

    this.citasCollection.set(
      this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(this.citasCollection(), atencionMedica.cita),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.citaMedicaService
      .query({ 'atencionId.specified': 'false' })
      .pipe(map((res: HttpResponse<ICitaMedica[]>) => res.body ?? []))
      .pipe(
        map((citaMedicas: ICitaMedica[]) =>
          this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(citaMedicas, this.atencionMedica?.cita),
        ),
      )
      .subscribe((citaMedicas: ICitaMedica[]) => this.citasCollection.set(citaMedicas));
  }
}

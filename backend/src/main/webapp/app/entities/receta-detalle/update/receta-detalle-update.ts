import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { IAtencionMedica } from 'app/entities/atencion-medica/atencion-medica.model';
import { AtencionMedicaService } from 'app/entities/atencion-medica/service/atencion-medica.service';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IRecetaDetalle } from '../receta-detalle.model';
import { RecetaDetalleService } from '../service/receta-detalle.service';

import { RecetaDetalleFormGroup, RecetaDetalleFormService } from './receta-detalle-form.service';

@Component({
  selector: 'jhi-receta-detalle-update',
  templateUrl: './receta-detalle-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class RecetaDetalleUpdate implements OnInit {
  readonly isSaving = signal(false);
  recetaDetalle: IRecetaDetalle | null = null;

  atencionMedicasSharedCollection = signal<IAtencionMedica[]>([]);

  protected recetaDetalleService = inject(RecetaDetalleService);
  protected recetaDetalleFormService = inject(RecetaDetalleFormService);
  protected atencionMedicaService = inject(AtencionMedicaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: RecetaDetalleFormGroup = this.recetaDetalleFormService.createRecetaDetalleFormGroup();

  compareAtencionMedica = (o1: IAtencionMedica | null, o2: IAtencionMedica | null): boolean =>
    this.atencionMedicaService.compareAtencionMedica(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recetaDetalle }) => {
      this.recetaDetalle = recetaDetalle;
      if (recetaDetalle) {
        this.updateForm(recetaDetalle);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const recetaDetalle = this.recetaDetalleFormService.getRecetaDetalle(this.editForm);
    if (recetaDetalle.id === null) {
      this.subscribeToSaveResponse(this.recetaDetalleService.create(recetaDetalle));
    } else {
      this.subscribeToSaveResponse(this.recetaDetalleService.update(recetaDetalle));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IRecetaDetalle | null>): void {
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

  protected updateForm(recetaDetalle: IRecetaDetalle): void {
    this.recetaDetalle = recetaDetalle;
    this.recetaDetalleFormService.resetForm(this.editForm, recetaDetalle);

    this.atencionMedicasSharedCollection.update(atencionMedicas =>
      this.atencionMedicaService.addAtencionMedicaToCollectionIfMissing<IAtencionMedica>(atencionMedicas, recetaDetalle.atencion),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.atencionMedicaService
      .query()
      .pipe(map((res: HttpResponse<IAtencionMedica[]>) => res.body ?? []))
      .pipe(
        map((atencionMedicas: IAtencionMedica[]) =>
          this.atencionMedicaService.addAtencionMedicaToCollectionIfMissing<IAtencionMedica>(atencionMedicas, this.recetaDetalle?.atencion),
        ),
      )
      .subscribe((atencionMedicas: IAtencionMedica[]) => this.atencionMedicasSharedCollection.set(atencionMedicas));
  }
}

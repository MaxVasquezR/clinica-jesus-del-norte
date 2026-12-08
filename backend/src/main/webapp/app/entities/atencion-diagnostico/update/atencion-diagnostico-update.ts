import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { IAtencionMedica } from 'app/entities/atencion-medica/atencion-medica.model';
import { AtencionMedicaService } from 'app/entities/atencion-medica/service/atencion-medica.service';
import { ICie10 } from 'app/entities/cie-10/cie-10.model';
import { Cie10Service } from 'app/entities/cie-10/service/cie-10.service';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IAtencionDiagnostico } from '../atencion-diagnostico.model';
import { AtencionDiagnosticoService } from '../service/atencion-diagnostico.service';

import { AtencionDiagnosticoFormGroup, AtencionDiagnosticoFormService } from './atencion-diagnostico-form.service';

@Component({
  selector: 'jhi-atencion-diagnostico-update',
  templateUrl: './atencion-diagnostico-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class AtencionDiagnosticoUpdate implements OnInit {
  readonly isSaving = signal(false);
  atencionDiagnostico: IAtencionDiagnostico | null = null;

  cie10sSharedCollection = signal<ICie10[]>([]);
  atencionMedicasSharedCollection = signal<IAtencionMedica[]>([]);

  protected atencionDiagnosticoService = inject(AtencionDiagnosticoService);
  protected atencionDiagnosticoFormService = inject(AtencionDiagnosticoFormService);
  protected cie10Service = inject(Cie10Service);
  protected atencionMedicaService = inject(AtencionMedicaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AtencionDiagnosticoFormGroup = this.atencionDiagnosticoFormService.createAtencionDiagnosticoFormGroup();

  compareCie10 = (o1: ICie10 | null, o2: ICie10 | null): boolean => this.cie10Service.compareCie10(o1, o2);

  compareAtencionMedica = (o1: IAtencionMedica | null, o2: IAtencionMedica | null): boolean =>
    this.atencionMedicaService.compareAtencionMedica(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ atencionDiagnostico }) => {
      this.atencionDiagnostico = atencionDiagnostico;
      if (atencionDiagnostico) {
        this.updateForm(atencionDiagnostico);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const atencionDiagnostico = this.atencionDiagnosticoFormService.getAtencionDiagnostico(this.editForm);
    if (atencionDiagnostico.id === null) {
      this.subscribeToSaveResponse(this.atencionDiagnosticoService.create(atencionDiagnostico));
    } else {
      this.subscribeToSaveResponse(this.atencionDiagnosticoService.update(atencionDiagnostico));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IAtencionDiagnostico | null>): void {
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

  protected updateForm(atencionDiagnostico: IAtencionDiagnostico): void {
    this.atencionDiagnostico = atencionDiagnostico;
    this.atencionDiagnosticoFormService.resetForm(this.editForm, atencionDiagnostico);

    this.cie10sSharedCollection.update(cie10s =>
      this.cie10Service.addCie10ToCollectionIfMissing<ICie10>(cie10s, atencionDiagnostico.cie10),
    );
    this.atencionMedicasSharedCollection.update(atencionMedicas =>
      this.atencionMedicaService.addAtencionMedicaToCollectionIfMissing<IAtencionMedica>(atencionMedicas, atencionDiagnostico.atencion),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.cie10Service
      .query()
      .pipe(map((res: HttpResponse<ICie10[]>) => res.body ?? []))
      .pipe(map((cie10s: ICie10[]) => this.cie10Service.addCie10ToCollectionIfMissing<ICie10>(cie10s, this.atencionDiagnostico?.cie10)))
      .subscribe((cie10s: ICie10[]) => this.cie10sSharedCollection.set(cie10s));

    this.atencionMedicaService
      .query()
      .pipe(map((res: HttpResponse<IAtencionMedica[]>) => res.body ?? []))
      .pipe(
        map((atencionMedicas: IAtencionMedica[]) =>
          this.atencionMedicaService.addAtencionMedicaToCollectionIfMissing<IAtencionMedica>(
            atencionMedicas,
            this.atencionDiagnostico?.atencion,
          ),
        ),
      )
      .subscribe((atencionMedicas: IAtencionMedica[]) => this.atencionMedicasSharedCollection.set(atencionMedicas));
  }
}

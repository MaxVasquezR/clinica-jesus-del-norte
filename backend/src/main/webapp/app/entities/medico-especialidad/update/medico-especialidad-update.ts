import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { IEspecialidad } from 'app/entities/especialidad/especialidad.model';
import { EspecialidadService } from 'app/entities/especialidad/service/especialidad.service';
import { IMedico } from 'app/entities/medico/medico.model';
import { MedicoService } from 'app/entities/medico/service/medico.service';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IMedicoEspecialidad } from '../medico-especialidad.model';
import { MedicoEspecialidadService } from '../service/medico-especialidad.service';

import { MedicoEspecialidadFormGroup, MedicoEspecialidadFormService } from './medico-especialidad-form.service';

@Component({
  selector: 'jhi-medico-especialidad-update',
  templateUrl: './medico-especialidad-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class MedicoEspecialidadUpdate implements OnInit {
  readonly isSaving = signal(false);
  medicoEspecialidad: IMedicoEspecialidad | null = null;

  medicosSharedCollection = signal<IMedico[]>([]);
  especialidadsSharedCollection = signal<IEspecialidad[]>([]);

  protected medicoEspecialidadService = inject(MedicoEspecialidadService);
  protected medicoEspecialidadFormService = inject(MedicoEspecialidadFormService);
  protected medicoService = inject(MedicoService);
  protected especialidadService = inject(EspecialidadService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MedicoEspecialidadFormGroup = this.medicoEspecialidadFormService.createMedicoEspecialidadFormGroup();

  compareMedico = (o1: IMedico | null, o2: IMedico | null): boolean => this.medicoService.compareMedico(o1, o2);

  compareEspecialidad = (o1: IEspecialidad | null, o2: IEspecialidad | null): boolean =>
    this.especialidadService.compareEspecialidad(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ medicoEspecialidad }) => {
      this.medicoEspecialidad = medicoEspecialidad;
      if (medicoEspecialidad) {
        this.updateForm(medicoEspecialidad);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const medicoEspecialidad = this.medicoEspecialidadFormService.getMedicoEspecialidad(this.editForm);
    if (medicoEspecialidad.id === null) {
      this.subscribeToSaveResponse(this.medicoEspecialidadService.create(medicoEspecialidad));
    } else {
      this.subscribeToSaveResponse(this.medicoEspecialidadService.update(medicoEspecialidad));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IMedicoEspecialidad | null>): void {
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

  protected updateForm(medicoEspecialidad: IMedicoEspecialidad): void {
    this.medicoEspecialidad = medicoEspecialidad;
    this.medicoEspecialidadFormService.resetForm(this.editForm, medicoEspecialidad);

    this.medicosSharedCollection.update(medicos =>
      this.medicoService.addMedicoToCollectionIfMissing<IMedico>(medicos, medicoEspecialidad.medico),
    );
    this.especialidadsSharedCollection.update(especialidads =>
      this.especialidadService.addEspecialidadToCollectionIfMissing<IEspecialidad>(especialidads, medicoEspecialidad.especialidad),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.medicoService
      .query()
      .pipe(map((res: HttpResponse<IMedico[]>) => res.body ?? []))
      .pipe(
        map((medicos: IMedico[]) => this.medicoService.addMedicoToCollectionIfMissing<IMedico>(medicos, this.medicoEspecialidad?.medico)),
      )
      .subscribe((medicos: IMedico[]) => this.medicosSharedCollection.set(medicos));

    this.especialidadService
      .query()
      .pipe(map((res: HttpResponse<IEspecialidad[]>) => res.body ?? []))
      .pipe(
        map((especialidads: IEspecialidad[]) =>
          this.especialidadService.addEspecialidadToCollectionIfMissing<IEspecialidad>(
            especialidads,
            this.medicoEspecialidad?.especialidad,
          ),
        ),
      )
      .subscribe((especialidads: IEspecialidad[]) => this.especialidadsSharedCollection.set(especialidads));
  }
}

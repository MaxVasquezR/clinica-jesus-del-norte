import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslatePipe } from '@ngx-translate/core';
import { Observable, finalize, map } from 'rxjs';

import { DiaSemana } from 'app/entities/enumerations/dia-semana.model';
import { IMedico } from 'app/entities/medico/medico.model';
import { MedicoService } from 'app/entities/medico/service/medico.service';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IHorarioMedico } from '../horario-medico.model';
import { HorarioMedicoService } from '../service/horario-medico.service';

import { HorarioMedicoFormGroup, HorarioMedicoFormService } from './horario-medico-form.service';

@Component({
  selector: 'jhi-horario-medico-update',
  templateUrl: './horario-medico-update.html',
  imports: [TranslateDirective, TranslatePipe, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class HorarioMedicoUpdate implements OnInit {
  readonly isSaving = signal(false);
  horarioMedico: IHorarioMedico | null = null;
  diaSemanaValues = Object.keys(DiaSemana);

  medicosSharedCollection = signal<IMedico[]>([]);

  protected horarioMedicoService = inject(HorarioMedicoService);
  protected horarioMedicoFormService = inject(HorarioMedicoFormService);
  protected medicoService = inject(MedicoService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: HorarioMedicoFormGroup = this.horarioMedicoFormService.createHorarioMedicoFormGroup();

  compareMedico = (o1: IMedico | null, o2: IMedico | null): boolean => this.medicoService.compareMedico(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ horarioMedico }) => {
      this.horarioMedico = horarioMedico;
      if (horarioMedico) {
        this.updateForm(horarioMedico);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const horarioMedico = this.horarioMedicoFormService.getHorarioMedico(this.editForm);
    if (horarioMedico.id === null) {
      this.subscribeToSaveResponse(this.horarioMedicoService.create(horarioMedico));
    } else {
      this.subscribeToSaveResponse(this.horarioMedicoService.update(horarioMedico));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IHorarioMedico | null>): void {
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

  protected updateForm(horarioMedico: IHorarioMedico): void {
    this.horarioMedico = horarioMedico;
    this.horarioMedicoFormService.resetForm(this.editForm, horarioMedico);

    this.medicosSharedCollection.update(medicos =>
      this.medicoService.addMedicoToCollectionIfMissing<IMedico>(medicos, horarioMedico.medico),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.medicoService
      .query()
      .pipe(map((res: HttpResponse<IMedico[]>) => res.body ?? []))
      .pipe(map((medicos: IMedico[]) => this.medicoService.addMedicoToCollectionIfMissing<IMedico>(medicos, this.horarioMedico?.medico)))
      .subscribe((medicos: IMedico[]) => this.medicosSharedCollection.set(medicos));
  }
}

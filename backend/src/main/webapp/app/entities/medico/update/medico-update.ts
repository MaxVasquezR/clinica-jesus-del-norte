import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { IPersona } from 'app/entities/persona/persona.model';
import { PersonaService } from 'app/entities/persona/service/persona.service';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IMedico } from '../medico.model';
import { MedicoService } from '../service/medico.service';

import { MedicoFormGroup, MedicoFormService } from './medico-form.service';

@Component({
  selector: 'jhi-medico-update',
  templateUrl: './medico-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class MedicoUpdate implements OnInit {
  readonly isSaving = signal(false);
  medico: IMedico | null = null;

  personasCollection = signal<IPersona[]>([]);

  protected medicoService = inject(MedicoService);
  protected medicoFormService = inject(MedicoFormService);
  protected personaService = inject(PersonaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MedicoFormGroup = this.medicoFormService.createMedicoFormGroup();

  comparePersona = (o1: IPersona | null, o2: IPersona | null): boolean => this.personaService.comparePersona(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ medico }) => {
      this.medico = medico;
      if (medico) {
        this.updateForm(medico);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const medico = this.medicoFormService.getMedico(this.editForm);
    if (medico.id === null) {
      this.subscribeToSaveResponse(this.medicoService.create(medico));
    } else {
      this.subscribeToSaveResponse(this.medicoService.update(medico));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IMedico | null>): void {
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

  protected updateForm(medico: IMedico): void {
    this.medico = medico;
    this.medicoFormService.resetForm(this.editForm, medico);

    this.personasCollection.set(this.personaService.addPersonaToCollectionIfMissing<IPersona>(this.personasCollection(), medico.persona));
  }

  protected loadRelationshipsOptions(): void {
    this.personaService
      .query({ filter: 'medico-is-null' })
      .pipe(map((res: HttpResponse<IPersona[]>) => res.body ?? []))
      .pipe(map((personas: IPersona[]) => this.personaService.addPersonaToCollectionIfMissing<IPersona>(personas, this.medico?.persona)))
      .subscribe((personas: IPersona[]) => this.personasCollection.set(personas));
  }
}

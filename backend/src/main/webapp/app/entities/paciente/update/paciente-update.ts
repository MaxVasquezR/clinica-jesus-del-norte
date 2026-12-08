import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { IAseguradora } from 'app/entities/aseguradora/aseguradora.model';
import { AseguradoraService } from 'app/entities/aseguradora/service/aseguradora.service';
import { IPersona } from 'app/entities/persona/persona.model';
import { PersonaService } from 'app/entities/persona/service/persona.service';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IPaciente } from '../paciente.model';
import { PacienteService } from '../service/paciente.service';

import { PacienteFormGroup, PacienteFormService } from './paciente-form.service';

@Component({
  selector: 'jhi-paciente-update',
  templateUrl: './paciente-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class PacienteUpdate implements OnInit {
  readonly isSaving = signal(false);
  paciente: IPaciente | null = null;

  personasCollection = signal<IPersona[]>([]);
  aseguradorasSharedCollection = signal<IAseguradora[]>([]);

  protected pacienteService = inject(PacienteService);
  protected pacienteFormService = inject(PacienteFormService);
  protected personaService = inject(PersonaService);
  protected aseguradoraService = inject(AseguradoraService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PacienteFormGroup = this.pacienteFormService.createPacienteFormGroup();

  comparePersona = (o1: IPersona | null, o2: IPersona | null): boolean => this.personaService.comparePersona(o1, o2);

  compareAseguradora = (o1: IAseguradora | null, o2: IAseguradora | null): boolean => this.aseguradoraService.compareAseguradora(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ paciente }) => {
      this.paciente = paciente;
      if (paciente) {
        this.updateForm(paciente);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const paciente = this.pacienteFormService.getPaciente(this.editForm);
    if (paciente.id === null) {
      this.subscribeToSaveResponse(this.pacienteService.create(paciente));
    } else {
      this.subscribeToSaveResponse(this.pacienteService.update(paciente));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IPaciente | null>): void {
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

  protected updateForm(paciente: IPaciente): void {
    this.paciente = paciente;
    this.pacienteFormService.resetForm(this.editForm, paciente);

    this.personasCollection.set(this.personaService.addPersonaToCollectionIfMissing<IPersona>(this.personasCollection(), paciente.persona));
    this.aseguradorasSharedCollection.update(aseguradoras =>
      this.aseguradoraService.addAseguradoraToCollectionIfMissing<IAseguradora>(aseguradoras, paciente.aseguradora),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.personaService
      .query({ filter: 'paciente-is-null' })
      .pipe(map((res: HttpResponse<IPersona[]>) => res.body ?? []))
      .pipe(map((personas: IPersona[]) => this.personaService.addPersonaToCollectionIfMissing<IPersona>(personas, this.paciente?.persona)))
      .subscribe((personas: IPersona[]) => this.personasCollection.set(personas));

    this.aseguradoraService
      .query()
      .pipe(map((res: HttpResponse<IAseguradora[]>) => res.body ?? []))
      .pipe(
        map((aseguradoras: IAseguradora[]) =>
          this.aseguradoraService.addAseguradoraToCollectionIfMissing<IAseguradora>(aseguradoras, this.paciente?.aseguradora),
        ),
      )
      .subscribe((aseguradoras: IAseguradora[]) => this.aseguradorasSharedCollection.set(aseguradoras));
  }
}

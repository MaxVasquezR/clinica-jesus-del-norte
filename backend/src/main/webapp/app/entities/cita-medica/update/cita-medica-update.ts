import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslatePipe } from '@ngx-translate/core';
import { Observable, finalize, map } from 'rxjs';

import { EstadoCita } from 'app/entities/enumerations/estado-cita.model';
import { IEspecialidad } from 'app/entities/especialidad/especialidad.model';
import { EspecialidadService } from 'app/entities/especialidad/service/especialidad.service';
import { IMedico } from 'app/entities/medico/medico.model';
import { MedicoService } from 'app/entities/medico/service/medico.service';
import { IPaciente } from 'app/entities/paciente/paciente.model';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';

import { ICitaMedica } from '../cita-medica.model';
import { CitaMedicaService } from '../service/cita-medica.service';

import { CitaMedicaFormGroup, CitaMedicaFormService } from './cita-medica-form.service';
import { PacienteService } from 'app/entities/paciente/service/paciente.service';

@Component({
  selector: 'jhi-cita-medica-update',
  templateUrl: './cita-medica-update.html',
  imports: [TranslateDirective, TranslatePipe, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class CitaMedicaUpdate implements OnInit {
  readonly isSaving = signal(false);
  citaMedica: ICitaMedica | null = null;
  estadoCitaValues = Object.keys(EstadoCita);

  pacientesSharedCollection = signal<IPaciente[]>([]);
  medicosSharedCollection = signal<IMedico[]>([]);
  especialidadsSharedCollection = signal<IEspecialidad[]>([]);

  protected citaMedicaService = inject(CitaMedicaService);
  protected citaMedicaFormService = inject(CitaMedicaFormService);
  protected pacienteService = inject(PacienteService);
  protected medicoService = inject(MedicoService);
  protected especialidadService = inject(EspecialidadService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CitaMedicaFormGroup = this.citaMedicaFormService.createCitaMedicaFormGroup();

  comparePaciente = (o1: IPaciente | null, o2: IPaciente | null): boolean => this.pacienteService.comparePaciente(o1, o2);

  compareMedico = (o1: IMedico | null, o2: IMedico | null): boolean => this.medicoService.compareMedico(o1, o2);

  compareEspecialidad = (o1: IEspecialidad | null, o2: IEspecialidad | null): boolean =>
    this.especialidadService.compareEspecialidad(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ citaMedica }) => {
      this.citaMedica = citaMedica;
      if (citaMedica) {
        this.updateForm(citaMedica);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const citaMedica = this.citaMedicaFormService.getCitaMedica(this.editForm);
    if (citaMedica.id === null) {
      this.subscribeToSaveResponse(this.citaMedicaService.create(citaMedica));
    } else {
      this.subscribeToSaveResponse(this.citaMedicaService.update(citaMedica));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ICitaMedica | null>): void {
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

  protected updateForm(citaMedica: ICitaMedica): void {
    this.citaMedica = citaMedica;
    this.citaMedicaFormService.resetForm(this.editForm, citaMedica);

    this.pacientesSharedCollection.update(pacientes =>
      this.pacienteService.addPacienteToCollectionIfMissing<IPaciente>(pacientes, citaMedica.paciente),
    );
    this.medicosSharedCollection.update(medicos => this.medicoService.addMedicoToCollectionIfMissing<IMedico>(medicos, citaMedica.medico));
    this.especialidadsSharedCollection.update(especialidads =>
      this.especialidadService.addEspecialidadToCollectionIfMissing<IEspecialidad>(especialidads, citaMedica.especialidad),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.pacienteService
      .query()
      .pipe(map((res: HttpResponse<IPaciente[]>) => res.body ?? []))
      .pipe(
        map((pacientes: IPaciente[]) =>
          this.pacienteService.addPacienteToCollectionIfMissing<IPaciente>(pacientes, this.citaMedica?.paciente),
        ),
      )
      .subscribe((pacientes: IPaciente[]) => this.pacientesSharedCollection.set(pacientes));

    this.medicoService
      .query()
      .pipe(map((res: HttpResponse<IMedico[]>) => res.body ?? []))
      .pipe(map((medicos: IMedico[]) => this.medicoService.addMedicoToCollectionIfMissing<IMedico>(medicos, this.citaMedica?.medico)))
      .subscribe((medicos: IMedico[]) => this.medicosSharedCollection.set(medicos));

    this.especialidadService
      .query()
      .pipe(map((res: HttpResponse<IEspecialidad[]>) => res.body ?? []))
      .pipe(
        map((especialidads: IEspecialidad[]) =>
          this.especialidadService.addEspecialidadToCollectionIfMissing<IEspecialidad>(especialidads, this.citaMedica?.especialidad),
        ),
      )
      .subscribe((especialidads: IEspecialidad[]) => this.especialidadsSharedCollection.set(especialidads));
  }
}

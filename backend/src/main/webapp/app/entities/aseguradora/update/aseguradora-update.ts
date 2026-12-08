import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize } from 'rxjs';

import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IAseguradora } from '../aseguradora.model';
import { AseguradoraService } from '../service/aseguradora.service';

import { AseguradoraFormGroup, AseguradoraFormService } from './aseguradora-form.service';

@Component({
  selector: 'jhi-aseguradora-update',
  templateUrl: './aseguradora-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class AseguradoraUpdate implements OnInit {
  readonly isSaving = signal(false);
  aseguradora: IAseguradora | null = null;

  protected aseguradoraService = inject(AseguradoraService);
  protected aseguradoraFormService = inject(AseguradoraFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AseguradoraFormGroup = this.aseguradoraFormService.createAseguradoraFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ aseguradora }) => {
      this.aseguradora = aseguradora;
      if (aseguradora) {
        this.updateForm(aseguradora);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const aseguradora = this.aseguradoraFormService.getAseguradora(this.editForm);
    if (aseguradora.id === null) {
      this.subscribeToSaveResponse(this.aseguradoraService.create(aseguradora));
    } else {
      this.subscribeToSaveResponse(this.aseguradoraService.update(aseguradora));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IAseguradora | null>): void {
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

  protected updateForm(aseguradora: IAseguradora): void {
    this.aseguradora = aseguradora;
    this.aseguradoraFormService.resetForm(this.editForm, aseguradora);
  }
}

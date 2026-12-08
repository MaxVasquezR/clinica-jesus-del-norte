import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize } from 'rxjs';

import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { ICie10 } from '../cie-10.model';
import { Cie10Service } from '../service/cie-10.service';

import { Cie10FormGroup, Cie10FormService } from './cie-10-form.service';

@Component({
  selector: 'jhi-cie-10-update',
  templateUrl: './cie-10-update.html',
  imports: [TranslateDirective, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class Cie10Update implements OnInit {
  readonly isSaving = signal(false);
  cie10: ICie10 | null = null;

  protected cie10Service = inject(Cie10Service);
  protected cie10FormService = inject(Cie10FormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: Cie10FormGroup = this.cie10FormService.createCie10FormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ cie10 }) => {
      this.cie10 = cie10;
      if (cie10) {
        this.updateForm(cie10);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const cie10 = this.cie10FormService.getCie10(this.editForm);
    if (cie10.id === null) {
      this.subscribeToSaveResponse(this.cie10Service.create(cie10));
    } else {
      this.subscribeToSaveResponse(this.cie10Service.update(cie10));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ICie10 | null>): void {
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

  protected updateForm(cie10: ICie10): void {
    this.cie10 = cie10;
    this.cie10FormService.resetForm(this.editForm, cie10);
  }
}

import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { TranslatePipe } from '@ngx-translate/core';
import { Observable, finalize, map } from 'rxjs';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { CitaMedicaService } from 'app/entities/cita-medica/service/cita-medica.service';
import { EstadoPago } from 'app/entities/enumerations/estado-pago.model';
import { MetodoPago } from 'app/entities/enumerations/metodo-pago.model';
import { TipoComprobante } from 'app/entities/enumerations/tipo-comprobante.model';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IPagoTransaccion } from '../pago-transaccion.model';
import { PagoTransaccionService } from '../service/pago-transaccion.service';

import { PagoTransaccionFormGroup, PagoTransaccionFormService } from './pago-transaccion-form.service';

@Component({
  selector: 'jhi-pago-transaccion-update',
  templateUrl: './pago-transaccion-update.html',
  imports: [TranslateDirective, TranslatePipe, FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class PagoTransaccionUpdate implements OnInit {
  readonly isSaving = signal(false);
  pagoTransaccion: IPagoTransaccion | null = null;
  metodoPagoValues = Object.keys(MetodoPago);
  estadoPagoValues = Object.keys(EstadoPago);
  tipoComprobanteValues = Object.keys(TipoComprobante);

  citaMedicasSharedCollection = signal<ICitaMedica[]>([]);

  protected pagoTransaccionService = inject(PagoTransaccionService);
  protected pagoTransaccionFormService = inject(PagoTransaccionFormService);
  protected citaMedicaService = inject(CitaMedicaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PagoTransaccionFormGroup = this.pagoTransaccionFormService.createPagoTransaccionFormGroup();

  compareCitaMedica = (o1: ICitaMedica | null, o2: ICitaMedica | null): boolean => this.citaMedicaService.compareCitaMedica(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ pagoTransaccion }) => {
      this.pagoTransaccion = pagoTransaccion;
      if (pagoTransaccion) {
        this.updateForm(pagoTransaccion);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const pagoTransaccion = this.pagoTransaccionFormService.getPagoTransaccion(this.editForm);
    if (pagoTransaccion.id === null) {
      this.subscribeToSaveResponse(this.pagoTransaccionService.create(pagoTransaccion));
    } else {
      this.subscribeToSaveResponse(this.pagoTransaccionService.update(pagoTransaccion));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IPagoTransaccion | null>): void {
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

  protected updateForm(pagoTransaccion: IPagoTransaccion): void {
    this.pagoTransaccion = pagoTransaccion;
    this.pagoTransaccionFormService.resetForm(this.editForm, pagoTransaccion);

    this.citaMedicasSharedCollection.update(citaMedicas =>
      this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(citaMedicas, pagoTransaccion.cita),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.citaMedicaService
      .query()
      .pipe(map((res: HttpResponse<ICitaMedica[]>) => res.body ?? []))
      .pipe(
        map((citaMedicas: ICitaMedica[]) =>
          this.citaMedicaService.addCitaMedicaToCollectionIfMissing<ICitaMedica>(citaMedicas, this.pagoTransaccion?.cita),
        ),
      )
      .subscribe((citaMedicas: ICitaMedica[]) => this.citaMedicasSharedCollection.set(citaMedicas));
  }
}

import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IPagoTransaccion } from '../pago-transaccion.model';

@Component({
  selector: 'jhi-pago-transaccion-detail',
  templateUrl: './pago-transaccion-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class PagoTransaccionDetail {
  readonly pagoTransaccion = input<IPagoTransaccion | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

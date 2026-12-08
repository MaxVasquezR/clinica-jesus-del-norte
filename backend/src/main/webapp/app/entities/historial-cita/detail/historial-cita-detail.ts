import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IHistorialCita } from '../historial-cita.model';

@Component({
  selector: 'jhi-historial-cita-detail',
  templateUrl: './historial-cita-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class HistorialCitaDetail {
  readonly historialCita = input<IHistorialCita | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

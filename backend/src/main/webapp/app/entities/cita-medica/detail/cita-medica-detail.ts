import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { ICitaMedica } from '../cita-medica.model';

@Component({
  selector: 'jhi-cita-medica-detail',
  templateUrl: './cita-medica-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class CitaMedicaDetail {
  readonly citaMedica = input<ICitaMedica | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

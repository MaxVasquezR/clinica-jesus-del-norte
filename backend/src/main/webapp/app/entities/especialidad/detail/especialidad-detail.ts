import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IEspecialidad } from '../especialidad.model';

@Component({
  selector: 'jhi-especialidad-detail',
  templateUrl: './especialidad-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class EspecialidadDetail {
  readonly especialidad = input<IEspecialidad | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

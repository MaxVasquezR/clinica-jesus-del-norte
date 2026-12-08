import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IMedicoEspecialidad } from '../medico-especialidad.model';

@Component({
  selector: 'jhi-medico-especialidad-detail',
  templateUrl: './medico-especialidad-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class MedicoEspecialidadDetail {
  readonly medicoEspecialidad = input<IMedicoEspecialidad | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

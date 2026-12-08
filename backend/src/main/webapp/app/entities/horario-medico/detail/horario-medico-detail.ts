import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IHorarioMedico } from '../horario-medico.model';

@Component({
  selector: 'jhi-horario-medico-detail',
  templateUrl: './horario-medico-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class HorarioMedicoDetail {
  readonly horarioMedico = input<IHorarioMedico | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

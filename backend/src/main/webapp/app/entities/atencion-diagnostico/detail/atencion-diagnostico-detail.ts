import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IAtencionDiagnostico } from '../atencion-diagnostico.model';

@Component({
  selector: 'jhi-atencion-diagnostico-detail',
  templateUrl: './atencion-diagnostico-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class AtencionDiagnosticoDetail {
  readonly atencionDiagnostico = input<IAtencionDiagnostico | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

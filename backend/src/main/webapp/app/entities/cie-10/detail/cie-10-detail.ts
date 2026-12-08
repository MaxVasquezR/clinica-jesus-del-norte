import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { ICie10 } from '../cie-10.model';

@Component({
  selector: 'jhi-cie-10-detail',
  templateUrl: './cie-10-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class Cie10Detail {
  readonly cie10 = input<ICie10 | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

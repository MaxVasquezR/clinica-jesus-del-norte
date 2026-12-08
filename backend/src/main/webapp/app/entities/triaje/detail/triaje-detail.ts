import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { ITriaje } from '../triaje.model';

@Component({
  selector: 'jhi-triaje-detail',
  templateUrl: './triaje-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class TriajeDetail {
  readonly triaje = input<ITriaje | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

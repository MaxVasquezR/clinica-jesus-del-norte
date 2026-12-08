import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { TranslateDirective } from 'app/shared/language';
import { IAseguradora } from '../aseguradora.model';

@Component({
  selector: 'jhi-aseguradora-detail',
  templateUrl: './aseguradora-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, TranslateDirective, RouterLink, FormatMediumDatetimePipe],
})
export class AseguradoraDetail {
  readonly aseguradora = input<IAseguradora | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}

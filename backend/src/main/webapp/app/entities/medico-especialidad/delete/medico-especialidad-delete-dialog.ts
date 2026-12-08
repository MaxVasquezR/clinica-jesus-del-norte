import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap/modal';

import { ITEM_DELETED_EVENT } from 'app/config';
import { AlertError } from 'app/shared/alert';
import { TranslateDirective } from 'app/shared/language';
import { IMedicoEspecialidad } from '../medico-especialidad.model';
import { MedicoEspecialidadService } from '../service/medico-especialidad.service';

@Component({
  templateUrl: './medico-especialidad-delete-dialog.html',
  imports: [TranslateDirective, FormsModule, FontAwesomeModule, AlertError],
})
export class MedicoEspecialidadDeleteDialog {
  medicoEspecialidad?: IMedicoEspecialidad;

  protected readonly medicoEspecialidadService = inject(MedicoEspecialidadService);
  protected readonly activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.medicoEspecialidadService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}

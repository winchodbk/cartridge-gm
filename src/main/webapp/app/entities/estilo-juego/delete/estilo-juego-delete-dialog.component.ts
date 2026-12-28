import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IEstiloJuego } from '../estilo-juego.model';
import { EstiloJuegoService } from '../service/estilo-juego.service';

@Component({
  standalone: true,
  templateUrl: './estilo-juego-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class EstiloJuegoDeleteDialogComponent {
  estiloJuego?: IEstiloJuego;

  constructor(
    protected estiloJuegoService: EstiloJuegoService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.estiloJuegoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}

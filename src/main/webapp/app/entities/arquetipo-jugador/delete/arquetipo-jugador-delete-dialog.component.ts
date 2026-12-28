import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IArquetipoJugador } from '../arquetipo-jugador.model';
import { ArquetipoJugadorService } from '../service/arquetipo-jugador.service';

@Component({
  standalone: true,
  templateUrl: './arquetipo-jugador-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ArquetipoJugadorDeleteDialogComponent {
  arquetipoJugador?: IArquetipoJugador;

  constructor(
    protected arquetipoJugadorService: ArquetipoJugadorService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.arquetipoJugadorService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}

import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { INombre } from '../nombre.model';
import { NombreService } from '../service/nombre.service';

@Component({
  standalone: true,
  templateUrl: './nombre-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class NombreDeleteDialogComponent {
  nombre?: INombre;

  constructor(
    protected nombreService: NombreService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.nombreService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}

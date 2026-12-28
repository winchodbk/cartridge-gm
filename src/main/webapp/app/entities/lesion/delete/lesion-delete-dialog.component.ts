import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ILesion } from '../lesion.model';
import { LesionService } from '../service/lesion.service';

@Component({
  standalone: true,
  templateUrl: './lesion-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class LesionDeleteDialogComponent {
  lesion?: ILesion;

  constructor(
    protected lesionService: LesionService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.lesionService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}

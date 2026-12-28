import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IPresetLiga } from '../preset-liga.model';
import { PresetLigaService } from '../service/preset-liga.service';

@Component({
  standalone: true,
  templateUrl: './preset-liga-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class PresetLigaDeleteDialogComponent {
  presetLiga?: IPresetLiga;

  constructor(
    protected presetLigaService: PresetLigaService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.presetLigaService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}

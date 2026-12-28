import { Component, Input } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { DurationPipe, FormatMediumDatetimePipe, FormatMediumDatePipe } from 'app/shared/date';
import { IEstiloJuego } from '../estilo-juego.model';

@Component({
  standalone: true,
  selector: 'jhi-estilo-juego-detail',
  templateUrl: './estilo-juego-detail.component.html',
  imports: [SharedModule, RouterModule, DurationPipe, FormatMediumDatetimePipe, FormatMediumDatePipe],
})
export class EstiloJuegoDetailComponent {
  @Input() estiloJuego: IEstiloJuego | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  previousState(): void {
    window.history.back();
  }
}

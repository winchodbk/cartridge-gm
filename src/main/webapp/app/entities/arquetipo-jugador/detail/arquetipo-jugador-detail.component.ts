import { Component, Input } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { DurationPipe, FormatMediumDatetimePipe, FormatMediumDatePipe } from 'app/shared/date';
import { IArquetipoJugador } from '../arquetipo-jugador.model';

@Component({
  standalone: true,
  selector: 'jhi-arquetipo-jugador-detail',
  templateUrl: './arquetipo-jugador-detail.component.html',
  imports: [SharedModule, RouterModule, DurationPipe, FormatMediumDatetimePipe, FormatMediumDatePipe],
})
export class ArquetipoJugadorDetailComponent {
  @Input() arquetipoJugador: IArquetipoJugador | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  previousState(): void {
    window.history.back();
  }
}

import { Component, Input } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { DurationPipe, FormatMediumDatetimePipe, FormatMediumDatePipe } from 'app/shared/date';
import { IApodoEquipo } from '../apodo-equipo.model';

@Component({
  standalone: true,
  selector: 'jhi-apodo-equipo-detail',
  templateUrl: './apodo-equipo-detail.component.html',
  imports: [SharedModule, RouterModule, DurationPipe, FormatMediumDatetimePipe, FormatMediumDatePipe],
})
export class ApodoEquipoDetailComponent {
  @Input() apodoEquipo: IApodoEquipo | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  previousState(): void {
    window.history.back();
  }
}

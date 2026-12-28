import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { RouterModule } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { AccountService } from 'app/core/auth/account.service';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { GRUPOS_MAESTROS } from './maestros';

@Component({
  standalone: true,
  selector: 'jhi-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss',
  imports: [SharedModule, RouterModule],
})
export default class DashboardComponent {
  readonly account$ = inject(AccountService).getAuthenticationState();
  readonly grupos = GRUPOS_MAESTROS.map(grupo => ({
    ...grupo,
    maestros: grupo.maestros.map(maestro => ({ ...maestro, total$: this.contar(maestro.api) })),
  }));

  constructor(
    private http: HttpClient,
    private applicationConfigService: ApplicationConfigService,
  ) {}

  /** Si el recuento falla, la tarjeta se muestra igual pero sin número. */
  private contar(api: string): Observable<number | null> {
    return this.http.get<number>(this.applicationConfigService.getEndpointFor(`${api}/count`)).pipe(catchError(() => of(null)));
  }
}

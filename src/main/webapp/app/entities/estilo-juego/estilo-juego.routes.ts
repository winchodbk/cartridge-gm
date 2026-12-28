import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { EstiloJuegoComponent } from './list/estilo-juego.component';
import { EstiloJuegoDetailComponent } from './detail/estilo-juego-detail.component';
import { EstiloJuegoUpdateComponent } from './update/estilo-juego-update.component';
import EstiloJuegoResolve from './route/estilo-juego-routing-resolve.service';

const estiloJuegoRoute: Routes = [
  {
    path: '',
    component: EstiloJuegoComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: EstiloJuegoDetailComponent,
    resolve: {
      estiloJuego: EstiloJuegoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: EstiloJuegoUpdateComponent,
    resolve: {
      estiloJuego: EstiloJuegoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: EstiloJuegoUpdateComponent,
    resolve: {
      estiloJuego: EstiloJuegoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default estiloJuegoRoute;

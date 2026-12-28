import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { ArquetipoJugadorComponent } from './list/arquetipo-jugador.component';
import { ArquetipoJugadorDetailComponent } from './detail/arquetipo-jugador-detail.component';
import { ArquetipoJugadorUpdateComponent } from './update/arquetipo-jugador-update.component';
import ArquetipoJugadorResolve from './route/arquetipo-jugador-routing-resolve.service';

const arquetipoJugadorRoute: Routes = [
  {
    path: '',
    component: ArquetipoJugadorComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: ArquetipoJugadorDetailComponent,
    resolve: {
      arquetipoJugador: ArquetipoJugadorResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: ArquetipoJugadorUpdateComponent,
    resolve: {
      arquetipoJugador: ArquetipoJugadorResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: ArquetipoJugadorUpdateComponent,
    resolve: {
      arquetipoJugador: ArquetipoJugadorResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default arquetipoJugadorRoute;

import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { ApodoEquipoComponent } from './list/apodo-equipo.component';
import { ApodoEquipoDetailComponent } from './detail/apodo-equipo-detail.component';
import { ApodoEquipoUpdateComponent } from './update/apodo-equipo-update.component';
import ApodoEquipoResolve from './route/apodo-equipo-routing-resolve.service';

const apodoEquipoRoute: Routes = [
  {
    path: '',
    component: ApodoEquipoComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: ApodoEquipoDetailComponent,
    resolve: {
      apodoEquipo: ApodoEquipoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: ApodoEquipoUpdateComponent,
    resolve: {
      apodoEquipo: ApodoEquipoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: ApodoEquipoUpdateComponent,
    resolve: {
      apodoEquipo: ApodoEquipoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default apodoEquipoRoute;

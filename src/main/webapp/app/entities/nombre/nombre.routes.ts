import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { NombreComponent } from './list/nombre.component';
import { NombreDetailComponent } from './detail/nombre-detail.component';
import { NombreUpdateComponent } from './update/nombre-update.component';
import NombreResolve from './route/nombre-routing-resolve.service';

const nombreRoute: Routes = [
  {
    path: '',
    component: NombreComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: NombreDetailComponent,
    resolve: {
      nombre: NombreResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: NombreUpdateComponent,
    resolve: {
      nombre: NombreResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: NombreUpdateComponent,
    resolve: {
      nombre: NombreResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default nombreRoute;

import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { CiudadComponent } from './list/ciudad.component';
import { CiudadDetailComponent } from './detail/ciudad-detail.component';
import { CiudadUpdateComponent } from './update/ciudad-update.component';
import CiudadResolve from './route/ciudad-routing-resolve.service';

const ciudadRoute: Routes = [
  {
    path: '',
    component: CiudadComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: CiudadDetailComponent,
    resolve: {
      ciudad: CiudadResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: CiudadUpdateComponent,
    resolve: {
      ciudad: CiudadResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: CiudadUpdateComponent,
    resolve: {
      ciudad: CiudadResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default ciudadRoute;

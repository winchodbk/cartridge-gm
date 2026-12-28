import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { ApellidoComponent } from './list/apellido.component';
import { ApellidoDetailComponent } from './detail/apellido-detail.component';
import { ApellidoUpdateComponent } from './update/apellido-update.component';
import ApellidoResolve from './route/apellido-routing-resolve.service';

const apellidoRoute: Routes = [
  {
    path: '',
    component: ApellidoComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: ApellidoDetailComponent,
    resolve: {
      apellido: ApellidoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: ApellidoUpdateComponent,
    resolve: {
      apellido: ApellidoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: ApellidoUpdateComponent,
    resolve: {
      apellido: ApellidoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default apellidoRoute;

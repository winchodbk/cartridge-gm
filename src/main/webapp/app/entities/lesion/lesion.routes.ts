import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { LesionComponent } from './list/lesion.component';
import { LesionDetailComponent } from './detail/lesion-detail.component';
import { LesionUpdateComponent } from './update/lesion-update.component';
import LesionResolve from './route/lesion-routing-resolve.service';

const lesionRoute: Routes = [
  {
    path: '',
    component: LesionComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: LesionDetailComponent,
    resolve: {
      lesion: LesionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: LesionUpdateComponent,
    resolve: {
      lesion: LesionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: LesionUpdateComponent,
    resolve: {
      lesion: LesionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default lesionRoute;

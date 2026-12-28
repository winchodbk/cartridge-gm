import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { PresetLigaComponent } from './list/preset-liga.component';
import { PresetLigaDetailComponent } from './detail/preset-liga-detail.component';
import { PresetLigaUpdateComponent } from './update/preset-liga-update.component';
import PresetLigaResolve from './route/preset-liga-routing-resolve.service';

const presetLigaRoute: Routes = [
  {
    path: '',
    component: PresetLigaComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: PresetLigaDetailComponent,
    resolve: {
      presetLiga: PresetLigaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: PresetLigaUpdateComponent,
    resolve: {
      presetLiga: PresetLigaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: PresetLigaUpdateComponent,
    resolve: {
      presetLiga: PresetLigaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default presetLigaRoute;

import { inject } from '@angular/core';
import { Router, Routes } from '@angular/router';
import { map } from 'rxjs/operators';

import { Authority } from 'app/config/authority.constants';
import { AccountService } from 'app/core/auth/account.service';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { errorRoute } from './layouts/error/error.route';

import DashboardComponent from './dashboard/dashboard.component';
import NavbarComponent from './layouts/navbar/navbar.component';
import LoginComponent from './login/login.component';

const routes: Routes = [
  {
    path: '',
    pathMatch: 'full',
    component: LoginComponent,
    title: 'login.title',
    // Con la sesión iniciada, la portada es el panel
    canActivate: [
      () => {
        const router = inject(Router);
        return inject(AccountService)
          .identity()
          .pipe(map(account => (account ? router.createUrlTree(['/dashboard']) : true)));
      },
    ],
  },
  {
    path: 'dashboard',
    component: DashboardComponent,
    title: 'dashboard.title',
    canActivate: [UserRouteAccessService],
  },
  {
    path: '',
    component: NavbarComponent,
    outlet: 'navbar',
  },
  {
    path: 'admin',
    data: {
      authorities: [Authority.ADMIN],
    },
    canActivate: [UserRouteAccessService],
    loadChildren: () => import('./admin/admin.routes'),
  },
  {
    path: 'account',
    loadChildren: () => import('./account/account.route'),
  },
  {
    path: 'login',
    pathMatch: 'full',
    redirectTo: '',
  },
  {
    path: '',
    loadChildren: () => import(`./entities/entity.routes`),
  },
  ...errorRoute,
];

export default routes;

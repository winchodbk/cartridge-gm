import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IApodoEquipo } from '../apodo-equipo.model';
import { ApodoEquipoService } from '../service/apodo-equipo.service';

export const apodoEquipoResolve = (route: ActivatedRouteSnapshot): Observable<null | IApodoEquipo> => {
  const id = route.params['id'];
  if (id) {
    return inject(ApodoEquipoService)
      .find(id)
      .pipe(
        mergeMap((apodoEquipo: HttpResponse<IApodoEquipo>) => {
          if (apodoEquipo.body) {
            return of(apodoEquipo.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default apodoEquipoResolve;

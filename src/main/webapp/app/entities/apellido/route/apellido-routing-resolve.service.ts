import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IApellido } from '../apellido.model';
import { ApellidoService } from '../service/apellido.service';

export const apellidoResolve = (route: ActivatedRouteSnapshot): Observable<null | IApellido> => {
  const id = route.params['id'];
  if (id) {
    return inject(ApellidoService)
      .find(id)
      .pipe(
        mergeMap((apellido: HttpResponse<IApellido>) => {
          if (apellido.body) {
            return of(apellido.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default apellidoResolve;

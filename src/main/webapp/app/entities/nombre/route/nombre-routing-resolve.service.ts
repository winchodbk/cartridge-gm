import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { INombre } from '../nombre.model';
import { NombreService } from '../service/nombre.service';

export const nombreResolve = (route: ActivatedRouteSnapshot): Observable<null | INombre> => {
  const id = route.params['id'];
  if (id) {
    return inject(NombreService)
      .find(id)
      .pipe(
        mergeMap((nombre: HttpResponse<INombre>) => {
          if (nombre.body) {
            return of(nombre.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default nombreResolve;

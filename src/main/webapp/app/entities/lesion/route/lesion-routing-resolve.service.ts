import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ILesion } from '../lesion.model';
import { LesionService } from '../service/lesion.service';

export const lesionResolve = (route: ActivatedRouteSnapshot): Observable<null | ILesion> => {
  const id = route.params['id'];
  if (id) {
    return inject(LesionService)
      .find(id)
      .pipe(
        mergeMap((lesion: HttpResponse<ILesion>) => {
          if (lesion.body) {
            return of(lesion.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default lesionResolve;

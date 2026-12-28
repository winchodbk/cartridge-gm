import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IArquetipoJugador } from '../arquetipo-jugador.model';
import { ArquetipoJugadorService } from '../service/arquetipo-jugador.service';

export const arquetipoJugadorResolve = (route: ActivatedRouteSnapshot): Observable<null | IArquetipoJugador> => {
  const id = route.params['id'];
  if (id) {
    return inject(ArquetipoJugadorService)
      .find(id)
      .pipe(
        mergeMap((arquetipoJugador: HttpResponse<IArquetipoJugador>) => {
          if (arquetipoJugador.body) {
            return of(arquetipoJugador.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default arquetipoJugadorResolve;

import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEstiloJuego } from '../estilo-juego.model';
import { EstiloJuegoService } from '../service/estilo-juego.service';

export const estiloJuegoResolve = (route: ActivatedRouteSnapshot): Observable<null | IEstiloJuego> => {
  const id = route.params['id'];
  if (id) {
    return inject(EstiloJuegoService)
      .find(id)
      .pipe(
        mergeMap((estiloJuego: HttpResponse<IEstiloJuego>) => {
          if (estiloJuego.body) {
            return of(estiloJuego.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default estiloJuegoResolve;

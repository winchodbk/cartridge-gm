import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IPresetLiga } from '../preset-liga.model';
import { PresetLigaService } from '../service/preset-liga.service';

export const presetLigaResolve = (route: ActivatedRouteSnapshot): Observable<null | IPresetLiga> => {
  const id = route.params['id'];
  if (id) {
    return inject(PresetLigaService)
      .find(id)
      .pipe(
        mergeMap((presetLiga: HttpResponse<IPresetLiga>) => {
          if (presetLiga.body) {
            return of(presetLiga.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default presetLigaResolve;

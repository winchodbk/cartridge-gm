import { TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { ActivatedRouteSnapshot, ActivatedRoute, Router, convertToParamMap } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { IArquetipoJugador } from '../arquetipo-jugador.model';
import { ArquetipoJugadorService } from '../service/arquetipo-jugador.service';

import arquetipoJugadorResolve from './arquetipo-jugador-routing-resolve.service';

describe('ArquetipoJugador routing resolve service', () => {
  let mockRouter: Router;
  let mockActivatedRouteSnapshot: ActivatedRouteSnapshot;
  let service: ArquetipoJugadorService;
  let resultArquetipoJugador: IArquetipoJugador | null | undefined;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: {
            snapshot: {
              paramMap: convertToParamMap({}),
            },
          },
        },
      ],
    });
    mockRouter = TestBed.inject(Router);
    jest.spyOn(mockRouter, 'navigate').mockImplementation(() => Promise.resolve(true));
    mockActivatedRouteSnapshot = TestBed.inject(ActivatedRoute).snapshot;
    service = TestBed.inject(ArquetipoJugadorService);
    resultArquetipoJugador = undefined;
  });

  describe('resolve', () => {
    it('should return IArquetipoJugador returned by find', () => {
      // GIVEN
      service.find = jest.fn(id => of(new HttpResponse({ body: { id } })));
      mockActivatedRouteSnapshot.params = { id: 123 };

      // WHEN
      TestBed.runInInjectionContext(() => {
        arquetipoJugadorResolve(mockActivatedRouteSnapshot).subscribe({
          next(result) {
            resultArquetipoJugador = result;
          },
        });
      });

      // THEN
      expect(service.find).toBeCalledWith(123);
      expect(resultArquetipoJugador).toEqual({ id: 123 });
    });

    it('should return null if id is not provided', () => {
      // GIVEN
      service.find = jest.fn();
      mockActivatedRouteSnapshot.params = {};

      // WHEN
      TestBed.runInInjectionContext(() => {
        arquetipoJugadorResolve(mockActivatedRouteSnapshot).subscribe({
          next(result) {
            resultArquetipoJugador = result;
          },
        });
      });

      // THEN
      expect(service.find).not.toBeCalled();
      expect(resultArquetipoJugador).toEqual(null);
    });

    it('should route to 404 page if data not found in server', () => {
      // GIVEN
      jest.spyOn(service, 'find').mockReturnValue(of(new HttpResponse<IArquetipoJugador>({ body: null })));
      mockActivatedRouteSnapshot.params = { id: 123 };

      // WHEN
      TestBed.runInInjectionContext(() => {
        arquetipoJugadorResolve(mockActivatedRouteSnapshot).subscribe({
          next(result) {
            resultArquetipoJugador = result;
          },
        });
      });

      // THEN
      expect(service.find).toBeCalledWith(123);
      expect(resultArquetipoJugador).toEqual(undefined);
      expect(mockRouter.navigate).toHaveBeenCalledWith(['404']);
    });
  });
});

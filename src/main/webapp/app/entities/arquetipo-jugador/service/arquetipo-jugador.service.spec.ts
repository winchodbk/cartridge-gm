import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IArquetipoJugador } from '../arquetipo-jugador.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../arquetipo-jugador.test-samples';

import { ArquetipoJugadorService } from './arquetipo-jugador.service';

const requireRestSample: IArquetipoJugador = {
  ...sampleWithRequiredData,
};

describe('ArquetipoJugador Service', () => {
  let service: ArquetipoJugadorService;
  let httpMock: HttpTestingController;
  let expectedResult: IArquetipoJugador | IArquetipoJugador[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(ArquetipoJugadorService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a ArquetipoJugador', () => {
      const arquetipoJugador = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(arquetipoJugador).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ArquetipoJugador', () => {
      const arquetipoJugador = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(arquetipoJugador).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ArquetipoJugador', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ArquetipoJugador', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ArquetipoJugador', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addArquetipoJugadorToCollectionIfMissing', () => {
      it('should add a ArquetipoJugador to an empty array', () => {
        const arquetipoJugador: IArquetipoJugador = sampleWithRequiredData;
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing([], arquetipoJugador);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(arquetipoJugador);
      });

      it('should not add a ArquetipoJugador to an array that contains it', () => {
        const arquetipoJugador: IArquetipoJugador = sampleWithRequiredData;
        const arquetipoJugadorCollection: IArquetipoJugador[] = [
          {
            ...arquetipoJugador,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing(arquetipoJugadorCollection, arquetipoJugador);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ArquetipoJugador to an array that doesn't contain it", () => {
        const arquetipoJugador: IArquetipoJugador = sampleWithRequiredData;
        const arquetipoJugadorCollection: IArquetipoJugador[] = [sampleWithPartialData];
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing(arquetipoJugadorCollection, arquetipoJugador);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(arquetipoJugador);
      });

      it('should add only unique ArquetipoJugador to an array', () => {
        const arquetipoJugadorArray: IArquetipoJugador[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const arquetipoJugadorCollection: IArquetipoJugador[] = [sampleWithRequiredData];
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing(arquetipoJugadorCollection, ...arquetipoJugadorArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const arquetipoJugador: IArquetipoJugador = sampleWithRequiredData;
        const arquetipoJugador2: IArquetipoJugador = sampleWithPartialData;
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing([], arquetipoJugador, arquetipoJugador2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(arquetipoJugador);
        expect(expectedResult).toContain(arquetipoJugador2);
      });

      it('should accept null and undefined values', () => {
        const arquetipoJugador: IArquetipoJugador = sampleWithRequiredData;
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing([], null, arquetipoJugador, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(arquetipoJugador);
      });

      it('should return initial array if no ArquetipoJugador is added', () => {
        const arquetipoJugadorCollection: IArquetipoJugador[] = [sampleWithRequiredData];
        expectedResult = service.addArquetipoJugadorToCollectionIfMissing(arquetipoJugadorCollection, undefined, null);
        expect(expectedResult).toEqual(arquetipoJugadorCollection);
      });
    });

    describe('compareArquetipoJugador', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareArquetipoJugador(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareArquetipoJugador(entity1, entity2);
        const compareResult2 = service.compareArquetipoJugador(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareArquetipoJugador(entity1, entity2);
        const compareResult2 = service.compareArquetipoJugador(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareArquetipoJugador(entity1, entity2);
        const compareResult2 = service.compareArquetipoJugador(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

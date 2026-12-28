import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IEstiloJuego } from '../estilo-juego.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../estilo-juego.test-samples';

import { EstiloJuegoService } from './estilo-juego.service';

const requireRestSample: IEstiloJuego = {
  ...sampleWithRequiredData,
};

describe('EstiloJuego Service', () => {
  let service: EstiloJuegoService;
  let httpMock: HttpTestingController;
  let expectedResult: IEstiloJuego | IEstiloJuego[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(EstiloJuegoService);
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

    it('should create a EstiloJuego', () => {
      const estiloJuego = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(estiloJuego).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a EstiloJuego', () => {
      const estiloJuego = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(estiloJuego).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a EstiloJuego', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of EstiloJuego', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a EstiloJuego', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEstiloJuegoToCollectionIfMissing', () => {
      it('should add a EstiloJuego to an empty array', () => {
        const estiloJuego: IEstiloJuego = sampleWithRequiredData;
        expectedResult = service.addEstiloJuegoToCollectionIfMissing([], estiloJuego);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(estiloJuego);
      });

      it('should not add a EstiloJuego to an array that contains it', () => {
        const estiloJuego: IEstiloJuego = sampleWithRequiredData;
        const estiloJuegoCollection: IEstiloJuego[] = [
          {
            ...estiloJuego,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEstiloJuegoToCollectionIfMissing(estiloJuegoCollection, estiloJuego);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a EstiloJuego to an array that doesn't contain it", () => {
        const estiloJuego: IEstiloJuego = sampleWithRequiredData;
        const estiloJuegoCollection: IEstiloJuego[] = [sampleWithPartialData];
        expectedResult = service.addEstiloJuegoToCollectionIfMissing(estiloJuegoCollection, estiloJuego);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(estiloJuego);
      });

      it('should add only unique EstiloJuego to an array', () => {
        const estiloJuegoArray: IEstiloJuego[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const estiloJuegoCollection: IEstiloJuego[] = [sampleWithRequiredData];
        expectedResult = service.addEstiloJuegoToCollectionIfMissing(estiloJuegoCollection, ...estiloJuegoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const estiloJuego: IEstiloJuego = sampleWithRequiredData;
        const estiloJuego2: IEstiloJuego = sampleWithPartialData;
        expectedResult = service.addEstiloJuegoToCollectionIfMissing([], estiloJuego, estiloJuego2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(estiloJuego);
        expect(expectedResult).toContain(estiloJuego2);
      });

      it('should accept null and undefined values', () => {
        const estiloJuego: IEstiloJuego = sampleWithRequiredData;
        expectedResult = service.addEstiloJuegoToCollectionIfMissing([], null, estiloJuego, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(estiloJuego);
      });

      it('should return initial array if no EstiloJuego is added', () => {
        const estiloJuegoCollection: IEstiloJuego[] = [sampleWithRequiredData];
        expectedResult = service.addEstiloJuegoToCollectionIfMissing(estiloJuegoCollection, undefined, null);
        expect(expectedResult).toEqual(estiloJuegoCollection);
      });
    });

    describe('compareEstiloJuego', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEstiloJuego(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareEstiloJuego(entity1, entity2);
        const compareResult2 = service.compareEstiloJuego(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareEstiloJuego(entity1, entity2);
        const compareResult2 = service.compareEstiloJuego(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareEstiloJuego(entity1, entity2);
        const compareResult2 = service.compareEstiloJuego(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

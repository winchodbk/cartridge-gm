import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { INombre } from '../nombre.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../nombre.test-samples';

import { NombreService } from './nombre.service';

const requireRestSample: INombre = {
  ...sampleWithRequiredData,
};

describe('Nombre Service', () => {
  let service: NombreService;
  let httpMock: HttpTestingController;
  let expectedResult: INombre | INombre[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(NombreService);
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

    it('should create a Nombre', () => {
      const nombre = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(nombre).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Nombre', () => {
      const nombre = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(nombre).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Nombre', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Nombre', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Nombre', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addNombreToCollectionIfMissing', () => {
      it('should add a Nombre to an empty array', () => {
        const nombre: INombre = sampleWithRequiredData;
        expectedResult = service.addNombreToCollectionIfMissing([], nombre);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(nombre);
      });

      it('should not add a Nombre to an array that contains it', () => {
        const nombre: INombre = sampleWithRequiredData;
        const nombreCollection: INombre[] = [
          {
            ...nombre,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addNombreToCollectionIfMissing(nombreCollection, nombre);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Nombre to an array that doesn't contain it", () => {
        const nombre: INombre = sampleWithRequiredData;
        const nombreCollection: INombre[] = [sampleWithPartialData];
        expectedResult = service.addNombreToCollectionIfMissing(nombreCollection, nombre);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(nombre);
      });

      it('should add only unique Nombre to an array', () => {
        const nombreArray: INombre[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const nombreCollection: INombre[] = [sampleWithRequiredData];
        expectedResult = service.addNombreToCollectionIfMissing(nombreCollection, ...nombreArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const nombre: INombre = sampleWithRequiredData;
        const nombre2: INombre = sampleWithPartialData;
        expectedResult = service.addNombreToCollectionIfMissing([], nombre, nombre2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(nombre);
        expect(expectedResult).toContain(nombre2);
      });

      it('should accept null and undefined values', () => {
        const nombre: INombre = sampleWithRequiredData;
        expectedResult = service.addNombreToCollectionIfMissing([], null, nombre, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(nombre);
      });

      it('should return initial array if no Nombre is added', () => {
        const nombreCollection: INombre[] = [sampleWithRequiredData];
        expectedResult = service.addNombreToCollectionIfMissing(nombreCollection, undefined, null);
        expect(expectedResult).toEqual(nombreCollection);
      });
    });

    describe('compareNombre', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareNombre(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareNombre(entity1, entity2);
        const compareResult2 = service.compareNombre(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareNombre(entity1, entity2);
        const compareResult2 = service.compareNombre(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareNombre(entity1, entity2);
        const compareResult2 = service.compareNombre(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

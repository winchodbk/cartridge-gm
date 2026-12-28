import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IApellido } from '../apellido.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../apellido.test-samples';

import { ApellidoService } from './apellido.service';

const requireRestSample: IApellido = {
  ...sampleWithRequiredData,
};

describe('Apellido Service', () => {
  let service: ApellidoService;
  let httpMock: HttpTestingController;
  let expectedResult: IApellido | IApellido[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(ApellidoService);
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

    it('should create a Apellido', () => {
      const apellido = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(apellido).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Apellido', () => {
      const apellido = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(apellido).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Apellido', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Apellido', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Apellido', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addApellidoToCollectionIfMissing', () => {
      it('should add a Apellido to an empty array', () => {
        const apellido: IApellido = sampleWithRequiredData;
        expectedResult = service.addApellidoToCollectionIfMissing([], apellido);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(apellido);
      });

      it('should not add a Apellido to an array that contains it', () => {
        const apellido: IApellido = sampleWithRequiredData;
        const apellidoCollection: IApellido[] = [
          {
            ...apellido,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addApellidoToCollectionIfMissing(apellidoCollection, apellido);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Apellido to an array that doesn't contain it", () => {
        const apellido: IApellido = sampleWithRequiredData;
        const apellidoCollection: IApellido[] = [sampleWithPartialData];
        expectedResult = service.addApellidoToCollectionIfMissing(apellidoCollection, apellido);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(apellido);
      });

      it('should add only unique Apellido to an array', () => {
        const apellidoArray: IApellido[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const apellidoCollection: IApellido[] = [sampleWithRequiredData];
        expectedResult = service.addApellidoToCollectionIfMissing(apellidoCollection, ...apellidoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const apellido: IApellido = sampleWithRequiredData;
        const apellido2: IApellido = sampleWithPartialData;
        expectedResult = service.addApellidoToCollectionIfMissing([], apellido, apellido2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(apellido);
        expect(expectedResult).toContain(apellido2);
      });

      it('should accept null and undefined values', () => {
        const apellido: IApellido = sampleWithRequiredData;
        expectedResult = service.addApellidoToCollectionIfMissing([], null, apellido, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(apellido);
      });

      it('should return initial array if no Apellido is added', () => {
        const apellidoCollection: IApellido[] = [sampleWithRequiredData];
        expectedResult = service.addApellidoToCollectionIfMissing(apellidoCollection, undefined, null);
        expect(expectedResult).toEqual(apellidoCollection);
      });
    });

    describe('compareApellido', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareApellido(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareApellido(entity1, entity2);
        const compareResult2 = service.compareApellido(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareApellido(entity1, entity2);
        const compareResult2 = service.compareApellido(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareApellido(entity1, entity2);
        const compareResult2 = service.compareApellido(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

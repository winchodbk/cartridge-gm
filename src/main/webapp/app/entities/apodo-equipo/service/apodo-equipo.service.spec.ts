import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IApodoEquipo } from '../apodo-equipo.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../apodo-equipo.test-samples';

import { ApodoEquipoService } from './apodo-equipo.service';

const requireRestSample: IApodoEquipo = {
  ...sampleWithRequiredData,
};

describe('ApodoEquipo Service', () => {
  let service: ApodoEquipoService;
  let httpMock: HttpTestingController;
  let expectedResult: IApodoEquipo | IApodoEquipo[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(ApodoEquipoService);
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

    it('should create a ApodoEquipo', () => {
      const apodoEquipo = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(apodoEquipo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ApodoEquipo', () => {
      const apodoEquipo = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(apodoEquipo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ApodoEquipo', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ApodoEquipo', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ApodoEquipo', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addApodoEquipoToCollectionIfMissing', () => {
      it('should add a ApodoEquipo to an empty array', () => {
        const apodoEquipo: IApodoEquipo = sampleWithRequiredData;
        expectedResult = service.addApodoEquipoToCollectionIfMissing([], apodoEquipo);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(apodoEquipo);
      });

      it('should not add a ApodoEquipo to an array that contains it', () => {
        const apodoEquipo: IApodoEquipo = sampleWithRequiredData;
        const apodoEquipoCollection: IApodoEquipo[] = [
          {
            ...apodoEquipo,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addApodoEquipoToCollectionIfMissing(apodoEquipoCollection, apodoEquipo);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ApodoEquipo to an array that doesn't contain it", () => {
        const apodoEquipo: IApodoEquipo = sampleWithRequiredData;
        const apodoEquipoCollection: IApodoEquipo[] = [sampleWithPartialData];
        expectedResult = service.addApodoEquipoToCollectionIfMissing(apodoEquipoCollection, apodoEquipo);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(apodoEquipo);
      });

      it('should add only unique ApodoEquipo to an array', () => {
        const apodoEquipoArray: IApodoEquipo[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const apodoEquipoCollection: IApodoEquipo[] = [sampleWithRequiredData];
        expectedResult = service.addApodoEquipoToCollectionIfMissing(apodoEquipoCollection, ...apodoEquipoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const apodoEquipo: IApodoEquipo = sampleWithRequiredData;
        const apodoEquipo2: IApodoEquipo = sampleWithPartialData;
        expectedResult = service.addApodoEquipoToCollectionIfMissing([], apodoEquipo, apodoEquipo2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(apodoEquipo);
        expect(expectedResult).toContain(apodoEquipo2);
      });

      it('should accept null and undefined values', () => {
        const apodoEquipo: IApodoEquipo = sampleWithRequiredData;
        expectedResult = service.addApodoEquipoToCollectionIfMissing([], null, apodoEquipo, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(apodoEquipo);
      });

      it('should return initial array if no ApodoEquipo is added', () => {
        const apodoEquipoCollection: IApodoEquipo[] = [sampleWithRequiredData];
        expectedResult = service.addApodoEquipoToCollectionIfMissing(apodoEquipoCollection, undefined, null);
        expect(expectedResult).toEqual(apodoEquipoCollection);
      });
    });

    describe('compareApodoEquipo', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareApodoEquipo(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareApodoEquipo(entity1, entity2);
        const compareResult2 = service.compareApodoEquipo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareApodoEquipo(entity1, entity2);
        const compareResult2 = service.compareApodoEquipo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareApodoEquipo(entity1, entity2);
        const compareResult2 = service.compareApodoEquipo(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

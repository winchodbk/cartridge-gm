import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { ILesion } from '../lesion.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../lesion.test-samples';

import { LesionService } from './lesion.service';

const requireRestSample: ILesion = {
  ...sampleWithRequiredData,
};

describe('Lesion Service', () => {
  let service: LesionService;
  let httpMock: HttpTestingController;
  let expectedResult: ILesion | ILesion[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(LesionService);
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

    it('should create a Lesion', () => {
      const lesion = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(lesion).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Lesion', () => {
      const lesion = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(lesion).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Lesion', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Lesion', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Lesion', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addLesionToCollectionIfMissing', () => {
      it('should add a Lesion to an empty array', () => {
        const lesion: ILesion = sampleWithRequiredData;
        expectedResult = service.addLesionToCollectionIfMissing([], lesion);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(lesion);
      });

      it('should not add a Lesion to an array that contains it', () => {
        const lesion: ILesion = sampleWithRequiredData;
        const lesionCollection: ILesion[] = [
          {
            ...lesion,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addLesionToCollectionIfMissing(lesionCollection, lesion);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Lesion to an array that doesn't contain it", () => {
        const lesion: ILesion = sampleWithRequiredData;
        const lesionCollection: ILesion[] = [sampleWithPartialData];
        expectedResult = service.addLesionToCollectionIfMissing(lesionCollection, lesion);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(lesion);
      });

      it('should add only unique Lesion to an array', () => {
        const lesionArray: ILesion[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const lesionCollection: ILesion[] = [sampleWithRequiredData];
        expectedResult = service.addLesionToCollectionIfMissing(lesionCollection, ...lesionArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const lesion: ILesion = sampleWithRequiredData;
        const lesion2: ILesion = sampleWithPartialData;
        expectedResult = service.addLesionToCollectionIfMissing([], lesion, lesion2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(lesion);
        expect(expectedResult).toContain(lesion2);
      });

      it('should accept null and undefined values', () => {
        const lesion: ILesion = sampleWithRequiredData;
        expectedResult = service.addLesionToCollectionIfMissing([], null, lesion, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(lesion);
      });

      it('should return initial array if no Lesion is added', () => {
        const lesionCollection: ILesion[] = [sampleWithRequiredData];
        expectedResult = service.addLesionToCollectionIfMissing(lesionCollection, undefined, null);
        expect(expectedResult).toEqual(lesionCollection);
      });
    });

    describe('compareLesion', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareLesion(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareLesion(entity1, entity2);
        const compareResult2 = service.compareLesion(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareLesion(entity1, entity2);
        const compareResult2 = service.compareLesion(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareLesion(entity1, entity2);
        const compareResult2 = service.compareLesion(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

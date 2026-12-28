import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IPresetLiga } from '../preset-liga.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../preset-liga.test-samples';

import { PresetLigaService } from './preset-liga.service';

const requireRestSample: IPresetLiga = {
  ...sampleWithRequiredData,
};

describe('PresetLiga Service', () => {
  let service: PresetLigaService;
  let httpMock: HttpTestingController;
  let expectedResult: IPresetLiga | IPresetLiga[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(PresetLigaService);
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

    it('should create a PresetLiga', () => {
      const presetLiga = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(presetLiga).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a PresetLiga', () => {
      const presetLiga = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(presetLiga).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a PresetLiga', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PresetLiga', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PresetLiga', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addPresetLigaToCollectionIfMissing', () => {
      it('should add a PresetLiga to an empty array', () => {
        const presetLiga: IPresetLiga = sampleWithRequiredData;
        expectedResult = service.addPresetLigaToCollectionIfMissing([], presetLiga);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(presetLiga);
      });

      it('should not add a PresetLiga to an array that contains it', () => {
        const presetLiga: IPresetLiga = sampleWithRequiredData;
        const presetLigaCollection: IPresetLiga[] = [
          {
            ...presetLiga,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPresetLigaToCollectionIfMissing(presetLigaCollection, presetLiga);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PresetLiga to an array that doesn't contain it", () => {
        const presetLiga: IPresetLiga = sampleWithRequiredData;
        const presetLigaCollection: IPresetLiga[] = [sampleWithPartialData];
        expectedResult = service.addPresetLigaToCollectionIfMissing(presetLigaCollection, presetLiga);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(presetLiga);
      });

      it('should add only unique PresetLiga to an array', () => {
        const presetLigaArray: IPresetLiga[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const presetLigaCollection: IPresetLiga[] = [sampleWithRequiredData];
        expectedResult = service.addPresetLigaToCollectionIfMissing(presetLigaCollection, ...presetLigaArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const presetLiga: IPresetLiga = sampleWithRequiredData;
        const presetLiga2: IPresetLiga = sampleWithPartialData;
        expectedResult = service.addPresetLigaToCollectionIfMissing([], presetLiga, presetLiga2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(presetLiga);
        expect(expectedResult).toContain(presetLiga2);
      });

      it('should accept null and undefined values', () => {
        const presetLiga: IPresetLiga = sampleWithRequiredData;
        expectedResult = service.addPresetLigaToCollectionIfMissing([], null, presetLiga, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(presetLiga);
      });

      it('should return initial array if no PresetLiga is added', () => {
        const presetLigaCollection: IPresetLiga[] = [sampleWithRequiredData];
        expectedResult = service.addPresetLigaToCollectionIfMissing(presetLigaCollection, undefined, null);
        expect(expectedResult).toEqual(presetLigaCollection);
      });
    });

    describe('comparePresetLiga', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePresetLiga(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.comparePresetLiga(entity1, entity2);
        const compareResult2 = service.comparePresetLiga(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.comparePresetLiga(entity1, entity2);
        const compareResult2 = service.comparePresetLiga(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.comparePresetLiga(entity1, entity2);
        const compareResult2 = service.comparePresetLiga(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

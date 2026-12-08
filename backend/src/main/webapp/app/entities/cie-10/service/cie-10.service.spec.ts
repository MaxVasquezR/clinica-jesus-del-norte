import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ICie10 } from '../cie-10.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../cie-10.test-samples';

import { Cie10Service, RestCie10 } from './cie-10.service';

const requireRestSample: RestCie10 = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('Cie10 Service', () => {
  let service: Cie10Service;
  let httpMock: HttpTestingController;
  let expectedResult: ICie10 | ICie10[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(Cie10Service);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a Cie10', () => {
      const cie10 = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(cie10).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Cie10', () => {
      const cie10 = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(cie10).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Cie10', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Cie10', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Cie10', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addCie10ToCollectionIfMissing', () => {
      it('should add a Cie10 to an empty array', () => {
        const cie10: ICie10 = sampleWithRequiredData;
        expectedResult = service.addCie10ToCollectionIfMissing([], cie10);
        expect(expectedResult).toEqual([cie10]);
      });

      it('should not add a Cie10 to an array that contains it', () => {
        const cie10: ICie10 = sampleWithRequiredData;
        const cie10Collection: ICie10[] = [
          {
            ...cie10,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addCie10ToCollectionIfMissing(cie10Collection, cie10);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Cie10 to an array that doesn't contain it", () => {
        const cie10: ICie10 = sampleWithRequiredData;
        const cie10Collection: ICie10[] = [sampleWithPartialData];
        expectedResult = service.addCie10ToCollectionIfMissing(cie10Collection, cie10);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(cie10);
      });

      it('should add only unique Cie10 to an array', () => {
        const cie10Array: ICie10[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const cie10Collection: ICie10[] = [sampleWithRequiredData];
        expectedResult = service.addCie10ToCollectionIfMissing(cie10Collection, ...cie10Array);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const cie10: ICie10 = sampleWithRequiredData;
        const cie102: ICie10 = sampleWithPartialData;
        expectedResult = service.addCie10ToCollectionIfMissing([], cie10, cie102);
        expect(expectedResult).toEqual([cie10, cie102]);
      });

      it('should accept null and undefined values', () => {
        const cie10: ICie10 = sampleWithRequiredData;
        expectedResult = service.addCie10ToCollectionIfMissing([], null, cie10, undefined);
        expect(expectedResult).toEqual([cie10]);
      });

      it('should return initial array if no Cie10 is added', () => {
        const cie10Collection: ICie10[] = [sampleWithRequiredData];
        expectedResult = service.addCie10ToCollectionIfMissing(cie10Collection, undefined, null);
        expect(expectedResult).toEqual(cie10Collection);
      });
    });

    describe('compareCie10', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareCie10(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 15178 };
        const entity2 = null;

        const compareResult1 = service.compareCie10(entity1, entity2);
        const compareResult2 = service.compareCie10(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 15178 };
        const entity2 = { id: 22645 };

        const compareResult1 = service.compareCie10(entity1, entity2);
        const compareResult2 = service.compareCie10(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 15178 };
        const entity2 = { id: 15178 };

        const compareResult1 = service.compareCie10(entity1, entity2);
        const compareResult2 = service.compareCie10(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

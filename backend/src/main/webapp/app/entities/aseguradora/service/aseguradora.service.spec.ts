import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IAseguradora } from '../aseguradora.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../aseguradora.test-samples';

import { AseguradoraService, RestAseguradora } from './aseguradora.service';

const requireRestSample: RestAseguradora = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('Aseguradora Service', () => {
  let service: AseguradoraService;
  let httpMock: HttpTestingController;
  let expectedResult: IAseguradora | IAseguradora[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AseguradoraService);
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

    it('should create a Aseguradora', () => {
      const aseguradora = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(aseguradora).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Aseguradora', () => {
      const aseguradora = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(aseguradora).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Aseguradora', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Aseguradora', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Aseguradora', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addAseguradoraToCollectionIfMissing', () => {
      it('should add a Aseguradora to an empty array', () => {
        const aseguradora: IAseguradora = sampleWithRequiredData;
        expectedResult = service.addAseguradoraToCollectionIfMissing([], aseguradora);
        expect(expectedResult).toEqual([aseguradora]);
      });

      it('should not add a Aseguradora to an array that contains it', () => {
        const aseguradora: IAseguradora = sampleWithRequiredData;
        const aseguradoraCollection: IAseguradora[] = [
          {
            ...aseguradora,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAseguradoraToCollectionIfMissing(aseguradoraCollection, aseguradora);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Aseguradora to an array that doesn't contain it", () => {
        const aseguradora: IAseguradora = sampleWithRequiredData;
        const aseguradoraCollection: IAseguradora[] = [sampleWithPartialData];
        expectedResult = service.addAseguradoraToCollectionIfMissing(aseguradoraCollection, aseguradora);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(aseguradora);
      });

      it('should add only unique Aseguradora to an array', () => {
        const aseguradoraArray: IAseguradora[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const aseguradoraCollection: IAseguradora[] = [sampleWithRequiredData];
        expectedResult = service.addAseguradoraToCollectionIfMissing(aseguradoraCollection, ...aseguradoraArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const aseguradora: IAseguradora = sampleWithRequiredData;
        const aseguradora2: IAseguradora = sampleWithPartialData;
        expectedResult = service.addAseguradoraToCollectionIfMissing([], aseguradora, aseguradora2);
        expect(expectedResult).toEqual([aseguradora, aseguradora2]);
      });

      it('should accept null and undefined values', () => {
        const aseguradora: IAseguradora = sampleWithRequiredData;
        expectedResult = service.addAseguradoraToCollectionIfMissing([], null, aseguradora, undefined);
        expect(expectedResult).toEqual([aseguradora]);
      });

      it('should return initial array if no Aseguradora is added', () => {
        const aseguradoraCollection: IAseguradora[] = [sampleWithRequiredData];
        expectedResult = service.addAseguradoraToCollectionIfMissing(aseguradoraCollection, undefined, null);
        expect(expectedResult).toEqual(aseguradoraCollection);
      });
    });

    describe('compareAseguradora', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAseguradora(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 21453 };
        const entity2 = null;

        const compareResult1 = service.compareAseguradora(entity1, entity2);
        const compareResult2 = service.compareAseguradora(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 21453 };
        const entity2 = { id: 11322 };

        const compareResult1 = service.compareAseguradora(entity1, entity2);
        const compareResult2 = service.compareAseguradora(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 21453 };
        const entity2 = { id: 21453 };

        const compareResult1 = service.compareAseguradora(entity1, entity2);
        const compareResult2 = service.compareAseguradora(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

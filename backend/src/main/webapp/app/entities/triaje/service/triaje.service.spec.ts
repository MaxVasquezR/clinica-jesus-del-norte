import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ITriaje } from '../triaje.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../triaje.test-samples';

import { RestTriaje, TriajeService } from './triaje.service';

const requireRestSample: RestTriaje = {
  ...sampleWithRequiredData,
  fechaHoraTriaje: sampleWithRequiredData.fechaHoraTriaje?.toJSON(),
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('Triaje Service', () => {
  let service: TriajeService;
  let httpMock: HttpTestingController;
  let expectedResult: ITriaje | ITriaje[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(TriajeService);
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

    it('should create a Triaje', () => {
      const triaje = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(triaje).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Triaje', () => {
      const triaje = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(triaje).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Triaje', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Triaje', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Triaje', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addTriajeToCollectionIfMissing', () => {
      it('should add a Triaje to an empty array', () => {
        const triaje: ITriaje = sampleWithRequiredData;
        expectedResult = service.addTriajeToCollectionIfMissing([], triaje);
        expect(expectedResult).toEqual([triaje]);
      });

      it('should not add a Triaje to an array that contains it', () => {
        const triaje: ITriaje = sampleWithRequiredData;
        const triajeCollection: ITriaje[] = [
          {
            ...triaje,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addTriajeToCollectionIfMissing(triajeCollection, triaje);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Triaje to an array that doesn't contain it", () => {
        const triaje: ITriaje = sampleWithRequiredData;
        const triajeCollection: ITriaje[] = [sampleWithPartialData];
        expectedResult = service.addTriajeToCollectionIfMissing(triajeCollection, triaje);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(triaje);
      });

      it('should add only unique Triaje to an array', () => {
        const triajeArray: ITriaje[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const triajeCollection: ITriaje[] = [sampleWithRequiredData];
        expectedResult = service.addTriajeToCollectionIfMissing(triajeCollection, ...triajeArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const triaje: ITriaje = sampleWithRequiredData;
        const triaje2: ITriaje = sampleWithPartialData;
        expectedResult = service.addTriajeToCollectionIfMissing([], triaje, triaje2);
        expect(expectedResult).toEqual([triaje, triaje2]);
      });

      it('should accept null and undefined values', () => {
        const triaje: ITriaje = sampleWithRequiredData;
        expectedResult = service.addTriajeToCollectionIfMissing([], null, triaje, undefined);
        expect(expectedResult).toEqual([triaje]);
      });

      it('should return initial array if no Triaje is added', () => {
        const triajeCollection: ITriaje[] = [sampleWithRequiredData];
        expectedResult = service.addTriajeToCollectionIfMissing(triajeCollection, undefined, null);
        expect(expectedResult).toEqual(triajeCollection);
      });
    });

    describe('compareTriaje', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareTriaje(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 15533 };
        const entity2 = null;

        const compareResult1 = service.compareTriaje(entity1, entity2);
        const compareResult2 = service.compareTriaje(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 15533 };
        const entity2 = { id: 19636 };

        const compareResult1 = service.compareTriaje(entity1, entity2);
        const compareResult2 = service.compareTriaje(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 15533 };
        const entity2 = { id: 15533 };

        const compareResult1 = service.compareTriaje(entity1, entity2);
        const compareResult2 = service.compareTriaje(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

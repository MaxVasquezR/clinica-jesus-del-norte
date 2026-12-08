import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IRecetaDetalle } from '../receta-detalle.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../receta-detalle.test-samples';

import { RecetaDetalleService, RestRecetaDetalle } from './receta-detalle.service';

const requireRestSample: RestRecetaDetalle = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('RecetaDetalle Service', () => {
  let service: RecetaDetalleService;
  let httpMock: HttpTestingController;
  let expectedResult: IRecetaDetalle | IRecetaDetalle[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(RecetaDetalleService);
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

    it('should create a RecetaDetalle', () => {
      const recetaDetalle = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(recetaDetalle).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a RecetaDetalle', () => {
      const recetaDetalle = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(recetaDetalle).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a RecetaDetalle', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of RecetaDetalle', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a RecetaDetalle', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addRecetaDetalleToCollectionIfMissing', () => {
      it('should add a RecetaDetalle to an empty array', () => {
        const recetaDetalle: IRecetaDetalle = sampleWithRequiredData;
        expectedResult = service.addRecetaDetalleToCollectionIfMissing([], recetaDetalle);
        expect(expectedResult).toEqual([recetaDetalle]);
      });

      it('should not add a RecetaDetalle to an array that contains it', () => {
        const recetaDetalle: IRecetaDetalle = sampleWithRequiredData;
        const recetaDetalleCollection: IRecetaDetalle[] = [
          {
            ...recetaDetalle,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addRecetaDetalleToCollectionIfMissing(recetaDetalleCollection, recetaDetalle);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a RecetaDetalle to an array that doesn't contain it", () => {
        const recetaDetalle: IRecetaDetalle = sampleWithRequiredData;
        const recetaDetalleCollection: IRecetaDetalle[] = [sampleWithPartialData];
        expectedResult = service.addRecetaDetalleToCollectionIfMissing(recetaDetalleCollection, recetaDetalle);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(recetaDetalle);
      });

      it('should add only unique RecetaDetalle to an array', () => {
        const recetaDetalleArray: IRecetaDetalle[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const recetaDetalleCollection: IRecetaDetalle[] = [sampleWithRequiredData];
        expectedResult = service.addRecetaDetalleToCollectionIfMissing(recetaDetalleCollection, ...recetaDetalleArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const recetaDetalle: IRecetaDetalle = sampleWithRequiredData;
        const recetaDetalle2: IRecetaDetalle = sampleWithPartialData;
        expectedResult = service.addRecetaDetalleToCollectionIfMissing([], recetaDetalle, recetaDetalle2);
        expect(expectedResult).toEqual([recetaDetalle, recetaDetalle2]);
      });

      it('should accept null and undefined values', () => {
        const recetaDetalle: IRecetaDetalle = sampleWithRequiredData;
        expectedResult = service.addRecetaDetalleToCollectionIfMissing([], null, recetaDetalle, undefined);
        expect(expectedResult).toEqual([recetaDetalle]);
      });

      it('should return initial array if no RecetaDetalle is added', () => {
        const recetaDetalleCollection: IRecetaDetalle[] = [sampleWithRequiredData];
        expectedResult = service.addRecetaDetalleToCollectionIfMissing(recetaDetalleCollection, undefined, null);
        expect(expectedResult).toEqual(recetaDetalleCollection);
      });
    });

    describe('compareRecetaDetalle', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareRecetaDetalle(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 32061 };
        const entity2 = null;

        const compareResult1 = service.compareRecetaDetalle(entity1, entity2);
        const compareResult2 = service.compareRecetaDetalle(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 32061 };
        const entity2 = { id: 20259 };

        const compareResult1 = service.compareRecetaDetalle(entity1, entity2);
        const compareResult2 = service.compareRecetaDetalle(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 32061 };
        const entity2 = { id: 32061 };

        const compareResult1 = service.compareRecetaDetalle(entity1, entity2);
        const compareResult2 = service.compareRecetaDetalle(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

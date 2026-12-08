import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IPagoTransaccion } from '../pago-transaccion.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../pago-transaccion.test-samples';

import { PagoTransaccionService, RestPagoTransaccion } from './pago-transaccion.service';

const requireRestSample: RestPagoTransaccion = {
  ...sampleWithRequiredData,
  fechaHoraPago: sampleWithRequiredData.fechaHoraPago?.toJSON(),
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('PagoTransaccion Service', () => {
  let service: PagoTransaccionService;
  let httpMock: HttpTestingController;
  let expectedResult: IPagoTransaccion | IPagoTransaccion[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PagoTransaccionService);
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

    it('should create a PagoTransaccion', () => {
      const pagoTransaccion = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(pagoTransaccion).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a PagoTransaccion', () => {
      const pagoTransaccion = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(pagoTransaccion).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a PagoTransaccion', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of PagoTransaccion', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a PagoTransaccion', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addPagoTransaccionToCollectionIfMissing', () => {
      it('should add a PagoTransaccion to an empty array', () => {
        const pagoTransaccion: IPagoTransaccion = sampleWithRequiredData;
        expectedResult = service.addPagoTransaccionToCollectionIfMissing([], pagoTransaccion);
        expect(expectedResult).toEqual([pagoTransaccion]);
      });

      it('should not add a PagoTransaccion to an array that contains it', () => {
        const pagoTransaccion: IPagoTransaccion = sampleWithRequiredData;
        const pagoTransaccionCollection: IPagoTransaccion[] = [
          {
            ...pagoTransaccion,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPagoTransaccionToCollectionIfMissing(pagoTransaccionCollection, pagoTransaccion);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a PagoTransaccion to an array that doesn't contain it", () => {
        const pagoTransaccion: IPagoTransaccion = sampleWithRequiredData;
        const pagoTransaccionCollection: IPagoTransaccion[] = [sampleWithPartialData];
        expectedResult = service.addPagoTransaccionToCollectionIfMissing(pagoTransaccionCollection, pagoTransaccion);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(pagoTransaccion);
      });

      it('should add only unique PagoTransaccion to an array', () => {
        const pagoTransaccionArray: IPagoTransaccion[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const pagoTransaccionCollection: IPagoTransaccion[] = [sampleWithRequiredData];
        expectedResult = service.addPagoTransaccionToCollectionIfMissing(pagoTransaccionCollection, ...pagoTransaccionArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const pagoTransaccion: IPagoTransaccion = sampleWithRequiredData;
        const pagoTransaccion2: IPagoTransaccion = sampleWithPartialData;
        expectedResult = service.addPagoTransaccionToCollectionIfMissing([], pagoTransaccion, pagoTransaccion2);
        expect(expectedResult).toEqual([pagoTransaccion, pagoTransaccion2]);
      });

      it('should accept null and undefined values', () => {
        const pagoTransaccion: IPagoTransaccion = sampleWithRequiredData;
        expectedResult = service.addPagoTransaccionToCollectionIfMissing([], null, pagoTransaccion, undefined);
        expect(expectedResult).toEqual([pagoTransaccion]);
      });

      it('should return initial array if no PagoTransaccion is added', () => {
        const pagoTransaccionCollection: IPagoTransaccion[] = [sampleWithRequiredData];
        expectedResult = service.addPagoTransaccionToCollectionIfMissing(pagoTransaccionCollection, undefined, null);
        expect(expectedResult).toEqual(pagoTransaccionCollection);
      });
    });

    describe('comparePagoTransaccion', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePagoTransaccion(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 3002 };
        const entity2 = null;

        const compareResult1 = service.comparePagoTransaccion(entity1, entity2);
        const compareResult2 = service.comparePagoTransaccion(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 3002 };
        const entity2 = { id: 18560 };

        const compareResult1 = service.comparePagoTransaccion(entity1, entity2);
        const compareResult2 = service.comparePagoTransaccion(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 3002 };
        const entity2 = { id: 3002 };

        const compareResult1 = service.comparePagoTransaccion(entity1, entity2);
        const compareResult2 = service.comparePagoTransaccion(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

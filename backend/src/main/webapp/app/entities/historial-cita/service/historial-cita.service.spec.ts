import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IHistorialCita } from '../historial-cita.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../historial-cita.test-samples';

import { HistorialCitaService, RestHistorialCita } from './historial-cita.service';

const requireRestSample: RestHistorialCita = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('HistorialCita Service', () => {
  let service: HistorialCitaService;
  let httpMock: HttpTestingController;
  let expectedResult: IHistorialCita | IHistorialCita[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(HistorialCitaService);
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

    it('should create a HistorialCita', () => {
      const historialCita = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(historialCita).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a HistorialCita', () => {
      const historialCita = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(historialCita).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a HistorialCita', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of HistorialCita', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a HistorialCita', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addHistorialCitaToCollectionIfMissing', () => {
      it('should add a HistorialCita to an empty array', () => {
        const historialCita: IHistorialCita = sampleWithRequiredData;
        expectedResult = service.addHistorialCitaToCollectionIfMissing([], historialCita);
        expect(expectedResult).toEqual([historialCita]);
      });

      it('should not add a HistorialCita to an array that contains it', () => {
        const historialCita: IHistorialCita = sampleWithRequiredData;
        const historialCitaCollection: IHistorialCita[] = [
          {
            ...historialCita,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addHistorialCitaToCollectionIfMissing(historialCitaCollection, historialCita);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a HistorialCita to an array that doesn't contain it", () => {
        const historialCita: IHistorialCita = sampleWithRequiredData;
        const historialCitaCollection: IHistorialCita[] = [sampleWithPartialData];
        expectedResult = service.addHistorialCitaToCollectionIfMissing(historialCitaCollection, historialCita);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(historialCita);
      });

      it('should add only unique HistorialCita to an array', () => {
        const historialCitaArray: IHistorialCita[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const historialCitaCollection: IHistorialCita[] = [sampleWithRequiredData];
        expectedResult = service.addHistorialCitaToCollectionIfMissing(historialCitaCollection, ...historialCitaArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const historialCita: IHistorialCita = sampleWithRequiredData;
        const historialCita2: IHistorialCita = sampleWithPartialData;
        expectedResult = service.addHistorialCitaToCollectionIfMissing([], historialCita, historialCita2);
        expect(expectedResult).toEqual([historialCita, historialCita2]);
      });

      it('should accept null and undefined values', () => {
        const historialCita: IHistorialCita = sampleWithRequiredData;
        expectedResult = service.addHistorialCitaToCollectionIfMissing([], null, historialCita, undefined);
        expect(expectedResult).toEqual([historialCita]);
      });

      it('should return initial array if no HistorialCita is added', () => {
        const historialCitaCollection: IHistorialCita[] = [sampleWithRequiredData];
        expectedResult = service.addHistorialCitaToCollectionIfMissing(historialCitaCollection, undefined, null);
        expect(expectedResult).toEqual(historialCitaCollection);
      });
    });

    describe('compareHistorialCita', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareHistorialCita(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 18973 };
        const entity2 = null;

        const compareResult1 = service.compareHistorialCita(entity1, entity2);
        const compareResult2 = service.compareHistorialCita(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 18973 };
        const entity2 = { id: 8936 };

        const compareResult1 = service.compareHistorialCita(entity1, entity2);
        const compareResult2 = service.compareHistorialCita(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 18973 };
        const entity2 = { id: 18973 };

        const compareResult1 = service.compareHistorialCita(entity1, entity2);
        const compareResult2 = service.compareHistorialCita(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IMedicoEspecialidad } from '../medico-especialidad.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../medico-especialidad.test-samples';

import { MedicoEspecialidadService, RestMedicoEspecialidad } from './medico-especialidad.service';

const requireRestSample: RestMedicoEspecialidad = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('MedicoEspecialidad Service', () => {
  let service: MedicoEspecialidadService;
  let httpMock: HttpTestingController;
  let expectedResult: IMedicoEspecialidad | IMedicoEspecialidad[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(MedicoEspecialidadService);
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

    it('should create a MedicoEspecialidad', () => {
      const medicoEspecialidad = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(medicoEspecialidad).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a MedicoEspecialidad', () => {
      const medicoEspecialidad = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(medicoEspecialidad).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a MedicoEspecialidad', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of MedicoEspecialidad', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a MedicoEspecialidad', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addMedicoEspecialidadToCollectionIfMissing', () => {
      it('should add a MedicoEspecialidad to an empty array', () => {
        const medicoEspecialidad: IMedicoEspecialidad = sampleWithRequiredData;
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing([], medicoEspecialidad);
        expect(expectedResult).toEqual([medicoEspecialidad]);
      });

      it('should not add a MedicoEspecialidad to an array that contains it', () => {
        const medicoEspecialidad: IMedicoEspecialidad = sampleWithRequiredData;
        const medicoEspecialidadCollection: IMedicoEspecialidad[] = [
          {
            ...medicoEspecialidad,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing(medicoEspecialidadCollection, medicoEspecialidad);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a MedicoEspecialidad to an array that doesn't contain it", () => {
        const medicoEspecialidad: IMedicoEspecialidad = sampleWithRequiredData;
        const medicoEspecialidadCollection: IMedicoEspecialidad[] = [sampleWithPartialData];
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing(medicoEspecialidadCollection, medicoEspecialidad);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(medicoEspecialidad);
      });

      it('should add only unique MedicoEspecialidad to an array', () => {
        const medicoEspecialidadArray: IMedicoEspecialidad[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const medicoEspecialidadCollection: IMedicoEspecialidad[] = [sampleWithRequiredData];
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing(medicoEspecialidadCollection, ...medicoEspecialidadArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const medicoEspecialidad: IMedicoEspecialidad = sampleWithRequiredData;
        const medicoEspecialidad2: IMedicoEspecialidad = sampleWithPartialData;
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing([], medicoEspecialidad, medicoEspecialidad2);
        expect(expectedResult).toEqual([medicoEspecialidad, medicoEspecialidad2]);
      });

      it('should accept null and undefined values', () => {
        const medicoEspecialidad: IMedicoEspecialidad = sampleWithRequiredData;
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing([], null, medicoEspecialidad, undefined);
        expect(expectedResult).toEqual([medicoEspecialidad]);
      });

      it('should return initial array if no MedicoEspecialidad is added', () => {
        const medicoEspecialidadCollection: IMedicoEspecialidad[] = [sampleWithRequiredData];
        expectedResult = service.addMedicoEspecialidadToCollectionIfMissing(medicoEspecialidadCollection, undefined, null);
        expect(expectedResult).toEqual(medicoEspecialidadCollection);
      });
    });

    describe('compareMedicoEspecialidad', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareMedicoEspecialidad(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 11527 };
        const entity2 = null;

        const compareResult1 = service.compareMedicoEspecialidad(entity1, entity2);
        const compareResult2 = service.compareMedicoEspecialidad(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 11527 };
        const entity2 = { id: 14301 };

        const compareResult1 = service.compareMedicoEspecialidad(entity1, entity2);
        const compareResult2 = service.compareMedicoEspecialidad(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 11527 };
        const entity2 = { id: 11527 };

        const compareResult1 = service.compareMedicoEspecialidad(entity1, entity2);
        const compareResult2 = service.compareMedicoEspecialidad(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

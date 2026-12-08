import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IAtencionMedica } from '../atencion-medica.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../atencion-medica.test-samples';

import { AtencionMedicaService, RestAtencionMedica } from './atencion-medica.service';

const requireRestSample: RestAtencionMedica = {
  ...sampleWithRequiredData,
  fechaHoraInicio: sampleWithRequiredData.fechaHoraInicio?.toJSON(),
  fechaHoraFin: sampleWithRequiredData.fechaHoraFin?.toJSON(),
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('AtencionMedica Service', () => {
  let service: AtencionMedicaService;
  let httpMock: HttpTestingController;
  let expectedResult: IAtencionMedica | IAtencionMedica[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AtencionMedicaService);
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

    it('should create a AtencionMedica', () => {
      const atencionMedica = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(atencionMedica).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AtencionMedica', () => {
      const atencionMedica = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(atencionMedica).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AtencionMedica', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AtencionMedica', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AtencionMedica', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addAtencionMedicaToCollectionIfMissing', () => {
      it('should add a AtencionMedica to an empty array', () => {
        const atencionMedica: IAtencionMedica = sampleWithRequiredData;
        expectedResult = service.addAtencionMedicaToCollectionIfMissing([], atencionMedica);
        expect(expectedResult).toEqual([atencionMedica]);
      });

      it('should not add a AtencionMedica to an array that contains it', () => {
        const atencionMedica: IAtencionMedica = sampleWithRequiredData;
        const atencionMedicaCollection: IAtencionMedica[] = [
          {
            ...atencionMedica,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAtencionMedicaToCollectionIfMissing(atencionMedicaCollection, atencionMedica);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AtencionMedica to an array that doesn't contain it", () => {
        const atencionMedica: IAtencionMedica = sampleWithRequiredData;
        const atencionMedicaCollection: IAtencionMedica[] = [sampleWithPartialData];
        expectedResult = service.addAtencionMedicaToCollectionIfMissing(atencionMedicaCollection, atencionMedica);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(atencionMedica);
      });

      it('should add only unique AtencionMedica to an array', () => {
        const atencionMedicaArray: IAtencionMedica[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const atencionMedicaCollection: IAtencionMedica[] = [sampleWithRequiredData];
        expectedResult = service.addAtencionMedicaToCollectionIfMissing(atencionMedicaCollection, ...atencionMedicaArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const atencionMedica: IAtencionMedica = sampleWithRequiredData;
        const atencionMedica2: IAtencionMedica = sampleWithPartialData;
        expectedResult = service.addAtencionMedicaToCollectionIfMissing([], atencionMedica, atencionMedica2);
        expect(expectedResult).toEqual([atencionMedica, atencionMedica2]);
      });

      it('should accept null and undefined values', () => {
        const atencionMedica: IAtencionMedica = sampleWithRequiredData;
        expectedResult = service.addAtencionMedicaToCollectionIfMissing([], null, atencionMedica, undefined);
        expect(expectedResult).toEqual([atencionMedica]);
      });

      it('should return initial array if no AtencionMedica is added', () => {
        const atencionMedicaCollection: IAtencionMedica[] = [sampleWithRequiredData];
        expectedResult = service.addAtencionMedicaToCollectionIfMissing(atencionMedicaCollection, undefined, null);
        expect(expectedResult).toEqual(atencionMedicaCollection);
      });
    });

    describe('compareAtencionMedica', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAtencionMedica(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 11646 };
        const entity2 = null;

        const compareResult1 = service.compareAtencionMedica(entity1, entity2);
        const compareResult2 = service.compareAtencionMedica(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 11646 };
        const entity2 = { id: 26839 };

        const compareResult1 = service.compareAtencionMedica(entity1, entity2);
        const compareResult2 = service.compareAtencionMedica(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 11646 };
        const entity2 = { id: 11646 };

        const compareResult1 = service.compareAtencionMedica(entity1, entity2);
        const compareResult2 = service.compareAtencionMedica(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

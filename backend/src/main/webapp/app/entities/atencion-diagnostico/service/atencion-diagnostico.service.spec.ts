import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IAtencionDiagnostico } from '../atencion-diagnostico.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../atencion-diagnostico.test-samples';

import { AtencionDiagnosticoService, RestAtencionDiagnostico } from './atencion-diagnostico.service';

const requireRestSample: RestAtencionDiagnostico = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('AtencionDiagnostico Service', () => {
  let service: AtencionDiagnosticoService;
  let httpMock: HttpTestingController;
  let expectedResult: IAtencionDiagnostico | IAtencionDiagnostico[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AtencionDiagnosticoService);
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

    it('should create a AtencionDiagnostico', () => {
      const atencionDiagnostico = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(atencionDiagnostico).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AtencionDiagnostico', () => {
      const atencionDiagnostico = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(atencionDiagnostico).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AtencionDiagnostico', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AtencionDiagnostico', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AtencionDiagnostico', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addAtencionDiagnosticoToCollectionIfMissing', () => {
      it('should add a AtencionDiagnostico to an empty array', () => {
        const atencionDiagnostico: IAtencionDiagnostico = sampleWithRequiredData;
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing([], atencionDiagnostico);
        expect(expectedResult).toEqual([atencionDiagnostico]);
      });

      it('should not add a AtencionDiagnostico to an array that contains it', () => {
        const atencionDiagnostico: IAtencionDiagnostico = sampleWithRequiredData;
        const atencionDiagnosticoCollection: IAtencionDiagnostico[] = [
          {
            ...atencionDiagnostico,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing(atencionDiagnosticoCollection, atencionDiagnostico);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AtencionDiagnostico to an array that doesn't contain it", () => {
        const atencionDiagnostico: IAtencionDiagnostico = sampleWithRequiredData;
        const atencionDiagnosticoCollection: IAtencionDiagnostico[] = [sampleWithPartialData];
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing(atencionDiagnosticoCollection, atencionDiagnostico);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(atencionDiagnostico);
      });

      it('should add only unique AtencionDiagnostico to an array', () => {
        const atencionDiagnosticoArray: IAtencionDiagnostico[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const atencionDiagnosticoCollection: IAtencionDiagnostico[] = [sampleWithRequiredData];
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing(atencionDiagnosticoCollection, ...atencionDiagnosticoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const atencionDiagnostico: IAtencionDiagnostico = sampleWithRequiredData;
        const atencionDiagnostico2: IAtencionDiagnostico = sampleWithPartialData;
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing([], atencionDiagnostico, atencionDiagnostico2);
        expect(expectedResult).toEqual([atencionDiagnostico, atencionDiagnostico2]);
      });

      it('should accept null and undefined values', () => {
        const atencionDiagnostico: IAtencionDiagnostico = sampleWithRequiredData;
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing([], null, atencionDiagnostico, undefined);
        expect(expectedResult).toEqual([atencionDiagnostico]);
      });

      it('should return initial array if no AtencionDiagnostico is added', () => {
        const atencionDiagnosticoCollection: IAtencionDiagnostico[] = [sampleWithRequiredData];
        expectedResult = service.addAtencionDiagnosticoToCollectionIfMissing(atencionDiagnosticoCollection, undefined, null);
        expect(expectedResult).toEqual(atencionDiagnosticoCollection);
      });
    });

    describe('compareAtencionDiagnostico', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAtencionDiagnostico(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 20786 };
        const entity2 = null;

        const compareResult1 = service.compareAtencionDiagnostico(entity1, entity2);
        const compareResult2 = service.compareAtencionDiagnostico(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 20786 };
        const entity2 = { id: 14108 };

        const compareResult1 = service.compareAtencionDiagnostico(entity1, entity2);
        const compareResult2 = service.compareAtencionDiagnostico(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 20786 };
        const entity2 = { id: 20786 };

        const compareResult1 = service.compareAtencionDiagnostico(entity1, entity2);
        const compareResult2 = service.compareAtencionDiagnostico(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

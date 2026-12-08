import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IHorarioMedico } from '../horario-medico.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../horario-medico.test-samples';

import { HorarioMedicoService, RestHorarioMedico } from './horario-medico.service';

const requireRestSample: RestHorarioMedico = {
  ...sampleWithRequiredData,
  fechaCreacion: sampleWithRequiredData.fechaCreacion?.toJSON(),
  fechaActualizacion: sampleWithRequiredData.fechaActualizacion?.toJSON(),
};

describe('HorarioMedico Service', () => {
  let service: HorarioMedicoService;
  let httpMock: HttpTestingController;
  let expectedResult: IHorarioMedico | IHorarioMedico[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(HorarioMedicoService);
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

    it('should create a HorarioMedico', () => {
      const horarioMedico = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(horarioMedico).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a HorarioMedico', () => {
      const horarioMedico = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(horarioMedico).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a HorarioMedico', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of HorarioMedico', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a HorarioMedico', () => {
      service.delete(123).subscribe();

      const requests = httpMock.match({ method: 'DELETE' });
      expect(requests).toHaveLength(1);
    });

    describe('addHorarioMedicoToCollectionIfMissing', () => {
      it('should add a HorarioMedico to an empty array', () => {
        const horarioMedico: IHorarioMedico = sampleWithRequiredData;
        expectedResult = service.addHorarioMedicoToCollectionIfMissing([], horarioMedico);
        expect(expectedResult).toEqual([horarioMedico]);
      });

      it('should not add a HorarioMedico to an array that contains it', () => {
        const horarioMedico: IHorarioMedico = sampleWithRequiredData;
        const horarioMedicoCollection: IHorarioMedico[] = [
          {
            ...horarioMedico,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addHorarioMedicoToCollectionIfMissing(horarioMedicoCollection, horarioMedico);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a HorarioMedico to an array that doesn't contain it", () => {
        const horarioMedico: IHorarioMedico = sampleWithRequiredData;
        const horarioMedicoCollection: IHorarioMedico[] = [sampleWithPartialData];
        expectedResult = service.addHorarioMedicoToCollectionIfMissing(horarioMedicoCollection, horarioMedico);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(horarioMedico);
      });

      it('should add only unique HorarioMedico to an array', () => {
        const horarioMedicoArray: IHorarioMedico[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const horarioMedicoCollection: IHorarioMedico[] = [sampleWithRequiredData];
        expectedResult = service.addHorarioMedicoToCollectionIfMissing(horarioMedicoCollection, ...horarioMedicoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const horarioMedico: IHorarioMedico = sampleWithRequiredData;
        const horarioMedico2: IHorarioMedico = sampleWithPartialData;
        expectedResult = service.addHorarioMedicoToCollectionIfMissing([], horarioMedico, horarioMedico2);
        expect(expectedResult).toEqual([horarioMedico, horarioMedico2]);
      });

      it('should accept null and undefined values', () => {
        const horarioMedico: IHorarioMedico = sampleWithRequiredData;
        expectedResult = service.addHorarioMedicoToCollectionIfMissing([], null, horarioMedico, undefined);
        expect(expectedResult).toEqual([horarioMedico]);
      });

      it('should return initial array if no HorarioMedico is added', () => {
        const horarioMedicoCollection: IHorarioMedico[] = [sampleWithRequiredData];
        expectedResult = service.addHorarioMedicoToCollectionIfMissing(horarioMedicoCollection, undefined, null);
        expect(expectedResult).toEqual(horarioMedicoCollection);
      });
    });

    describe('compareHorarioMedico', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareHorarioMedico(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 12574 };
        const entity2 = null;

        const compareResult1 = service.compareHorarioMedico(entity1, entity2);
        const compareResult2 = service.compareHorarioMedico(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 12574 };
        const entity2 = { id: 1456 };

        const compareResult1 = service.compareHorarioMedico(entity1, entity2);
        const compareResult2 = service.compareHorarioMedico(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return true if primaryKey matches', () => {
        const entity1 = { id: 12574 };
        const entity2 = { id: 12574 };

        const compareResult1 = service.compareHorarioMedico(entity1, entity2);
        const compareResult2 = service.compareHorarioMedico(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});

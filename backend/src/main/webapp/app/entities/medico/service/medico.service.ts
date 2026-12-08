import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IMedico, NewMedico } from '../medico.model';

export type PartialUpdateMedico = Partial<IMedico> & Pick<IMedico, 'id'>;

type RestOf<T extends IMedico | NewMedico> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestMedico = RestOf<IMedico>;

export type NewRestMedico = RestOf<NewMedico>;

export type PartialUpdateRestMedico = RestOf<PartialUpdateMedico>;

@Service()
export class MedicosService {
  readonly medicosParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly medicosResource = httpResource<RestMedico[]>(() => {
    const params = this.medicosParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of medico that have been fetched. It is updated when the medicosResource emits a new value.
   * In case of error while fetching the medicos, the signal is set to an empty array.
   */
  readonly medicos = computed(() =>
    (this.medicosResource.hasValue() ? this.medicosResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/medicos`;

  protected convertValueFromServer(restMedico: RestMedico): IMedico {
    return {
      ...restMedico,
      fechaCreacion: restMedico.fechaCreacion ? dayjs(restMedico.fechaCreacion) : undefined,
      fechaActualizacion: restMedico.fechaActualizacion ? dayjs(restMedico.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class MedicoService extends MedicosService {
  protected readonly http = inject(HttpClient);

  create(medico: NewMedico): Observable<IMedico> {
    const copy = this.convertValueFromClient(medico);
    return this.http.post<RestMedico>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(medico: IMedico): Observable<IMedico> {
    const copy = this.convertValueFromClient(medico);
    return this.http
      .put<RestMedico>(`${this.resourceUrl}/${encodeURIComponent(this.getMedicoIdentifier(medico))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(medico: PartialUpdateMedico): Observable<IMedico> {
    const copy = this.convertValueFromClient(medico);
    return this.http
      .patch<RestMedico>(`${this.resourceUrl}/${encodeURIComponent(this.getMedicoIdentifier(medico))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IMedico> {
    return this.http.get<RestMedico>(`${this.resourceUrl}/${encodeURIComponent(id)}`).pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IMedico[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMedico[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getMedicoIdentifier(medico: Pick<IMedico, 'id'>): number {
    return medico.id;
  }

  compareMedico(o1: Pick<IMedico, 'id'> | null, o2: Pick<IMedico, 'id'> | null): boolean {
    return o1 && o2 ? this.getMedicoIdentifier(o1) === this.getMedicoIdentifier(o2) : o1 === o2;
  }

  addMedicoToCollectionIfMissing<Type extends Pick<IMedico, 'id'>>(
    medicoCollection: Type[],
    ...medicosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const medicos: Type[] = medicosToCheck.filter(medicoItem => medicoItem !== null && medicoItem !== undefined);
    if (medicos.length > 0) {
      const medicoCollectionIdentifiers = medicoCollection.map(medicoItem => this.getMedicoIdentifier(medicoItem));
      const medicosToAdd = medicos.filter(medicoItem => {
        const medicoIdentifier = this.getMedicoIdentifier(medicoItem);
        if (medicoCollectionIdentifiers.includes(medicoIdentifier)) {
          return false;
        }
        medicoCollectionIdentifiers.push(medicoIdentifier);
        return true;
      });
      return [...medicosToAdd, ...medicoCollection];
    }
    return medicoCollection;
  }

  protected convertValueFromClient<T extends IMedico | NewMedico | PartialUpdateMedico>(medico: T): RestOf<T> {
    return {
      ...medico,
      fechaCreacion: medico.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: medico.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestMedico): IMedico {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestMedico[]): IMedico[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

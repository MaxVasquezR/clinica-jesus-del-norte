import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IMedicoEspecialidad, NewMedicoEspecialidad } from '../medico-especialidad.model';

export type PartialUpdateMedicoEspecialidad = Partial<IMedicoEspecialidad> & Pick<IMedicoEspecialidad, 'id'>;

type RestOf<T extends IMedicoEspecialidad | NewMedicoEspecialidad> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestMedicoEspecialidad = RestOf<IMedicoEspecialidad>;

export type NewRestMedicoEspecialidad = RestOf<NewMedicoEspecialidad>;

export type PartialUpdateRestMedicoEspecialidad = RestOf<PartialUpdateMedicoEspecialidad>;

@Service()
export class MedicoEspecialidadsService {
  readonly medicoEspecialidadsParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly medicoEspecialidadsResource = httpResource<RestMedicoEspecialidad[]>(() => {
    const params = this.medicoEspecialidadsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of medicoEspecialidad that have been fetched. It is updated when the medicoEspecialidadsResource emits a new value.
   * In case of error while fetching the medicoEspecialidads, the signal is set to an empty array.
   */
  readonly medicoEspecialidads = computed(() =>
    (this.medicoEspecialidadsResource.hasValue() ? this.medicoEspecialidadsResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/medico-especialidads`;

  protected convertValueFromServer(restMedicoEspecialidad: RestMedicoEspecialidad): IMedicoEspecialidad {
    return {
      ...restMedicoEspecialidad,
      fechaCreacion: restMedicoEspecialidad.fechaCreacion ? dayjs(restMedicoEspecialidad.fechaCreacion) : undefined,
      fechaActualizacion: restMedicoEspecialidad.fechaActualizacion ? dayjs(restMedicoEspecialidad.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class MedicoEspecialidadService extends MedicoEspecialidadsService {
  protected readonly http = inject(HttpClient);

  create(medicoEspecialidad: NewMedicoEspecialidad): Observable<IMedicoEspecialidad> {
    const copy = this.convertValueFromClient(medicoEspecialidad);
    return this.http.post<RestMedicoEspecialidad>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(medicoEspecialidad: IMedicoEspecialidad): Observable<IMedicoEspecialidad> {
    const copy = this.convertValueFromClient(medicoEspecialidad);
    return this.http
      .put<RestMedicoEspecialidad>(
        `${this.resourceUrl}/${encodeURIComponent(this.getMedicoEspecialidadIdentifier(medicoEspecialidad))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(medicoEspecialidad: PartialUpdateMedicoEspecialidad): Observable<IMedicoEspecialidad> {
    const copy = this.convertValueFromClient(medicoEspecialidad);
    return this.http
      .patch<RestMedicoEspecialidad>(
        `${this.resourceUrl}/${encodeURIComponent(this.getMedicoEspecialidadIdentifier(medicoEspecialidad))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IMedicoEspecialidad> {
    return this.http
      .get<RestMedicoEspecialidad>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IMedicoEspecialidad[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMedicoEspecialidad[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getMedicoEspecialidadIdentifier(medicoEspecialidad: Pick<IMedicoEspecialidad, 'id'>): number {
    return medicoEspecialidad.id;
  }

  compareMedicoEspecialidad(o1: Pick<IMedicoEspecialidad, 'id'> | null, o2: Pick<IMedicoEspecialidad, 'id'> | null): boolean {
    return o1 && o2 ? this.getMedicoEspecialidadIdentifier(o1) === this.getMedicoEspecialidadIdentifier(o2) : o1 === o2;
  }

  addMedicoEspecialidadToCollectionIfMissing<Type extends Pick<IMedicoEspecialidad, 'id'>>(
    medicoEspecialidadCollection: Type[],
    ...medicoEspecialidadsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const medicoEspecialidads: Type[] = medicoEspecialidadsToCheck.filter(
      medicoEspecialidadItem => medicoEspecialidadItem !== null && medicoEspecialidadItem !== undefined,
    );
    if (medicoEspecialidads.length > 0) {
      const medicoEspecialidadCollectionIdentifiers = medicoEspecialidadCollection.map(medicoEspecialidadItem =>
        this.getMedicoEspecialidadIdentifier(medicoEspecialidadItem),
      );
      const medicoEspecialidadsToAdd = medicoEspecialidads.filter(medicoEspecialidadItem => {
        const medicoEspecialidadIdentifier = this.getMedicoEspecialidadIdentifier(medicoEspecialidadItem);
        if (medicoEspecialidadCollectionIdentifiers.includes(medicoEspecialidadIdentifier)) {
          return false;
        }
        medicoEspecialidadCollectionIdentifiers.push(medicoEspecialidadIdentifier);
        return true;
      });
      return [...medicoEspecialidadsToAdd, ...medicoEspecialidadCollection];
    }
    return medicoEspecialidadCollection;
  }

  protected convertValueFromClient<T extends IMedicoEspecialidad | NewMedicoEspecialidad | PartialUpdateMedicoEspecialidad>(
    medicoEspecialidad: T,
  ): RestOf<T> {
    return {
      ...medicoEspecialidad,
      fechaCreacion: medicoEspecialidad.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: medicoEspecialidad.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestMedicoEspecialidad): IMedicoEspecialidad {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestMedicoEspecialidad[]): IMedicoEspecialidad[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

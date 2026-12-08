import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { ITriaje, NewTriaje } from '../triaje.model';

export type PartialUpdateTriaje = Partial<ITriaje> & Pick<ITriaje, 'id'>;

type RestOf<T extends ITriaje | NewTriaje> = Omit<T, 'fechaHoraTriaje' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHoraTriaje?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestTriaje = RestOf<ITriaje>;

export type NewRestTriaje = RestOf<NewTriaje>;

export type PartialUpdateRestTriaje = RestOf<PartialUpdateTriaje>;

@Service()
export class TriajesService {
  readonly triajesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly triajesResource = httpResource<RestTriaje[]>(() => {
    const params = this.triajesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of triaje that have been fetched. It is updated when the triajesResource emits a new value.
   * In case of error while fetching the triajes, the signal is set to an empty array.
   */
  readonly triajes = computed(() =>
    (this.triajesResource.hasValue() ? this.triajesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/triajes`;

  protected convertValueFromServer(restTriaje: RestTriaje): ITriaje {
    return {
      ...restTriaje,
      fechaHoraTriaje: restTriaje.fechaHoraTriaje ? dayjs(restTriaje.fechaHoraTriaje) : undefined,
      fechaCreacion: restTriaje.fechaCreacion ? dayjs(restTriaje.fechaCreacion) : undefined,
      fechaActualizacion: restTriaje.fechaActualizacion ? dayjs(restTriaje.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class TriajeService extends TriajesService {
  protected readonly http = inject(HttpClient);

  create(triaje: NewTriaje): Observable<ITriaje> {
    const copy = this.convertValueFromClient(triaje);
    return this.http.post<RestTriaje>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(triaje: ITriaje): Observable<ITriaje> {
    const copy = this.convertValueFromClient(triaje);
    return this.http
      .put<RestTriaje>(`${this.resourceUrl}/${encodeURIComponent(this.getTriajeIdentifier(triaje))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(triaje: PartialUpdateTriaje): Observable<ITriaje> {
    const copy = this.convertValueFromClient(triaje);
    return this.http
      .patch<RestTriaje>(`${this.resourceUrl}/${encodeURIComponent(this.getTriajeIdentifier(triaje))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ITriaje> {
    return this.http.get<RestTriaje>(`${this.resourceUrl}/${encodeURIComponent(id)}`).pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ITriaje[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestTriaje[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getTriajeIdentifier(triaje: Pick<ITriaje, 'id'>): number {
    return triaje.id;
  }

  compareTriaje(o1: Pick<ITriaje, 'id'> | null, o2: Pick<ITriaje, 'id'> | null): boolean {
    return o1 && o2 ? this.getTriajeIdentifier(o1) === this.getTriajeIdentifier(o2) : o1 === o2;
  }

  addTriajeToCollectionIfMissing<Type extends Pick<ITriaje, 'id'>>(
    triajeCollection: Type[],
    ...triajesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const triajes: Type[] = triajesToCheck.filter(triajeItem => triajeItem !== null && triajeItem !== undefined);
    if (triajes.length > 0) {
      const triajeCollectionIdentifiers = triajeCollection.map(triajeItem => this.getTriajeIdentifier(triajeItem));
      const triajesToAdd = triajes.filter(triajeItem => {
        const triajeIdentifier = this.getTriajeIdentifier(triajeItem);
        if (triajeCollectionIdentifiers.includes(triajeIdentifier)) {
          return false;
        }
        triajeCollectionIdentifiers.push(triajeIdentifier);
        return true;
      });
      return [...triajesToAdd, ...triajeCollection];
    }
    return triajeCollection;
  }

  protected convertValueFromClient<T extends ITriaje | NewTriaje | PartialUpdateTriaje>(triaje: T): RestOf<T> {
    return {
      ...triaje,
      fechaHoraTriaje: triaje.fechaHoraTriaje?.toJSON() ?? null,
      fechaCreacion: triaje.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: triaje.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestTriaje): ITriaje {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestTriaje[]): ITriaje[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

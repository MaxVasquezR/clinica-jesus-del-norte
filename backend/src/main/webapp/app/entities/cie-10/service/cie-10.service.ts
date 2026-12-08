import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { ICie10, NewCie10 } from '../cie-10.model';

export type PartialUpdateCie10 = Partial<ICie10> & Pick<ICie10, 'id'>;

type RestOf<T extends ICie10 | NewCie10> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestCie10 = RestOf<ICie10>;

export type NewRestCie10 = RestOf<NewCie10>;

export type PartialUpdateRestCie10 = RestOf<PartialUpdateCie10>;

@Service()
export class Cie10sService {
  readonly cie10sParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(undefined);
  readonly cie10sResource = httpResource<RestCie10[]>(() => {
    const params = this.cie10sParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of cie10 that have been fetched. It is updated when the cie10sResource emits a new value.
   * In case of error while fetching the cie10s, the signal is set to an empty array.
   */
  readonly cie10s = computed(() =>
    (this.cie10sResource.hasValue() ? this.cie10sResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/cie-10-s`;

  protected convertValueFromServer(restCie10: RestCie10): ICie10 {
    return {
      ...restCie10,
      fechaCreacion: restCie10.fechaCreacion ? dayjs(restCie10.fechaCreacion) : undefined,
      fechaActualizacion: restCie10.fechaActualizacion ? dayjs(restCie10.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class Cie10Service extends Cie10sService {
  protected readonly http = inject(HttpClient);

  create(cie10: NewCie10): Observable<ICie10> {
    const copy = this.convertValueFromClient(cie10);
    return this.http.post<RestCie10>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(cie10: ICie10): Observable<ICie10> {
    const copy = this.convertValueFromClient(cie10);
    return this.http
      .put<RestCie10>(`${this.resourceUrl}/${encodeURIComponent(this.getCie10Identifier(cie10))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(cie10: PartialUpdateCie10): Observable<ICie10> {
    const copy = this.convertValueFromClient(cie10);
    return this.http
      .patch<RestCie10>(`${this.resourceUrl}/${encodeURIComponent(this.getCie10Identifier(cie10))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ICie10> {
    return this.http.get<RestCie10>(`${this.resourceUrl}/${encodeURIComponent(id)}`).pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ICie10[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestCie10[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getCie10Identifier(cie10: Pick<ICie10, 'id'>): number {
    return cie10.id;
  }

  compareCie10(o1: Pick<ICie10, 'id'> | null, o2: Pick<ICie10, 'id'> | null): boolean {
    return o1 && o2 ? this.getCie10Identifier(o1) === this.getCie10Identifier(o2) : o1 === o2;
  }

  addCie10ToCollectionIfMissing<Type extends Pick<ICie10, 'id'>>(
    cie10Collection: Type[],
    ...cie10sToCheck: (Type | null | undefined)[]
  ): Type[] {
    const cie10s: Type[] = cie10sToCheck.filter(cie10Item => cie10Item !== null && cie10Item !== undefined);
    if (cie10s.length > 0) {
      const cie10CollectionIdentifiers = cie10Collection.map(cie10Item => this.getCie10Identifier(cie10Item));
      const cie10sToAdd = cie10s.filter(cie10Item => {
        const cie10Identifier = this.getCie10Identifier(cie10Item);
        if (cie10CollectionIdentifiers.includes(cie10Identifier)) {
          return false;
        }
        cie10CollectionIdentifiers.push(cie10Identifier);
        return true;
      });
      return [...cie10sToAdd, ...cie10Collection];
    }
    return cie10Collection;
  }

  protected convertValueFromClient<T extends ICie10 | NewCie10 | PartialUpdateCie10>(cie10: T): RestOf<T> {
    return {
      ...cie10,
      fechaCreacion: cie10.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: cie10.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestCie10): ICie10 {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestCie10[]): ICie10[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

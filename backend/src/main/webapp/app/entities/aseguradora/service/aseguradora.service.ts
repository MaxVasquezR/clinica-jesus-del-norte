import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IAseguradora, NewAseguradora } from '../aseguradora.model';

export type PartialUpdateAseguradora = Partial<IAseguradora> & Pick<IAseguradora, 'id'>;

type RestOf<T extends IAseguradora | NewAseguradora> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestAseguradora = RestOf<IAseguradora>;

export type NewRestAseguradora = RestOf<NewAseguradora>;

export type PartialUpdateRestAseguradora = RestOf<PartialUpdateAseguradora>;

@Service()
export class AseguradorasService {
  readonly aseguradorasParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly aseguradorasResource = httpResource<RestAseguradora[]>(() => {
    const params = this.aseguradorasParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of aseguradora that have been fetched. It is updated when the aseguradorasResource emits a new value.
   * In case of error while fetching the aseguradoras, the signal is set to an empty array.
   */
  readonly aseguradoras = computed(() =>
    (this.aseguradorasResource.hasValue() ? this.aseguradorasResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/aseguradoras`;

  protected convertValueFromServer(restAseguradora: RestAseguradora): IAseguradora {
    return {
      ...restAseguradora,
      fechaCreacion: restAseguradora.fechaCreacion ? dayjs(restAseguradora.fechaCreacion) : undefined,
      fechaActualizacion: restAseguradora.fechaActualizacion ? dayjs(restAseguradora.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class AseguradoraService extends AseguradorasService {
  protected readonly http = inject(HttpClient);

  create(aseguradora: NewAseguradora): Observable<IAseguradora> {
    const copy = this.convertValueFromClient(aseguradora);
    return this.http.post<RestAseguradora>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(aseguradora: IAseguradora): Observable<IAseguradora> {
    const copy = this.convertValueFromClient(aseguradora);
    return this.http
      .put<RestAseguradora>(`${this.resourceUrl}/${encodeURIComponent(this.getAseguradoraIdentifier(aseguradora))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(aseguradora: PartialUpdateAseguradora): Observable<IAseguradora> {
    const copy = this.convertValueFromClient(aseguradora);
    return this.http
      .patch<RestAseguradora>(`${this.resourceUrl}/${encodeURIComponent(this.getAseguradoraIdentifier(aseguradora))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAseguradora> {
    return this.http
      .get<RestAseguradora>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAseguradora[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAseguradora[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAseguradoraIdentifier(aseguradora: Pick<IAseguradora, 'id'>): number {
    return aseguradora.id;
  }

  compareAseguradora(o1: Pick<IAseguradora, 'id'> | null, o2: Pick<IAseguradora, 'id'> | null): boolean {
    return o1 && o2 ? this.getAseguradoraIdentifier(o1) === this.getAseguradoraIdentifier(o2) : o1 === o2;
  }

  addAseguradoraToCollectionIfMissing<Type extends Pick<IAseguradora, 'id'>>(
    aseguradoraCollection: Type[],
    ...aseguradorasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const aseguradoras: Type[] = aseguradorasToCheck.filter(aseguradoraItem => aseguradoraItem !== null && aseguradoraItem !== undefined);
    if (aseguradoras.length > 0) {
      const aseguradoraCollectionIdentifiers = aseguradoraCollection.map(aseguradoraItem => this.getAseguradoraIdentifier(aseguradoraItem));
      const aseguradorasToAdd = aseguradoras.filter(aseguradoraItem => {
        const aseguradoraIdentifier = this.getAseguradoraIdentifier(aseguradoraItem);
        if (aseguradoraCollectionIdentifiers.includes(aseguradoraIdentifier)) {
          return false;
        }
        aseguradoraCollectionIdentifiers.push(aseguradoraIdentifier);
        return true;
      });
      return [...aseguradorasToAdd, ...aseguradoraCollection];
    }
    return aseguradoraCollection;
  }

  protected convertValueFromClient<T extends IAseguradora | NewAseguradora | PartialUpdateAseguradora>(aseguradora: T): RestOf<T> {
    return {
      ...aseguradora,
      fechaCreacion: aseguradora.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: aseguradora.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAseguradora): IAseguradora {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAseguradora[]): IAseguradora[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

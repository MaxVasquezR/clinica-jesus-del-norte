import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IRecetaDetalle, NewRecetaDetalle } from '../receta-detalle.model';

export type PartialUpdateRecetaDetalle = Partial<IRecetaDetalle> & Pick<IRecetaDetalle, 'id'>;

type RestOf<T extends IRecetaDetalle | NewRecetaDetalle> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestRecetaDetalle = RestOf<IRecetaDetalle>;

export type NewRestRecetaDetalle = RestOf<NewRecetaDetalle>;

export type PartialUpdateRestRecetaDetalle = RestOf<PartialUpdateRecetaDetalle>;

@Service()
export class RecetaDetallesService {
  readonly recetaDetallesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly recetaDetallesResource = httpResource<RestRecetaDetalle[]>(() => {
    const params = this.recetaDetallesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of recetaDetalle that have been fetched. It is updated when the recetaDetallesResource emits a new value.
   * In case of error while fetching the recetaDetalles, the signal is set to an empty array.
   */
  readonly recetaDetalles = computed(() =>
    (this.recetaDetallesResource.hasValue() ? this.recetaDetallesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/receta-detalles`;

  protected convertValueFromServer(restRecetaDetalle: RestRecetaDetalle): IRecetaDetalle {
    return {
      ...restRecetaDetalle,
      fechaCreacion: restRecetaDetalle.fechaCreacion ? dayjs(restRecetaDetalle.fechaCreacion) : undefined,
      fechaActualizacion: restRecetaDetalle.fechaActualizacion ? dayjs(restRecetaDetalle.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class RecetaDetalleService extends RecetaDetallesService {
  protected readonly http = inject(HttpClient);

  create(recetaDetalle: NewRecetaDetalle): Observable<IRecetaDetalle> {
    const copy = this.convertValueFromClient(recetaDetalle);
    return this.http.post<RestRecetaDetalle>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(recetaDetalle: IRecetaDetalle): Observable<IRecetaDetalle> {
    const copy = this.convertValueFromClient(recetaDetalle);
    return this.http
      .put<RestRecetaDetalle>(`${this.resourceUrl}/${encodeURIComponent(this.getRecetaDetalleIdentifier(recetaDetalle))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(recetaDetalle: PartialUpdateRecetaDetalle): Observable<IRecetaDetalle> {
    const copy = this.convertValueFromClient(recetaDetalle);
    return this.http
      .patch<RestRecetaDetalle>(`${this.resourceUrl}/${encodeURIComponent(this.getRecetaDetalleIdentifier(recetaDetalle))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IRecetaDetalle> {
    return this.http
      .get<RestRecetaDetalle>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IRecetaDetalle[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRecetaDetalle[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getRecetaDetalleIdentifier(recetaDetalle: Pick<IRecetaDetalle, 'id'>): number {
    return recetaDetalle.id;
  }

  compareRecetaDetalle(o1: Pick<IRecetaDetalle, 'id'> | null, o2: Pick<IRecetaDetalle, 'id'> | null): boolean {
    return o1 && o2 ? this.getRecetaDetalleIdentifier(o1) === this.getRecetaDetalleIdentifier(o2) : o1 === o2;
  }

  addRecetaDetalleToCollectionIfMissing<Type extends Pick<IRecetaDetalle, 'id'>>(
    recetaDetalleCollection: Type[],
    ...recetaDetallesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const recetaDetalles: Type[] = recetaDetallesToCheck.filter(
      recetaDetalleItem => recetaDetalleItem !== null && recetaDetalleItem !== undefined,
    );
    if (recetaDetalles.length > 0) {
      const recetaDetalleCollectionIdentifiers = recetaDetalleCollection.map(recetaDetalleItem =>
        this.getRecetaDetalleIdentifier(recetaDetalleItem),
      );
      const recetaDetallesToAdd = recetaDetalles.filter(recetaDetalleItem => {
        const recetaDetalleIdentifier = this.getRecetaDetalleIdentifier(recetaDetalleItem);
        if (recetaDetalleCollectionIdentifiers.includes(recetaDetalleIdentifier)) {
          return false;
        }
        recetaDetalleCollectionIdentifiers.push(recetaDetalleIdentifier);
        return true;
      });
      return [...recetaDetallesToAdd, ...recetaDetalleCollection];
    }
    return recetaDetalleCollection;
  }

  protected convertValueFromClient<T extends IRecetaDetalle | NewRecetaDetalle | PartialUpdateRecetaDetalle>(recetaDetalle: T): RestOf<T> {
    return {
      ...recetaDetalle,
      fechaCreacion: recetaDetalle.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: recetaDetalle.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestRecetaDetalle): IRecetaDetalle {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestRecetaDetalle[]): IRecetaDetalle[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

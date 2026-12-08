import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IPagoTransaccion, NewPagoTransaccion } from '../pago-transaccion.model';

export type PartialUpdatePagoTransaccion = Partial<IPagoTransaccion> & Pick<IPagoTransaccion, 'id'>;

type RestOf<T extends IPagoTransaccion | NewPagoTransaccion> = Omit<T, 'fechaHoraPago' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHoraPago?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestPagoTransaccion = RestOf<IPagoTransaccion>;

export type NewRestPagoTransaccion = RestOf<NewPagoTransaccion>;

export type PartialUpdateRestPagoTransaccion = RestOf<PartialUpdatePagoTransaccion>;

@Service()
export class PagoTransaccionsService {
  readonly pagoTransaccionsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly pagoTransaccionsResource = httpResource<RestPagoTransaccion[]>(() => {
    const params = this.pagoTransaccionsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of pagoTransaccion that have been fetched. It is updated when the pagoTransaccionsResource emits a new value.
   * In case of error while fetching the pagoTransaccions, the signal is set to an empty array.
   */
  readonly pagoTransaccions = computed(() =>
    (this.pagoTransaccionsResource.hasValue() ? this.pagoTransaccionsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/pago-transaccions`;

  protected convertValueFromServer(restPagoTransaccion: RestPagoTransaccion): IPagoTransaccion {
    return {
      ...restPagoTransaccion,
      fechaHoraPago: restPagoTransaccion.fechaHoraPago ? dayjs(restPagoTransaccion.fechaHoraPago) : undefined,
      fechaCreacion: restPagoTransaccion.fechaCreacion ? dayjs(restPagoTransaccion.fechaCreacion) : undefined,
      fechaActualizacion: restPagoTransaccion.fechaActualizacion ? dayjs(restPagoTransaccion.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class PagoTransaccionService extends PagoTransaccionsService {
  protected readonly http = inject(HttpClient);

  create(pagoTransaccion: NewPagoTransaccion): Observable<IPagoTransaccion> {
    const copy = this.convertValueFromClient(pagoTransaccion);
    return this.http.post<RestPagoTransaccion>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(pagoTransaccion: IPagoTransaccion): Observable<IPagoTransaccion> {
    const copy = this.convertValueFromClient(pagoTransaccion);
    return this.http
      .put<RestPagoTransaccion>(`${this.resourceUrl}/${encodeURIComponent(this.getPagoTransaccionIdentifier(pagoTransaccion))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(pagoTransaccion: PartialUpdatePagoTransaccion): Observable<IPagoTransaccion> {
    const copy = this.convertValueFromClient(pagoTransaccion);
    return this.http
      .patch<RestPagoTransaccion>(`${this.resourceUrl}/${encodeURIComponent(this.getPagoTransaccionIdentifier(pagoTransaccion))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IPagoTransaccion> {
    return this.http
      .get<RestPagoTransaccion>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IPagoTransaccion[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestPagoTransaccion[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getPagoTransaccionIdentifier(pagoTransaccion: Pick<IPagoTransaccion, 'id'>): number {
    return pagoTransaccion.id;
  }

  comparePagoTransaccion(o1: Pick<IPagoTransaccion, 'id'> | null, o2: Pick<IPagoTransaccion, 'id'> | null): boolean {
    return o1 && o2 ? this.getPagoTransaccionIdentifier(o1) === this.getPagoTransaccionIdentifier(o2) : o1 === o2;
  }

  addPagoTransaccionToCollectionIfMissing<Type extends Pick<IPagoTransaccion, 'id'>>(
    pagoTransaccionCollection: Type[],
    ...pagoTransaccionsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const pagoTransaccions: Type[] = pagoTransaccionsToCheck.filter(
      pagoTransaccionItem => pagoTransaccionItem !== null && pagoTransaccionItem !== undefined,
    );
    if (pagoTransaccions.length > 0) {
      const pagoTransaccionCollectionIdentifiers = pagoTransaccionCollection.map(pagoTransaccionItem =>
        this.getPagoTransaccionIdentifier(pagoTransaccionItem),
      );
      const pagoTransaccionsToAdd = pagoTransaccions.filter(pagoTransaccionItem => {
        const pagoTransaccionIdentifier = this.getPagoTransaccionIdentifier(pagoTransaccionItem);
        if (pagoTransaccionCollectionIdentifiers.includes(pagoTransaccionIdentifier)) {
          return false;
        }
        pagoTransaccionCollectionIdentifiers.push(pagoTransaccionIdentifier);
        return true;
      });
      return [...pagoTransaccionsToAdd, ...pagoTransaccionCollection];
    }
    return pagoTransaccionCollection;
  }

  protected convertValueFromClient<T extends IPagoTransaccion | NewPagoTransaccion | PartialUpdatePagoTransaccion>(
    pagoTransaccion: T,
  ): RestOf<T> {
    return {
      ...pagoTransaccion,
      fechaHoraPago: pagoTransaccion.fechaHoraPago?.toJSON() ?? null,
      fechaCreacion: pagoTransaccion.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: pagoTransaccion.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestPagoTransaccion): IPagoTransaccion {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestPagoTransaccion[]): IPagoTransaccion[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

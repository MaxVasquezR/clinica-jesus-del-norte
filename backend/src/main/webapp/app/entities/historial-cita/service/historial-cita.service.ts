import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IHistorialCita, NewHistorialCita } from '../historial-cita.model';

export type PartialUpdateHistorialCita = Partial<IHistorialCita> & Pick<IHistorialCita, 'id'>;

type RestOf<T extends IHistorialCita | NewHistorialCita> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestHistorialCita = RestOf<IHistorialCita>;

export type NewRestHistorialCita = RestOf<NewHistorialCita>;

export type PartialUpdateRestHistorialCita = RestOf<PartialUpdateHistorialCita>;

@Service()
export class HistorialCitasService {
  readonly historialCitasParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly historialCitasResource = httpResource<RestHistorialCita[]>(() => {
    const params = this.historialCitasParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of historialCita that have been fetched. It is updated when the historialCitasResource emits a new value.
   * In case of error while fetching the historialCitas, the signal is set to an empty array.
   */
  readonly historialCitas = computed(() =>
    (this.historialCitasResource.hasValue() ? this.historialCitasResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/historial-citas`;

  protected convertValueFromServer(restHistorialCita: RestHistorialCita): IHistorialCita {
    return {
      ...restHistorialCita,
      fechaCreacion: restHistorialCita.fechaCreacion ? dayjs(restHistorialCita.fechaCreacion) : undefined,
      fechaActualizacion: restHistorialCita.fechaActualizacion ? dayjs(restHistorialCita.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class HistorialCitaService extends HistorialCitasService {
  protected readonly http = inject(HttpClient);

  create(historialCita: NewHistorialCita): Observable<IHistorialCita> {
    const copy = this.convertValueFromClient(historialCita);
    return this.http.post<RestHistorialCita>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(historialCita: IHistorialCita): Observable<IHistorialCita> {
    const copy = this.convertValueFromClient(historialCita);
    return this.http
      .put<RestHistorialCita>(`${this.resourceUrl}/${encodeURIComponent(this.getHistorialCitaIdentifier(historialCita))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(historialCita: PartialUpdateHistorialCita): Observable<IHistorialCita> {
    const copy = this.convertValueFromClient(historialCita);
    return this.http
      .patch<RestHistorialCita>(`${this.resourceUrl}/${encodeURIComponent(this.getHistorialCitaIdentifier(historialCita))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IHistorialCita> {
    return this.http
      .get<RestHistorialCita>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IHistorialCita[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestHistorialCita[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getHistorialCitaIdentifier(historialCita: Pick<IHistorialCita, 'id'>): number {
    return historialCita.id;
  }

  compareHistorialCita(o1: Pick<IHistorialCita, 'id'> | null, o2: Pick<IHistorialCita, 'id'> | null): boolean {
    return o1 && o2 ? this.getHistorialCitaIdentifier(o1) === this.getHistorialCitaIdentifier(o2) : o1 === o2;
  }

  addHistorialCitaToCollectionIfMissing<Type extends Pick<IHistorialCita, 'id'>>(
    historialCitaCollection: Type[],
    ...historialCitasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const historialCitas: Type[] = historialCitasToCheck.filter(
      historialCitaItem => historialCitaItem !== null && historialCitaItem !== undefined,
    );
    if (historialCitas.length > 0) {
      const historialCitaCollectionIdentifiers = historialCitaCollection.map(historialCitaItem =>
        this.getHistorialCitaIdentifier(historialCitaItem),
      );
      const historialCitasToAdd = historialCitas.filter(historialCitaItem => {
        const historialCitaIdentifier = this.getHistorialCitaIdentifier(historialCitaItem);
        if (historialCitaCollectionIdentifiers.includes(historialCitaIdentifier)) {
          return false;
        }
        historialCitaCollectionIdentifiers.push(historialCitaIdentifier);
        return true;
      });
      return [...historialCitasToAdd, ...historialCitaCollection];
    }
    return historialCitaCollection;
  }

  protected convertValueFromClient<T extends IHistorialCita | NewHistorialCita | PartialUpdateHistorialCita>(historialCita: T): RestOf<T> {
    return {
      ...historialCita,
      fechaCreacion: historialCita.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: historialCita.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestHistorialCita): IHistorialCita {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestHistorialCita[]): IHistorialCita[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { ICitaMedica, NewCitaMedica } from '../cita-medica.model';

export type PartialUpdateCitaMedica = Partial<ICitaMedica> & Pick<ICitaMedica, 'id'>;

type RestOf<T extends ICitaMedica | NewCitaMedica> = Omit<
  T,
  'fechaHoraCita' | 'fechaHoraLlegada' | 'fechaCreacion' | 'fechaActualizacion'
> & {
  fechaHoraCita?: string | null;
  fechaHoraLlegada?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestCitaMedica = RestOf<ICitaMedica>;

export type NewRestCitaMedica = RestOf<NewCitaMedica>;

export type PartialUpdateRestCitaMedica = RestOf<PartialUpdateCitaMedica>;

@Service()
export class CitaMedicasService {
  readonly citaMedicasParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly citaMedicasResource = httpResource<RestCitaMedica[]>(() => {
    const params = this.citaMedicasParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of citaMedica that have been fetched. It is updated when the citaMedicasResource emits a new value.
   * In case of error while fetching the citaMedicas, the signal is set to an empty array.
   */
  readonly citaMedicas = computed(() =>
    (this.citaMedicasResource.hasValue() ? this.citaMedicasResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/cita-medicas`;

  protected convertValueFromServer(restCitaMedica: RestCitaMedica): ICitaMedica {
    return {
      ...restCitaMedica,
      fechaHoraCita: restCitaMedica.fechaHoraCita ? dayjs(restCitaMedica.fechaHoraCita) : undefined,
      fechaHoraLlegada: restCitaMedica.fechaHoraLlegada ? dayjs(restCitaMedica.fechaHoraLlegada) : undefined,
      fechaCreacion: restCitaMedica.fechaCreacion ? dayjs(restCitaMedica.fechaCreacion) : undefined,
      fechaActualizacion: restCitaMedica.fechaActualizacion ? dayjs(restCitaMedica.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class CitaMedicaService extends CitaMedicasService {
  protected readonly http = inject(HttpClient);

  create(citaMedica: NewCitaMedica): Observable<ICitaMedica> {
    const copy = this.convertValueFromClient(citaMedica);
    return this.http.post<RestCitaMedica>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(citaMedica: ICitaMedica): Observable<ICitaMedica> {
    const copy = this.convertValueFromClient(citaMedica);
    return this.http
      .put<RestCitaMedica>(`${this.resourceUrl}/${encodeURIComponent(this.getCitaMedicaIdentifier(citaMedica))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(citaMedica: PartialUpdateCitaMedica): Observable<ICitaMedica> {
    const copy = this.convertValueFromClient(citaMedica);
    return this.http
      .patch<RestCitaMedica>(`${this.resourceUrl}/${encodeURIComponent(this.getCitaMedicaIdentifier(citaMedica))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<ICitaMedica> {
    return this.http
      .get<RestCitaMedica>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<ICitaMedica[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestCitaMedica[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getCitaMedicaIdentifier(citaMedica: Pick<ICitaMedica, 'id'>): number {
    return citaMedica.id;
  }

  compareCitaMedica(o1: Pick<ICitaMedica, 'id'> | null, o2: Pick<ICitaMedica, 'id'> | null): boolean {
    return o1 && o2 ? this.getCitaMedicaIdentifier(o1) === this.getCitaMedicaIdentifier(o2) : o1 === o2;
  }

  addCitaMedicaToCollectionIfMissing<Type extends Pick<ICitaMedica, 'id'>>(
    citaMedicaCollection: Type[],
    ...citaMedicasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const citaMedicas: Type[] = citaMedicasToCheck.filter(citaMedicaItem => citaMedicaItem !== null && citaMedicaItem !== undefined);
    if (citaMedicas.length > 0) {
      const citaMedicaCollectionIdentifiers = citaMedicaCollection.map(citaMedicaItem => this.getCitaMedicaIdentifier(citaMedicaItem));
      const citaMedicasToAdd = citaMedicas.filter(citaMedicaItem => {
        const citaMedicaIdentifier = this.getCitaMedicaIdentifier(citaMedicaItem);
        if (citaMedicaCollectionIdentifiers.includes(citaMedicaIdentifier)) {
          return false;
        }
        citaMedicaCollectionIdentifiers.push(citaMedicaIdentifier);
        return true;
      });
      return [...citaMedicasToAdd, ...citaMedicaCollection];
    }
    return citaMedicaCollection;
  }

  protected convertValueFromClient<T extends ICitaMedica | NewCitaMedica | PartialUpdateCitaMedica>(citaMedica: T): RestOf<T> {
    return {
      ...citaMedica,
      fechaHoraCita: citaMedica.fechaHoraCita?.toJSON() ?? null,
      fechaHoraLlegada: citaMedica.fechaHoraLlegada?.toJSON() ?? null,
      fechaCreacion: citaMedica.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: citaMedica.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestCitaMedica): ICitaMedica {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestCitaMedica[]): ICitaMedica[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IAtencionMedica, NewAtencionMedica } from '../atencion-medica.model';

export type PartialUpdateAtencionMedica = Partial<IAtencionMedica> & Pick<IAtencionMedica, 'id'>;

type RestOf<T extends IAtencionMedica | NewAtencionMedica> = Omit<
  T,
  'fechaHoraInicio' | 'fechaHoraFin' | 'fechaCreacion' | 'fechaActualizacion'
> & {
  fechaHoraInicio?: string | null;
  fechaHoraFin?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestAtencionMedica = RestOf<IAtencionMedica>;

export type NewRestAtencionMedica = RestOf<NewAtencionMedica>;

export type PartialUpdateRestAtencionMedica = RestOf<PartialUpdateAtencionMedica>;

@Service()
export class AtencionMedicasService {
  readonly atencionMedicasParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly atencionMedicasResource = httpResource<RestAtencionMedica[]>(() => {
    const params = this.atencionMedicasParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of atencionMedica that have been fetched. It is updated when the atencionMedicasResource emits a new value.
   * In case of error while fetching the atencionMedicas, the signal is set to an empty array.
   */
  readonly atencionMedicas = computed(() =>
    (this.atencionMedicasResource.hasValue() ? this.atencionMedicasResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/atencion-medicas`;

  protected convertValueFromServer(restAtencionMedica: RestAtencionMedica): IAtencionMedica {
    return {
      ...restAtencionMedica,
      fechaHoraInicio: restAtencionMedica.fechaHoraInicio ? dayjs(restAtencionMedica.fechaHoraInicio) : undefined,
      fechaHoraFin: restAtencionMedica.fechaHoraFin ? dayjs(restAtencionMedica.fechaHoraFin) : undefined,
      fechaCreacion: restAtencionMedica.fechaCreacion ? dayjs(restAtencionMedica.fechaCreacion) : undefined,
      fechaActualizacion: restAtencionMedica.fechaActualizacion ? dayjs(restAtencionMedica.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class AtencionMedicaService extends AtencionMedicasService {
  protected readonly http = inject(HttpClient);

  create(atencionMedica: NewAtencionMedica): Observable<IAtencionMedica> {
    const copy = this.convertValueFromClient(atencionMedica);
    return this.http.post<RestAtencionMedica>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(atencionMedica: IAtencionMedica): Observable<IAtencionMedica> {
    const copy = this.convertValueFromClient(atencionMedica);
    return this.http
      .put<RestAtencionMedica>(`${this.resourceUrl}/${encodeURIComponent(this.getAtencionMedicaIdentifier(atencionMedica))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(atencionMedica: PartialUpdateAtencionMedica): Observable<IAtencionMedica> {
    const copy = this.convertValueFromClient(atencionMedica);
    return this.http
      .patch<RestAtencionMedica>(`${this.resourceUrl}/${encodeURIComponent(this.getAtencionMedicaIdentifier(atencionMedica))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAtencionMedica> {
    return this.http
      .get<RestAtencionMedica>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAtencionMedica[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAtencionMedica[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAtencionMedicaIdentifier(atencionMedica: Pick<IAtencionMedica, 'id'>): number {
    return atencionMedica.id;
  }

  compareAtencionMedica(o1: Pick<IAtencionMedica, 'id'> | null, o2: Pick<IAtencionMedica, 'id'> | null): boolean {
    return o1 && o2 ? this.getAtencionMedicaIdentifier(o1) === this.getAtencionMedicaIdentifier(o2) : o1 === o2;
  }

  addAtencionMedicaToCollectionIfMissing<Type extends Pick<IAtencionMedica, 'id'>>(
    atencionMedicaCollection: Type[],
    ...atencionMedicasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const atencionMedicas: Type[] = atencionMedicasToCheck.filter(
      atencionMedicaItem => atencionMedicaItem !== null && atencionMedicaItem !== undefined,
    );
    if (atencionMedicas.length > 0) {
      const atencionMedicaCollectionIdentifiers = atencionMedicaCollection.map(atencionMedicaItem =>
        this.getAtencionMedicaIdentifier(atencionMedicaItem),
      );
      const atencionMedicasToAdd = atencionMedicas.filter(atencionMedicaItem => {
        const atencionMedicaIdentifier = this.getAtencionMedicaIdentifier(atencionMedicaItem);
        if (atencionMedicaCollectionIdentifiers.includes(atencionMedicaIdentifier)) {
          return false;
        }
        atencionMedicaCollectionIdentifiers.push(atencionMedicaIdentifier);
        return true;
      });
      return [...atencionMedicasToAdd, ...atencionMedicaCollection];
    }
    return atencionMedicaCollection;
  }

  protected convertValueFromClient<T extends IAtencionMedica | NewAtencionMedica | PartialUpdateAtencionMedica>(
    atencionMedica: T,
  ): RestOf<T> {
    return {
      ...atencionMedica,
      fechaHoraInicio: atencionMedica.fechaHoraInicio?.toJSON() ?? null,
      fechaHoraFin: atencionMedica.fechaHoraFin?.toJSON() ?? null,
      fechaCreacion: atencionMedica.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: atencionMedica.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAtencionMedica): IAtencionMedica {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAtencionMedica[]): IAtencionMedica[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

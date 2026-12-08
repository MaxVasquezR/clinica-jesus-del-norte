import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IEspecialidad, NewEspecialidad } from '../especialidad.model';

export type PartialUpdateEspecialidad = Partial<IEspecialidad> & Pick<IEspecialidad, 'id'>;

type RestOf<T extends IEspecialidad | NewEspecialidad> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestEspecialidad = RestOf<IEspecialidad>;

export type NewRestEspecialidad = RestOf<NewEspecialidad>;

export type PartialUpdateRestEspecialidad = RestOf<PartialUpdateEspecialidad>;

@Service()
export class EspecialidadsService {
  readonly especialidadsParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly especialidadsResource = httpResource<RestEspecialidad[]>(() => {
    const params = this.especialidadsParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of especialidad that have been fetched. It is updated when the especialidadsResource emits a new value.
   * In case of error while fetching the especialidads, the signal is set to an empty array.
   */
  readonly especialidads = computed(() =>
    (this.especialidadsResource.hasValue() ? this.especialidadsResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/especialidads`;

  protected convertValueFromServer(restEspecialidad: RestEspecialidad): IEspecialidad {
    return {
      ...restEspecialidad,
      fechaCreacion: restEspecialidad.fechaCreacion ? dayjs(restEspecialidad.fechaCreacion) : undefined,
      fechaActualizacion: restEspecialidad.fechaActualizacion ? dayjs(restEspecialidad.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class EspecialidadService extends EspecialidadsService {
  protected readonly http = inject(HttpClient);

  create(especialidad: NewEspecialidad): Observable<IEspecialidad> {
    const copy = this.convertValueFromClient(especialidad);
    return this.http.post<RestEspecialidad>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(especialidad: IEspecialidad): Observable<IEspecialidad> {
    const copy = this.convertValueFromClient(especialidad);
    return this.http
      .put<RestEspecialidad>(`${this.resourceUrl}/${encodeURIComponent(this.getEspecialidadIdentifier(especialidad))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(especialidad: PartialUpdateEspecialidad): Observable<IEspecialidad> {
    const copy = this.convertValueFromClient(especialidad);
    return this.http
      .patch<RestEspecialidad>(`${this.resourceUrl}/${encodeURIComponent(this.getEspecialidadIdentifier(especialidad))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IEspecialidad> {
    return this.http
      .get<RestEspecialidad>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IEspecialidad[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestEspecialidad[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getEspecialidadIdentifier(especialidad: Pick<IEspecialidad, 'id'>): number {
    return especialidad.id;
  }

  compareEspecialidad(o1: Pick<IEspecialidad, 'id'> | null, o2: Pick<IEspecialidad, 'id'> | null): boolean {
    return o1 && o2 ? this.getEspecialidadIdentifier(o1) === this.getEspecialidadIdentifier(o2) : o1 === o2;
  }

  addEspecialidadToCollectionIfMissing<Type extends Pick<IEspecialidad, 'id'>>(
    especialidadCollection: Type[],
    ...especialidadsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const especialidads: Type[] = especialidadsToCheck.filter(
      especialidadItem => especialidadItem !== null && especialidadItem !== undefined,
    );
    if (especialidads.length > 0) {
      const especialidadCollectionIdentifiers = especialidadCollection.map(especialidadItem =>
        this.getEspecialidadIdentifier(especialidadItem),
      );
      const especialidadsToAdd = especialidads.filter(especialidadItem => {
        const especialidadIdentifier = this.getEspecialidadIdentifier(especialidadItem);
        if (especialidadCollectionIdentifiers.includes(especialidadIdentifier)) {
          return false;
        }
        especialidadCollectionIdentifiers.push(especialidadIdentifier);
        return true;
      });
      return [...especialidadsToAdd, ...especialidadCollection];
    }
    return especialidadCollection;
  }

  protected convertValueFromClient<T extends IEspecialidad | NewEspecialidad | PartialUpdateEspecialidad>(especialidad: T): RestOf<T> {
    return {
      ...especialidad,
      fechaCreacion: especialidad.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: especialidad.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestEspecialidad): IEspecialidad {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestEspecialidad[]): IEspecialidad[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

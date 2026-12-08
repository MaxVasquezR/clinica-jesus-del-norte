import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IAtencionDiagnostico, NewAtencionDiagnostico } from '../atencion-diagnostico.model';

export type PartialUpdateAtencionDiagnostico = Partial<IAtencionDiagnostico> & Pick<IAtencionDiagnostico, 'id'>;

type RestOf<T extends IAtencionDiagnostico | NewAtencionDiagnostico> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestAtencionDiagnostico = RestOf<IAtencionDiagnostico>;

export type NewRestAtencionDiagnostico = RestOf<NewAtencionDiagnostico>;

export type PartialUpdateRestAtencionDiagnostico = RestOf<PartialUpdateAtencionDiagnostico>;

@Service()
export class AtencionDiagnosticosService {
  readonly atencionDiagnosticosParams = signal<
    Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined
  >(undefined);
  readonly atencionDiagnosticosResource = httpResource<RestAtencionDiagnostico[]>(() => {
    const params = this.atencionDiagnosticosParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of atencionDiagnostico that have been fetched. It is updated when the atencionDiagnosticosResource emits a new value.
   * In case of error while fetching the atencionDiagnosticos, the signal is set to an empty array.
   */
  readonly atencionDiagnosticos = computed(() =>
    (this.atencionDiagnosticosResource.hasValue() ? this.atencionDiagnosticosResource.value() : []).map(item =>
      this.convertValueFromServer(item),
    ),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/atencion-diagnosticos`;

  protected convertValueFromServer(restAtencionDiagnostico: RestAtencionDiagnostico): IAtencionDiagnostico {
    return {
      ...restAtencionDiagnostico,
      fechaCreacion: restAtencionDiagnostico.fechaCreacion ? dayjs(restAtencionDiagnostico.fechaCreacion) : undefined,
      fechaActualizacion: restAtencionDiagnostico.fechaActualizacion ? dayjs(restAtencionDiagnostico.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class AtencionDiagnosticoService extends AtencionDiagnosticosService {
  protected readonly http = inject(HttpClient);

  create(atencionDiagnostico: NewAtencionDiagnostico): Observable<IAtencionDiagnostico> {
    const copy = this.convertValueFromClient(atencionDiagnostico);
    return this.http.post<RestAtencionDiagnostico>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(atencionDiagnostico: IAtencionDiagnostico): Observable<IAtencionDiagnostico> {
    const copy = this.convertValueFromClient(atencionDiagnostico);
    return this.http
      .put<RestAtencionDiagnostico>(
        `${this.resourceUrl}/${encodeURIComponent(this.getAtencionDiagnosticoIdentifier(atencionDiagnostico))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(atencionDiagnostico: PartialUpdateAtencionDiagnostico): Observable<IAtencionDiagnostico> {
    const copy = this.convertValueFromClient(atencionDiagnostico);
    return this.http
      .patch<RestAtencionDiagnostico>(
        `${this.resourceUrl}/${encodeURIComponent(this.getAtencionDiagnosticoIdentifier(atencionDiagnostico))}`,
        copy,
      )
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IAtencionDiagnostico> {
    return this.http
      .get<RestAtencionDiagnostico>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IAtencionDiagnostico[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAtencionDiagnostico[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getAtencionDiagnosticoIdentifier(atencionDiagnostico: Pick<IAtencionDiagnostico, 'id'>): number {
    return atencionDiagnostico.id;
  }

  compareAtencionDiagnostico(o1: Pick<IAtencionDiagnostico, 'id'> | null, o2: Pick<IAtencionDiagnostico, 'id'> | null): boolean {
    return o1 && o2 ? this.getAtencionDiagnosticoIdentifier(o1) === this.getAtencionDiagnosticoIdentifier(o2) : o1 === o2;
  }

  addAtencionDiagnosticoToCollectionIfMissing<Type extends Pick<IAtencionDiagnostico, 'id'>>(
    atencionDiagnosticoCollection: Type[],
    ...atencionDiagnosticosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const atencionDiagnosticos: Type[] = atencionDiagnosticosToCheck.filter(
      atencionDiagnosticoItem => atencionDiagnosticoItem !== null && atencionDiagnosticoItem !== undefined,
    );
    if (atencionDiagnosticos.length > 0) {
      const atencionDiagnosticoCollectionIdentifiers = atencionDiagnosticoCollection.map(atencionDiagnosticoItem =>
        this.getAtencionDiagnosticoIdentifier(atencionDiagnosticoItem),
      );
      const atencionDiagnosticosToAdd = atencionDiagnosticos.filter(atencionDiagnosticoItem => {
        const atencionDiagnosticoIdentifier = this.getAtencionDiagnosticoIdentifier(atencionDiagnosticoItem);
        if (atencionDiagnosticoCollectionIdentifiers.includes(atencionDiagnosticoIdentifier)) {
          return false;
        }
        atencionDiagnosticoCollectionIdentifiers.push(atencionDiagnosticoIdentifier);
        return true;
      });
      return [...atencionDiagnosticosToAdd, ...atencionDiagnosticoCollection];
    }
    return atencionDiagnosticoCollection;
  }

  protected convertValueFromClient<T extends IAtencionDiagnostico | NewAtencionDiagnostico | PartialUpdateAtencionDiagnostico>(
    atencionDiagnostico: T,
  ): RestOf<T> {
    return {
      ...atencionDiagnostico,
      fechaCreacion: atencionDiagnostico.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: atencionDiagnostico.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestAtencionDiagnostico): IAtencionDiagnostico {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestAtencionDiagnostico[]): IAtencionDiagnostico[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

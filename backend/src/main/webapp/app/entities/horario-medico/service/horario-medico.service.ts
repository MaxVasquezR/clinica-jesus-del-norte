import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IHorarioMedico, NewHorarioMedico } from '../horario-medico.model';

export type PartialUpdateHorarioMedico = Partial<IHorarioMedico> & Pick<IHorarioMedico, 'id'>;

type RestOf<T extends IHorarioMedico | NewHorarioMedico> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestHorarioMedico = RestOf<IHorarioMedico>;

export type NewRestHorarioMedico = RestOf<NewHorarioMedico>;

export type PartialUpdateRestHorarioMedico = RestOf<PartialUpdateHorarioMedico>;

@Service()
export class HorarioMedicosService {
  readonly horarioMedicosParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly horarioMedicosResource = httpResource<RestHorarioMedico[]>(() => {
    const params = this.horarioMedicosParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of horarioMedico that have been fetched. It is updated when the horarioMedicosResource emits a new value.
   * In case of error while fetching the horarioMedicos, the signal is set to an empty array.
   */
  readonly horarioMedicos = computed(() =>
    (this.horarioMedicosResource.hasValue() ? this.horarioMedicosResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/horario-medicos`;

  protected convertValueFromServer(restHorarioMedico: RestHorarioMedico): IHorarioMedico {
    return {
      ...restHorarioMedico,
      fechaCreacion: restHorarioMedico.fechaCreacion ? dayjs(restHorarioMedico.fechaCreacion) : undefined,
      fechaActualizacion: restHorarioMedico.fechaActualizacion ? dayjs(restHorarioMedico.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class HorarioMedicoService extends HorarioMedicosService {
  protected readonly http = inject(HttpClient);

  create(horarioMedico: NewHorarioMedico): Observable<IHorarioMedico> {
    const copy = this.convertValueFromClient(horarioMedico);
    return this.http.post<RestHorarioMedico>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(horarioMedico: IHorarioMedico): Observable<IHorarioMedico> {
    const copy = this.convertValueFromClient(horarioMedico);
    return this.http
      .put<RestHorarioMedico>(`${this.resourceUrl}/${encodeURIComponent(this.getHorarioMedicoIdentifier(horarioMedico))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(horarioMedico: PartialUpdateHorarioMedico): Observable<IHorarioMedico> {
    const copy = this.convertValueFromClient(horarioMedico);
    return this.http
      .patch<RestHorarioMedico>(`${this.resourceUrl}/${encodeURIComponent(this.getHorarioMedicoIdentifier(horarioMedico))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IHorarioMedico> {
    return this.http
      .get<RestHorarioMedico>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IHorarioMedico[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestHorarioMedico[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getHorarioMedicoIdentifier(horarioMedico: Pick<IHorarioMedico, 'id'>): number {
    return horarioMedico.id;
  }

  compareHorarioMedico(o1: Pick<IHorarioMedico, 'id'> | null, o2: Pick<IHorarioMedico, 'id'> | null): boolean {
    return o1 && o2 ? this.getHorarioMedicoIdentifier(o1) === this.getHorarioMedicoIdentifier(o2) : o1 === o2;
  }

  addHorarioMedicoToCollectionIfMissing<Type extends Pick<IHorarioMedico, 'id'>>(
    horarioMedicoCollection: Type[],
    ...horarioMedicosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const horarioMedicos: Type[] = horarioMedicosToCheck.filter(
      horarioMedicoItem => horarioMedicoItem !== null && horarioMedicoItem !== undefined,
    );
    if (horarioMedicos.length > 0) {
      const horarioMedicoCollectionIdentifiers = horarioMedicoCollection.map(horarioMedicoItem =>
        this.getHorarioMedicoIdentifier(horarioMedicoItem),
      );
      const horarioMedicosToAdd = horarioMedicos.filter(horarioMedicoItem => {
        const horarioMedicoIdentifier = this.getHorarioMedicoIdentifier(horarioMedicoItem);
        if (horarioMedicoCollectionIdentifiers.includes(horarioMedicoIdentifier)) {
          return false;
        }
        horarioMedicoCollectionIdentifiers.push(horarioMedicoIdentifier);
        return true;
      });
      return [...horarioMedicosToAdd, ...horarioMedicoCollection];
    }
    return horarioMedicoCollection;
  }

  protected convertValueFromClient<T extends IHorarioMedico | NewHorarioMedico | PartialUpdateHorarioMedico>(horarioMedico: T): RestOf<T> {
    return {
      ...horarioMedico,
      fechaCreacion: horarioMedico.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: horarioMedico.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestHorarioMedico): IHorarioMedico {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestHorarioMedico[]): IHorarioMedico[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

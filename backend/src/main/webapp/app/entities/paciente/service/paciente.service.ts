import { HttpClient, HttpResponse, httpResource } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { serverApiUrl } from 'app/config';
import { createRequestOption } from 'app/core/request';
import { IPaciente, NewPaciente } from '../paciente.model';

export type PartialUpdatePaciente = Partial<IPaciente> & Pick<IPaciente, 'id'>;

type RestOf<T extends IPaciente | NewPaciente> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestPaciente = RestOf<IPaciente>;

export type NewRestPaciente = RestOf<NewPaciente>;

export type PartialUpdateRestPaciente = RestOf<PartialUpdatePaciente>;

@Service()
export class PacientesService {
  readonly pacientesParams = signal<Record<string, string | number | boolean | readonly (string | number | boolean)[]> | undefined>(
    undefined,
  );
  readonly pacientesResource = httpResource<RestPaciente[]>(() => {
    const params = this.pacientesParams();
    if (!params) {
      return undefined;
    }
    return { url: this.resourceUrl, params };
  });
  /**
   * This signal holds the list of paciente that have been fetched. It is updated when the pacientesResource emits a new value.
   * In case of error while fetching the pacientes, the signal is set to an empty array.
   */
  readonly pacientes = computed(() =>
    (this.pacientesResource.hasValue() ? this.pacientesResource.value() : []).map(item => this.convertValueFromServer(item)),
  );
  protected readonly resourceUrl = `${serverApiUrl}api/admin/pacientes`;

  protected convertValueFromServer(restPaciente: RestPaciente): IPaciente {
    return {
      ...restPaciente,
      fechaCreacion: restPaciente.fechaCreacion ? dayjs(restPaciente.fechaCreacion) : undefined,
      fechaActualizacion: restPaciente.fechaActualizacion ? dayjs(restPaciente.fechaActualizacion) : undefined,
    };
  }
}

@Service()
export class PacienteService extends PacientesService {
  protected readonly http = inject(HttpClient);

  create(paciente: NewPaciente): Observable<IPaciente> {
    const copy = this.convertValueFromClient(paciente);
    return this.http.post<RestPaciente>(this.resourceUrl, copy).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(paciente: IPaciente): Observable<IPaciente> {
    const copy = this.convertValueFromClient(paciente);
    return this.http
      .put<RestPaciente>(`${this.resourceUrl}/${encodeURIComponent(this.getPacienteIdentifier(paciente))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(paciente: PartialUpdatePaciente): Observable<IPaciente> {
    const copy = this.convertValueFromClient(paciente);
    return this.http
      .patch<RestPaciente>(`${this.resourceUrl}/${encodeURIComponent(this.getPacienteIdentifier(paciente))}`, copy)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<IPaciente> {
    return this.http
      .get<RestPaciente>(`${this.resourceUrl}/${encodeURIComponent(id)}`)
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<HttpResponse<IPaciente[]>> {
    const options = createRequestOption(req);
    return this.http
      .get<RestPaciente[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => res.clone({ body: this.convertResponseArrayFromServer(res.body!) })));
  }

  delete(id: number): Observable<undefined> {
    return this.http.delete<undefined>(`${this.resourceUrl}/${encodeURIComponent(id)}`);
  }

  getPacienteIdentifier(paciente: Pick<IPaciente, 'id'>): number {
    return paciente.id;
  }

  comparePaciente(o1: Pick<IPaciente, 'id'> | null, o2: Pick<IPaciente, 'id'> | null): boolean {
    return o1 && o2 ? this.getPacienteIdentifier(o1) === this.getPacienteIdentifier(o2) : o1 === o2;
  }

  addPacienteToCollectionIfMissing<Type extends Pick<IPaciente, 'id'>>(
    pacienteCollection: Type[],
    ...pacientesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const pacientes: Type[] = pacientesToCheck.filter(pacienteItem => pacienteItem !== null && pacienteItem !== undefined);
    if (pacientes.length > 0) {
      const pacienteCollectionIdentifiers = pacienteCollection.map(pacienteItem => this.getPacienteIdentifier(pacienteItem));
      const pacientesToAdd = pacientes.filter(pacienteItem => {
        const pacienteIdentifier = this.getPacienteIdentifier(pacienteItem);
        if (pacienteCollectionIdentifiers.includes(pacienteIdentifier)) {
          return false;
        }
        pacienteCollectionIdentifiers.push(pacienteIdentifier);
        return true;
      });
      return [...pacientesToAdd, ...pacienteCollection];
    }
    return pacienteCollection;
  }

  protected convertValueFromClient<T extends IPaciente | NewPaciente | PartialUpdatePaciente>(paciente: T): RestOf<T> {
    return {
      ...paciente,
      fechaCreacion: paciente.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: paciente.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertResponseFromServer(res: RestPaciente): IPaciente {
    return this.convertValueFromServer(res);
  }

  protected convertResponseArrayFromServer(res: RestPaciente[]): IPaciente[] {
    return res.map(item => this.convertValueFromServer(item));
  }
}

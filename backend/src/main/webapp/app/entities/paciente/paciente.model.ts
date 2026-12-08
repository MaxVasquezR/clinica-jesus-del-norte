import dayjs from 'dayjs/esm';

import { IAseguradora } from 'app/entities/aseguradora/aseguradora.model';
import { IPersona } from 'app/entities/persona/persona.model';

export interface IPaciente {
  id: number;
  codigoPaciente?: string | null;
  numeroPoliza?: string | null;
  alergias?: string | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  persona?: Pick<IPersona, 'id' | 'numeroDocumento'> | null;
  aseguradora?: Pick<IAseguradora, 'id' | 'nombre'> | null;
}

export type NewPaciente = Omit<IPaciente, 'id'> & { id: null };

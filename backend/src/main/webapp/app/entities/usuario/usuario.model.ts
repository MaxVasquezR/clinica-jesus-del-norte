import dayjs from 'dayjs/esm';

import { IPersona } from 'app/entities/persona/persona.model';
import { IRol } from 'app/entities/rol/rol.model';

export interface IUsuario {
  id: number;
  username?: string | null;
  contrasenaHash?: string | null;
  activo?: boolean | null;
  intentosFallidos?: number | null;
  bloqueadoHasta?: dayjs.Dayjs | null;
  ultimoAcceso?: dayjs.Dayjs | null;
  refreshTokenHash?: string | null;
  refreshTokenExpira?: dayjs.Dayjs | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  persona?: Pick<IPersona, 'id' | 'numeroDocumento'> | null;
  rol?: Pick<IRol, 'id' | 'nombre'> | null;
}

export type NewUsuario = Omit<IUsuario, 'id'> & { id: null };

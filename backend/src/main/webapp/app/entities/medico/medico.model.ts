import dayjs from 'dayjs/esm';

import { IPersona } from 'app/entities/persona/persona.model';

export interface IMedico {
  id: number;
  codigoColegiatura?: string | null;
  rne?: string | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  persona?: Pick<IPersona, 'id' | 'numeroDocumento'> | null;
}

export type NewMedico = Omit<IMedico, 'id'> & { id: null };

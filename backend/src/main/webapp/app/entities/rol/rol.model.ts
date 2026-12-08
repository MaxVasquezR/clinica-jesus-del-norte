import dayjs from 'dayjs/esm';

import { TipoRol } from 'app/entities/enumerations/tipo-rol.model';

export interface IRol {
  id: number;
  nombre?: keyof typeof TipoRol | null;
  descripcion?: string | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
}

export type NewRol = Omit<IRol, 'id'> & { id: null };

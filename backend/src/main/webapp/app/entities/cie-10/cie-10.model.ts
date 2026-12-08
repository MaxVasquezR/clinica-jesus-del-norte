import dayjs from 'dayjs/esm';

export interface ICie10 {
  id: number;
  codigo?: string | null;
  descripcion?: string | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
}

export type NewCie10 = Omit<ICie10, 'id'> & { id: null };

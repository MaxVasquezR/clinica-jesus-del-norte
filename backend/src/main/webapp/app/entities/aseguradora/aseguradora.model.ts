import dayjs from 'dayjs/esm';

export interface IAseguradora {
  id: number;
  nombre?: string | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
}

export type NewAseguradora = Omit<IAseguradora, 'id'> & { id: null };

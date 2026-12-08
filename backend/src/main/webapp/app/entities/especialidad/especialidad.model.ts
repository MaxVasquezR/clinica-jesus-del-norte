import dayjs from 'dayjs/esm';

export interface IEspecialidad {
  id: number;
  nombre?: string | null;
  descripcion?: string | null;
  precioBase?: number | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
}

export type NewEspecialidad = Omit<IEspecialidad, 'id'> & { id: null };

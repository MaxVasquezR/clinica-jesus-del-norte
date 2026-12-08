import dayjs from 'dayjs/esm';

import { IAtencionMedica } from 'app/entities/atencion-medica/atencion-medica.model';

export interface IRecetaDetalle {
  id: number;
  medicamento?: string | null;
  dosis?: string | null;
  frecuencia?: string | null;
  duracionDias?: number | null;
  indicaciones?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  atencion?: Pick<IAtencionMedica, 'id'> | null;
}

export type NewRecetaDetalle = Omit<IRecetaDetalle, 'id'> & { id: null };

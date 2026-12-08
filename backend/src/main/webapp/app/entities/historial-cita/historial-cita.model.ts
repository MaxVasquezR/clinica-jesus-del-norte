import dayjs from 'dayjs/esm';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { EstadoCita } from 'app/entities/enumerations/estado-cita.model';

export interface IHistorialCita {
  id: number;
  estadoAnterior?: keyof typeof EstadoCita | null;
  estadoNuevo?: keyof typeof EstadoCita | null;
  observacion?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  cita?: Pick<ICitaMedica, 'id' | 'codigoCita'> | null;
}

export type NewHistorialCita = Omit<IHistorialCita, 'id'> & { id: null };

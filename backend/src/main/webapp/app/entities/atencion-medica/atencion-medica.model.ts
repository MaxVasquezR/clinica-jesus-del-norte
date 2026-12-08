import dayjs from 'dayjs/esm';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { EstadoAtencion } from 'app/entities/enumerations/estado-atencion.model';

export interface IAtencionMedica {
  id: number;
  fechaHoraInicio?: dayjs.Dayjs | null;
  fechaHoraFin?: dayjs.Dayjs | null;
  evolucion?: string | null;
  tratamiento?: string | null;
  estado?: keyof typeof EstadoAtencion | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  cita?: Pick<ICitaMedica, 'id' | 'codigoCita'> | null;
}

export type NewAtencionMedica = Omit<IAtencionMedica, 'id'> & { id: null };

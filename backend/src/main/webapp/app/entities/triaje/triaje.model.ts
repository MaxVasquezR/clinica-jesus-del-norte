import dayjs from 'dayjs/esm';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { PrioridadTriaje } from 'app/entities/enumerations/prioridad-triaje.model';

export interface ITriaje {
  id: number;
  fechaHoraTriaje?: dayjs.Dayjs | null;
  sintomas?: string | null;
  presionArterial?: string | null;
  frecuenciaCardiaca?: number | null;
  frecuenciaRespiratoria?: number | null;
  saturacionOxigeno?: number | null;
  temperatura?: number | null;
  pesoKg?: number | null;
  tallaCm?: number | null;
  prioridad?: keyof typeof PrioridadTriaje | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  cita?: Pick<ICitaMedica, 'id' | 'codigoCita'> | null;
}

export type NewTriaje = Omit<ITriaje, 'id'> & { id: null };

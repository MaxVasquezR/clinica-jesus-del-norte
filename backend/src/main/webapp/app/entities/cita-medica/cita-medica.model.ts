import dayjs from 'dayjs/esm';

import { EstadoCita } from 'app/entities/enumerations/estado-cita.model';
import { IEspecialidad } from 'app/entities/especialidad/especialidad.model';
import { IMedico } from 'app/entities/medico/medico.model';
import { IPaciente } from 'app/entities/paciente/paciente.model';

export interface ICitaMedica {
  id: number;
  codigoCita?: string | null;
  fechaHoraCita?: dayjs.Dayjs | null;
  motivoConsulta?: string | null;
  precioConsulta?: number | null;
  estado?: keyof typeof EstadoCita | null;
  fechaHoraLlegada?: dayjs.Dayjs | null;
  observacionCancelacion?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  paciente?: Pick<IPaciente, 'id' | 'codigoPaciente'> | null;
  medico?: Pick<IMedico, 'id' | 'codigoColegiatura'> | null;
  especialidad?: Pick<IEspecialidad, 'id' | 'nombre'> | null;
}

export type NewCitaMedica = Omit<ICitaMedica, 'id'> & { id: null };

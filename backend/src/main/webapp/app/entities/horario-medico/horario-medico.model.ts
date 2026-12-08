import dayjs from 'dayjs/esm';

import { DiaSemana } from 'app/entities/enumerations/dia-semana.model';
import { IMedico } from 'app/entities/medico/medico.model';

export interface IHorarioMedico {
  id: number;
  diaSemana?: keyof typeof DiaSemana | null;
  horaInicio?: string | null;
  horaFin?: string | null;
  duracionCitaMinutos?: number | null;
  consultorio?: string | null;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  medico?: Pick<IMedico, 'id' | 'codigoColegiatura'> | null;
}

export type NewHorarioMedico = Omit<IHorarioMedico, 'id'> & { id: null };

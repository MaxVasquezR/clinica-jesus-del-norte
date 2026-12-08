import dayjs from 'dayjs/esm';

import { IEspecialidad } from 'app/entities/especialidad/especialidad.model';
import { IMedico } from 'app/entities/medico/medico.model';

export interface IMedicoEspecialidad {
  id: number;
  activo?: boolean | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  medico?: Pick<IMedico, 'id' | 'codigoColegiatura'> | null;
  especialidad?: Pick<IEspecialidad, 'id' | 'nombre'> | null;
}

export type NewMedicoEspecialidad = Omit<IMedicoEspecialidad, 'id'> & { id: null };

import dayjs from 'dayjs/esm';

import { Sexo } from 'app/entities/enumerations/sexo.model';
import { TipoDocumento } from 'app/entities/enumerations/tipo-documento.model';

export interface IPersona {
  id: number;
  tipoDocumento?: keyof typeof TipoDocumento | null;
  numeroDocumento?: string | null;
  nombres?: string | null;
  apellidos?: string | null;
  fechaNacimiento?: dayjs.Dayjs | null;
  sexo?: keyof typeof Sexo | null;
  telefono?: string | null;
  email?: string | null;
  direccion?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
}

export type NewPersona = Omit<IPersona, 'id'> & { id: null };

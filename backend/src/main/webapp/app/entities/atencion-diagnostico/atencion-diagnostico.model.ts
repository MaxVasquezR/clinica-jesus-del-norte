import dayjs from 'dayjs/esm';

import { IAtencionMedica } from 'app/entities/atencion-medica/atencion-medica.model';
import { ICie10 } from 'app/entities/cie-10/cie-10.model';

export interface IAtencionDiagnostico {
  id: number;
  principal?: boolean | null;
  observacion?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  cie10?: Pick<ICie10, 'id' | 'codigo'> | null;
  atencion?: Pick<IAtencionMedica, 'id'> | null;
}

export type NewAtencionDiagnostico = Omit<IAtencionDiagnostico, 'id'> & { id: null };

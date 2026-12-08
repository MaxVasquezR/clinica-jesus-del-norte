import dayjs from 'dayjs/esm';

import { IAtencionDiagnostico, NewAtencionDiagnostico } from './atencion-diagnostico.model';

export const sampleWithRequiredData: IAtencionDiagnostico = {
  id: 4268,
  principal: false,
  fechaCreacion: dayjs('2023-12-06T16:19'),
  usuarioCreacion: 'against confound unsteady',
};

export const sampleWithPartialData: IAtencionDiagnostico = {
  id: 3968,
  principal: true,
  fechaCreacion: dayjs('2023-12-06T05:06'),
  usuarioCreacion: 'aw',
};

export const sampleWithFullData: IAtencionDiagnostico = {
  id: 15642,
  principal: true,
  observacion: 'blah surge who',
  fechaCreacion: dayjs('2023-12-05T22:59'),
  usuarioCreacion: 'how stained',
  fechaActualizacion: dayjs('2023-12-06T00:59'),
  usuarioActualizacion: 'psst overconfidently',
};

export const sampleWithNewData: NewAtencionDiagnostico = {
  principal: false,
  fechaCreacion: dayjs('2023-12-06T08:29'),
  usuarioCreacion: 'critical conceal',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

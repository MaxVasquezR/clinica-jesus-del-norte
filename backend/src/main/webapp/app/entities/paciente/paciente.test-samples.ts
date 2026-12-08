import dayjs from 'dayjs/esm';

import { IPaciente, NewPaciente } from './paciente.model';

export const sampleWithRequiredData: IPaciente = {
  id: 25438,
  codigoPaciente: 'PAC-2360-1963',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T16:51'),
  usuarioCreacion: 'with',
};

export const sampleWithPartialData: IPaciente = {
  id: 15034,
  codigoPaciente: 'PAC-5664-1009',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T14:01'),
  usuarioCreacion: 'spiteful incidentally',
};

export const sampleWithFullData: IPaciente = {
  id: 160,
  codigoPaciente: 'PAC-7254-3660',
  numeroPoliza: 'whose',
  alergias: 'reflecting',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T03:06'),
  usuarioCreacion: 'anti',
  fechaActualizacion: dayjs('2023-12-06T10:15'),
  usuarioActualizacion: 'best-seller both how',
};

export const sampleWithNewData: NewPaciente = {
  codigoPaciente: 'PAC-8834-2381',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T03:21'),
  usuarioCreacion: 'illiterate boring',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

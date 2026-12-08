import dayjs from 'dayjs/esm';

import { ICitaMedica, NewCitaMedica } from './cita-medica.model';

export const sampleWithRequiredData: ICitaMedica = {
  id: 22435,
  codigoCita: 'CJN-4558-5767',
  fechaHoraCita: dayjs('2023-12-06T07:06'),
  precioConsulta: 90638.31,
  estado: 'SOLICITADA',
  fechaCreacion: dayjs('2023-12-06T12:24'),
  usuarioCreacion: 'anti',
};

export const sampleWithPartialData: ICitaMedica = {
  id: 24143,
  codigoCita: 'CJN-8985-2191',
  fechaHoraCita: dayjs('2023-12-06T12:48'),
  precioConsulta: 62036.69,
  estado: 'CONFIRMADA',
  fechaCreacion: dayjs('2023-12-06T01:15'),
  usuarioCreacion: 'unique',
};

export const sampleWithFullData: ICitaMedica = {
  id: 21314,
  codigoCita: 'CJN-3773-7019',
  fechaHoraCita: dayjs('2023-12-06T19:38'),
  motivoConsulta: 'terribly',
  precioConsulta: 52824.95,
  estado: 'FINALIZADA',
  fechaHoraLlegada: dayjs('2023-12-05T22:45'),
  observacionCancelacion: 'swiftly messy',
  fechaCreacion: dayjs('2023-12-06T02:08'),
  usuarioCreacion: 'other mmm',
  fechaActualizacion: dayjs('2023-12-06T12:34'),
  usuarioActualizacion: 'gee',
};

export const sampleWithNewData: NewCitaMedica = {
  codigoCita: 'CJN-3910-1944',
  fechaHoraCita: dayjs('2023-12-06T21:40'),
  precioConsulta: 29385.18,
  estado: 'EN_ATENCION',
  fechaCreacion: dayjs('2023-12-06T12:03'),
  usuarioCreacion: 'beside behind',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

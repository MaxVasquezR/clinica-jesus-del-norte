import dayjs from 'dayjs/esm';

import { IHistorialCita, NewHistorialCita } from './historial-cita.model';

export const sampleWithRequiredData: IHistorialCita = {
  id: 11421,
  estadoNuevo: 'EN_TRIAJE',
  fechaCreacion: dayjs('2023-12-06T07:55'),
  usuarioCreacion: 'adjudge fully',
};

export const sampleWithPartialData: IHistorialCita = {
  id: 15436,
  estadoNuevo: 'FINALIZADA',
  fechaCreacion: dayjs('2023-12-06T17:32'),
  usuarioCreacion: 'sailor instantly worthwhile',
};

export const sampleWithFullData: IHistorialCita = {
  id: 3154,
  estadoAnterior: 'NO_ASISTIO',
  estadoNuevo: 'NO_ASISTIO',
  observacion: 'glider',
  fechaCreacion: dayjs('2023-12-06T16:31'),
  usuarioCreacion: 'rarely',
  fechaActualizacion: dayjs('2023-12-06T05:22'),
  usuarioActualizacion: 'forenenst experience that',
};

export const sampleWithNewData: NewHistorialCita = {
  estadoNuevo: 'SOLICITADA',
  fechaCreacion: dayjs('2023-12-05T22:13'),
  usuarioCreacion: 'gah',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

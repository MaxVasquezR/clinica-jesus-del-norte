import dayjs from 'dayjs/esm';

import { ITriaje, NewTriaje } from './triaje.model';

export const sampleWithRequiredData: ITriaje = {
  id: 14588,
  fechaHoraTriaje: dayjs('2023-12-06T00:41'),
  prioridad: 'BAJA',
  fechaCreacion: dayjs('2023-12-06T15:25'),
  usuarioCreacion: 'whale',
};

export const sampleWithPartialData: ITriaje = {
  id: 25995,
  fechaHoraTriaje: dayjs('2023-12-06T11:18'),
  presionArterial: '784/339',
  frecuenciaRespiratoria: 22,
  saturacionOxigeno: 2,
  pesoKg: 294.11,
  tallaCm: 122.53,
  prioridad: 'CRITICA',
  fechaCreacion: dayjs('2023-12-05T22:54'),
  usuarioCreacion: 'until soybean',
  fechaActualizacion: dayjs('2023-12-06T01:46'),
  usuarioActualizacion: 'than',
};

export const sampleWithFullData: ITriaje = {
  id: 28247,
  fechaHoraTriaje: dayjs('2023-12-06T16:17'),
  sintomas: 'heartbeat',
  presionArterial: '93/92',
  frecuenciaCardiaca: 239,
  frecuenciaRespiratoria: 47,
  saturacionOxigeno: 42,
  temperatura: 32.36,
  pesoKg: 3.16,
  tallaCm: 106.44,
  prioridad: 'ALTA',
  fechaCreacion: dayjs('2023-12-06T07:39'),
  usuarioCreacion: 'hammock',
  fechaActualizacion: dayjs('2023-12-06T05:36'),
  usuarioActualizacion: 'tight quarrelsomely window',
};

export const sampleWithNewData: NewTriaje = {
  fechaHoraTriaje: dayjs('2023-12-06T12:40'),
  prioridad: 'CRITICA',
  fechaCreacion: dayjs('2023-12-06T21:44'),
  usuarioCreacion: 'goodwill buttery ornate',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

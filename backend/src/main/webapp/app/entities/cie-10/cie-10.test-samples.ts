import dayjs from 'dayjs/esm';

import { ICie10, NewCie10 } from './cie-10.model';

export const sampleWithRequiredData: ICie10 = {
  id: 30509,
  codigo: 'B62',
  descripcion: 'tinted pessimistic',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T18:41'),
  usuarioCreacion: 'victoriously fess meanwhile',
};

export const sampleWithPartialData: ICie10 = {
  id: 24778,
  codigo: 'V72',
  descripcion: 'worriedly',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T06:13'),
  usuarioCreacion: 'categorise rebel satirize',
  fechaActualizacion: dayjs('2023-12-06T20:21'),
};

export const sampleWithFullData: ICie10 = {
  id: 14860,
  codigo: 'C76',
  descripcion: 'entwine dredger',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T06:36'),
  usuarioCreacion: 'ew',
  fechaActualizacion: dayjs('2023-12-06T08:27'),
  usuarioActualizacion: 'foolhardy save elliptical',
};

export const sampleWithNewData: NewCie10 = {
  codigo: 'M11',
  descripcion: 'plus nor whenever',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T02:40'),
  usuarioCreacion: 'which near',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

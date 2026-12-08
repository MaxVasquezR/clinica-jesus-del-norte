import dayjs from 'dayjs/esm';

import { IAseguradora, NewAseguradora } from './aseguradora.model';

export const sampleWithRequiredData: IAseguradora = {
  id: 18251,
  nombre: 'noon pfft',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T03:49'),
  usuarioCreacion: 'and toward',
};

export const sampleWithPartialData: IAseguradora = {
  id: 14295,
  nombre: 'pro',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T16:59'),
  usuarioCreacion: 'alive',
  usuarioActualizacion: 'pish mmm',
};

export const sampleWithFullData: IAseguradora = {
  id: 30399,
  nombre: 'correctly cruelly custom',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T04:49'),
  usuarioCreacion: 'light',
  fechaActualizacion: dayjs('2023-12-06T07:53'),
  usuarioActualizacion: 'electronics oil',
};

export const sampleWithNewData: NewAseguradora = {
  nombre: 'ack',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T20:33'),
  usuarioCreacion: 'boldly',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

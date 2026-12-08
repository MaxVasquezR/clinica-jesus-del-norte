import dayjs from 'dayjs/esm';

import { IEspecialidad, NewEspecialidad } from './especialidad.model';

export const sampleWithRequiredData: IEspecialidad = {
  id: 10308,
  nombre: 'stormy unless milestone',
  precioBase: 37195.28,
  activo: false,
  fechaCreacion: dayjs('2023-12-06T03:05'),
  usuarioCreacion: 'nor via physically',
};

export const sampleWithPartialData: IEspecialidad = {
  id: 10893,
  nombre: 'ohX',
  descripcion: 'though',
  precioBase: 11503.33,
  activo: false,
  fechaCreacion: dayjs('2023-12-06T19:32'),
  usuarioCreacion: 'provided costume',
  fechaActualizacion: dayjs('2023-12-06T10:05'),
  usuarioActualizacion: 'failing rekindle',
};

export const sampleWithFullData: IEspecialidad = {
  id: 13127,
  nombre: 'that break',
  descripcion: 'openly incidentally',
  precioBase: 68024.37,
  activo: false,
  fechaCreacion: dayjs('2023-12-06T11:23'),
  usuarioCreacion: 'ew um',
  fechaActualizacion: dayjs('2023-12-06T08:39'),
  usuarioActualizacion: 'authorized',
};

export const sampleWithNewData: NewEspecialidad = {
  nombre: 'whereas cheerfully yowza',
  precioBase: 78586.14,
  activo: false,
  fechaCreacion: dayjs('2023-12-06T07:10'),
  usuarioCreacion: 'negligible in fat',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

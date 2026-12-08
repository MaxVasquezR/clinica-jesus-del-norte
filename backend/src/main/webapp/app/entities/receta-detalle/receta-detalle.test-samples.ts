import dayjs from 'dayjs/esm';

import { IRecetaDetalle, NewRecetaDetalle } from './receta-detalle.model';

export const sampleWithRequiredData: IRecetaDetalle = {
  id: 595,
  medicamento: 'shout',
  dosis: 'for disadvantage',
  frecuencia: 'neat which',
  duracionDias: 222,
  fechaCreacion: dayjs('2023-12-06T13:28'),
  usuarioCreacion: 'wriggler circulate ew',
};

export const sampleWithPartialData: IRecetaDetalle = {
  id: 18360,
  medicamento: 'pants optimistically but',
  dosis: 'topsail',
  frecuencia: 'busy gosh up',
  duracionDias: 64,
  indicaciones: 'times internationalize',
  fechaCreacion: dayjs('2023-12-06T11:17'),
  usuarioCreacion: 'candid calculus',
};

export const sampleWithFullData: IRecetaDetalle = {
  id: 15047,
  medicamento: 'generally',
  dosis: 'beautifully as concerning',
  frecuencia: 'however',
  duracionDias: 124,
  indicaciones: 'while pulp above',
  fechaCreacion: dayjs('2023-12-06T21:40'),
  usuarioCreacion: 'anti eulogise seemingly',
  fechaActualizacion: dayjs('2023-12-06T14:10'),
  usuarioActualizacion: 'lotion lifestyle popularize',
};

export const sampleWithNewData: NewRecetaDetalle = {
  medicamento: 'cannon',
  dosis: 'certainly palate pish',
  frecuencia: 'after atrium urgently',
  duracionDias: 17,
  fechaCreacion: dayjs('2023-12-06T04:41'),
  usuarioCreacion: 'scornful',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

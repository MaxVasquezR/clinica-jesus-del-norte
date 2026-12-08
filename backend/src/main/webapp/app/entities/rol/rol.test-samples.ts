import dayjs from 'dayjs/esm';

import { IRol, NewRol } from './rol.model';

export const sampleWithRequiredData: IRol = {
  id: 27420,
  nombre: 'MEDICO',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T12:36'),
  usuarioCreacion: 'fussy rapid',
};

export const sampleWithPartialData: IRol = {
  id: 18599,
  nombre: 'CAJERO',
  descripcion: 'unbearably',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T10:46'),
  usuarioCreacion: 'bid inspect',
  fechaActualizacion: dayjs('2023-12-06T19:39'),
  usuarioActualizacion: 'vast instead although',
};

export const sampleWithFullData: IRol = {
  id: 7094,
  nombre: 'ADMINISTRADOR',
  descripcion: 'section dilate',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T11:41'),
  usuarioCreacion: 'anenst nor',
  fechaActualizacion: dayjs('2023-12-06T08:21'),
  usuarioActualizacion: 'versus',
};

export const sampleWithNewData: NewRol = {
  nombre: 'ENFERMERA',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T14:24'),
  usuarioCreacion: 'drat blah',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

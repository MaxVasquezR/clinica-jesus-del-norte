import dayjs from 'dayjs/esm';

import { IMedico, NewMedico } from './medico.model';

export const sampleWithRequiredData: IMedico = {
  id: 25746,
  codigoColegiatura: 'dearly',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T18:32'),
  usuarioCreacion: 'phooey',
};

export const sampleWithPartialData: IMedico = {
  id: 21497,
  codigoColegiatura: 'huff regarding',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T08:57'),
  usuarioCreacion: 'growing',
  fechaActualizacion: dayjs('2023-12-06T05:31'),
};

export const sampleWithFullData: IMedico = {
  id: 30680,
  codigoColegiatura: 'concerning',
  rne: 'notarize consequently misprono',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T20:49'),
  usuarioCreacion: 'phew to fiercely',
  fechaActualizacion: dayjs('2023-12-06T11:40'),
  usuarioActualizacion: 'culture',
};

export const sampleWithNewData: NewMedico = {
  codigoColegiatura: 'sport kookily only',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T16:23'),
  usuarioCreacion: 'upon for',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

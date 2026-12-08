import dayjs from 'dayjs/esm';

import { IUsuario, NewUsuario } from './usuario.model';

export const sampleWithRequiredData: IUsuario = {
  id: 23732,
  username: 'though phew',
  contrasenaHash: 'selfishly deliberately dandelion',
  activo: true,
  intentosFallidos: 18426,
  fechaCreacion: dayjs('2023-12-06T10:21'),
  usuarioCreacion: 'joyous separately machine',
};

export const sampleWithPartialData: IUsuario = {
  id: 20508,
  username: 'reconstitute',
  contrasenaHash: 'extent grizzled',
  activo: false,
  intentosFallidos: 9388,
  ultimoAcceso: dayjs('2023-12-06T14:19'),
  refreshTokenExpira: dayjs('2023-12-06T02:20'),
  fechaCreacion: dayjs('2023-12-06T06:38'),
  usuarioCreacion: 'diligently',
  usuarioActualizacion: 'pish',
};

export const sampleWithFullData: IUsuario = {
  id: 32608,
  username: 'outlaw lest',
  contrasenaHash: 'nocturnal yum up',
  activo: true,
  intentosFallidos: 6186,
  bloqueadoHasta: dayjs('2023-12-06T14:23'),
  ultimoAcceso: dayjs('2023-12-06T06:15'),
  refreshTokenHash: 'ugh whereas customise',
  refreshTokenExpira: dayjs('2023-12-05T23:48'),
  fechaCreacion: dayjs('2023-12-06T04:53'),
  usuarioCreacion: 'radiant',
  fechaActualizacion: dayjs('2023-12-06T18:42'),
  usuarioActualizacion: 'than atop before',
};

export const sampleWithNewData: NewUsuario = {
  username: 'beside pish strait',
  contrasenaHash: 'programme electrify',
  activo: true,
  intentosFallidos: 12483,
  fechaCreacion: dayjs('2023-12-05T23:10'),
  usuarioCreacion: 'yowza',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

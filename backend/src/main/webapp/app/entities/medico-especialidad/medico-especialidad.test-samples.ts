import dayjs from 'dayjs/esm';

import { IMedicoEspecialidad, NewMedicoEspecialidad } from './medico-especialidad.model';

export const sampleWithRequiredData: IMedicoEspecialidad = {
  id: 10070,
  activo: false,
  fechaCreacion: dayjs('2023-12-06T17:47'),
  usuarioCreacion: 'for',
};

export const sampleWithPartialData: IMedicoEspecialidad = {
  id: 20403,
  activo: true,
  fechaCreacion: dayjs('2023-12-06T11:29'),
  usuarioCreacion: 'gadzooks',
};

export const sampleWithFullData: IMedicoEspecialidad = {
  id: 4850,
  activo: true,
  fechaCreacion: dayjs('2023-12-06T10:57'),
  usuarioCreacion: 'once gloomy',
  fechaActualizacion: dayjs('2023-12-06T11:11'),
  usuarioActualizacion: 'liquid',
};

export const sampleWithNewData: NewMedicoEspecialidad = {
  activo: true,
  fechaCreacion: dayjs('2023-12-06T01:15'),
  usuarioCreacion: 'embody switch grouper',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

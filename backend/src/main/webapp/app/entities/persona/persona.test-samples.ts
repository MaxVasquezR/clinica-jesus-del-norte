import dayjs from 'dayjs/esm';

import { IPersona, NewPersona } from './persona.model';

export const sampleWithRequiredData: IPersona = {
  id: 8057,
  tipoDocumento: 'DNI',
  numeroDocumento: 'hence',
  nombres: 'bowling morbidity',
  apellidos: 'offset',
  fechaCreacion: dayjs('2023-12-06T19:47'),
  usuarioCreacion: 'inquisitively although into',
};

export const sampleWithPartialData: IPersona = {
  id: 20052,
  tipoDocumento: 'CARNET_EXTRANJERIA',
  numeroDocumento: 'wearily restful',
  nombres: 'since justly',
  apellidos: 'availability wherever pfft',
  sexo: 'FEMENINO',
  telefono: '453233055',
  fechaCreacion: dayjs('2023-12-06T10:15'),
  usuarioCreacion: 'yowza',
  fechaActualizacion: dayjs('2023-12-06T17:09'),
  usuarioActualizacion: 'afraid',
};

export const sampleWithFullData: IPersona = {
  id: 13854,
  tipoDocumento: 'DNI',
  numeroDocumento: 'guilt within re',
  nombres: 'amidst',
  apellidos: 'lace',
  fechaNacimiento: dayjs('2023-12-06'),
  sexo: 'FEMENINO',
  telefono: '+74696519353272',
  email: '`M@]V`Ys.$~0sJl',
  direccion: 'whoever',
  fechaCreacion: dayjs('2023-12-06T18:47'),
  usuarioCreacion: 'fooey fidget contrast',
  fechaActualizacion: dayjs('2023-12-06T17:58'),
  usuarioActualizacion: 'why',
};

export const sampleWithNewData: NewPersona = {
  tipoDocumento: 'PASAPORTE',
  numeroDocumento: 'account',
  nombres: 'yahoo',
  apellidos: 'boo',
  fechaCreacion: dayjs('2023-12-06T10:23'),
  usuarioCreacion: 'usefully oh cautiously',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

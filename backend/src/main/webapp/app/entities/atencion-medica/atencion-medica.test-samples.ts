import dayjs from 'dayjs/esm';

import { IAtencionMedica, NewAtencionMedica } from './atencion-medica.model';

export const sampleWithRequiredData: IAtencionMedica = {
  id: 27987,
  fechaHoraInicio: dayjs('2023-12-06T10:05'),
  estado: 'EN_CURSO',
  fechaCreacion: dayjs('2023-12-06T00:13'),
  usuarioCreacion: 'ah',
};

export const sampleWithPartialData: IAtencionMedica = {
  id: 29456,
  fechaHoraInicio: dayjs('2023-12-06T18:52'),
  evolucion: 'quickly cinema modulo',
  tratamiento: 'yowza critical fooey',
  estado: 'EN_CURSO',
  fechaCreacion: dayjs('2023-12-06T04:22'),
  usuarioCreacion: 'utterly uh-huh',
  usuarioActualizacion: 'nimble',
};

export const sampleWithFullData: IAtencionMedica = {
  id: 14583,
  fechaHoraInicio: dayjs('2023-12-06T19:44'),
  fechaHoraFin: dayjs('2023-12-06T17:16'),
  evolucion: 'off beyond finally',
  tratamiento: 'yet',
  estado: 'EN_CURSO',
  fechaCreacion: dayjs('2023-12-06T02:26'),
  usuarioCreacion: 'horse carnival athwart',
  fechaActualizacion: dayjs('2023-12-06T13:46'),
  usuarioActualizacion: 'store duh',
};

export const sampleWithNewData: NewAtencionMedica = {
  fechaHoraInicio: dayjs('2023-12-06T20:42'),
  estado: 'COMPLETADA',
  fechaCreacion: dayjs('2023-12-06T18:40'),
  usuarioCreacion: 'alongside',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

import dayjs from 'dayjs/esm';

import { IHorarioMedico, NewHorarioMedico } from './horario-medico.model';

export const sampleWithRequiredData: IHorarioMedico = {
  id: 3939,
  diaSemana: 'VIERNES',
  horaInicio: '14:27',
  horaFin: '01:25',
  duracionCitaMinutos: 109,
  activo: true,
  fechaCreacion: dayjs('2023-12-06T05:32'),
  usuarioCreacion: 'known till',
};

export const sampleWithPartialData: IHorarioMedico = {
  id: 1600,
  diaSemana: 'VIERNES',
  horaInicio: '21:19',
  horaFin: '21:17',
  duracionCitaMinutos: 46,
  consultorio: 'finally huzzah ha',
  activo: false,
  fechaCreacion: dayjs('2023-12-06T07:53'),
  usuarioCreacion: 'wherever',
  fechaActualizacion: dayjs('2023-12-06T04:44'),
};

export const sampleWithFullData: IHorarioMedico = {
  id: 6921,
  diaSemana: 'MIERCOLES',
  horaInicio: '20:06',
  horaFin: '20:13',
  duracionCitaMinutos: 41,
  consultorio: 'minor where',
  activo: true,
  fechaCreacion: dayjs('2023-12-06T05:27'),
  usuarioCreacion: 'ridge only',
  fechaActualizacion: dayjs('2023-12-06T07:42'),
  usuarioActualizacion: 'usefully overreact',
};

export const sampleWithNewData: NewHorarioMedico = {
  diaSemana: 'SABADO',
  horaInicio: '22:32',
  horaFin: '03:03',
  duracionCitaMinutos: 61,
  activo: true,
  fechaCreacion: dayjs('2023-12-06T06:44'),
  usuarioCreacion: 'oh ack',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

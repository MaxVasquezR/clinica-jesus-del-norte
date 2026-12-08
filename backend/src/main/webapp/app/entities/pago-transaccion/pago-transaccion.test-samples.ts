import dayjs from 'dayjs/esm';

import { IPagoTransaccion, NewPagoTransaccion } from './pago-transaccion.model';

export const sampleWithRequiredData: IPagoTransaccion = {
  id: 28451,
  codigoTransaccion: 'TXN-16184229-91786',
  montoTotal: 17906.75,
  metodoPago: 'EFECTIVO',
  estadoPago: 'ANULADO',
  tipoComprobante: 'BOLETA',
  numeroComprobante: 'F427-725245',
  fechaHoraPago: dayjs('2023-12-06T00:34'),
  fechaCreacion: dayjs('2023-12-06T18:43'),
  usuarioCreacion: 'alongside neighboring safe',
};

export const sampleWithPartialData: IPagoTransaccion = {
  id: 26624,
  codigoTransaccion: 'TXN-68703860-99476',
  montoTotal: 3365.07,
  metodoPago: 'PLIN',
  estadoPago: 'REEMBOLSADO',
  numeroOperacion: 'and',
  tipoComprobante: 'FACTURA',
  numeroComprobante: 'F823-0941911',
  rucCliente: '15086152132',
  razonSocialCliente: 'gee familiar',
  fechaHoraPago: dayjs('2023-12-06T05:45'),
  fechaCreacion: dayjs('2023-12-06T05:58'),
  usuarioCreacion: 'meaningfully',
  fechaActualizacion: dayjs('2023-12-06T08:11'),
};

export const sampleWithFullData: IPagoTransaccion = {
  id: 3109,
  codigoTransaccion: 'TXN-35545705-13201',
  montoTotal: 58090.89,
  metodoPago: 'YAPE',
  estadoPago: 'ANULADO',
  numeroOperacion: 'whoa yowza drat',
  tipoComprobante: 'BOLETA',
  numeroComprobante: 'F572-226058',
  rucCliente: '10670047964',
  razonSocialCliente: 'who',
  motivoAnulacion: 'overburden midst',
  fechaHoraPago: dayjs('2023-12-06T01:55'),
  fechaCreacion: dayjs('2023-12-06T15:59'),
  usuarioCreacion: 'ouch',
  fechaActualizacion: dayjs('2023-12-06T17:19'),
  usuarioActualizacion: 'nervously issue inwardly',
};

export const sampleWithNewData: NewPagoTransaccion = {
  codigoTransaccion: 'TXN-32243730-81469',
  montoTotal: 63035.84,
  metodoPago: 'PLIN',
  estadoPago: 'PAGADO',
  tipoComprobante: 'BOLETA',
  numeroComprobante: 'B137-563681',
  fechaHoraPago: dayjs('2023-12-06T06:14'),
  fechaCreacion: dayjs('2023-12-06T11:03'),
  usuarioCreacion: 'whose fowl roadway',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

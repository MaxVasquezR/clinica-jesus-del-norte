import dayjs from 'dayjs/esm';

import { ICitaMedica } from 'app/entities/cita-medica/cita-medica.model';
import { EstadoPago } from 'app/entities/enumerations/estado-pago.model';
import { MetodoPago } from 'app/entities/enumerations/metodo-pago.model';
import { TipoComprobante } from 'app/entities/enumerations/tipo-comprobante.model';

export interface IPagoTransaccion {
  id: number;
  codigoTransaccion?: string | null;
  montoTotal?: number | null;
  metodoPago?: keyof typeof MetodoPago | null;
  estadoPago?: keyof typeof EstadoPago | null;
  numeroOperacion?: string | null;
  tipoComprobante?: keyof typeof TipoComprobante | null;
  numeroComprobante?: string | null;
  rucCliente?: string | null;
  razonSocialCliente?: string | null;
  motivoAnulacion?: string | null;
  fechaHoraPago?: dayjs.Dayjs | null;
  fechaCreacion?: dayjs.Dayjs | null;
  usuarioCreacion?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  usuarioActualizacion?: string | null;
  cita?: Pick<ICitaMedica, 'id' | 'codigoCita'> | null;
}

export type NewPagoTransaccion = Omit<IPagoTransaccion, 'id'> & { id: null };

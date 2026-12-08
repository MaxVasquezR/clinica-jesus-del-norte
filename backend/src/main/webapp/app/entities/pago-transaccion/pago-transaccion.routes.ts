import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import PagoTransaccionResolve from './route/pago-transaccion-routing-resolve.service';

const pagoTransaccionRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/pago-transaccion').then(m => m.PagoTransaccion),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/pago-transaccion-detail').then(m => m.PagoTransaccionDetail),
    resolve: {
      pagoTransaccion: PagoTransaccionResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/pago-transaccion-update').then(m => m.PagoTransaccionUpdate),
    resolve: {
      pagoTransaccion: PagoTransaccionResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/pago-transaccion-update').then(m => m.PagoTransaccionUpdate),
    resolve: {
      pagoTransaccion: PagoTransaccionResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default pagoTransaccionRoute;

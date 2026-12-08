import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import RecetaDetalleResolve from './route/receta-detalle-routing-resolve.service';

const recetaDetalleRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/receta-detalle').then(m => m.RecetaDetalle),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/receta-detalle-detail').then(m => m.RecetaDetalleDetail),
    resolve: {
      recetaDetalle: RecetaDetalleResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/receta-detalle-update').then(m => m.RecetaDetalleUpdate),
    resolve: {
      recetaDetalle: RecetaDetalleResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/receta-detalle-update').then(m => m.RecetaDetalleUpdate),
    resolve: {
      recetaDetalle: RecetaDetalleResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default recetaDetalleRoute;

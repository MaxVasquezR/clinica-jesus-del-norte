import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import AseguradoraResolve from './route/aseguradora-routing-resolve.service';

const aseguradoraRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/aseguradora').then(m => m.Aseguradora),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/aseguradora-detail').then(m => m.AseguradoraDetail),
    resolve: {
      aseguradora: AseguradoraResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/aseguradora-update').then(m => m.AseguradoraUpdate),
    resolve: {
      aseguradora: AseguradoraResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/aseguradora-update').then(m => m.AseguradoraUpdate),
    resolve: {
      aseguradora: AseguradoraResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default aseguradoraRoute;

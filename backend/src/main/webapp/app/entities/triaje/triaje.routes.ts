import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import TriajeResolve from './route/triaje-routing-resolve.service';

const triajeRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/triaje').then(m => m.Triaje),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/triaje-detail').then(m => m.TriajeDetail),
    resolve: {
      triaje: TriajeResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/triaje-update').then(m => m.TriajeUpdate),
    resolve: {
      triaje: TriajeResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/triaje-update').then(m => m.TriajeUpdate),
    resolve: {
      triaje: TriajeResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default triajeRoute;

import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import CitaMedicaResolve from './route/cita-medica-routing-resolve.service';

const citaMedicaRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/cita-medica').then(m => m.CitaMedica),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/cita-medica-detail').then(m => m.CitaMedicaDetail),
    resolve: {
      citaMedica: CitaMedicaResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/cita-medica-update').then(m => m.CitaMedicaUpdate),
    resolve: {
      citaMedica: CitaMedicaResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/cita-medica-update').then(m => m.CitaMedicaUpdate),
    resolve: {
      citaMedica: CitaMedicaResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default citaMedicaRoute;

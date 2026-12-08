import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import EspecialidadResolve from './route/especialidad-routing-resolve.service';

const especialidadRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/especialidad').then(m => m.Especialidad),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/especialidad-detail').then(m => m.EspecialidadDetail),
    resolve: {
      especialidad: EspecialidadResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/especialidad-update').then(m => m.EspecialidadUpdate),
    resolve: {
      especialidad: EspecialidadResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/especialidad-update').then(m => m.EspecialidadUpdate),
    resolve: {
      especialidad: EspecialidadResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default especialidadRoute;

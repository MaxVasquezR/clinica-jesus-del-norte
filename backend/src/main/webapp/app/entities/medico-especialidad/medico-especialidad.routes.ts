import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import MedicoEspecialidadResolve from './route/medico-especialidad-routing-resolve.service';

const medicoEspecialidadRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/medico-especialidad').then(m => m.MedicoEspecialidad),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/medico-especialidad-detail').then(m => m.MedicoEspecialidadDetail),
    resolve: {
      medicoEspecialidad: MedicoEspecialidadResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/medico-especialidad-update').then(m => m.MedicoEspecialidadUpdate),
    resolve: {
      medicoEspecialidad: MedicoEspecialidadResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/medico-especialidad-update').then(m => m.MedicoEspecialidadUpdate),
    resolve: {
      medicoEspecialidad: MedicoEspecialidadResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default medicoEspecialidadRoute;

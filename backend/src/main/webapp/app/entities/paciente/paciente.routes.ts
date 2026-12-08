import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import PacienteResolve from './route/paciente-routing-resolve.service';

const pacienteRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/paciente').then(m => m.Paciente),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/paciente-detail').then(m => m.PacienteDetail),
    resolve: {
      paciente: PacienteResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/paciente-update').then(m => m.PacienteUpdate),
    resolve: {
      paciente: PacienteResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/paciente-update').then(m => m.PacienteUpdate),
    resolve: {
      paciente: PacienteResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default pacienteRoute;

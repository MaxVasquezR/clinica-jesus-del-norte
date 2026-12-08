import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import HorarioMedicoResolve from './route/horario-medico-routing-resolve.service';

const horarioMedicoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/horario-medico').then(m => m.HorarioMedico),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/horario-medico-detail').then(m => m.HorarioMedicoDetail),
    resolve: {
      horarioMedico: HorarioMedicoResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/horario-medico-update').then(m => m.HorarioMedicoUpdate),
    resolve: {
      horarioMedico: HorarioMedicoResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/horario-medico-update').then(m => m.HorarioMedicoUpdate),
    resolve: {
      horarioMedico: HorarioMedicoResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default horarioMedicoRoute;

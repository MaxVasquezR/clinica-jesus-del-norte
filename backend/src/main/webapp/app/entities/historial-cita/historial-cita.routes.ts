import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import HistorialCitaResolve from './route/historial-cita-routing-resolve.service';

const historialCitaRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/historial-cita').then(m => m.HistorialCita),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/historial-cita-detail').then(m => m.HistorialCitaDetail),
    resolve: {
      historialCita: HistorialCitaResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/historial-cita-update').then(m => m.HistorialCitaUpdate),
    resolve: {
      historialCita: HistorialCitaResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/historial-cita-update').then(m => m.HistorialCitaUpdate),
    resolve: {
      historialCita: HistorialCitaResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default historialCitaRoute;

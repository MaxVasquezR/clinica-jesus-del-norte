import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import AtencionMedicaResolve from './route/atencion-medica-routing-resolve.service';

const atencionMedicaRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/atencion-medica').then(m => m.AtencionMedica),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/atencion-medica-detail').then(m => m.AtencionMedicaDetail),
    resolve: {
      atencionMedica: AtencionMedicaResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/atencion-medica-update').then(m => m.AtencionMedicaUpdate),
    resolve: {
      atencionMedica: AtencionMedicaResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/atencion-medica-update').then(m => m.AtencionMedicaUpdate),
    resolve: {
      atencionMedica: AtencionMedicaResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default atencionMedicaRoute;

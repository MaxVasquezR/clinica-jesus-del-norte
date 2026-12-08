import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import AtencionDiagnosticoResolve from './route/atencion-diagnostico-routing-resolve.service';

const atencionDiagnosticoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/atencion-diagnostico').then(m => m.AtencionDiagnostico),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/atencion-diagnostico-detail').then(m => m.AtencionDiagnosticoDetail),
    resolve: {
      atencionDiagnostico: AtencionDiagnosticoResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/atencion-diagnostico-update').then(m => m.AtencionDiagnosticoUpdate),
    resolve: {
      atencionDiagnostico: AtencionDiagnosticoResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/atencion-diagnostico-update').then(m => m.AtencionDiagnosticoUpdate),
    resolve: {
      atencionDiagnostico: AtencionDiagnosticoResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default atencionDiagnosticoRoute;

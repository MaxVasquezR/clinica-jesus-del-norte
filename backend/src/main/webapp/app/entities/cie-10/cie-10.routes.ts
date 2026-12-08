import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import Cie10Resolve from './route/cie-10-routing-resolve.service';

const cie10Route: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/cie-10').then(m => m.Cie10),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/cie-10-detail').then(m => m.Cie10Detail),
    resolve: {
      cie10: Cie10Resolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/cie-10-update').then(m => m.Cie10Update),
    resolve: {
      cie10: Cie10Resolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/cie-10-update').then(m => m.Cie10Update),
    resolve: {
      cie10: Cie10Resolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default cie10Route;

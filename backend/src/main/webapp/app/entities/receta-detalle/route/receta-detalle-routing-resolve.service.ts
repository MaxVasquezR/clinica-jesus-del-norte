import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IRecetaDetalle } from '../receta-detalle.model';
import { RecetaDetalleService } from '../service/receta-detalle.service';

const recetaDetalleResolve = (route: ActivatedRouteSnapshot): Observable<null | IRecetaDetalle> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(RecetaDetalleService);
    return service.find(id).pipe(
      catchError((error: HttpErrorResponse) => {
        if (error.status === 404) {
          router.navigate(['404']);
        } else {
          router.navigate(['error']);
        }
        return EMPTY;
      }),
    );
  }

  return of(null);
};

export default recetaDetalleResolve;

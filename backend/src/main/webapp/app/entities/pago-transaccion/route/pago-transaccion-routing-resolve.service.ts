import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IPagoTransaccion } from '../pago-transaccion.model';
import { PagoTransaccionService } from '../service/pago-transaccion.service';

const pagoTransaccionResolve = (route: ActivatedRouteSnapshot): Observable<null | IPagoTransaccion> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(PagoTransaccionService);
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

export default pagoTransaccionResolve;

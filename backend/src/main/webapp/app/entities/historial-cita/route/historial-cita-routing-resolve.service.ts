import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IHistorialCita } from '../historial-cita.model';
import { HistorialCitaService } from '../service/historial-cita.service';

const historialCitaResolve = (route: ActivatedRouteSnapshot): Observable<null | IHistorialCita> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(HistorialCitaService);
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

export default historialCitaResolve;

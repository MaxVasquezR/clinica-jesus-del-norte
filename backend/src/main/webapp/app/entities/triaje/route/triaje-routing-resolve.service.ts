import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { TriajeService } from '../service/triaje.service';
import { ITriaje } from '../triaje.model';

const triajeResolve = (route: ActivatedRouteSnapshot): Observable<null | ITriaje> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(TriajeService);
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

export default triajeResolve;

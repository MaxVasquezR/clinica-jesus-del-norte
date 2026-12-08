import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IAtencionMedica } from '../atencion-medica.model';
import { AtencionMedicaService } from '../service/atencion-medica.service';

const atencionMedicaResolve = (route: ActivatedRouteSnapshot): Observable<null | IAtencionMedica> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(AtencionMedicaService);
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

export default atencionMedicaResolve;

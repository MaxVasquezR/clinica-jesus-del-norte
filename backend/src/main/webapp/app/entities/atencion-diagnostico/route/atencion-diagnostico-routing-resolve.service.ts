import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IAtencionDiagnostico } from '../atencion-diagnostico.model';
import { AtencionDiagnosticoService } from '../service/atencion-diagnostico.service';

const atencionDiagnosticoResolve = (route: ActivatedRouteSnapshot): Observable<null | IAtencionDiagnostico> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(AtencionDiagnosticoService);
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

export default atencionDiagnosticoResolve;

import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IMedicoEspecialidad } from '../medico-especialidad.model';
import { MedicoEspecialidadService } from '../service/medico-especialidad.service';

const medicoEspecialidadResolve = (route: ActivatedRouteSnapshot): Observable<null | IMedicoEspecialidad> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(MedicoEspecialidadService);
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

export default medicoEspecialidadResolve;

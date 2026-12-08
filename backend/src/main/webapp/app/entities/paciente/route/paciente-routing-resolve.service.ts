import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IPaciente } from '../paciente.model';
import { PacienteService } from '../service/paciente.service';

const pacienteResolve = (route: ActivatedRouteSnapshot): Observable<null | IPaciente> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(PacienteService);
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

export default pacienteResolve;

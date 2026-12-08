import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { IAseguradora } from '../aseguradora.model';
import { AseguradoraService } from '../service/aseguradora.service';

const aseguradoraResolve = (route: ActivatedRouteSnapshot): Observable<null | IAseguradora> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(AseguradoraService);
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

export default aseguradoraResolve;

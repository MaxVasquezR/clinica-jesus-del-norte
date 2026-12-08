import { HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, catchError, of } from 'rxjs';

import { ICie10 } from '../cie-10.model';
import { Cie10Service } from '../service/cie-10.service';

const cie10Resolve = (route: ActivatedRouteSnapshot): Observable<null | ICie10> => {
  const { id } = route.params;
  if (id) {
    const router = inject(Router);
    const service = inject(Cie10Service);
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

export default cie10Resolve;

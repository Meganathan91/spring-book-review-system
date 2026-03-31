import { HttpInterceptorFn } from '@angular/common/http';
import { HttpErrorResponse } from '@angular/common/http';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
    return next(req).pipe(
        catchError((error: HttpErrorResponse) => {
            console.error('Global Error:', error);

            let message = 'Something went wrong';

            if (error.status === 0) {
              message = 'Backend server not reachable';
            } else if (error.status === 400) {
              message = error.error?.message || 'Bad Request';
            } else if (error.status === 500) {
              message = 'Internal Server Error';
            }

            alert(message); // you can replace with snackbar later

            return throwError(() => error);
        })
    );
};

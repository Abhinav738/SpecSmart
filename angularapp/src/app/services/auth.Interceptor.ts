import { Injectable } from '@angular/core';
import {
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HttpInterceptor
} from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';
import { Router } from '@angular/router';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {

  constructor(private authService : AuthService, private router : Router) {}

  intercept(request: HttpRequest<unknown>, next: HttpHandler): Observable<HttpEvent<unknown>> {
    if(localStorage.getItem('currentUser')){
      console.log(localStorage.getItem('currentUser'))
      let jwtToken : string = JSON.parse(localStorage.getItem('currentUser')).jwtToken;
      console.log(JSON.parse(localStorage.getItem('currentUser')).jwtToken);
      request = request.clone({
        
        setHeaders : {
          Authorization : `Bearer ${jwtToken}`         
        }
        
      })
    }
    console.log(request);
    return next.handle(request);
  }
}

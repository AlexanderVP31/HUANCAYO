import { inject, Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, UrlTree, Router, CanActivateFn } from '@angular/router';
import { AuthenticationService } from '../services/authentication.service';


export const authGuard: CanActivateFn = (route, state) => { 
  console.log('AuthGuard ejecutado');

  const authService = inject(AuthenticationService);
  const router = inject(Router);

  const isAuthenticated = authService.isAuthenticated();
  const isAdmin = authService.isAdmin();
  const currentRole = sessionStorage.getItem('userType');

  console.log('isAuthenticated:', isAuthenticated);
  console.log('isAdmin:', isAdmin);
  console.log('Rol almacenado en sessionStorage:', currentRole);
  console.log('Ruta solicitada:', state.url);

  // 🔹 Permitir acceso libre a /user/consultar-licencia
  if (state.url === '/user/consultar-licencia') {
    return true;
  }

  // 🔹 Si está autenticado, permitir acceso
  if (isAuthenticated) {
    return true;
  } else {
    console.warn('Acceso denegado. Redirigiendo a login.');
    router.navigate(['/user/login-admin']); // Redirige al login si no está autenticado
    return false;
  }
};



// export const authGuard: CanActivateFn = (route, state) => {
//   console.log('AuthGuard ejecutado');

//   const authService = inject(AuthenticationService);
//   const router = inject(Router);

//   const isAuthenticated = authService.isAuthenticated();
//   const isAdmin = authService.isAdmin();
//   const currentRole = sessionStorage.getItem('userType');

//   console.log('isAuthenticated:', isAuthenticated);
//   console.log('isAdmin:', isAdmin);
//   console.log('Rol almacenado en sessionStorage:', currentRole);
//   console.log('Ruta solicitada:', state.url);  // 🔍 Verifica qué ruta está intentando acceder

//   if (isAuthenticated) {
//     return true;
//   } else {
//     console.warn('Acceso denegado. Redirigiendo a login.');
//     router.navigate(['/user/consultar-licencia']);
//     return false;
//   }
// };

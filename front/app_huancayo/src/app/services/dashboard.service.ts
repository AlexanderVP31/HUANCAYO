import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Router } from '@angular/router';

import swal from 'sweetalert2';



@Injectable({
  providedIn: 'root'
})
export class DashboardService {
  private token: string;
  private httpHeaders = new HttpHeaders({ 'Content-Type': 'application/json' });

  constructor(private http: HttpClient,
    private router: Router,
   ) { }


  private isNoAutorizado(e): boolean {
    if (e.status == 401) {
      this.router.navigate(['/login']);
      return true;
    }

    if (e.status == 403) {
      swal.fire('Acceso denegado', 'Hola no tienes acceso a este recurso!', 'warning');  
      this.router.navigate(['/aprobadores']);
      return true;
    }
    return true;
  }






}

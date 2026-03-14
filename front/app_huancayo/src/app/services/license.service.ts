import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { HeaderService } from './header.service';
import { Customer } from '../models/customer';
import { License } from '../models/license';
import { environment } from 'src/environments/environment';

const base_url = environment.base_url ;

@Injectable({
  providedIn: 'root',
})
export class LicenseService {
  //private apiUrl = 'http://localhost:8085/api/v1';

  constructor(private httpClient: HttpClient, private headerService: HeaderService) {}

 

  private getHeaders(): HttpHeaders {
    const token = sessionStorage.getItem('token'); // Obtener el token
    return new HttpHeaders({
      'Authorization': `${token}`,
      'Content-Type': 'application/json'
    });
  }

  private getHeadersCreate(): HttpHeaders {
    const token = sessionStorage.getItem('token'); // Obtener el token
    return new HttpHeaders({
      'Authorization': `${token}`
      // No incluir 'Content-Type': 'application/json'
    });
  }

  private getParams(): HttpParams {
    return new HttpParams().set('userId', '1'); // Agregar userId=1
  }

  getLicenseByDocument(documentType: string, documentNumber: string): Observable<Customer> {
    let params = this.getParams()
      .set('documentType', documentType)
      .set('documentNumber', documentNumber);

    return this.httpClient.get<Customer>(`${base_url}/user/searchlicense`, {
      params,
      headers: this.getHeaders()
    }).pipe(
      catchError(error => {
        if (error.status === 404) {
          return throwError('Documento no encontrado');
        }
        return throwError('Error al obtener los datos');
      })
    );
  }

  getLicenses(): Observable<License[]> {
    return this.httpClient.get<License[]>(`${base_url}/admin/licenses`, {
      params: this.getParams(),
      headers: this.getHeaders()
    }).pipe(
      catchError(error => {
        if (error.status === 404) {
          return throwError('Documento no encontrado');
        }
        return throwError('Error al obtener los datos');
      })
    );
  }



  createLicense(data: any): Observable<any> {
    return this.httpClient.post(`${base_url}/admin/licenses`, data, {
      headers: this.getHeaders()
    }).pipe(
      catchError(error => {
        if (error.status === 404) {
          return throwError('Documento no CREADO');
        }
        return throwError('Error al CREAR los datos');
      })
    );
  }
  updateLicense(id: string, licenseData: any): Observable<any> {
    return this.httpClient.put(`${base_url}/admin/licenses/${id}`, licenseData,{
      headers: this.getHeaders() 
    }).pipe(
        catchError(error => {
          console.error('Error al actualizar licencia:', error);
          return throwError(() => new Error('Error al actualizar licencia'));
        })
      );
  }

  
  deleteLicense(id: string): Observable<string> { 
    return this.httpClient.delete<string>(`${base_url}/admin/licenses/${id}`, {
      headers: this.getHeaders()
    }).pipe(
      catchError(error => {
        console.error('Error al eliminar licencia:', error);
        return throwError(() => new Error('Error al eliminar licencia'));
      })
    );
  }
  


}
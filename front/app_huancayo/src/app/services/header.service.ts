import { HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { SessionStorageService } from './session-storage.service';

@Injectable({
  providedIn: 'root'
})

export class HeaderService {
  private token = '';
  public headers: HttpHeaders = new HttpHeaders();

  constructor(private sessionStorage: SessionStorageService) {
    const storedToken = this.sessionStorage.getItem('token');
    if (storedToken) {
      this.token = storedToken; // ✅ Usa el token directamente
      this.headers = new HttpHeaders({
        Authorization: `${this.token}`,
      });
    }
  }
}


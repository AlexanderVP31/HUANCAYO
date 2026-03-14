import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class SessionStorageService {

  constructor() { }


  setItem(key: string, value: any): void {
    if (typeof value === 'object') {
      sessionStorage.setItem(key, JSON.stringify(value)); // Guarda objetos como JSON
    } else {
      sessionStorage.setItem(key, value); // Guarda strings directamente
    }
  }
  
  getItem(key: string): any {
    const item = sessionStorage.getItem(key);
    try {
      return JSON.parse(item); // Intenta parsear como JSON
    } catch (e) {
      return item; // Si no es un JSON válido, devuelve el valor original
    }
  }

  removeItem(key : string){
    sessionStorage.removeItem(key);
  }

  clear(){
    sessionStorage.clear();
  }


}

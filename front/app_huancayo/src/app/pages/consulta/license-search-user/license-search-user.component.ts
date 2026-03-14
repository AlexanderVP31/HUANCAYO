import { Component, OnInit } from '@angular/core';
import { faSmile } from '@fortawesome/free-solid-svg-icons';
import { catchError } from 'rxjs/operators';
import { of } from 'rxjs';
import { Customer } from 'src/app/models/customer';
import { LicenseService } from 'src/app/services/license.service';

@Component({
  selector: 'app-license-search-user',
  // standalone: true,
  // imports: [],
  templateUrl: './license-search-user.component.html',
  styleUrl: './license-search-user.component.css'
})
export class LicenseSearchListComponent implements OnInit {
  documentType: string = 'DNI';
  documentNumber: string = '';
  customer: Customer | null = null;
  notFound: boolean = false;
  faSmile = faSmile;

  constructor(private licenseService: LicenseService) {}

  ngOnInit(): void {}

  search(): void {
    if (this.documentType && this.documentNumber) {
      console.log('Realizando búsqueda...', this.documentType, this.documentNumber);
      
      this.licenseService.getLicenseByDocument(this.documentType, this.documentNumber)
        .pipe(
          catchError((error) => {
            console.error('Error al obtener los datos:', error);
    
            if (error.status === 404) {
              console.log('Documento no encontrado (404)');
              this.notFound = true;
              this.customer = null;  // Limpiar datos anteriores
            } else {
              this.notFound = false;
            }
            return of(null);  // Continuar el flujo
          })
        )
        .subscribe((data) => {
          if (data) {
            console.log('Cliente encontrado:', data);
            this.customer = data;
            this.notFound = false;
          } else if (!this.notFound) {  // Asegura que noFound sea controlado aquí también
            this.notFound = true;
          }
        });
    } else {
      console.error('Tipo de documento y número de documento son requeridos.');
    }
  }
  

  // search(): void {
  //   if (this.documentType && this.documentNumber) {
  //     console.log('Realizando búsqueda...', this.documentType, this.documentNumber);
  
  //     this.licenseService.getLicenseByDocument(this.documentType, this.documentNumber)
  //       .pipe(
  //         catchError((error) => {
  //           console.error('Error al obtener los datos:', error);
  
  //           // Si el error es 404, mostramos el mensaje de "no encontrado"
  //           if (error.status === 404) {
  //             console.log('Documento no encontrado (404)');
  //             this.notFound = true;
  //             this.customer = null;  // Limpiar cualquier dato anterior
  //           } else {
  //             this.notFound = false;
  //           }
  //           return of(null);  // Retorna un observable vacío para continuar el flujo
  //         })
  //       )
  //       .subscribe((data) => {
  //         if (data) {
  //           console.log('Cliente encontrado:', data);
  //           this.customer = data;
  //           this.notFound = false;
  //         } else {
  //           console.log('No se encontraron datos.');
  //         }
  //       });
  //   } else {
  //     console.error('Tipo de documento y número de documento son requeridos.');
  //   }
  // }
  
  resetSearch() {
    this.documentType = 'DNI'; // Restablece el tipo de documento
    this.documentNumber = '';  // Limpia el número de documento
    this.customer = null;      // Limpia la información del cliente
    this.notFound = false;     // Oculta el mensaje de error
  }

  convertirFechas(fechaStr: string): string {
    if (!fechaStr) return 'N/A';
    const [yyyy, mm, dd] = fechaStr.split('-');
    return `${dd}/${mm}/${yyyy}`;
  }

  formatDate(date: string | Date): string {
    if (!date) return 'N/A';

    if (typeof date === 'string') {
        // Si es un string, asumimos que está en formato 'yyyy-MM-dd'
        const [yyyy, mm, dd] = date.split('-');
        return `${dd}/${mm}/${yyyy}`;
    } else if (date instanceof Date) {
        // Si es un objeto Date, lo formateamos
        const dd = String(date.getDate()).padStart(2, '0');
        const mm = String(date.getMonth() + 1).padStart(2, '0'); // Los meses son 0-based
        const yyyy = date.getFullYear();
        return `${dd}/${mm}/${yyyy}`;
    }

    return 'N/A'; 
  } 
}
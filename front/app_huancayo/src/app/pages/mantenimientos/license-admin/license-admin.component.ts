import { Component, OnDestroy, OnInit, ViewChild } from '@angular/core';
import * as FileSaver from 'file-saver';
import { MenuItem } from 'primeng/api';
import { MessageService, ConfirmationService } from 'primeng/api';
import { Subscription } from 'rxjs';
import { NgForm } from '@angular/forms';
import { License } from 'src/app/models/license';
import { LicenseService } from 'src/app/services/license.service';
import { catchError } from 'rxjs/operators';
import { of } from 'rxjs';
import { Customer } from 'src/app/models/customer';
import { faSmile } from '@fortawesome/free-solid-svg-icons';


@Component({
  selector: 'app-license-admin',
  // standalone: true,
  // imports: [],
  templateUrl: './license-admin.component.html',
  styleUrl: './license-admin.component.scss'
})
export class LicenseAdminComponent implements OnInit, OnDestroy {

  // license = {
  //   expeditionDate: null,
  //   revalidationDate: null
  // };

  faSmile = faSmile;
  sidebarVisible: boolean = true;
  isAdmin: boolean = false;
  // Dentro de la clase del componente
  @ViewChild('fileForm') fileForm: NgForm;

  displaySaveDialog: boolean = false;
  licenses: License[];
  license: License = new License();
  displayAddEditModal = false;
  selectedLicenses: License;
  subscriptions: Subscription[] = [];
  pdtSubscription: Subscription = new Subscription();
  submitted: boolean;
  cols: any[];
  items: MenuItem[];
  exportColumns: any[];
  showClienteField: boolean = false;
  showFileInput: boolean = false;
  modoEdicion: boolean = false;
  applyFormat: boolean = false;
  mostrarCamposCargaArchivos: boolean = true;
  allFilesLoaded: boolean = false;
  notFound: boolean = false;

  documentType!: any[];
  bloodGroup!: any[];
  categoryId!: any[];

  urlImage : string = '';
  userId : string = '1';

  selectedFile: File | null = null;
  modoNuevo: boolean = false;
  isEdit: boolean = false;
  licenseFileUrl: string | null = null;

  customer: Customer = new Customer();
  displayViewDialog: boolean = false;
  selectedLicenseDetails: License | null = null;

  constructor(
    private licenseService: LicenseService,
    private messageService: MessageService,
    private confirmDialog: ConfirmationService,

  ) {}


  ngOnInit() {
    this.fetchLicenses();

    const role = sessionStorage.getItem('userType');  // ✅ Clave correcta
    console.log('Rol en SidebarComponent:', role);    // Verifica que sea "ADMIN"
    this.isAdmin = role === 'ADMIN';

    this.cols = [
      { field: 'fullName', header: 'Nombres y Apellidos' },   // ✅ Nuevo campo combinado
      { field: 'documentType', header: 'Tip. de documento' },
      { field: 'documentNumber', header: 'Número de Documento' },
      { field: 'actions', header: 'Licencia' },
      //{ field: 'urlImage', header: 'Licencia' },
      { field: 'licenseNumber', header: 'Número de Licencia' },
      { field: 'revalidationDate', header: 'Fecha de Revalidación' },
      { field: 'clase', header: 'Categoría' },                // ✅ Clase + Categoría combinadas
      { field: 'expedientNumber', header: 'Número de Expediente' },
      { field: 'expeditionDate', header: 'Fecha de Expedición' },
      { field: 'restrictions', header: 'Restricciones' },
    ];

     this.exportColumns = this.cols.map((col) => ({
      title: col.header,
      dataKey: col.field,
    }));
    console.log('exportColumns :' + this.exportColumns);

    this.documentType = [
      { label: 'DNI', value: 'DNI' },
      { label: 'CARNET DE EXTRANJERÍA', value: 'CARNET DE EXTRANJERÍA' },
      { label: 'CPP', value: 'CPP' }
    ]
    this.bloodGroup = [
      { label: 'A+', value: 'A+' },
      { label: 'A-', value: 'A-' },
      { label: 'B+', value: 'B+' },
      { label: 'B-', value: 'B-' },
      { label: 'AB+', value: 'AB+' },
      { label: 'AB-', value: 'AB-' },
      { label: 'O+', value: 'O+' },
      { label: 'O-', value: 'O-' }
    ]
    this.categoryId = [
      { label: 'AI', value: '1' },
      { label: 'AIIa', value: '2' },
      { label: 'AIIb', value: '3' },
      { label: 'AIIIa', value: '4' },
      { label: 'AIIIb', value: '5' },
      { label: 'AIIIc', value: '6' },
      { label: 'BI', value: '7' },
      { label: 'BIIa', value: '8' },
      { label: 'BIIb', value: '9' },
      { label: 'BIIc', value: '10' }
    ]

  }

  fetchLicenses(): void {
    this.licenseService.getLicenses().subscribe({
      next: (data) => {
        console.log('Licencias recibidas:', data);

        this.licenses = data.map(license => ({
          ...license,
          fullName: `${license.customer.firstName} ${license.customer.lastName}`,
          documentType: license.customer.documentType,
          documentNumber: license.customer.documentNumber,
          clase: `${license.category.clase}-${license.category.categoria}`,
          expeditionDate: this.formatDate(license.expeditionDate),
          revalidationDate: this.formatDate(license.revalidationDate),
        }));
      },
      error: (error) => {
        console.error('Error al obtener licencias:', error);
      }
    });
  }

  // fetchLicenses(): void {
  //   this.licenseService.getLicenses().subscribe({
  //     next: (data) => {
  //       console.log('Licencias recibidas:', data);

  //       // Mapeo para ajustar los datos a la tabla
  //       this.licenses = data.map(license => ({
  //         ...license,
  //         fullName: `${license.customer.firstName} ${license.customer.lastName}`,  // ✅ Nombre completo
  //         documentType: license.customer.documentType,
  //         documentNumber: license.customer.documentNumber,                        // ✅ DNI
  //         clase: `${license.category.clase}-${license.category.categoria}`,       // ✅ Clase-Categoría
  //         expeditionDate: this.formatDate(license.expeditionDate),        // Mantener como string
  //         revalidationDate: this.formatDate(license.revalidationDate)
  //          //expeditionDate: new Date(license.expeditionDate).toLocaleDateString(),  // 📅 Fecha formateada
  //          //revalidationDate: new Date(license.revalidationDate).toLocaleDateString()
  //       }));
  //     },
  //     error: (error) => {
  //       console.error('Error al obtener licencias:', error);
  //     }
  //   });
  // }

  onRowSelect(event): void {
    console.log('Licencia seleccionada:', event.data);

    this.selectedLicenses = event.data;

    // Convertir las fechas a objetos Date
    this.license = {
      ...event.data,
      categoryId: event.data.category.id.toString(),
      expeditionDate: event.data.expeditionDate ? this.parseDateWithoutTimezone(event.data.expeditionDate) : new Date(),
      revalidationDate: event.data.revalidationDate ? this.parseDateWithoutTimezone(event.data.revalidationDate) : new Date()

    };

    console.log('Fecha de expedición:', this.license.expeditionDate);
    console.log('Fecha de revalidación:', this.license.revalidationDate);
  }

  parseDateWithoutTimezone(dateString: string): Date {
    const [year, month, day] = dateString.split('-').map(Number);
    return new Date(year, month - 1, day); // JavaScript usa meses 0-based (enero = 0)
  }


  formatDateString(dateInput: string | Date): string | null {
    if (!dateInput) return null;

    const date = typeof dateInput === 'string' ? new Date(dateInput) : dateInput;

    if (isNaN(date.getTime())) return null; // Verificar si la fecha es válida

    const year = date.getFullYear();
    const month = (date.getMonth() + 1).toString().padStart(2, '0');
    const day = date.getDate().toString().padStart(2, '0');

    return `${year}-${month}-${day}`; // Formato 'yyyy-MM-dd'
  }


  exportExcel() {
    import("xlsx").then(xlsx => {
      const worksheet = xlsx.utils.json_to_sheet(this.licenses);
      const workbook = { Sheets: { 'data': worksheet }, SheetNames: ['data'] };
      const excelBuffer: any = xlsx.write(workbook, { bookType: 'xlsx', type: 'array' });
      this.saveAsExcelFile(excelBuffer, "documentos");
    });
  }

  saveAsExcelFile(buffer: any, fileName: string): void {
    let EXCEL_TYPE = 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8';
    let EXCEL_EXTENSION = '.xlsx';
    const data: Blob = new Blob([buffer], {
      type: EXCEL_TYPE
    });
    FileSaver.saveAs(data, fileName + '_export_' + new Date().getTime() + EXCEL_EXTENSION);
  }

  showSaveDialog(isEdit: boolean): void {
    if (!isEdit) {
      this.resetForm(); // Reinicia el formulario si no está en modo edición
    }
    this.displaySaveDialog = true; // Muestra el diálogo
  }

  resetForm(): void {
    this.license = new License(); // Reinicia el objeto license
    this.license.customer = new Customer(); // Reinicia el objeto customer
    this.license.expeditionDate = new Date(); // Fecha actual
    this.license.revalidationDate = new Date(); // Fecha actual
    this.submitted = false; // Reinicia el estado de submitted
  }


onFileSelected(event: any): void {
  this.selectedFile = event.target.files[0];
}


  deleteDocumento() {
    if (this.selectedLicenses && this.selectedLicenses.id) {
      this.confirmDialog.confirm({
        message: '¿Estás seguro de que deseas eliminar esta licencia?',
        header: 'Confirmar eliminación',
        icon: 'pi pi-exclamation-triangle',
        accept: () => {
          this.licenseService.deleteLicense(this.selectedLicenses.id).subscribe({
            next: () => {
              this.messageService.add({ severity: 'success', summary: 'Eliminado', detail: 'Licencia eliminada correctamente' });
              this.fetchLicenses();
            },
            error: (error) => {
              console.error('Error al eliminar licencia:', error);
              this.messageService.add({ severity: 'error', summary: 'Error', detail: 'No se pudo eliminar la licencia' });
            }
          });
        }
      });
    } else {
      this.messageService.add({ severity: 'warn', summary: 'Advertencia', detail: 'Selecciona una licencia para eliminar' });
    }
  }

  hideDialog() {
    this.displaySaveDialog = false;
    this.submitted = false;
    this.resetForm();
  }

  save() {
    this.submitted = true;

    // Construir el JSON
    // 🔥 Formatear las fechas antes de enviar
    const licenseData = {
      licenseNumber: this.license.licenseNumber,
      expeditionDate: this.license.expeditionDate,       // ✅ Fecha formateada
      revalidationDate: this.license.revalidationDate,   // ✅ Fecha formateada
      categoryId: this.license.categoryId,
      restrictions: this.license.restrictions,
      firstName: this.license.customer.firstName,
      lastName: this.license.customer.lastName,
      address: this.license.customer.address,
      cellphone: this.license.customer.cellphone,
      documentType: this.license.customer.documentType,
      documentNumber: this.license.customer.documentNumber,
      //dateOfBirth: this.formatDate(this.license.customer.dateOfBirth),    // ✅ Fecha formateada
      dateOfBirth: this.license.customer.dateOfBirth,
      bloodGroup: this.license.customer.bloodGroup,
      organDonation: this.license.customer.organDonation,
      userId: 1, // 🔒 Valor fijo
      primigenousNumber: this.license.primigenousNumber,
      expedientNumber: this.license.expedientNumber,
      serv: this.license.serv
    };

    // if (this.selectedFile) {
    //   this.license.image = this.selectedFile;
    // }

    console.log('Datos enviados:', licenseData);

    if (this.license.id) {
      this.licenseService.updateLicense(this.license.id, licenseData).subscribe({
        next: () => {
          this.messageService.add({ severity: 'success', summary: 'Éxito', detail: 'Licencia actualizada correctamente' });
          this.fetchLicenses();
          this.displaySaveDialog = false;
          this.resetForm();
        },
        error: (error) => {
          console.error('Error al actualizar licencia:', error);
          this.messageService.add({ severity: 'error', summary: 'Error', detail: 'No se pudo actualizar la licencia' });
        }
      });
    } else {
      this.licenseService.createLicense(licenseData).subscribe({
        next: () => {
          this.messageService.add({ severity: 'success', summary: 'Éxito', detail: 'Licencia creada correctamente' });
          this.fetchLicenses();
          this.displaySaveDialog = false;
          this.resetForm();
        },
        error: (error) => {
          console.error('Error al crear licencia:', error);
          this.messageService.add({ severity: 'error', summary: 'Error', detail: 'No se pudo crear la licencia' });
        }
      });
    }
  }

  /**
   * Formats a date string or Date object to 'yyyy-MM-dd' format.
   * Handles timezone correctly by parsing the date components directly
   * to avoid the one-day offset issue caused by JavaScript's Date conversion.
   */
  formatDate(dateInput: any): string {
    if (!dateInput) return 'N/A';

    // If already a string in 'yyyy-MM-dd' format, return as-is
    if (typeof dateInput === 'string' && /^\d{4}-\d{2}-\d{2}$/.test(dateInput)) {
      return dateInput;
    }

    // Parse the date string to extract components directly
    // This avoids timezone issues with JavaScript's Date object
    let year: number, month: number, day: number;

    if (typeof dateInput === 'string') {
      // Handle ISO 8601 format (e.g., "2024-03-15T00:00:00.000Z")
      // Extract date part before 'T' to avoid timezone conversion
      const datePart = dateInput.split('T')[0];
      const parts = datePart.split('-');

      if (parts.length !== 3) {
        return 'N/A';
      }

      year = parseInt(parts[0], 10);
      month = parseInt(parts[1], 10);
      day = parseInt(parts[2], 10);
    } else if (dateInput instanceof Date) {
      year = dateInput.getFullYear();
      month = dateInput.getMonth() + 1;
      day = dateInput.getDate();
    } else {
      return 'N/A';
    }

    // Validate the parsed values
    if (isNaN(year) || isNaN(month) || isNaN(day) ||
        month < 1 || month > 12 || day < 1 || day > 31) {
      return 'N/A';
    }

    return `${year}-${String(month).padStart(2, '0')}-${String(day).padStart(2, '0')}`;
  }

  validateDates(): void {
    if (this.license.expeditionDate && this.license.revalidationDate) {
      const expedition = new Date(this.license.expeditionDate).getTime();
      const revalidation = new Date(this.license.revalidationDate).getTime();

      if (revalidation < expedition) {
        alert("La fecha de revalidación no puede ser anterior a la fecha de expedición.");
        this.license.revalidationDate = null;
      }
    }
  }

  formatDate1(date: Date | string): string {
    if (!date) return '';  // Si la fecha es null o undefined, devuelve cadena vacía
    const d = new Date(date);
    if (isNaN(d.getTime())) return '';  // Verifica si la fecha es inválida
    const year = d.getFullYear();
    const month = ('0' + (d.getMonth() + 1)).slice(-2); // Asegura 2 dígitos para el mes
    const day = ('0' + d.getDate()).slice(-2);          // Asegura 2 dígitos para el día
    return `${year}-${month}-${day}`;                   // Formato: yyyy-MM-dd
  }

  isFormValid(): boolean {
    return !!(this.license &&
      this.license.customer?.firstName?.trim() &&
      this.license.customer?.lastName?.trim() &&
      this.license.customer?.documentType &&
      this.license.customer?.documentNumber &&
      this.license.licenseNumber?.trim() &&
      this.license.revalidationDate &&
      this.license.expeditionDate &&
      this.license.categoryId &&
      this.license.expedientNumber?.trim() &&
      this.license.restrictions?.trim());
  }
  openViewModal(license: License): void {
    // Enviar datos al servicio o lógica de apertura del modal
  if (license.customer.documentType && license.customer.documentNumber) {
      console.log('Realizando búsqueda...', license.customer.documentType, license.customer.documentNumber);

      this.licenseService.getLicenseByDocument(license.customer.documentType, license.customer.documentNumber)
        .pipe(
          catchError((error) => {
            console.error('Error al obtener los datos:', error);

            if (error.status === 404) {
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
                //this.selectedLicenseDetails = data;  // Guardar datos en una variable
                this.displayViewDialog = true;
                this.notFound = false;
              } else if (!this.notFound) {  // Asegura que noFound sea controlado aquí también
                this.notFound = true;
              }
        });
    } else {
          console.error('Tipo de documento y número de documento son requeridos.');
    }
  }


  ngOnDestroy(): void {
    this.pdtSubscription.unsubscribe();
  }
}

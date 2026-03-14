import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class SidebarService {

  menu: any[] = [
    
    {
      titulo: 'Nuevo Usuario',
      icono: 'fa fa-user-plus',
      submenu: [
         { icono: "mdi mdi-table", titulo: "Crear Usuario", url: "/user/register" },
   
      ]
    },
    {
      titulo: 'Documentos',
      icono: 'mdi mdi-folder-lock-open',
      submenu: [
         { icono: "mdi mdi-table", titulo: "Licencias", url: "/admin/licencias" },
         { icono: "mdi mdi-table", titulo: "Buscar", url: "/user/consultar-licencia" },
   
      ]
    },
   

  ];

  constructor() { }
}

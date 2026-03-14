import { Routes, RouterModule } from '@angular/router';
import { NgModule } from '@angular/core';
import { authGuard } from '../guards/auth.guard';

import { PagesComponent } from './pages.component';
import { DashboardComponent } from './dashboard/dashboard.component';

import { LicenseAdminComponent } from './mantenimientos/license-admin/license-admin.component';


const routes: Routes = [
    {
        path: 'admin',
        component: PagesComponent,
        canActivate: [authGuard],
        children: [
            { path: '', component: DashboardComponent, data: { titulo: 'Dashboard' } },

            { path: 'licencias', component: LicenseAdminComponent, data: { titulo: 'Tabla de Licencia' }},
          
           
        ]
    },
];

@NgModule({
    imports: [ RouterModule.forChild(routes) ],
    exports: [ RouterModule ]
})
export class PagesRoutingModule {}



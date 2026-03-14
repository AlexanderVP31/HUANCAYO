import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { TagModule } from 'primeng/tag';
import { TableModule } from 'primeng/table';
import { PanelModule } from 'primeng/panel';
import { MenubarModule } from 'primeng/menubar';
import { RatingModule } from 'primeng/rating';
import { RadioButtonModule } from 'primeng/radiobutton';

import { SharedModule } from '../shared/shared.module';
import { ComponentsModule } from '../components/components.module';

import { DashboardComponent } from './dashboard/dashboard.component';
import { Grafica1Component } from './grafica1/grafica1.component';
import { PagesComponent } from './pages.component';
import { AccountSettingsComponent } from './account-settings/account-settings.component';
import { PromesasComponent } from './promesas/promesas.component';
import { RxjsComponent } from './rxjs/rxjs.component';
import { UsuariosComponent } from './usuarios/usuarios.component';
import { PerfilComponent } from './perfil/perfil.component';

import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import {ToastModule} from 'primeng/toast';
import { MessageService, PrimeNGConfig } from 'primeng/api';
import { CalendarModule } from 'primeng/calendar';
import { TreeSelectModule } from 'primeng/treeselect';
import { DropdownModule } from 'primeng/dropdown';
import {ConfirmDialogModule} from 'primeng/confirmdialog';
import {ConfirmationService} from 'primeng/api';
import {ToolbarModule} from 'primeng/toolbar';
import {FileUploadModule} from 'primeng/fileupload';

import { FileSaverModule } from 'ngx-filesaver';
import { LicenseSearchListComponent } from './consulta/license-search-user/license-search-user.component';
import { LicenseAdminComponent } from './mantenimientos/license-admin/license-admin.component';
import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { BrowserModule } from '@angular/platform-browser';


@NgModule({
  declarations: [
    DashboardComponent,
    Grafica1Component,
    PagesComponent,
    AccountSettingsComponent,
    PromesasComponent,
    RxjsComponent,
    UsuariosComponent,
    PerfilComponent,
    LicenseSearchListComponent,
    LicenseAdminComponent,
  ],
  exports: [
    DashboardComponent,
    Grafica1Component,
    PagesComponent,
    AccountSettingsComponent,
    LicenseSearchListComponent,
    LicenseAdminComponent,
  ],
  imports: [
    CommonModule,
    FormsModule,
    FileSaverModule, 
    ReactiveFormsModule,
    SharedModule,
    RouterModule,
    ComponentsModule,
    TableModule,
    TagModule,
    PanelModule,
    BrowserAnimationsModule,
    MenubarModule,
    DialogModule,
    InputTextModule,
    ButtonModule,
    ToastModule,
    ConfirmDialogModule,
    ToolbarModule,
    FileUploadModule,
    CalendarModule,
    TreeSelectModule, 
    DropdownModule,
    FontAwesomeModule,
    BrowserModule,
    RatingModule, 
    RadioButtonModule, 
  ],
  providers: [
    MessageService,
    ConfirmationService,
    { provide: PrimeNGConfig, useClass: PrimeNGConfig }
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA], 
})
export class PagesModule { }

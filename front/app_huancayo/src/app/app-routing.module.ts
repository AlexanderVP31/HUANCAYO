import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

// Modulos
import { PagesRoutingModule } from './pages/pages.routing';
import { AuthRoutingModule } from './auth/auth.routing';

import { NopagefoundComponent } from './nopagefound/nopagefound.component';
import { LoginComponent } from './auth/login/login.component';
import { LicenseSearchListComponent } from './pages/consulta/license-search-user/license-search-user.component';
import { RegisterComponent } from './auth/register/register.component';


const routes: Routes = [

  { path: '', redirectTo: 'user/login-admin', pathMatch: 'full' },
  { path: 'user/register', component: RegisterComponent },
  { path: 'user/login-admin', component: LoginComponent },
  { path: 'user/consultar-licencia', component: LicenseSearchListComponent },
  { path: '**', redirectTo: 'user/consultar-licencia' }

];



@NgModule({
  imports: [
    RouterModule.forRoot(routes, {}),
    PagesRoutingModule,
    AuthRoutingModule
  ],
  exports: [ RouterModule ]
})
export class AppRoutingModule { }

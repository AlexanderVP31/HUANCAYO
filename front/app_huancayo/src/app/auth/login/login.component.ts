import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import swal from 'sweetalert2';
import { Router } from '@angular/router';
import { MessageService } from 'primeng/api';
import { AuthenticationService } from 'src/app/services/authentication.service';
import { SessionStorageService } from 'src/app/services/session-storage.service';
import { Userdto } from 'src/app/models/userdto';
import { User } from 'src/app/models/user';



@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: [ './login.component.css' ]

})
export class LoginComponent implements OnInit {

  usuario: User;
    
  loginForm = this.fb.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', Validators.required]
  });

  constructor(
    private authentication: AuthenticationService,
    private sessionStorage: SessionStorageService,
    private router: Router,
    private fb: FormBuilder
  ) {
   
  }

  ngOnInit(): void {}

  login() {
    if (this.loginForm.invalid) return;
  
    const { email, password } = this.loginForm.value;
    const userDto = new Userdto(email, password);
  
    this.authentication.login(userDto).subscribe(
      token => {
        if (token.type === 'ADMIN') {
          this.sessionStorage.setItem('token', token.token);
          this.sessionStorage.setItem('userType', token.type);
          this.authentication.saveUserData(token);
          this.router.navigate(['/admin']);
        } else {
          console.warn("Acceso denegado. Solo los administradores pueden iniciar sesión.");
        }
      },
      error => {
        console.error('Error en la autenticación', error);
      }
    );
  }
  

  userlogin() {
    const username = sessionStorage.getItem('username'); 
    this.usuario.username = username; 
    this.authentication.logout
    
  }

}





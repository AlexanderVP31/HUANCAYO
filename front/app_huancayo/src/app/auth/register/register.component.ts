import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { MessageService } from 'primeng/api';
import { AuthenticationService } from 'src/app/services/authentication.service';
import { SessionStorageService } from 'src/app/services/session-storage.service';
import { Userdto } from 'src/app/models/userdto';
import { User } from 'src/app/models/user';
import { ToastrService } from 'ngx-toastr';
import { UserType } from 'src/app/models/user-type';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: [ './register.component.css' ]
})
export class RegisterComponent implements OnInit {

  username : string = '';
  name : string = '';
  surname : string = '';
  email : string = '';
  //address : string = '';
  cellphone : string = '';
  password : string = '';
  userType : string = '';

  ngOnInit(): void {
  }

  constructor(private authetication : AuthenticationService, private router : Router,
    private toastr:ToastrService
    ){}

  register(){
    this.username = this.email;
    this.userType = UserType.ADMIN
    let user = new User (0, this.username, this.name, this.surname, this.email, this.cellphone, this.password, this.userType);
    this.authetication.register(user).subscribe(
      res => {
        this.toastr.success('Usuario registrado', 'Usuario');
      console.log(res)}
    );


    console.log(user);
    this.router.navigate(['user/login']);
  }
}

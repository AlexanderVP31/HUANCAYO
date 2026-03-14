import { Component, OnInit } from '@angular/core';
import {UntypedFormGroup, UntypedFormBuilder, Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import Swal from 'sweetalert2';
import { FileUploadService } from '../../services/file-upload.service';
import swal from 'sweetalert2';
import { environment } from '../../../environments/environment';
//import { UsuarioService } from 'src/app/services/usuario.service';

const base_url = environment.base_url ;

@Component({
  selector: 'app-perfil',
  templateUrl: './perfil.component.html',
  styleUrls: ['./perfil.component.css']
})
export class PerfilComponent implements OnInit {
  public perfilForm : UntypedFormGroup ;
 
  private fotoSeleccionada : File;
  public http_url_img :string ;
  public img_temp : any = null ;

  constructor(
              private activateRoute : ActivatedRoute,
              private router : Router,
              private fb: UntypedFormBuilder ,
              private fileUploadService : FileUploadService) {
  }

  ngOnInit(): void {



    this.http_url_img = `${base_url}/usuarios/uploads/img/` ;
    this.cargaPerfil();
    this.perfilForm = this.fb.group({

  
    });


  }

  cargaPerfil(){
    
  }

  actualizarPerfil() : void{
    let co_usuario : String ;

  }

  cambiarImagen(event){



  }
  subirFoto(){
     
  }


}

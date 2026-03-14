import { Component, OnInit, ViewEncapsulation } from '@angular/core';
import { Router } from '@angular/router';
import swal from 'sweetalert2';
import { environment } from '../../../environments/environment';
import { DomSanitizer, SafeResourceUrl } from '@angular/platform-browser';
import { HttpClient } from '@angular/common/http';
import { saveAs } from 'file-saver'; 
import { FileSaverService } from 'ngx-filesaver';


const base_url = environment.base_url ;

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.scss'],
  encapsulation: ViewEncapsulation.Emulated,
  //styles: ['./header.component.scss']
})
export class HeaderComponent implements OnInit  {
  public http_url_img :string ;

  videoUrl: string = 'assets/videos/documentodigital.mp4'; 
  pptxUrl: string = 'assets/doc/DocumentoDigital.pptx';
  safeUrl: SafeResourceUrl;

  
  constructor(private router: Router ,
              private sanitizer: DomSanitizer,
              private http: HttpClient, 
              private fileSaverService: FileSaverService) {
          

  }

  ngOnInit(): void {
    this.http_url_img = `${base_url}/usuarios/uploads/img/`;
  }

 

  logout(): void {

    sessionStorage.clear();
    this.router.navigate(['user/login-admin']);
    
  }

 
  downloadVideo() {
    const url = 'assets/videos/documentodigital.mp4';

  
    this.http.get(url, { responseType: 'blob' }).subscribe(blob => {
      this.fileSaverService.save(blob, 'DocumentoDigital.mp4'); // Guarda el archivo con el nombre especificado
    }, error => {
      console.error('Error descargando el video', error);
    });
  }


}
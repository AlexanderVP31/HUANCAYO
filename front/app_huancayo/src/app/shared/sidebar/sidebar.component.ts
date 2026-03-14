import { Component, OnInit } from '@angular/core';
import { SidebarService } from '../../services/sidebar.service';
import { environment } from '../../../environments/environment';
import swal from 'sweetalert2';
import { Route, Router } from '@angular/router';

const base_url = environment.base_url ;

@Component({
  selector: 'app-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrl: './sidebar.component.css'
})

export class SidebarComponent implements OnInit {

  public menuItems: any[];
  public http_url_img: string;

  constructor(private router: Router,
    private sidebarService: SidebarService,

  ) {
    this.menuItems = sidebarService.menu;
  
  }

  isSidebarCollapsed: boolean = false;

toggleSidebar() {
  this.isSidebarCollapsed = !this.isSidebarCollapsed;
}
  ngOnInit(): void {
    this.http_url_img = `${base_url}/usuarios/uploads/img/`;
  }

  

  logout(): void {
   
    sessionStorage.clear();
    this.router.navigate(['user/login-admin']);
    
  }
}

import { BehaviorSubject, Observable } from "rxjs";
import { UserType } from "../models/user-type";
import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { User } from "../models/user";
import { Userdto } from "../models/userdto";
import { Jwtclient } from "../models/jwtclient";
import { environment } from "src/environments/environment";

const base_url = environment.base_url ;

@Injectable({
    providedIn: 'root'
  })
  export class AuthenticationService {
    //private apiUrl: string = 'http://localhost:8082/api/v1/security';
    private apiUrl: string = 'https://actoursapps.com.pe:8082/api/v1/security'
    //private apiUrl: string = 'https://actoursapps.com.pe:8082/huancayo/api/v1/security';
    private userTypeSubject = new BehaviorSubject<UserType | null>(this.getUserType());

    constructor(private httpClient: HttpClient) {}

    register(user: User): Observable<User> {
      return this.httpClient.post<User>(`${this.apiUrl}/register`, user);
    }

    login(userDto: Userdto): Observable<Jwtclient> {
      return this.httpClient.post<Jwtclient>(`${this.apiUrl}/login`, userDto);
    }

    saveUserData(jwt: Jwtclient): void {
      sessionStorage.setItem('token', jwt.token);
      sessionStorage.setItem('userType', jwt.type);

      const newUserType = jwt.type === 'ADMIN' ? UserType.ADMIN : UserType.USER;
      const currentUserType = this.getUserType();

      if (currentUserType !== newUserType) {
        this.userTypeSubject.next(newUserType);
      }
    }

    getUserType(): UserType | null {
      const userType = sessionStorage.getItem('userType');
      return userType ? (userType as UserType) : null;
    }

    isAdmin(): boolean {
      return this.getUserType() === UserType.ADMIN;
    }

    isAuthenticated(): boolean {
      return sessionStorage.getItem('token') !== null;
    }

    logout(): void {
      sessionStorage.clear();
      this.userTypeSubject.next(null);
    }

    getUserTypeChanges(): Observable<UserType | null> {
      return this.userTypeSubject.asObservable();
    }




  }

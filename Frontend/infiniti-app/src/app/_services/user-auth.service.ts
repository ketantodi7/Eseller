import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class UserAuthService {
  constructor() {}

  public setRoles(roles: []) {
    localStorage.setItem('roles', JSON.stringify(roles));
  }

  public getRoles(): [] {
    return JSON.parse(localStorage.getItem('roles'));
  }

  public setToken(jwtToken: string) {
    localStorage.setItem('jwtToken', jwtToken);
  }

  public getToken(): string {
    return localStorage.getItem('jwtToken');
  }

  public clear() {
    localStorage.clear();
  }

  public isLoggedIn() {
    return this.getRoles() && this.getToken();
  }

  public isAdmin(){
    const roles: any[] = this.getRoles();
    // console.log(roles[0].roleName == 'Admin')
    return roles[0].roleName == 'Admin';

  }

  public isUser(){
    const roles: any[] = this.getRoles();
    return roles[0].roleName == 'User';

  }
  public setUserEmail(userEmail: string) {
    localStorage.setItem('userEmail', userEmail);
  }

  public getUserEmail(): string {
    return localStorage.getItem('userEmail');
  }

  public setUserName(userName: string) {
    localStorage.setItem('userName', userName);
  }

  public getUserName(): string {
    return localStorage.getItem('userName');
  }
}
import { Injectable, inject } from '@angular/core';
import { Router } from '@angular/router';
import { ApiService } from './api.service';
import { AuthResponse } from './models';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private api = inject(ApiService); private router = inject(Router);
  private key = 'taskflow.auth';
  get session(): AuthResponse | null { const raw = localStorage.getItem(this.key); return raw ? JSON.parse(raw) as AuthResponse : null; }
  get token() { return this.session?.token ?? null; }
  get loggedIn() { return !!this.token; }
  login(data: {username:string; password:string}) { return this.api.login(data); }
  save(session: AuthResponse) { localStorage.setItem(this.key, JSON.stringify(session)); }
  signup(data: any) { return this.api.signup(data); }
  logout() { this.api.logout().subscribe({ complete: () => this.finishLogout(), error: () => this.finishLogout() }); }
  finishLogout() { localStorage.removeItem(this.key); this.router.navigateByUrl('/login'); }
}

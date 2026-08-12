import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { NgIf } from '@angular/common';
import { AuthService } from '../../core/auth.service';
@Component({selector:'app-login',standalone:true,imports:[FormsModule,RouterLink,NgIf],template:`
<div class="auth-page"><div class="auth-art"><div class="auth-brand"><span class="brand-mark">✓</span> TaskFlow</div><div class="art-copy"><span class="pill">SIMPLE TEAM WORK</span><h1>Turn busy work into <em>clear progress.</em></h1><p>Plan tasks, collaborate with your people and keep every conversation close to the work.</p></div><div class="art-card"><div class="mini-head"><b>This week</b><span>84%</span></div><div class="progress"><i style="width:84%"></i></div><small>12 of 14 tasks completed</small></div></div>
<div class="auth-form"><div class="form-wrap"><span class="eyebrow">WELCOME BACK</span><h1>Sign in</h1><p class="muted">Use your TaskFlow account to continue.</p><form (ngSubmit)="submit()"><label>Username<input name="username" [(ngModel)]="username" required autocomplete="username"></label><label>Password<input name="password" [(ngModel)]="password" type="password" required autocomplete="current-password"></label><div *ngIf="error" class="alert error">{{error}}</div><button class="btn primary wide" [disabled]="loading">{{loading?'Signing in…':'Sign in'}}</button></form><p class="switch">Don't have an account? <a routerLink="/signup">Create one</a></p></div></div></div>`})
export class LoginComponent { auth=inject(AuthService); router=inject(Router); username='';password='';error='';loading=false;
 submit(){this.error='';this.loading=true;this.auth.login({username:this.username,password:this.password}).subscribe({next:s=>{this.auth.save(s);this.router.navigateByUrl('/');},error:e=>{this.error=e.status===401?'Invalid username or password.':'Could not reach the backend.';this.loading=false;}})} }

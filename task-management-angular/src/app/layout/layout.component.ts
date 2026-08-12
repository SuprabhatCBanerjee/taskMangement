import { Component, OnInit, inject } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { AuthService } from '../core/auth.service';
import { ApiService } from '../core/api.service';

@Component({ selector:'app-layout', standalone:true, imports:[RouterOutlet,RouterLink,RouterLinkActive], template: `
<div class="shell">
  <aside class="sidebar">
    <div class="brand"><span class="brand-mark">✓</span><span>TaskFlow</span></div>
    <div class="workspace"><span class="avatar">{{initial}}</span><div><b>{{username}}</b><small>Personal workspace</small></div></div>
    <nav>
      <a routerLink="/" routerLinkActive="active" [routerLinkActiveOptions]="{exact:true}"><span>⌂</span> Overview</a>
      <a routerLink="/tasks" routerLinkActive="active"><span>▣</span> Tasks</a>
      <a routerLink="/chat" routerLinkActive="active"><span>◌</span> Chat</a>
      <a routerLink="/people" routerLinkActive="active"><span>♙</span> People</a>
      <a routerLink="/groups" routerLinkActive="active"><span>◫</span> Task groups</a>
      <a routerLink="/notifications" routerLinkActive="active"><span>◉</span> Notifications</a>
    </nav>
    <div class="sidebar-bottom"><a routerLink="/profile" routerLinkActive="active"><span>⚙</span> Profile</a><button class="nav-logout" (click)="logout()">↪ Sign out</button></div>
  </aside>
  <main class="main"><header class="topbar"><div><span class="eyebrow">WORKSPACE</span><h2>{{pageTitle}}</h2></div><div class="top-actions"><a class="icon-btn" routerLink="/notifications">◉</a><a class="avatar large" routerLink="/profile">{{initial}}</a></div></header><section class="content"><router-outlet /></section></main>
</div>` })
export class LayoutComponent implements OnInit {
  auth=inject(AuthService); api=inject(ApiService); username=''; initial='U'; pageTitle='Overview';
  ngOnInit(){ const s=this.auth.session; this.username=s?.username||'User'; this.initial=this.username.charAt(0).toUpperCase(); }
  logout(){ this.auth.logout(); }
}

import { Component, OnInit, inject } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ApiService } from '../../core/api.service';
import { Friend } from '../../core/models';
@Component({selector:'app-people',standalone:true,imports:[NgFor,NgIf,FormsModule,RouterLink],template:`
<div class="page-head"><div><span class="eyebrow">PEOPLE</span><h1>Your people</h1><p class="muted">The backend currently supports a simple member relation, so this screen keeps it simple too.</p></div></div>
<section class="card add-member"><div><h3>Add a member</h3><p class="muted">Enter their user ID exactly as it exists in the backend.</p></div><form (ngSubmit)="add()"><input [(ngModel)]="userId" name="userId" placeholder="e.g. john123" required><button class="btn primary">Add member</button></form><div *ngIf="message" class="alert">{{message}}</div></section>
<section class="people-grid"><article class="person-card" *ngFor="let p of people"><span class="avatar large">{{(p.name||p.userId).charAt(0).toUpperCase()}}</span><div><h3>{{p.name || 'Member'}}</h3><p>{{p.userId}}</p></div><a class="btn small" [routerLink]="['/chat']">Message</a></article><div *ngIf="!people.length" class="empty card wide-empty">No members yet.</div></section>`})
export class PeopleComponent implements OnInit {api=inject(ApiService);people:Friend[]=[];userId='';message='';ngOnInit(){this.load()}load(){this.api.members().subscribe(x=>this.people=x||[])}add(){this.message='';this.api.addMember({userId:this.userId}).subscribe({next:ok=>{this.message=ok?'Member added.':'Could not add member.';if(ok){this.userId='';this.load()}},error:()=>this.message='Could not add member.'})}}

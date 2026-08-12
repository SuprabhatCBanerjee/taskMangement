import { Component, OnInit, inject } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../core/api.service';
import { Task, TaskComment } from '../../core/models';
@Component({selector:'app-tasks',standalone:true,imports:[NgFor,NgIf,FormsModule],template:`
<div class="page-head">
    <div>
        <span class="eyebrow">TASKS</span>
        <h1>Workboard</h1>
        <p class="muted">Create, update and track the tasks already supported by your backend.</p>
    </div>
    <button class="btn primary" (click)="openNew()">+ New task</button>
</div>
<div class="toolbar">
    <input class="search" [(ngModel)]="query" placeholder="Search tasks…">
    <select [(ngModel)]="statusFilter"><option value="ALL">All statuses</option>
    <option value="DRAFT">Draft</option><option value="OPEN">Open</option>
    <option value="DONE">Done</option>
</select>
</div>
<div class="task-grid">
    <article class="task-card" *ngFor="let t of filtered">
        <div class="task-top">
            <span class="badge">{{t.taskCategory || 'General'}}</span>
        <button class="ghost" (click)="edit(t)">Edit</button>
    </div>
    <h3>{{t.taskTitle}}</h3>
    <p>{{t.taskDescription || 'No description.'}}</p>
    <div class="meta">
        <span>Priority 
            <b>{{t.taskPriority || 'Normal'}}</b>
        </span>
        <span>Due 
            <b>{{t.dateOfCompeletion || '—'}}</b>
        </span></div>
        <div class="task-bottom">
            <span class="status" [class.done]="isDone(t)">
                {{t.taskStatus || 'OPEN'}}
            </span>
            <div>
                <button class="text-btn" (click)="commentTask(t)">Comments</button>
                <button class="text-btn danger" (click)="remove(t)">Delete</button>
            </div>
        </div>
    </article>
    <div *ngIf="!filtered.length" class="empty card wide-empty">
        No tasks match your filters.
    </div>
</div>
<div class="modal-backdrop" *ngIf="editing">
    <div class="modal">
        <div class="modal-head"><div>
        <span class="eyebrow">TASK</span>
        <h2>{{editing.taskId?'Edit task':'Create task'}}</h2>
    </div>
    <button class="icon-btn" (click)="editing=null">×</button>
</div>
<form (ngSubmit)="save()">
    <label>Title<input [(ngModel)]="editing.taskTitle" name="title" required></label>
    <label>Description<textarea [(ngModel)]="editing.taskDescription" name="description" rows="4"></textarea></label>
    <div class="two"><label>Category<input [(ngModel)]="editing.taskCategory" name="category">
</label>
<label>Priority<select [(ngModel)]="editing.taskPriority" name="priority">
    <option>LOW</option>
    <option>MEDIUM</option>
    <option>HIGH</option>
</select>
</label>
</div>
<div class="two">
    <label>Start<input [(ngModel)]="editing.dateOfStart" name="start" type="date"></label>
    <label>Completion<input [(ngModel)]="editing.dateOfCompeletion" name="end" type="date"></label>
</div><label>Members<input [(ngModel)]="editing.numberOfMembers" name="members"></label>
<div class="modal-actions">
    <button type="button" class="btn" (click)="editing=null">Cancel</button>
    <button class="btn primary">{{editing.taskId?'Save changes':'Create task'}}</button>
</div>
</form>
</div>
</div>
<div class="modal-backdrop" *ngIf="commenting"><div class="modal">
    <div class="modal-head"><div>
        <span class="eyebrow">DISCUSSION</span>
        <h2>{{commenting.taskTitle}}</h2>
    </div>
        <button class="icon-btn" (click)="commenting=null">×</button>
    </div>
        <div class="comment-list">
            <div class="comment" *ngFor="let c of comments">
                <span class="avatar">{{(c.from||'U').charAt(0).toUpperCase()}}</span>
                <div><b>{{c.from || 'User'}}</b><p>{{c.comment}}</p>
                </div>
                </div>
                <div *ngIf="!comments.length" class="empty">No comments yet.</div>
                </div>
                
                <form class="comment-form" (ngSubmit)="addComment()">
                    <input [(ngModel)]="newComment" name="comment" placeholder="Write a comment…" required>
                    <button class="btn primary">Post comment</button>
                    </form>
                    </div>
                    </div>`})


export class TasksComponent implements OnInit {
    api=inject(ApiService);
    tasks:Task[]=[];query='';
    statusFilter='ALL';
    editing:Task|null=null;
    commenting:Task|null=null;
    comments:TaskComment[]=[];
    newComment='';

    get filtered(){
        const q=this.query.toLowerCase();
        return this.tasks.filter(t=>(
            this.statusFilter==='ALL'||(t.taskStatus||'OPEN').toUpperCase()===this.statusFilter)&&(!q||[t.taskTitle,t.taskDescription,t.taskCategory].join(' ').toLowerCase().includes(q)))
        }
    
    ngOnInit(){
        this.load()
    };
    
    load(){
        this.api.tasks().subscribe(x=>this.tasks=x||[])
    };
        
    isDone(t:Task){
        return ['DONE','COMPLETED'].includes((t.taskStatus||'').toUpperCase())
    };
    
    blank():Task{
        return {
            taskTitle:'',taskDescription:'',taskCategory:'General',taskPriority:'MEDIUM',numberOfMembers:'1',dateOfStart:'',dateOfCompeletion:'',taskMedia:[]
        }    
    };
        
    openNew(){
        this.editing=this.blank()
    };
    
    edit(t:Task){
        this.editing={
            ...t,taskMedia:t.taskMedia||[]
        }
    };
    save(){
        if(!this.editing)
            return;
        
        const req=this.editing.taskId?this.api.updateTask(this.editing.taskId,this.editing):this.api.createTask(this.editing);
        
        req.subscribe({
            next:()=>{
                this.editing=null;this.load()
            },error:e=>alert('Could not save task ('+e.status+').')
        })};
        
        remove(t:Task){
            if(!t.taskId||!confirm('Delete this task?'))return;
            
            this.api.deleteTask(t.taskId).subscribe({
                next:()=>this.load(),error:()=>alert('Could not delete task.')
            })
        };
        
        commentTask(t:Task){
            this.commenting=t;
            this.newComment='';
            this.api.comments(t.taskId||'').subscribe(x=>this.comments=x||[])
        };
        
        addComment(){
            if(!this.commenting?.taskId||!this.newComment.trim())return;
            
            this.api.addComment({
                taskId:this.commenting.taskId,comment:this.newComment,from:''}).subscribe({
                    next:()=>{
                        this.newComment='';
                        this.api.comments(this.commenting!.taskId!).subscribe(x=>this.comments=x||[])
                    }})
                }}

import { Routes } from '@angular/router';
import { authGuard } from './core/auth.guard';
import { LayoutComponent } from './layout/layout.component';
import { LoginComponent } from './pages/auth/login.component';
import { SignupComponent } from './pages/auth/signup.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { TasksComponent } from './pages/tasks/tasks.component';
import { ChatComponent } from './pages/chat/chat.component';
import { PeopleComponent } from './pages/people/people.component';
import { ProfileComponent } from './pages/profile/profile.component';
import { NotificationsComponent } from './pages/notifications/notifications.component';
import { TaskGroupsComponent } from './pages/task-groups/task-groups.component';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: '', component: LayoutComponent, canActivate: [authGuard], children: [
    { path: '', component: DashboardComponent },
    { path: 'tasks', component: TasksComponent },
    { path: 'chat', component: ChatComponent },
    { path: 'people', component: PeopleComponent },
    { path: 'groups', component: TaskGroupsComponent },
    { path: 'notifications', component: NotificationsComponent },
    { path: 'profile', component: ProfileComponent }
  ]},
  { path: '**', redirectTo: '' }
];

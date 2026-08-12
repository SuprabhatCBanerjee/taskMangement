import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { APP_CONFIG } from './app-config';
import { AuthResponse, Signup, User, Task, TaskComment, Message, Friend, UserIdRequest, Notification, TaskGroup, UserTaskGroup } from './models';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  readonly base = APP_CONFIG.backendUrl;

  signup(data: Signup) { return this.http.post<boolean>(`${this.base}/public/signup`, data); }
  login(data: {username:string; password:string}) { return this.http.post<AuthResponse>(`${this.base}/public/login`, data); }
  logout() { return this.http.post(`${this.base}/auth/logout`, {}); }
  profile() { return this.http.get<User>(`${this.base}/auth/profile`); }
  updateProfile(id: number, data: User) { return this.http.put<void>(`${this.base}/auth/update_profile/${id}`, data); }

  tasks() { return this.http.get<Task[]>(`${this.base}/auth/get_all_task`); }
  task(id: string) { return this.http.get<Task>(`${this.base}/auth/get-task/${id}`); }
  createTask(data: Task) { return this.http.post<boolean>(`${this.base}/auth/create-task`, data); }
  updateTask(id: string, data: Task) { return this.http.put<boolean>(`${this.base}/auth/update-task/${id}`, data); }
  deleteTask(id: string) { return this.http.delete<boolean>(`${this.base}/auth/delete-task/${id}`); }
  draftTask(data: Task) { return this.http.post<boolean>(`${this.base}/auth/draft-task`, data); }
  addComment(data: TaskComment) { return this.http.post<boolean>(`${this.base}/auth/do_comment`, data); }
  comments(id: string) { return this.http.get<TaskComment[]>(`${this.base}/auth/get-comments/${id}`); }

  addMember(data: UserIdRequest) { return this.http.post<boolean>(`${this.base}/public/add-member`, data); }
  members() { return this.http.get<Friend[]>(`${this.base}/public/get-members`); }

  sendChat(data: Message) { return this.http.post<boolean>(`${this.base}/public/send-chat`, data); }
  chat(userId: string) { return this.http.post<Message[]>(`${this.base}/public/get-chat`, { userId }); }

  createGroup(taskId: string) { return this.http.post<TaskGroup>(`${this.base}/auth/task-groups/task/${taskId}`, {}); }
  groupForTask(taskId: string) { return this.http.get<TaskGroup>(`${this.base}/auth/task-groups/task/${taskId}`); }
  addGroupMember(groupId: number, userId: string) { return this.http.post<boolean>(`${this.base}/auth/task-groups/${groupId}/members`, {userId}); }
  groupMembers(groupId: number) { return this.http.get<UserTaskGroup[]>(`${this.base}/auth/task-groups/${groupId}/members`); }

  notifications() { return this.http.get<Notification[]>(`${this.base}/auth/notifications`); }
  unreadNotifications() { return this.http.get<Notification[]>(`${this.base}/auth/notifications/unread`); }
  markNotification(id: number) { return this.http.post<boolean>(`${this.base}/auth/notifications/${id}/read`, {}); }
  markAllNotifications() { return this.http.post<number>(`${this.base}/auth/notifications/read-all`, {}); }
  deleteNotification(id: number) { return this.http.delete<boolean>(`${this.base}/auth/notifications/${id}`); }
}

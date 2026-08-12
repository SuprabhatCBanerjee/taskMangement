export interface AuthResponse { id: number; userId: string; token: string; username: string; }
export interface Signup { username: string; password: string; phone: string; name: string; email: string; }
export interface User { id?: number; userId: string; username: string; name?: string; email?: string; phone?: string; profilePic?: string; designation?: string; address?: string; roles?: string[]; }
export interface TaskMedia { id?: number; mediaName: string; }
export interface Task { taskId?: string; taskTitle: string; taskDescription: string; userId?: string; groupId?: string; taskCategory: string; taskPriority: string; numberOfMembers: string; taskStatus?: string; createdAt?: string; dateOfStart?: string; dateOfCompeletion?: string; taskMedia: TaskMedia[]; }
export interface TaskComment { id?: number; taskId: string; comment: string; from?: string; }
export interface Message { id?: number; recipientId?: string; content: string; createdAt?: string; sender?: string; }
export interface Friend { userId: string; name: string; }
export interface UserIdRequest { userId: string; }
export interface Notification { id: number; sender?: User; recipient?: User; message: string; notificationType?: string; readStatus?: string; createdAt?: string; }
export interface TaskGroup { taskBoxId: number; createdAt?: string; }
export interface UserTaskGroup { id: number; user?: User; taskGroupModel?: TaskGroup; joindedAt?: string; }
export interface WsMessage { type: 'CHAT'|'JOIN'|'LEAVE'; content: string; sender: string; }

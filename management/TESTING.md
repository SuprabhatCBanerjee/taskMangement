# Task Management - Local Testing Guide

This version keeps the original Spring Boot architecture and endpoint names. Only missing functionality and correctness bugs needed to make the existing features work were completed.

## 1. Start MySQL

Create the database:

```sql
CREATE DATABASE taskmanagement;
```

The default connection is in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanagement
spring.datasource.username=root
spring.datasource.password=blaster
```

Change the password if your local MySQL uses a different password.

## 2. Start Spring Boot

From `management/`:

```bash
./mvnw spring-boot:run
```

or run `ManagementApplication` from the IDE.

The application uses port 8080 unless changed elsewhere.

## 3. Signup

`POST /public/signup`

```json
{
  "username": "john",
  "password": "123456",
  "phone": "9876543210",
  "name": "John",
  "email": "john@example.com"
}
```

Expected: `200` and `true`.

## 4. Login

`POST /public/login`

```json
{
  "username": "john",
  "password": "123456"
}
```

Copy the returned `token`.

For all `/auth/**` and the existing chat/member endpoints, send:

```text
Authorization: Bearer <token>
```

## 5. Authentication

`GET /auth/t1`

Expected: `200` and `working`.

`GET /auth/profile`

Expected: current user profile.

`GET /auth/profile/{id}`

Expected: the requested profile.

`PUT /auth/update_profile/{id}`

Example body:

```json
{
  "username": "john",
  "name": "John Updated",
  "email": "john@example.com",
  "phone": "9999999999",
  "userPic": "profile.png",
  "designation": "Developer",
  "address": "India"
}
```

The password and relationships are preserved.

## 6. Tasks

### Create

`POST /auth/create-task`

```json
{
  "taskTitle": "Build Login Page",
  "taskDescription": "Create login page",
  "taskCategory": "Frontend",
  "taskPriority": "HIGH",
  "numberOfMembers": "2",
  "dateOfStart": "2026-08-12",
  "dateOfCompeletion": "2026-08-20",
  "taskMedia": [
    { "mediaName": "login-design.png" },
    { "mediaName": "wireframe.pdf" }
  ]
}
```

### List

`GET /auth/get_all_task`

### Get one

`GET /auth/get-task/{taskId}`

### Update

`PUT /auth/update-task/{taskId}`

Use the same task JSON as create. The existing task ID and owner are preserved.

### Delete

`DELETE /auth/delete-task/{taskId}`

### Draft

`POST /auth/draft-task`

Use the same task JSON. The saved task status becomes `DRAFT`.

## 7. Comments

### Add comment

`POST /auth/do_comment`

```json
{
  "taskId": "<task-id>",
  "comment": "Started working on this task."
}
```

### Get comments

`GET /auth/get-comments/{taskId}`

## 8. Members

These endpoint names are retained from the original project. They are now protected by JWT even though their URL starts with `/public`.

### Add member

`POST /public/add-member`

```json
{
  "userId": "<other-user-id>"
}
```

### Get members

`GET /public/get-members`

## 9. Chat

### Send chat

`POST /public/send-chat`

```json
{
  "recipientId": "<other-user-id>",
  "content": "Hello!"
}
```

### Get chat

`POST /public/get-chat`

```json
{
  "userId": "<other-user-id>"
}
```

The first call to `get-chat` after receiving a message creates the existing `MessageStatusModel` read record. Empty chats now return an empty list instead of failing.

## 10. WebSocket/STOMP

Endpoint:

```text
http://localhost:8080/ws
```

SockJS/STOMP client:

```javascript
const socket = new SockJS('http://localhost:8080/ws');
const stompClient = Stomp.over(socket);

stompClient.connect({}, () => {
  stompClient.subscribe('/topic/public', message => {
    console.log(JSON.parse(message.body));
  });

  stompClient.send('/app/addUser', {}, JSON.stringify({
    type: 'JOIN',
    sender: 'john',
    content: ''
  }));

  stompClient.send('/app/sendMessage', {}, JSON.stringify({
    type: 'CHAT',
    sender: 'john',
    content: 'Hello WebSocket'
  }));
});
```

Open two clients and subscribe both to `/topic/public`. A message sent by one client should be received by both. Closing a connected client should publish a `LEAVE` event.

## 11. Logout

`POST /auth/logout`

Use the current Bearer token.

Then retry:

`GET /auth/t1`

Expected: `401 Unauthorized`.

## 12. About

`POST /about`

Expected: `About data saved!`.

`POST /bullet`

Expected: `About Bullet Saved!`.

## Final endpoint list

### Public

```text
POST /public/signup
POST /public/login
```

### JWT protected

```text
GET    /auth/t1
POST   /auth/logout
GET    /auth/profile
GET    /auth/profile/{id}
PUT    /auth/update_profile/{id}

POST   /auth/create-task
GET    /auth/get_all_task
GET    /auth/get-task/{taskId}
PUT    /auth/update-task/{taskId}
DELETE /auth/delete-task/{taskId}
POST   /auth/draft-task
POST   /auth/do_comment
GET    /auth/get-comments/{taskId}

POST   /public/add-member
GET    /public/get-members
POST   /public/send-chat
POST   /public/get-chat
```

### WebSocket

```text
/ws
/app/addUser
/app/sendMessage
/topic/public
```

### About

```text
POST /about
POST /bullet
```

## 13. Task groups

Task groups use the existing `TaskGroupModel` and `UserTaskGroup` classes; no separate architecture was introduced.

### Create group for a task

`POST /auth/task-groups/task/{taskId}`

The authenticated user must own the task.

### Get group

`GET /auth/task-groups/task/{taskId}`

### Add member

`POST /auth/task-groups/{groupId}/members`

```json
{
  "userId": "<other-user-id>"
}
```

### Get members

`GET /auth/task-groups/{groupId}/members`

## 14. Notifications

Notifications use the existing `NotificationModel` and are created automatically when:

- a member is added
- a chat message is sent

### Get all

`GET /auth/notifications`

### Get unread

`GET /auth/notifications/unread`

### Mark one as read

`POST /auth/notifications/{id}/read`

### Mark all as read

`POST /auth/notifications/read-all`

### Delete

`DELETE /auth/notifications/{id}`

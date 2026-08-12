# TaskFlow Angular Frontend

A polished Angular frontend for the existing Spring Boot Task Management backend. It deliberately keeps the backend architecture and endpoint names instead of introducing a new API layer or enterprise-style frontend architecture.

## Stack

- Angular 20 standalone components
- TypeScript
- Angular Router
- HttpClient + functional JWT interceptor
- @stomp/stompjs + SockJS for the existing `/ws` STOMP endpoint
- Custom responsive CSS (no UI framework required)

## Backend

The app expects Spring Boot at:

`http://localhost:8080`

The API mappings are already aligned with the supplied backend:

- `POST /public/signup`
- `POST /public/login`
- `POST /auth/logout`
- `GET /auth/profile`
- `PUT /auth/update_profile/{id}`
- `POST /auth/create-task`
- `GET /auth/get-task/{id}`
- `GET /auth/get_all_task`
- `PUT /auth/update-task/{id}`
- `DELETE /auth/delete-task/{id}`
- `POST /auth/draft-task`
- `POST /auth/do_comment`
- `GET /auth/get-comments/{id}`
- `POST /public/add-member`
- `GET /public/get-members`
- `POST /public/send-chat`
- `POST /public/get-chat`
- `POST /auth/task-groups/task/{taskId}`
- `GET /auth/task-groups/task/{taskId}`
- `POST /auth/task-groups/{groupId}/members`
- `GET /auth/task-groups/{groupId}/members`
- `/auth/notifications/**`
- STOMP endpoint `/ws`, destinations `/app/addUser`, `/app/sendMessage`, `/topic/public`

## Run

Requirements: Node.js 20.19+ or 22.12+ and npm.

```bash
npm install
npm start
```

Open `http://localhost:4200`.

Start the Spring Boot backend first.

## Main screens

- Login / Signup
- Overview dashboard
- Task workboard with create/edit/delete/comments
- Private chat and live STOMP public room
- People/member management
- Task groups
- Notifications
- Profile

## Notes

The frontend intentionally does not add Redux/NgRx, a repository pattern, a separate domain layer, Tailwind, a gateway, or another backend abstraction. `ApiService` maps directly to the existing Spring Boot controllers, while `WsService` maps directly to the existing STOMP configuration.


## WebSocket browser fix

If the browser reports `ReferenceError: global is not defined` from `sockjs-client`, this project defines `global` before Angular/SockJS is loaded. No Node polyfill package is required.

The STOMP/SockJS connection remains:
- SockJS endpoint: `http://localhost:8080/ws`
- Subscribe: `/topic/public`
- Send user: `/app/addUser`
- Send message: `/app/sendMessage`

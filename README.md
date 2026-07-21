# 📌 API 명세서

### 1. 유저 (User) API
| 기능 | Method | URL | Request Body | Response Body | Status Code |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 회원가입 | `POST` | `/users/signup` | `username`, `email`, `password` | `id`, `username`, `email` | 201 Created |
| 유저 생성 | `POST` | `/users` | `username`, `email`, `password` | `id`, `username`, `email` | 201 Created |
| 유저 전체 조회 | `GET` | `/users` | 없음 | `[ { id, username, email }, ... ]` | 200 OK |
| 유저 단건 조회 | `GET` | `/users/{usersId}` | 없음 | `id`, `username`, `email` | 200 OK |
| 유저 정보 수정 | `PUT` | `/users/{usersId}` | `username`, `email` | `id`, `username`, `email` | 200 OK |
| 유저 삭제 | `DELETE` | `/users/{usersId}` | 없음 | 없음 | 204 No Content |

### 2. 일정 (Schedule) API
| 기능 | Method | URL | Request Body | Response Body | Status Code |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 일정 생성 | `POST` | `/schedules` | `userId`, `title`, `contents` | `id`, `userId`, `title`, `contents`, `createdAt`, `modifiedAt` | 201 Created |
| 일정 전체 조회 | `GET` | `/schedules` | 없음 | `[ { id, title, contents, ... }, ... ]` | 200 OK |
| 일정 단건 조회 | `GET` | `/schedules/{scheduleId}` | 없음 | `id`, `userId`, `title`, `contents`, `createdAt`, `modifiedAt` | 200 OK |
| 일정 수정 | `PUT` | `/schedules/{scheduleId}` | `title`, `contents` | `id`, `userId`, `title`, `contents`, ... | 200 OK |
| 일정 삭제 | `DELETE` | `/schedules/{scheduleId}` | 없음 | 없음 | 204 No Content |# user-todo-comment-api

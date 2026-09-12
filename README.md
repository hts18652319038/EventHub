# EventHub - 大事件后台管理系统

> 一个基于 **Spring Boot + Vue 3** 开发的前后端分离内容管理系统，实现用户认证、文章分类管理、文章管理、个人资料管理、文件上传等功能。

## 📖 项目简介

**EventHub** 是一个前后端分离的“大事件”内容管理系统。

项目采用前后端分离架构：

* 后端基于 **Spring Boot 3 + MyBatis + MySQL**
* 前端基于 **Vue 3 + Vite + Element Plus**
* 使用 **JWT** 完成用户身份认证
* 使用 **Redis** 管理登录 Token
* 使用 **Pinia** 管理前端状态
* 使用 **Axios** 完成前后端通信
* 使用 **PageHelper** 实现文章分页查询
* 使用 **Quill Editor** 实现富文本文章编辑
* 使用 **阿里云 OSS** 完成图片上传与存储

项目包含完整的用户、文章分类、文章以及个人中心等基础业务模块，适合作为 Spring Boot + Vue 前后端分离项目的学习与实践案例。

---

## 🛠 技术栈

### 后端

| 技术                  | 说明             |
| ------------------- | -------------- |
| Spring Boot 3.2.5   | 后端基础框架         |
| Spring MVC          | RESTful Web 接口 |
| MyBatis             | 持久层框架          |
| MySQL               | 关系型数据库         |
| Redis               | Token 存储       |
| JWT                 | 用户身份认证         |
| PageHelper          | 分页查询           |
| Hibernate Validator | 参数校验           |
| Lombok              | 简化 Java 实体类代码  |
| Maven               | 项目构建与依赖管理      |
| Aliyun OSS          | 图片/文件云存储       |

### 前端

| 技术           | 说明      |
| ------------ | ------- |
| Vue 3        | 前端核心框架  |
| Vite         | 前端构建工具  |
| Vue Router   | 前端路由    |
| Pinia        | 状态管理    |
| Element Plus | UI 组件库  |
| Axios        | HTTP 请求 |
| Sass         | CSS 预处理 |
| Vue Quill    | 富文本编辑器  |

---

## ✨ 功能模块

### 👤 用户模块

* 用户注册
* 用户登录
* JWT 身份认证
* Redis Token 管理
* 获取当前用户信息
* 修改个人基本资料
* 修改用户头像
* 修改登录密码
* 登录状态失效处理
* Token 持久化

### 📂 文章分类

* 查询文章分类
* 新增文章分类
* 修改文章分类
* 删除文章分类
* 分类数据表格展示
* 表单数据校验

### 📝 文章管理

* 文章列表查询
* 分页查询
* 按文章分类筛选
* 按发布状态筛选
* 查询文章详情
* 新增文章
* 发布文章
* 保存草稿
* 后端文章修改接口
* 后端文章删除接口
* 富文本内容编辑
* 文章封面上传

### 🖼 文件上传

* 图片上传
* UUID 文件名生成
* 阿里云 OSS 云存储
* 返回图片公网访问地址
* 支持用户头像上传
* 支持文章封面上传

### 🔐 权限与请求处理

* Axios 请求统一封装
* 请求自动携带 Authorization Token
* 后端 JWT 校验
* Redis Token 有效性校验
* 401 未登录统一处理
* API 业务异常统一提示
* 登录失效自动跳转登录页

---

## 🏗 项目结构

```text
EventHub
│
├── EventHub                 # Spring Boot 后端项目
│   ├── src
│   │   └── main
│   │       ├── java
│   │       │   └── com.xzit
│   │       │       ├── controller      # Controller 控制层
│   │       │       ├── mapper          # MyBatis Mapper
│   │       │       ├── pojo            # 实体类
│   │       │       ├── service         # Service 业务层
│   │       │       └── utils           # JWT、MD5、OSS 等工具类
│   │       │
│   │       └── resources
│   │           └── application.yml     # Spring Boot 配置
│   │
│   └── pom.xml
│
├── EventHub-Front           # Vue 3 前端项目
│   ├── public
│   ├── src
│   │   ├── api              # API 接口封装
│   │   ├── assets           # 静态资源
│   │   ├── router           # Vue Router
│   │   ├── stores           # Pinia 状态管理
│   │   ├── utils            # Axios 请求封装
│   │   ├── views
│   │   │   ├── article      # 文章及分类管理
│   │   │   └── user         # 用户个人中心
│   │   ├── App.vue
│   │   └── main.js
│   │
│   ├── package.json
│   └── vite.config.js
│
└── README.md
```

---

## ⚙️ 环境要求

运行项目之前，请确保本地已经安装：

```text
JDK 17+
Maven 3.8+
MySQL 8.x
Redis
Node.js 20.19+ / 22.12+
npm
```

推荐开发工具：

```text
IntelliJ IDEA
WebStorm / VS Code
Navicat / DataGrip
Redis Desktop Manager
```

---

## 🚀 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/hts18652319038/EventHub.git

cd EventHub
```

---

## 🗄 数据库配置

项目默认使用 MySQL 数据库：

```text
big_event
```

首先创建数据库：

```sql
CREATE DATABASE big_event
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
```

然后在：

```text
EventHub/src/main/resources/application.yml
```

中修改自己的数据库配置：

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/big_event
    username: root
    password: YOUR_PASSWORD
```

> 请根据自己的 MySQL 环境修改用户名和密码。

---

## 🔴 Redis 配置

项目登录认证使用 Redis 保存 Token。

默认配置：

```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
```

启动后端项目之前，请确保 Redis 服务已经启动。

Windows / Linux 环境均可使用：

```bash
redis-server
```

---

## ☁️ 阿里云 OSS 配置

项目使用 **阿里云 OSS** 存储用户头像和文章封面。

为了避免将 AccessKey 直接写入代码，项目从环境变量中读取 OSS 凭证。

需要配置：

```text
OSS_ACCESS_KEY_ID
OSS_ACCESS_KEY_SECRET
```

### Windows PowerShell

```powershell
$env:OSS_ACCESS_KEY_ID="your_access_key_id"
$env:OSS_ACCESS_KEY_SECRET="your_access_key_secret"
```

### Windows CMD

```cmd
set OSS_ACCESS_KEY_ID=your_access_key_id
set OSS_ACCESS_KEY_SECRET=your_access_key_secret
```

### Linux / macOS

```bash
export OSS_ACCESS_KEY_ID=your_access_key_id
export OSS_ACCESS_KEY_SECRET=your_access_key_secret
```

配置完成后再启动 Spring Boot 项目。

> 不要将真实的 AccessKey ID、AccessKey Secret 上传到 GitHub。

---

# ▶️ 启动后端

进入后端目录：

```bash
cd EventHub
```

使用 Maven 启动：

```bash
mvn spring-boot:run
```

也可以直接在 IDEA 中运行 Spring Boot 启动类。

后端默认地址：

```text
http://localhost:8080
```

---

# ▶️ 启动前端

打开新的终端，进入前端目录：

```bash
cd EventHub-Front
```

安装依赖：

```bash
npm install
```

启动开发服务器：

```bash
npm run dev
```

然后根据 Vite 控制台输出地址访问项目。

---

## 🔄 前后端代理

前端通过 Vite Proxy 将：

```text
/api/*
```

请求代理到：

```text
http://localhost:8080
```

例如：

```text
前端请求：

/api/user/login

↓

Vite Proxy

↓

后端：

http://localhost:8080/user/login
```

因此开发环境下无需单独修改每个接口的服务器地址。

---

# 🔐 用户认证流程

系统使用：

```text
JWT + Redis
```

完成登录认证。

基本流程：

```text
用户登录
   ↓
后端验证用户名和密码
   ↓
生成 JWT Token
   ↓
Token 保存到 Redis
   ↓
Token 返回前端
   ↓
Pinia 持久化保存 Token
   ↓
Axios 请求拦截器自动添加 Authorization
   ↓
后端校验 Token
   ↓
访问受保护接口
```

当 Token 无效或服务器返回：

```text
HTTP 401
```

前端会提示用户重新登录，并跳转至登录页面。

---

# 📡 主要 API

## 用户

| Method | API                  | 功能       |
| ------ | -------------------- | -------- |
| POST   | `/user/register`     | 用户注册     |
| POST   | `/user/login`        | 用户登录     |
| GET    | `/user/userInfo`     | 获取当前用户信息 |
| PUT    | `/user/update`       | 修改用户资料   |
| PATCH  | `/user/updateAvatar` | 修改头像     |
| PATCH  | `/user/updatePwd`    | 修改密码     |

---

## 文章分类

| Method | API                | 功能     |
| ------ | ------------------ | ------ |
| GET    | `/category`        | 查询分类列表 |
| GET    | `/category/detail` | 查询分类详情 |
| POST   | `/category`        | 新增分类   |
| PUT    | `/category`        | 修改分类   |
| DELETE | `/category`        | 删除分类   |

---

## 文章

| Method | API               | 功能     |
| ------ | ----------------- | ------ |
| GET    | `/article`        | 分页查询文章 |
| GET    | `/article/detail` | 查询文章详情 |
| POST   | `/article`        | 新增文章   |
| PUT    | `/article`        | 修改文章   |
| DELETE | `/article`        | 删除文章   |

分页接口支持：

```text
pageNum
pageSize
categoryId
state
```

例如：

```text
GET /article?pageNum=1&pageSize=10&categoryId=1&state=已发布
```

---

## 文件上传

| Method | API       | 功能           |
| ------ | --------- | ------------ |
| POST   | `/upload` | 上传图片到阿里云 OSS |

表单字段：

```text
file
```

上传成功后返回图片访问地址。

---

# 🎨 前端页面

目前前端主要包括：

```text
/login
```

用户登录 / 注册页面。

登录后进入后台管理布局。

### 文章管理

```text
/article/manage
```

支持：

* 文章列表
* 分类筛选
* 发布状态筛选
* 分页
* 添加文章
* 富文本编辑
* 文章封面上传
* 发布 / 草稿状态

### 文章分类

```text
/article/category
```

支持：

* 分类查询
* 新增分类
* 编辑分类
* 删除分类

### 基本资料

```text
/user/info
```

支持修改：

* 用户昵称
* 邮箱

### 用户头像

```text
/user/avatar
```

支持：

* 图片选择
* OSS 图片上传
* 修改用户头像

### 修改密码

```text
/user/resetPassword
```

支持：

* 原密码校验
* 新密码修改
* 两次密码一致性校验
* 修改完成后重新登录

---

# 💡 项目特点

### 前后端分离

Vue 和 Spring Boot 完全分离，通过 RESTful API 进行通信。

### JWT + Redis 登录认证

使用 JWT 保存用户身份信息，同时利用 Redis 管理 Token 生命周期。

相比单纯 JWT，可以实现 Token 主动失效等功能。

### Axios 统一请求封装

通过 Axios Interceptor 统一完成：

```text
Token 添加
业务状态码判断
异常处理
401 登录失效处理
```

避免每个请求重复编写认证代码。

### Pinia 状态管理

使用 Pinia 保存：

```text
Token
用户信息
```

并使用持久化方案保存用户登录状态。

### MyBatis 数据访问

通过：

```text
Controller
    ↓
Service
    ↓
Mapper
    ↓
MySQL
```

实现清晰的分层架构。

### 分页查询

文章列表使用 PageHelper 实现服务端分页，并支持：

```text
文章分类筛选
+
发布状态筛选
+
分页
```

### 富文本编辑

文章编辑页面集成：

```text
Vue Quill
```

可以编辑富文本文章内容。

### OSS 图片存储

用户头像和文章封面均可上传至阿里云 OSS，避免将图片直接存储在应用服务器。

---

# 📦 前端构建

开发环境：

```bash
npm run dev
```

生产环境构建：

```bash
npm run build
```

构建完成后文件位于：

```text
dist/
```

本地预览构建结果：

```bash
npm run preview
```

---

# 🔒 安全说明

生产环境部署时建议注意以下事项：

1. 不要在代码或 Git 仓库中保存 MySQL 密码。
2. 不要上传阿里云 OSS AccessKey。
3. 数据库密码建议通过环境变量或配置中心管理。
4. JWT Secret 建议使用环境变量管理。
5. 正式环境建议启用 HTTPS。
6. OSS Bucket 应合理设置访问权限。
7. Redis 正式部署时应配置密码并限制外网访问。

---

# 🗺 后续计划

后续可以继续完善：

* [ ] 完善文章编辑页面交互
* [ ] 完善文章删除页面交互
* [ ] 增加文章详情页面
* [ ] 增加全局路由权限守卫
* [ ] 增加统一异常处理
* [ ] 增加接口文档 Swagger / Knife4j
* [ ] 增加操作日志
* [ ] 增加角色权限管理
* [ ] 增加 Docker 部署
* [ ] 增加前后端生产环境部署配置
* [ ] 优化登录安全机制
* [ ] 完善单元测试

---

# 📚 项目用途

本项目主要用于学习和实践：

* Spring Boot 项目开发
* Vue 3 前端开发
* 前后端分离架构
* RESTful API 设计
* MyBatis 数据库操作
* JWT 登录认证
* Redis 实际应用
* Axios 请求封装
* Pinia 状态管理
* 文件上传
* 阿里云 OSS
* 前后端接口联调

你的支持是项目持续完善的动力。

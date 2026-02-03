<div align="center">
	<h1>智能投喂系统（smart-farming + fish_plus）</h1>
</div>

> 这是一个“前后端分离”的智能投喂演示项目：前端提供鱼塘地图/任务/历史等页面；后端提供登录、动态菜单、鱼塘数据、任务与历史接口，并支持 WebSocket 推送。

### 平台简介
- 采用前后端分离模式
  - **前端**：`smart-farming`（Vue3 + Vite + Ant Design Vue）
  - **后端**：`fish_plus`（Spring Boot + MyBatis-Plus）
- 支持多账号联调（`zntw` / `lida` / `system`）
  - 不同账号返回不同的菜单树与首页页面（动态路由）
- 鱼塘相关核心能力
  - 鱼塘分布图（PoolMap）
  - 鱼塘信息（历史养殖信息分页）
  - 任务管理（下发/停止/查询/删除）
  - 历史投喂/历史任务列表
- 接口容错与联调体验优化
  - 前端统一规范化请求路径，避免 `No static resource ...`
  - 后端关键接口兼容 `/api/...` 与不带 `/api` 的路径，减少路径差异带来的问题

---

### 内置功能（本项目实际用到的）
1. 登录/获取用户信息/身份列表（联调模式）
2. 动态菜单（不同账号不同菜单与路由）
3. 鱼塘分布图（含一组/二组）
4. 鱼塘信息分页（`poolHistoryConfig`）
5. 任务管理（批量下发、停止每日投喂、任务列表、批量删除）
6. 历史投喂/历史任务展示
7. 小车状态/位置查询（接口轮询 + 可选 WebSocket）

---

### 核心技术栈
| 技术栈 | 说明 |
|---|---|
| Java | 21（`fish_plus`） |
| Spring Boot | 3.x（`fish_plus`） |
| MyBatis-Plus | 3.x（`fish_plus`） |
| MySQL | 业务数据（鱼塘/任务/历史） |
| WebSocket | 状态推送（可选） |
| Vue | 3.x（`smart-farming`） |
| Vite | 5.x（`smart-farming`） |
| Ant Design Vue | UI 组件库 |
| Pinia / Vue Router | 状态管理 / 路由 |
| Axios | 请求封装（含拦截器与路径规范化） |

---

### 后端工程结构（fish_plus）
><font size=4>**fish_plus**</font>
>
> ├── `src/main/java/com/shang/fish_plus/controller` &emsp; _**接口层（登录/菜单/鱼塘/任务等）**_  
> ├── `src/main/java/com/shang/fish_plus/service` &emsp; _**业务服务层**_  
> ├── `src/main/java/com/shang/fish_plus/mapper` &emsp; _**MyBatis Mapper**_  
> ├── `src/main/java/com/shang/fish_plus/entity` &emsp; _**实体类**_  
> ├── `src/main/java/com/shang/fish_plus/websocket` &emsp; _**WebSocket 处理器**_  
> └── `src/main/resources/application.properties` &emsp; _**配置（端口/DB/日志等）**_

### 前端工程结构（smart-farming）
><font size=4>**smart-farming**</font>
>
> ├── `src/api` &emsp; _**接口封装**_  
> ├── `src/lib/axios.js` &emsp; _**axios 封装/拦截器/路径规范化**_  
> ├── `src/router` &emsp; _**路由（含 smart0 各页面）**_  
> ├── `src/views/smart0` &emsp; _**智能投喂页面（zntw/lida 两套页面）**_  
> └── `vite.config.js` &emsp; _**开发代理配置**_

---

## 本地启动（推荐联调方式）

### 1) 启动后端 `fish_plus`
- 端口：`8888`（见 `fish_plus/src/main/resources/application.properties`）

### 2) 启动前端 `smart-farming`

```bash
cd smart-farming
npm install
npm run dev
```

开发环境变量（开发）：
- `smart-farming/.env.development`
  - `VITE_APP_API_URL=/api`
  - `VITE_APP_API_PROXY_TARGET=http://localhost:8888`

---

## 常见问题（FAQ）

### 1) `No static resource oauth/token` / `No static resource pool-history/all`
原因：请求路径未命中 Controller，Spring Boot 才会按静态资源处理并报错。

排查方式：
1. 浏览器 F12 → Network
2. 点请求看 **Request URL** 是否指向 `http://localhost:8888/...`
3. 点 **Response** 看返回 JSON

### 2) lida “鱼塘信息”页面空白但接口有数据
原因：页面取值路径错误（应使用 `res.data.records / res.data.total`）。



账户：lida

密码：123456

账户：zntw

密码：123456
# 尚庭公寓 · Shangting Apartment

![尚庭公寓](docs/images/banner.png)

**一个前后端分离的公寓租赁平台**：移动端提供找房、看房预约、我的租约；后台管理系统提供公寓（房源）管理、房间管理、租赁管理、属性管理与员工管理。项目基于尚硅谷《尚庭公寓》教程的业务与数据库设计复刻实现，代码为本仓库独立编写，用于学习与二次开发。

<p>
<img alt="Java" src="https://img.shields.io/badge/Java-17-2b6cb0?logo=openjdk&logoColor=white" />
<img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-3.2.5-6db33f?logo=springboot&logoColor=white" />
<img alt="MyBatis-Plus" src="https://img.shields.io/badge/MyBatis--Plus-3.5.7-1f6feb" />
<img alt="MySQL" src="https://img.shields.io/badge/MySQL-8.0-4479a1?logo=mysql&logoColor=white" />
<img alt="Redis" src="https://img.shields.io/badge/Redis-7-dc382d?logo=redis&logoColor=white" />
<img alt="MinIO" src="https://img.shields.io/badge/MinIO-S3-c72e49?logo=minio&logoColor=white" />
<img alt="Vue" src="https://img.shields.io/badge/Vue-3.4-42b883?logo=vuedotjs&logoColor=white" />
<img alt="License" src="https://img.shields.io/badge/License-MIT-green" />
</p>

## 项目特性

- **后台管理端**：公寓、房间、标签、配套、属性、杂费、支付方式、租期、看房预约、租约、员工岗位全流程管理，支持发布/下架、逻辑删除。
- **移动端接口**：手机验证码登录（演示模式固定验证码）、多条件找房（区域 / 租金区间 / 关键词）、房间详情、预约看房、我的预约、我的租约、浏览历史。
- **对象存储**：图片统一上传至 MinIO，Bucket 自动创建并设置公共读策略，返回可直接访问的 URL。
- **接口文档**：Knife4j（OpenAPI 3）在线调试，后台端与移动端分组展示。
- **鉴权**：JWT + 拦截器区分 ADMIN / APP 两类令牌，无状态、可横向扩展。
- **工程结构**：Maven 多模块（common / model / web），统一响应体、全局异常处理、分页插件、字段自动填充、枚举自动映射。

## 技术选型

| 分层 | 技术 |
| --- | --- |
| 后端框架 | Spring Boot 3.2.5、Spring MVC、Bean Validation |
| 持久层 | MyBatis-Plus 3.5.7（分页插件、逻辑删除、自动填充、@EnumValue） |
| 数据库 | MySQL 8.0（utf8mb4，InnoDB） |
| 缓存 | Redis 7（短信验证码、登录限流位） |
| 对象存储 | MinIO（兼容 S3 协议） |
| 鉴权 | JJWT 0.12.5 |
| 接口文档 | Knife4j 4.5.0（OpenAPI 3） |
| 前端 | Vue 3.4 + Vite 5 + Element Plus 2.7 + Axios |
| 部署 | Docker Compose（MySQL / Redis / MinIO）、Nginx |

## 目录结构

```
shangting-apartment
├── server                     # 后端（Maven 多模块）
│   ├── lease-common           # 统一响应、异常、JWT、拦截器、MyBatis-Plus / MinIO 配置
│   ├── lease-model            # 实体、枚举、VO
│   └── lease-web              # Controller / Service / Mapper、启动类、配置
├── admin-ui                   # 后台管理前端（Vue3 + Element Plus）
├── sql                        # 数据库初始化脚本（建表 + 演示数据）
├── docs/images                # README 配图
└── docker-compose.yml         # 本地基础设施
```

## 快速开始

### 1. 启动基础设施

```bash
docker compose up -d
```

启动后：

| 服务 | 地址 | 账号 |
| --- | --- | --- |
| MySQL | `localhost:3306`，库 `lease` | root / 123456 |
| Redis | `localhost:6379` | 无密码 |
| MinIO API | `http://localhost:9000` | minioadmin / minioadmin |
| MinIO 控制台 | `http://localhost:9001` | minioadmin / minioadmin |

> 首次启动 MySQL 会自动执行 `sql/lease.sql` 完成建库建表与演示数据导入。若使用已有 MySQL，手动执行该脚本即可。

### 2. 启动后端

```bash
cd server
mvn -DskipTests package
java -jar lease-web/target/lease-web-1.0.0.jar
```

默认端口 `8080`，可通过环境变量覆盖数据库、Redis、MinIO、JWT 配置：

| 变量 | 默认值 |
| --- | --- |
| `DB_HOST` / `DB_PORT` / `DB_NAME` | localhost / 3306 / lease |
| `DB_USER` / `DB_PASSWORD` | root / 123456 |
| `REDIS_HOST` / `REDIS_PORT` | localhost / 6379 |
| `MINIO_ENDPOINT` | http://localhost:9000 |
| `MINIO_ACCESS_KEY` / `MINIO_SECRET_KEY` / `MINIO_BUCKET` | minioadmin / minioadmin / lease |
| `JWT_SECRET` | 内置默认值（生产请替换） |

接口文档：`http://localhost:8080/doc.html`（分组：后台管理端 / 移动端）。

### 3. 启动后台管理前端

```bash
cd admin-ui
npm install
npm run dev
```

访问 `http://localhost:5173`，默认账号：

- 管理员：`admin / 123456`
- 员工：`manager / 123456`

Vite 已配置 `/admin`、`/app` 代理到 `http://localhost:8080`。

### 4. 移动端接口联调

演示模式（`SMS_MOCK=true`）下发送验证码接口会直接返回验证码，默认 `1234`：

```bash
# 获取验证码
curl -X POST "http://localhost:8080/app/code?phone=13800000000"

# 登录
curl -X POST http://localhost:8080/app/login \
  -H "Content-Type: application/json" \
  -d '{"phone":"13800000000","code":"1234"}'

# 找房（区域 + 租金区间 + 关键词）
curl "http://localhost:8080/app/room/list?districtId=2&minRent=2000&maxRent=4000&pageNum=1&pageSize=10"
```

业务接口需携带 `Authorization: Bearer <token>`。

## 核心接口一览

| 模块 | 方法与路径 | 说明 |
| --- | --- | --- |
| 登录 | `POST /admin/login` | 后台登录，返回 JWT |
| 公寓 | `GET /admin/apartment/page` | 分页查询（名称 / 区域 / 发布状态） |
| 公寓 | `POST /admin/apartment/saveOrUpdate` | 保存公寓及其图片、配套、标签、杂费 |
| 公寓 | `PUT /admin/apartment/release/{id}/{status}` | 发布 / 下架 |
| 房间 | `GET /admin/room/page` / `GET /admin/room/detail/{id}` | 房间列表与详情 |
| 房间 | `POST /admin/room/saveOrUpdate` | 保存房间及属性、配套、标签、支付方式、租期 |
| 属性 | `GET /admin/attr/key/list`、`/admin/attr/value/list` | 属性名 / 属性值 |
| 杂费 | `GET /admin/fee/key/list`、`/admin/fee/value/list` | 杂费名 / 杂费值 |
| 预约 | `GET /admin/appointment/page`、`PUT /admin/appointment/status/{id}/{status}` | 预约列表与状态变更 |
| 租约 | `GET /admin/agreement/page`、`POST /admin/agreement/saveOrUpdate` | 租约管理与签约 |
| 文件 | `POST /admin/file/upload` | 上传图片到 MinIO |
| 移动端 | `GET /app/room/list` | 多条件找房 |
| 移动端 | `POST /app/appointment/submit` | 提交看房预约 |
| 移动端 | `GET /app/agreement/list` | 我的租约 |
| 移动端 | `GET /app/history/list` | 浏览历史 |

完整参数与示例见 Knife4j 文档。

## 数据库设计

共 28 张表：地区（省 / 市 / 区）、公寓、房间、图片、标签、配套、属性名 / 值、杂费名 / 值、支付方式、租期、员工 / 岗位、移动端用户、看房预约、租约、浏览历史，以及公寓与房间各自的配套 / 标签 / 属性 / 杂费 / 支付方式 / 租期关联表。

关键规则：

- 主键自增，业务表统一 `create_time`、`update_time`、`is_deleted`（逻辑删除）。
- 公寓与房间的“属性、配套、标签”通过关联表多对多维护，保存时先清理旧关系再写入，避免脏数据。
- 房间租金 `DECIMAL(10,2)`，租约记录租期快照（租金、押金、支付方式、起止日期），与房间当前价格解耦。

## 部署提示

1. 前端执行 `npm run build`，产物在 `admin-ui/dist`，由 Nginx 托管并反向代理 `/admin`、`/app` 到后端。
2. 生产环境务必替换 `JWT_SECRET`、数据库密码、MinIO 密钥，并关闭 `SMS_MOCK` 接入真实短信服务。
3. MinIO 建议配置独立域名或 CDN；开发环境已自动将 Bucket 设置为公共读。

## 致谢

业务原型与数据库设计参考尚硅谷《尚庭公寓》Java 实战教程（BV1At421K7gP），本项目代码为独立实现，仅用于学习交流。

## License

[MIT](LICENSE) © 桑杰逊

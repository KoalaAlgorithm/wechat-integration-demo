# 运维部署手册（简版）

本文档仅面向运维同事，保留以下内容：

- 部署
- 环境变量
- 启动
- 健康检查

---

## 1. 部署说明

本系统包含两个独立 Spring Boot 服务：

- `wechat-backend-service`（后端接收与解析服务，默认端口 `8081`）
- `wechat-agent-assistant`（发送端服务，默认端口 `8080`）

建议部署顺序：

1. Nacos（可选，但推荐）
2. `wechat-backend-service`
3. `wechat-agent-assistant`

建议目录结构（示例）：

```text
/opt/wechat-integration/
  ├─ wechat-backend-service/
  └─ wechat-agent-assistant/
```

---

## 2. 环境变量

以下变量主要作用于 `wechat-backend-service`（Nacos 相关）：

- `NACOS_SERVER_ADDR`：Nacos 地址（默认：`127.0.0.1:8848`）
- `NACOS_USERNAME`：Nacos 用户名（默认：`nacos`）
- `NACOS_PASSWORD`：Nacos 密码（默认：`nacos`）
- `NACOS_NAMESPACE`：Nacos 命名空间 ID（默认空）
- `NACOS_DISCOVERY_GROUP`：注册中心分组（默认：`DEFAULT_GROUP`）
- `NACOS_CONFIG_GROUP`：配置中心分组（默认：`DEFAULT_GROUP`）

发送端如需修改后端目标地址，可调整 `wechat-agent-assistant` 的配置：

- `backend.base-url`（默认：`http://localhost:8081`）
- `backend.ingest-path`（默认：`/api/chat-records/ingest`）

---

## 3. 启动方式

以下命令在各自项目目录执行。

### 3.1 Maven 直接启动

后端：

```bash
mvn spring-boot:run
```

发送端：

```bash
mvn spring-boot:run
```

### 3.2 打包后启动

后端：

```bash
mvn -DskipTests clean package
java -jar target/wechat-backend-service-1.0.0.jar
```

发送端：

```bash
mvn -DskipTests clean package
java -jar target/wechat-agent-assistant-1.0.0.jar
```

---

## 4. 健康检查

### 4.1 端口检查

- 发送端：`8080`
- 后端：`8081`

示例（Linux）：

```bash
ss -lntp | grep -E "8080|8081"
```

### 4.2 HTTP 检查（发送端）

```bash
curl -s "http://127.0.0.1:8080/assistant/target"
```

预期：返回 JSON，包含 `targetUrl` 字段。

### 4.3 HTTP 检查（后端）

```bash
curl -s -X POST "http://127.0.0.1:8081/api/chat-records/ingest" \
  -H "Content-Type: application/json" \
  -d "[{\"key1\":\"ops_u001\",\"key2\":\"ops_user\",\"key3\":\"text\",\"key4\":\"health-check\",\"key5\":\"2026-04-21 12:00:00\",\"key6\":\"ops_group\"}]"
```

预期：HTTP 200，响应 JSON 中包含：

- `message`
- `total`
- `parsed`

### 4.4 Nacos 注册检查（若启用 Nacos）

在 Nacos 控制台确认服务存在：

- `wechat-backend-service`

若服务未注册，请检查：

1. `NACOS_SERVER_ADDR` 是否可达
2. 用户名/密码是否正确
3. 防火墙和端口策略是否放通

---

## 5. 运行建议

- 建议使用进程管理工具（systemd / supervisor）托管 Java 进程
- 建议收集启动日志与错误日志，便于故障排查
- 建议在变更后先执行第 4 节健康检查再对外放量

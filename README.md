# microservice-demo2

Spring Cloud 微服务实验项目：基于 Eureka 服务注册发现，实现 RestTemplate / OpenFeign 远程调用与客户端负载均衡。

## 技术栈

| 组件 | 版本 |
|------|------|
| Spring Boot | 4.0.3 |
| Spring Cloud | 2025.1.1 |
| JDK | 17 |
| 注册中心 | Netflix Eureka |

## 项目结构

```
├── Eureka_Service_18000/       # 注册中心（18000）
├── Service_Provider_11000/     # 服务提供者实例1（11000）
├── Service_Provider_11001/     # 服务提供者实例2（11001）
├── Service_Consumer_16000/     # 服务消费者（16000）
├── Service_Entity/             # 公共实体类
└── test.http                   # HTTP 接口测试文件
```

| 模块 | 端口 | 说明 |
|------|------|------|
| Eureka_Service_18000 | 18000 | 注册中心 |
| Service_Provider_11000 | 11000 | 提供者实例1（默认用户：小明） |
| Service_Provider_11001 | 11001 | 提供者实例2（默认用户：小红） |
| Service_Consumer_16000 | 16000 | 消费者 |

## 快速启动

按以下顺序在 IDEA 中运行各模块主启动类：

1. `EurekaApplication18000`
2. `ProviderApplication11000`
3. `ProviderApplication11001`
4. `ConsumerApplication16000`

Eureka 控制台：http://localhost:18000

## 实验功能

### RestTemplate 远程调用

| 方法 | 地址 |
|------|------|
| GET | http://localhost:16000/rest/user/getUserById/1 |
| POST | http://localhost:16000/rest/user/addUser |
| PUT | http://localhost:16000/rest/user/updateUser |
| DELETE | http://localhost:16000/rest/user/deleteUser/2 |

POST/PUT/DELETE 请使用 `test.http`、Postman 或 Apifox 测试。

### OpenFeign 远程调用

将上述地址中的 `/rest/user/` 替换为 `/feign/user/` 即可。

### 负载均衡演示

```
http://localhost:16000/rest/user/lb-demo/10
http://localhost:16000/feign/user/lb-demo/10
```

在 `Service_Consumer_16000/src/main/resources/application.yml` 中切换策略：

```yaml
demo:
  loadbalancer:
    strategy: round-robin   # 轮询（默认）
    # strategy: random      # 随机
    # strategy: minimum-port  # 自定义：最小端口优先
```

修改后需重启消费者服务。

## 负载均衡策略实现

| 策略 | 配置值 | 实现类 |
|------|--------|--------|
| 轮询 | `round-robin` | Spring Cloud 默认 RoundRobinLoadBalancer |
| 随机 | `random` | `RandomLoadBalancerConfiguration` |
| 最小端口优先 | `minimum-port` | `MinimumPortLoadBalancer` |

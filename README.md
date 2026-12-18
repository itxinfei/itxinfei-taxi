<p align="center"><img src="docs/brand/banner.png" alt="心飞约车 · ITXINFEI TAXI" width="100%"/></p>

<h1 align="center">心飞约车</h1>

<p align="center">
  <b>网约车平台微服务工程：乘客端 / 司机端 / 司机听单三端，订单、派单、计价、钱包、支付、地图拆成独立服务</b><br/>
  21 个 Maven 模块，Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0，含车牌识别 service-plate 模块
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-taxi/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-taxi/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-taxi/demo/app/"><b>📱 乘客端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-taxi/demo/driver/"><b>🚕 司机端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-taxi.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-taxi.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-taxi.pages.dev/demo/app/"><b>📱 乘客端演示</b></a> ·
  <a href="https://itxinfei-taxi.pages.dev/demo/driver/"><b>🚕 司机端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-taxi" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-taxi" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-taxi/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-taxi/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-taxi/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-taxi/members"><img src="https://gitee.com/itxinfei/itxinfei-taxi/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/spring-cloud-alibaba.svg" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / 123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「启动命令」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

### 痛点与解法

| 你关心的 | 这套怎么解 |
|---|---|
| 乘客、司机、订单混在一个应用里，改一处牵全身 | 业务层与能力层拆分，乘客端 / 司机端 / 听单各自独立 |
| 派单、计价、支付逻辑耦合 | 订单、派单、计价、钱包、支付各为独立服务 |
| 服务多了注册发现、配置、熔断没人管 | Nacos 注册与配置、Spring Cloud Gateway 网关、OpenFeign 调用、Resilience4j 熔断、Actuator + Spring Boot Admin 监控 |
| 工具类每个服务重写一遍 | `itxinfei-taxi-common` 二方库统一放通用、工具、异常、校验 |

### 服务拆分

#### 业务层

| 模块     | 项目名           | 描述     |
| -------- | ---------------- | -------- |
| 乘客端   | api-passenger    | 乘客端   |
| 司机端   | api-driver       | 司机端   |
| 司机听单 | api-listen-order | 司机听单 |

#### 能力层

| 模块         | 项目名                    |
| ------------ | ------------------------- |
| 订单         | service-order             |
| 派单         | service-order-dispatch    |
| 乘客用户管理 | service-passenger-user    |
| 短信         | service-sms               |
| 计价         | service-valuation         |
| 验证码       | service-verification-code |
| 钱包         | service-wallet            |
| 支付         | service-payment           |
| 地图         | service-map               |
| 车牌识别     | service-plate             |
| App 版本更新 | service-app-update        |

#### 基础服务与平台层

| 模块 | 项目名 | 说明 |
| --- | --- | --- |
| API 网关 | itxinfei-taxi-gateway | Spring Cloud Gateway（WebFlux），路由 / 限流 / 跨域 |
| 健康监控 | cloud-admin | Spring Boot Admin 4.0.4（基于 Actuator） |
| 配置客户端示例 | config-client / config-client-diy | Spring Cloud Config 客户端示例 |
| 消息生产 / 消费 | service-jms-produce / service-jms-consumer | ActiveMQ + Spring JMS 示例 |

#### 通用层

所有服务共用的二方库。

| 模块 | 项目名 | 说明 |
| --- | --- | --- |
| 通用 / 工具 / 异常 / 校验 | itxinfei-taxi-common | 统一返回体、异常、工具与校验 |

### 时序图

#### 登录注册


#### 验证码


#### 司机端


#### 订单


#### 信息修改


#### 信息维护


### 项目演示

#### 派单 / 接单


#### 到达约定地点


#### 接到乘客


#### 开始行程


#### 到达目的地


#### 发起收款


#### 收到


## 技术栈

根 POM 统一基线：**Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**，多模块 Maven 工程，`itxinfei-taxi-common` 二方库共用。

| 层 | 选型 |
| --- | --- |
| 注册 / 配置中心 | Nacos Discovery + Nacos Config（`spring-cloud-starter-alibaba-nacos-discovery/config`） |
| 网关 | Spring Cloud Gateway（WebFlux，`itxinfei-taxi-gateway`） |
| 服务调用 / 负载均衡 | OpenFeign + Spring Cloud LoadBalancer |
| 熔断降级 | Resilience4j（`spring-cloud-starter-circuitbreaker-resilience4j`） |
| 监控 | Spring Boot Actuator + Spring Boot Admin 4.0.4（`cloud-admin`） |
| 持久层 | MyBatis（mybatis-spring-boot-starter 4.1.0）+ MySQL + Druid 连接池 |
| 缓存 | Redis（spring-boot-starter-data-redis）+ Redisson 4.8.0 |
| 消息 | ActiveMQ（Spring JMS，`service-jms-*`）+ Spring Cloud Bus AMQP |
| 车牌识别 | OpenCV（`service-plate`，含本地 dll 与模型） |
| 其他 | JJWT 0.12.6、阿里云 OSS 3.18.2 |

> 早期课程版本使用 Eureka / Config Server / Zuul / Hystrix / Zipkin；当前根 POM 与各模块依赖已迁移到上述 Spring Cloud 2025 + Alibaba Nacos 栈，`config-client` 等仅为配置客户端示例模块。

## 关键数字

以下数字来自根 `pom.xml` 模块声明与代码扫描（排除 target / archive / node_modules），是工程结构统计，不是性能压测数据：

- **21 个 Maven 模块**：3 个客户端 API、10 个业务 / 能力服务、网关与监控、通用层及示例模块
- **341 个 Java 文件**、**27 个 Controller**、**14 个 Mapper**、**18 个 `*Application` 启动类**
- **109 张数据表**（2 个 SQL 脚本去重统计）
- **3 个静态演示端**：运营后台、乘客端、司机端（`docs/demo/`，静态 mock 数据）
- 技术栈基线：Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0

## 启动命令

后端为多模块 Maven 工程。先准备 Nacos、MySQL、Redis、ActiveMQ 等中间件并导入 `sql/` 下脚本，再构建并按「注册配置中心 → 网关 → 业务服务」顺序启动：

```bash
mvn clean install                 # 根目录构建所有模块
# 1. 启动 Nacos（注册 + 配置）、MySQL、Redis、ActiveMQ
# 2. 启动 itxinfei-taxi-gateway 网关
# 3. 依次启动 api-passenger / api-driver / api-listen-order 与各 service-* 业务服务
```

各服务端口、Nacos 命名空间与配置项以对应模块 `src/main/resources/application*.yml` 为准；`service-plate` 运行时工作目录需在模块根目录（OpenCV 模型为硬编码相对路径）。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="运营后台 · 订单列表" width="100%">
</div>

<p align="center"><sub>运营后台 · 订单列表</sub></p>

<div align="center">
<img src="docs/screenshots/demo-app.png" alt="乘客客户端" width="100%">
</div>

<p align="center"><sub>乘客客户端</sub></p>

<div align="center">
<img src="docs/screenshots/demo-driver.png" alt="司机端" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>司机端</sub></p>

## 边界

- 这是网约车微服务学习 / 二次开发工程，未做生产级压测与安全审计。
- 部分时序图、演示小节尚为占位标题，实际截图待补；不连真实支付与地图服务。
- 接真实业务前请自行补齐支付回调、计价规则的完整验证。

## License

本项目基于 Apache-2.0 开源协议发布，详见 [LICENSE](LICENSE)。

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-taxi.md)　|　[下载 Word 版](docs/paid/商业交付方案-taxi.docx)

Apache-2.0 开源，源码自由使用，不收费。边界那节写明：未做生产级压测与安全审计，不连真实支付与地图服务，部分演示小节仍是占位。

这套 21 模块的价值在服务拆分本身：派单、计价、钱包、订单、司机与乘客端已经拆清，还有独立的车牌识别模块（`service-plate`，OpenCV + 本地模型）。落地时缺的是：

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 地图与定位 | 不连真实地图 | 接高德 / 腾讯地图，做叫车定位、路径规划与轨迹回放联调 |
| 计价 | 演示规则 | 按你所在城市的起步价、里程、时长、时段与加价规则重做，出计价回归用例 |
| 支付与钱包 | 不连真实支付 | 支付与提现通道对接，含司机结算、对账与异常单处理 |
| 车牌识别 | 模型与代码在仓 | 按你的车牌样本调优识别模型，出识别率实测数据 |
| 部署 | 本地启动命令 | 全部服务编排、网关路由启用与生产部署，含监控与告警 |

常见合作方式：区域化部署、按城市做计价与运营规则定制、按年维护。

报价按模块算，不按仓库算。咨询写明「网约车 商业咨询」，说清运营城市、车辆规模，以及是否已有地图与支付资质。

## 联系

心飞系列项目之一，持续维护与迭代；有问题欢迎直接交流：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)

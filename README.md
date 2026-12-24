<p align="center"><img src="docs/brand/banner.png" alt="心飞约车 · ITXINFEI TAXI" width="100%"/></p>

<h1 align="center">心飞约车</h1>

<p align="center">
  <b>网约车平台微服务工程：乘客端 / 司机端 / 司机听单三入口，订单、派单、计价、钱包、支付、地图、车牌识别拆成独立服务</b><br/>
  21 个 Maven 模块、18 个启动类、341 个 Java 文件，Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0，含 OpenCV 车牌识别 service-plate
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

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / 123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

网约车平台同时服务乘客、司机和运营三方，叫车、派单、计价、支付、钱包、地图、短信、车牌识别如果堆在一个应用里，改一处牵全身。这套工程按业务域把它们拆成独立服务：三个面向端的 API 入口，加上订单、派单、计价、钱包、支付、地图、短信、验证码、车牌识别、App 更新等能力服务，网关统一入口，Nacos 注册配置，OpenFeign 互调，Resilience4j 熔断，Spring Boot Admin 监控。

| 你关心的事 | 心飞约车怎么处理 |
| --- | --- |
| 乘客、司机、听单混在一个应用里难维护 | 乘客端 `api-passenger`、司机端 `api-driver`、司机听单 `api-listen-order` 三个独立入口 |
| 派单、计价、支付逻辑耦合 | 订单、派单、计价、钱包、支付、地图各为独立 service 模块 |
| 服务多了注册、配置、熔断、监控没人管 | Nacos 注册与配置、Spring Cloud Gateway 网关、OpenFeign + LoadBalancer、Resilience4j、Actuator + Spring Boot Admin |
| 工具类每个服务重写一遍 | `itxinfei-taxi-common` 二方库统一返回体、异常、工具与校验 |
| 车牌识别要本地模型与原生库 | 独立 `service-plate` 模块，OpenCV 4.0.1 + SVM/ANN 模型 + 本地 dll |
| 想先看三端界面又不想起后端 | `docs/demo/` 静态 mock（运营后台 / 乘客端 / 司机端），访问码 `itxinfei` |

> 这是一套**网约车微服务学习与二次开发工程**，不是开箱即用的生产打车平台：仓库不含可运行前端源码（`docs/demo/` 为静态演示），部分服务模块尚为依赖封装或示例，见文末[边界](#边界)。

---

## 三条主线

```text
出行业务主线  乘客叫车(api-passenger) → 下单(service-order) → 派单(service-order-dispatch)
              → 计价(service-valuation) → 行程 → 钱包(service-wallet) / 支付(service-payment)
              → 短信(service-sms) / 验证码(service-verification-code) / 地图(service-map)

司机端主线    司机登录(api-driver) → 听单(api-listen-order) → 接单 / 到达 / 接驾 / 行程 / 收款
              车牌识别(service-plate) 辅助车辆与车牌核验

治理主线      网关 itxinfei-taxi-gateway(9100) → Nacos 注册配置 → OpenFeign 互调
              → Resilience4j 熔断 → Actuator + Spring Boot Admin(6010) 监控
```

以上是模块职责与调用关系的梳理。派单算法、计价规则、支付回调、地图轨迹与车牌识别率等运行时行为未在完整环境验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| Maven 模块 | **21 个** | 根 `pom.xml` 聚合 3 个 api + 11 个 service + 网关 / 监控 / 配置示例 / JMS 示例 / common（2026-12-19 实测） |
| 启动类 | **18 个 `*Application`** | 含 common 库示例类与 config-client 示例；实际业务服务以有启动类的模块为准 |
| Java 源文件 | **341 个** | 不含 `target/`，2026-12-19 实测 |
| Controller / Mapper | **27 个 / 14 个** | `*Controller.java` 与 `*Mapper.java` 实测 |
| 数据库表 | **109 张** | `sql/online-taxi-sql.sql`（108 张）+ `sql/passenger_user_base.sql`（1 张），均为纯 DDL、0 条 INSERT |
| 在线演示端 | **3 个** | 运营后台 / 乘客端 / 司机端，均为静态 mock |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0 · MyBatis（非 MyBatis-Plus）· Redisson 4.8.0 |
| 构建验证 | **全量 compile 通过** | 2026-12-19 本机根 `mvn -DskipTests compile` EXIT=0（含 service-plate） |

<sub>数字来自仓库源码结构、SQL 脚本与本机构建统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **服务拆分细** | 订单、派单、计价、钱包、支付、地图、短信、验证码、车牌识别、App 更新各自成模块，按业务域独立演进 |
| **三端入口清晰** | 乘客端、司机端、司机听单三个 API 模块分别面向不同角色，网关按路径路由 |
| **治理栈完整** | Nacos 注册 / 配置、Spring Cloud Gateway、OpenFeign + LoadBalancer、Resilience4j 熔断、Actuator + Spring Boot Admin 4.0.4 |
| **车牌识别独立成服务** | `service-plate` 基于 OpenCV 4.0.1（system scope 本地 jar）+ SVM/ANN/Haar 模型，合并自车牌识别课程模块 |
| **教学示例齐全** | ActiveMQ + Spring JMS 生产 / 消费示例（`service-jms-produce/consumer`）、Spring Cloud Config 客户端示例（`config-client` / `config-client-diy`） |
| **公共能力沉淀** | `itxinfei-taxi-common` 二方库统一返回体、异常、工具与校验，避免各服务重复造轮子 |
| **附带三端可点演示** | `docs/demo/` 静态站覆盖运营后台、乘客端、司机端，不起后端就能看界面原型 |

<details>
<summary>展开：21 个模块与端口明细</summary>

### 业务入口层（3 个 api）

| 模块 | 端口（本地 application.yml 实测） | 职责 |
| --- | --- | --- |
| `api-passenger` | 9011 | 乘客端 API |
| `api-driver` | 9002 | 司机端 API（yml 中另有 9003 配置项） |
| `api-listen-order` | 8084 | 司机听单 API |

### 能力层（11 个 service）

| 模块 | 端口 | 职责 / 现状 |
| --- | --- | --- |
| `service-order` | 8004 | 订单服务 |
| `service-order-dispatch` | 8005 | 派单调度 |
| `service-passenger-user` | 8012 | 乘客用户管理 |
| `service-sms` | 8002 | 短信服务 |
| `service-valuation` | 8060 | 计价服务 |
| `service-verification-code` | 8011 | 验证码服务 |
| `service-wallet` | 8006 | 钱包服务 |
| `service-plate` | 16666 | 车牌识别（OpenCV，运行时工作目录须为模块根） |
| `service-payment` | 无本地 yml / 无启动类 | 支付模块，配置由 Nacos 下发，当前未检出 `*Application` 主类 |
| `service-map` | 无本地 yml / 无启动类 | 地图模块，配置由 Nacos 下发，当前未检出 `*Application` 主类 |
| `service-app-update` | 无本地 yml / 无启动类 | App 版本更新，当前仅 `pom.xml` + `README.md`，属待补 / 封装模块 |

### 基础平台与通用层

| 模块 | 端口 | 职责 |
| --- | --- | --- |
| `itxinfei-taxi-gateway` | 9100 | Spring Cloud Gateway（WebFlux），本地配置 3 条 `lb://api-*` 路由 |
| `cloud-admin` | 6010 | Spring Boot Admin 4.0.4 监控端（基于 Actuator） |
| `config-client` | 8080（另有 8011 / 8012 profile 示例） | Spring Cloud Config 客户端示例 |
| `config-client-diy` | 8081 | 自定义配置客户端示例 |
| `service-jms-produce` | 5001 | ActiveMQ + Spring JMS 生产示例（应用名 `service-jms-provider`） |
| `service-jms-consumer` | 5002 | ActiveMQ + Spring JMS 消费示例 |
| `itxinfei-taxi-common` | — | 公共二方库（含一个示例 Application 类，不作为独立业务服务部署） |

> 端口来自各模块 `src/main/resources/application*.yml`（2026-12-19）；`service-payment` / `service-map` / `service-app-update` 无本地配置与启动类，实际启动方式以模块自身与 Nacos 配置为准。

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实后端、非 192.168.20.88 运行环境**；真实订单、派单、支付与地图轨迹需服务部署后替换。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-01.png" alt="运营后台工作台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 工作台</b> · 订单与运营指标（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-02.png" alt="运营后台订单列表" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 订单列表</b> · 订单状态（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-app.png" alt="乘客端" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>乘客端</b> · 叫车与行程界面（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-driver.png" alt="司机端" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>司机端</b> · 听单与接单界面（mock）</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-taxi.pages.dev/demo/)。

---

## 架构

```text
接入层   api-passenger(9011) · api-driver(9002) · api-listen-order(8084)
网关层   itxinfei-taxi-gateway(9100，Spring Cloud Gateway + lb:// 路由)
业务层   order(8004) · order-dispatch(8005) · valuation(8060) · wallet(8006)
         · passenger-user(8012) · sms(8002) · verification-code(8011) · plate(16666)
能力层   payment · map · app-update（配置 / 启动类现状见边界）
治理层   Nacos 注册配置 · OpenFeign + LoadBalancer · Resilience4j · Spring Boot Admin(6010)
数据层   MySQL（109 张表）· Redis + Redisson · ActiveMQ（JMS 示例）· 阿里云 OSS
```

<details>
<summary>展开：网关路由、历史架构图与 service-plate 约束</summary>

- 网关 `itxinfei-taxi-gateway`（9100）本地 `application.yml` 配置 3 条路由：`Path=/api-passenger/** → lb://api-passenger`、`/api-driver/** → lb://api-driver`、`/api-listen-order/** → lb://api-listen-order`；其余服务路由可由 Nacos 配置或按需补全。
- `docs/taxi-architecture.svg` 是**课程时期的历史架构图**，图中仍标注 Eureka / Zuul / Hystrix / Zipkin；当前根 POM 与各模块依赖已迁移到 Nacos / Spring Cloud Gateway / Resilience4j，**现状以 `pom.xml` 与 `application*.yml` 为准**，该 SVG 仅作历史资料保留。
- `service-plate` 合并自车牌识别课程模块（启动类包名为 `com.itxinfei.Application`，与其他模块 `com.online.taxi` 不同）：OpenCV 4.0.1 以 `systemPath=${basedir}/lib/opencv-401.jar` 引入（不走中央仓库），模块根目录含 `opencv_java401.dll`（约 45MB）与 `model/` 下 8 个 SVM/ANN/Haar 模型（约 26MB）；模型路径为硬编码相对路径，**运行时工作目录必须是 `service-plate` 模块根目录**，否则找不到模型与原生库。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 |
| 注册 / 配置 | Nacos Discovery + Nacos Config（`nacos-discovery` 17 处、`nacos-config` 1 处） |
| 网关 / 调用 | Spring Cloud Gateway（WebFlux）· OpenFeign · Spring Cloud LoadBalancer |
| 熔断 / 监控 | Resilience4j（3 处）· Spring Boot Actuator（16 处）· Spring Boot Admin 4.0.4（`cloud-admin`） |
| 持久 | MyBatis（`mybatis-spring-boot-starter`，非 MyBatis-Plus）· Druid 1.2.28 · MySQL 驱动 |
| 缓存 / 消息 | Redis + Redisson 4.8.0 · ActiveMQ + Spring JMS（`service-jms-*`）· Spring Cloud Bus AMQP |
| 安全 / 存储 | JJWT 0.12.6 · 阿里云 OSS SDK 3.18.2 |
| 车牌识别 | OpenCV 4.0.1（system scope 本地 jar）· SVM / ANN / Haar 模型 · 本地 dll |
| 构建与 CI | Maven 多模块（根 POM 聚合 21 模块）· GitHub Actions 仅 `deploy-cf-pages.yml`（官网部署，无后端编译 workflow） |

<sub>版本取自根 `pom.xml`、各模块 `pom.xml` 与 `application*.yml` 实测（2026-12-19）；Nacos、MySQL、Redis、ActiveMQ 等运行版本以部署手册与现场环境为准。早期课程版本的 Eureka / Config Server / Zuul / Hystrix / Zipkin 已迁移，`config-client` 等仅为配置客户端示例模块。</sub>

---

## 启动

**前置中间件**：JDK 25、Maven 3.9+、MySQL、Redis、Nacos；`service-jms-produce/consumer` 示例需 ActiveMQ，`service-plate` 需 Windows 原生库（`opencv_java401.dll`，当前模型与 dll 随仓分发）。`service-payment` / `service-map` / `service-app-update` 无本地配置与启动类，不参与默认启动顺序。

**第 1 步：建库导入脚本。** 仓库 `sql/` 下两个脚本共 109 张表，**均为纯 DDL（0 条 INSERT）**，需自行准备种子数据与 Nacos 配置：

```bash
mysql -uroot -p -e "CREATE DATABASE IF NOT EXISTS online_taxi DEFAULT CHARACTER SET utf8mb4;"
mysql -uroot -p online_taxi < sql/online-taxi-sql.sql
mysql -uroot -p online_taxi < sql/passenger_user_base.sql
```

**第 2 步：构建。**

```bash
git clone https://gitee.com/itxinfei/itxinfei-taxi.git
cd itxinfei-taxi
mvn -DskipTests clean install
```

2026-12-19 本机根 `mvn -DskipTests compile` EXIT=0（21 个模块全部编译通过，含 service-plate 的 system scope 依赖）。

**第 3 步：按依赖顺序启动。** 先起 Nacos、MySQL、Redis（JMS 示例另起 ActiveMQ），再启动网关与核心服务：

```bash
# 1) 网关（9100）
mvn -pl itxinfei-taxi-gateway -am spring-boot:run
# 2) 三个入口 API（9011 / 9002 / 8084）
mvn -pl api-passenger -am spring-boot:run
mvn -pl api-driver -am spring-boot:run
mvn -pl api-listen-order -am spring-boot:run
# 3) 核心业务服务（按需）：order 8004 / order-dispatch 8005 / valuation 8060
#    wallet 8006 / passenger-user 8012 / sms 8002 / verification-code 8011 / plate 16666
```

> 各服务端口、Nacos 命名空间与配置项以对应模块 `src/main/resources/application*.yml` 与 Nacos 配置为准；`cloud-admin`（6010）为监控端，`config-client*` 与 `service-jms-*` 为示例模块，可按需启动。

**第 4 步：车牌识别服务的特殊启动方式。**

```bash
# 必须先 cd 到 service-plate 模块根目录（模型与 dll 为相对路径）
cd service-plate
mvn spring-boot:run
# 或 IDE 运行 com.itxinfei.Application，工作目录设为 service-plate 根
```

**配置替换提醒：**

- 各 `application*.yml` 中 Nacos、MySQL、Redis、ActiveMQ 地址与口令为开发默认值，部署必须替换；`service-payment` / `service-map` / `service-app-update` 的配置由 Nacos 下发，需在 Nacos 准备对应 dataId。
- 阿里云 OSS、JWT 密钥、短信与支付凭据走环境变量 / Nacos 配置，不要把真实密钥提交进仓库。
- 开发默认口令与 `localhost` / 内网地址不得直接用于生产。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-taxi.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；演示账号 `admin / 123456` 已预填，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。

> 以上启动步骤依据 `pom.xml`、`application*.yml`、`sql/` 与 service-plate 目录结构整理；派单、计价、支付、地图、车牌识别等集成点未在完整中间件环境跑通，首次启动请以各服务日志为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 乘客端 / 司机端） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 历史架构图（Eureka/Zuul 时期，现状以 pom 为准） | [`docs/taxi-architecture.svg`](docs/taxi-architecture.svg) |
| 数据库脚本（109 张表，纯 DDL） | [`sql/online-taxi-sql.sql`](sql/online-taxi-sql.sql) · [`sql/passenger_user_base.sql`](sql/passenger_user_base.sql) |
| 车牌识别模块 | [`service-plate/`](service-plate/)（OpenCV jar、dll、模型） |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 商业交付方案 | [`docs/paid/商业交付方案-taxi.md`](docs/paid/商业交付方案-taxi.md)　|　[Word 版](docs/paid/商业交付方案-taxi.docx) |
| 贡献指南 / 行为准则 / 安全策略 | [`CONTRIBUTING.md`](CONTRIBUTING.md) · [`CODE_OF_CONDUCT.md`](CODE_OF_CONDUCT.md) · [`SECURITY.md`](SECURITY.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |
| 公众号二维码 | [`docs/心飞为你飞.jpg`](docs/心飞为你飞.jpg) |

---

## 边界

诚实说清楚，免得你踩坑：

- **纯后端微服务工程，不含可运行前端源码**：`docs/demo/` 是静态 mock 演示页，不是对接后端的真实前端，不能验证叫车、派单、计价、支付与地图轨迹。
- **数据库脚本只有表结构、没有种子数据**：`sql/` 两个脚本共 109 张表、0 条 INSERT（2026-12-19 实测），账号、字典、计价规则与 Nacos 配置需自行准备。
- **部分模块尚未成型**：`service-payment`、`service-map`、`service-app-update` 当前未检出 `*Application` 启动类与 `spring-boot-maven-plugin`（`service-app-update` 仅 `pom.xml` + `README.md`），配置多由 Nacos 下发；`config-client` / `config-client-diy` / `service-jms-produce` / `service-jms-consumer` 是教学示例，不是生产必备服务。
- **架构图为历史版本**：`docs/taxi-architecture.svg` 仍画着 Eureka / Zuul / Hystrix / Zipkin，与当前 Nacos / Gateway / Resilience4j 栈不一致，现状以 pom 与配置为准。
- **车牌识别有原生环境约束**：`service-plate` 依赖 Windows 原生库 `opencv_java401.dll` 与本地模型，运行时工作目录必须是模块根；识别率未在真实车牌样本上实测，Linux 部署需替换对应 `.so` 并验证。
- **集成点运行时效果未完整验证**：派单算法、计价规则、支付回调、钱包对账、地图定位与轨迹、短信验证码、ActiveMQ 消息等以代码与配置为准，未在完整中间件环境做并发、资金与可靠性验证；不连真实支付与地图服务。
- **无压测报告与安全审计**：关键数字是源码结构、SQL 脚本与本机编译统计，不是性能或生产数据；项目用于学习与二次开发参考，接真实运营前请自行完成容量、安全、密钥、支付合规与备份评估。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-taxi.md)　|　[下载 Word 版](docs/paid/商业交付方案-taxi.docx)

Apache-2.0 开源，源码自由使用，这部分不收费。上面边界那节是实话：开源版提供 21 个模块的服务拆分骨架、建表脚本与车牌识别代码，但真实地图、支付、计价与部署仍需补齐验证。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 地图与定位 | 不连真实地图 | 接高德 / 腾讯地图，做叫车定位、路径规划与轨迹回放联调 |
| 计价 | 演示规则 | 按城市起步价、里程、时长、时段与加价规则重做，出计价回归用例 |
| 支付与钱包 | 不连真实支付 | 支付与提现通道对接，含司机结算、对账与异常单处理 |
| 车牌识别 | 模型与代码在仓 | 按车牌样本调优识别模型，出识别率实测数据与多平台原生库 |
| 部署 | 本地启动命令 | 全部服务编排、网关路由启用与生产部署，含监控与告警 |
| 前端 | 仅静态 mock 演示页 | 乘客端 / 司机端 / 运营后台按品牌与业务交付 |

常见合作方式：区域化部署、按城市做计价与运营规则定制、按年维护。

报价按模块算，不按仓库算。咨询写明「网约车 商业咨询」，说清运营城市、车辆规模，以及是否已有地图与支付资质，我按这个出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，可免费使用、修改与分发，详见 [LICENSE](LICENSE)。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-taxi` 获取演示入口与资料）

<div align="center">
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160"/>
</div>

- Gitee：[gitee.com/itxinfei/itxinfei-taxi](https://gitee.com/itxinfei/itxinfei-taxi)
- GitHub：[github.com/itxinfei/itxinfei-taxi](https://github.com/itxinfei/itxinfei-taxi)

---

## FAQ

**21 个模块都要启动吗？**
不必。核心链路通常是 Nacos + MySQL + Redis + 网关（9100）+ 三个 api 入口与 order / order-dispatch / valuation / wallet 等业务服务；`cloud-admin` 是监控端，`config-client*` 与 `service-jms-*` 是教学示例，可按需启动。`service-payment` / `service-map` / `service-app-update` 当前无本地启动类与配置，需先补齐或由 Nacos 下发配置。

**service-plate 为什么必须 `cd` 到模块根目录启动？**
OpenCV 模型（`model/` 下 SVM/ANN/Haar 文件）与 `opencv_java401.dll` 按相对路径加载，工作目录不在 `service-plate` 根时会找不到模型或原生库；IDE 运行时也要把 Working directory 设为该模块根。

**架构图里的 Eureka / Zuul 是怎么回事？**
`docs/taxi-architecture.svg` 是课程时期的历史图，标注 Eureka / Zuul / Hystrix / Zipkin；当前代码已迁移到 Nacos / Spring Cloud Gateway / Resilience4j，技术选型以根 `pom.xml` 与各模块配置为准。

**数据库脚本有初始化数据吗？**
没有。`sql/` 两个脚本共 109 张表且 0 条 INSERT，只建表结构；账号、字典、计价规则、Nacos 配置与演示数据需自行准备。

**演示环境怎么进？**
入口 `https://itxinfei-taxi.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；运营后台账号 `admin / 123456` 已预填，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

**这套系统适合拿来做什么？**
作为网约车微服务拆分与 Spring Cloud Alibaba 技术栈的学习 / 二次开发参考：看三端入口、订单派单计价钱包的服务边界、网关与治理组件怎么接；可作为出行类系统的底座参考，不建议未经评估直接用于生产。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在仓库根目录执行 `mvn -q -DskipTests clean package`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞约车 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · Apache-2.0</sub></p>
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
| 服务多了注册发现、配置、熔断没人管 | Eureka 注册、Config 配置、Zuul 网关、Hystrix 熔断、Zipkin 链路追踪 |
| 工具类每个服务重写一遍 | `internal-common` 二方库统一放通用、工具、异常、校验 |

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

#### Spring Cloud 组件

| 模块     | 项目名                  |
| -------- | ----------------------- |
| 注册中心 | cloud-eureka            |
| 配置中心 | cloud-config-server     |
| 网关     | cloud-zuul              |
| 熔断监控 | cloud-hystrix-dashboard |
| 健康检查 | cloud-admin             |
| 链路追踪 | cloud-zipkin-ui         |

#### 基础common

所有服务都引用的一个 二方库。

| 模块                    | 项目名          |
| ----------------------- | --------------- |
| 通用，工具类,异常，校验 | internal-common |
|                         |                 |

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

Spring Cloud 微服务（Eureka 注册、Config 配置、Zuul 网关、Hystrix 熔断、Zipkin 链路追踪、Hystrix Dashboard 监控），多模块 Maven 工程，`internal-common` 二方库共用。

## 关键数字

以下数字来自上文服务拆分表与根 `pom.xml` 的模块声明，是工程结构统计，不是性能压测数据：

- **3 个端**：乘客端、司机端、司机听单
- **9 项能力服务**：订单、派单、乘客用户、短信、计价、验证码、钱包、支付、地图
- **6 个 Spring Cloud 组件**：Eureka / Config / Zuul / Hystrix Dashboard / Admin / Zipkin
- 根 `pom.xml` 声明 **20+ 个模块**（含 service-plate 车牌识别、jms 生产消费、config-client 等）

## 启动命令

后端为多模块 Maven 工程，按基础设施 → 网关 → 业务服务顺序启动：

```bash
mvn clean install                 # 根目录构建所有模块
# 依次启动 cloud-eureka → cloud-config-server → 网关 → 各业务服务
```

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

## 联系

心飞系列项目之一，持续维护与迭代；有问题欢迎直接交流：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
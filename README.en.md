<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI TAXI · ride-hailing microservices" width="100%"/></p>

<h1 align="center">ITXINFEI Taxi</h1>

<p align="center">
  <b>A ride-hailing microservice engineering project: rider app, driver app and driver order-listening as three clients, with order, dispatch, valuation, wallet, payment and map split into independent services</b><br/>
  21 Maven modules on Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0, including the license-plate recognition <code>service-plate</code> module
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-taxi/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-taxi/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-taxi/demo/app/"><b>📱 Rider Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-taxi/demo/driver/"><b>🚕 Driver Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-taxi.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-taxi.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-taxi.pages.dev/demo/app/"><b>📱 Rider Demo</b></a> ·
  <a href="https://itxinfei-taxi.pages.dev/demo/driver/"><b>🚕 Driver Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-taxi" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-taxi" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-taxi/releases">Releases</a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>Demo sites use static mock data and do not connect to a real backend. Entry access code is <code>itxinfei</code> (same on Cloudflare and GitHub Pages); the demo account <code>admin / 123456</code> is prefilled on every client login page — just click Sign in. Deploy the full backend locally following Quick start. GitHub Pages is the backup mirror.</sub></p>

---

## What is it

A ride-hailing platform microservice engineering project for learning and secondary development. The rider app, driver app and driver order-listening client are split from the order, dispatch, valuation, wallet, payment and map capabilities, so changing one domain does not touch the whole application. A shared common library holds utilities, exceptions and validation.

## Pain points → solutions

| Concern | How this project solves it |
| --- | --- |
| Rider, driver and orders mixed in one app | Business layer and capability layer split; rider / driver / order-listening clients are independent |
| Dispatch, valuation and payment coupled | Order, dispatch, valuation, wallet and payment are separate services |
| Registry, config, gateway and circuit breaking | Nacos discovery/config, Spring Cloud Gateway, OpenFeign, Resilience4j and Actuator + Spring Boot Admin (see Tech stack) |
| Utilities rewritten in every service | One shared common library for common code, utilities, exceptions and validation |

## Module layout

The root Maven reactor declares **21 modules** (measured from `pom.xml`):

- **Client-facing APIs**: `api-passenger` (rider), `api-driver` (driver), `api-listen-order` (driver order listening)
- **Core services**: `service-order`, `service-order-dispatch`, `service-passenger-user`, `service-valuation`, `service-wallet`, `service-payment`, `service-sms`, `service-verification-code`, `service-map`, `service-plate` (license-plate recognition)
- **Platform and shared**: `itxinfei-taxi-gateway`, `cloud-admin`, `itxinfei-taxi-common`, `config-client`, `config-client-diy`, `service-app-update`, `service-jms-consumer`, `service-jms-produce`

## Tech stack

The root POM pins **Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**, with `itxinfei-taxi-common` as the shared library.

| Layer | Choice |
| --- | --- |
| Registry / config | Nacos Discovery + Nacos Config |
| Gateway | Spring Cloud Gateway (WebFlux, `itxinfei-taxi-gateway`) |
| Calls / load balancing | OpenFeign + Spring Cloud LoadBalancer |
| Circuit breaking | Resilience4j |
| Monitoring | Spring Boot Actuator + Spring Boot Admin 4.0.4 (`cloud-admin`) |
| Persistence | MyBatis 4.1.0 + MySQL + Druid |
| Cache | Redis (spring-boot-starter-data-redis) + Redisson 4.8.0 |
| Messaging | ActiveMQ (Spring JMS, `service-jms-*`) + Spring Cloud Bus AMQP |
| Plate recognition | OpenCV (`service-plate`, local dll and models) |
| Others | JJWT 0.12.6, Aliyun OSS 3.18.2 |

> The earlier course version used Eureka / Config Server / Zuul / Hystrix / Zipkin; the current POM and module dependencies have migrated to the Spring Cloud 2025 + Alibaba Nacos stack. The `config-client` modules are configuration-client samples only.

## Key numbers

Structure statistics measured from the repository (excluding `target/archive/node_modules`), not benchmark data:

- **21** Maven modules in the root reactor
- **341** Java files, **27** controllers, **14** mappers, **18** `*Application` entry classes
- **109** deduplicated tables across 2 SQL files
- **3** static demo clients under `docs/demo` (admin / rider app / driver)
- No frontend source tree in this repository (the web demo is static mock data); **0** `@Test` methods were counted
- Baseline: **JDK 25 / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**, Apache-2.0

## Quick start

The backend is a multi-module Maven project. Prepare Nacos, MySQL, Redis and ActiveMQ, import the scripts under `sql/`, then build and start in the order registry/config center → gateway → business services:

```bash
mvn clean install
# 1. Start Nacos (registry + config), MySQL, Redis, ActiveMQ
# 2. Start itxinfei-taxi-gateway
# 3. Start api-passenger / api-driver / api-listen-order and the service-* modules
```

Ports, Nacos namespaces and configuration live in each module's `src/main/resources/application*.yml`. The `service-plate` module must run with its working directory at the module root (OpenCV models use hard-coded relative paths). Requirements: JDK 25, Maven 3.9+.

## Screenshots

> Real screenshots of the bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15, unretouched.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · Dashboard" width="100%">
</div>

<p align="center"><sub>Admin console · Dashboard</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · Order list" width="100%">
</div>

<p align="center"><sub>Admin console · Order list</sub></p>

<div align="center">
<img src="docs/screenshots/demo-app.png" alt="Rider client" width="100%">
</div>

<p align="center"><sub>Rider client</sub></p>

<div align="center">
<img src="docs/screenshots/demo-driver.png" alt="Driver client" width="100%">
</div>

<p align="center"><sub>Driver client</sub></p>

## Limits

- A learning / secondary-development project; no production load test or security audit.
- Some sequence diagrams and demo sections in the Chinese README are still placeholders; screenshots are filled in progressively.
- It does not connect to real payment or map services; complete payment callback and valuation-rule validation before production use.

## License

Apache-2.0, see [LICENSE](LICENSE).

## Contact

Technical questions, bug reports, cooperation and commercial licensing:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="ITXINFEI WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)

# Online Taxi (itxinfei-taxi-parent)

> Website: <https://itxinfei-taxi.pages.dev/> | Repository: <https://github.com/itxinfei/itxinfei-taxi>

[中文](README.md) · English

A ride-hailing system split into a business layer, a capability layer and Spring Cloud infrastructure, with one shared `common` library used by every service.

## Business layer

`api-passenger` (rider app), `api-driver` (driver app), `api-listen-order` (driver order listening)

## Capability layer

`service-order`, `service-order-dispatch`, `service-passenger-user`, `service-sms`, `service-valuation`, `service-verification-code`, `service-wallet`, `service-payment`, `service-map`

## Infrastructure

`cloud-eureka` (registry), `cloud-config-server` (config), `cloud-zuul` (gateway), `cloud-hystrix-dashboard` (circuit-breaker dashboard), `cloud-admin` (health checks), `cloud-zipkin-ui` (tracing)
Archived course practice — kept for reference, no longer updated.
## License

Apache License 2.0 — see [LICENSE](LICENSE).
## Contact

Questions, bug reports, cooperation and commercial licensing — reach me directly:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="Xinfei WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
a98b46a|2026-12-11|fix: 包声明与目录归位，清理残留旧代号- `a98b46a` 2026-12-11 fix: 包声明与目录归位，清理残留旧代号

## v0.1.1（2026-12-25）

### 修复

- fix: jjwt对齐0.13.0
- fix(docs): 官网内容对齐真实仓库（Nacos/Gateway/Resilience4j/21 模块）
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: taxi 三个子模块去掉压死的 JDK 8 编译版本，改为继承父 POM 的 25
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 清理代码中的他人署名，统一为 itxinfei
- docs: 补架构图的 jpower / xinfei 品牌变体
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- refactor: commons-lang 迁移 commons-lang3（根 pom 锁定 3.21.0）
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- chore: 更新 wrangler pages 缓存
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore(taxi): JWT 与网关验签密钥改为配置注入，移除仓库内硬编码
- chore: .gitignore 补充 .env 本地配置忽略规则
- docs: 补 .github issue/PR 模板（+bug/feat/pr）


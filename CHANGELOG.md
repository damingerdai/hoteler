## [0.0.8] - 2026-12-13

### 🚀 Features

- Added room group management feature (#1465)
- *(room-group)* Add update room group endpoint and service logic (#1469)
- *(room-group)* Support paginated listing of room groups with active room count (#1472)
- Add delete room group endpoint (#1484)
- Enforce unique (type, code) when creating (#1485)

### 🐛 Bug Fixes

- *(helm)* Store JWT signing key in a Secret
- *(helm)* Inject redis and datasource passwords from a Secret
- *(helm)* Quote config values and roll pods when config changes
- *(helm)* Add startup, readiness and liveness probes
- *(helm)* Let HPA own replicas and disable it by default
- *(helm)* Prefix resource names with the release name
- *(helm)* Correct chart packaging and installation configuration
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.15 (#1470)
- *(deps)* Update module charm.land/bubbletea/v2 to v2.3.0 (#1473)
- *(deps)* Update flyway to v13.14.0 (#1480)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4.0.10 (#1481)
- *(deps)* Update dependency jakarta.xml.bind:jakarta.xml.bind-api to v4.0.6 (#1478)

### 📚 Documentation

- *(helm)* Track remaining chart improvements in TODO
- Rewrite README as architecture overview and contribution guide
- Rewrite README as architecture overview and contribution guide

### 🚜 Refactor

- *(job)* Replace deprecated RestTemplate with RestClient in PingJob

### ⚙️ Miscellaneous Tasks

- *(helm)* Use hoteler-api 0.0.7 images by default
- *(helm)* Align chart version to 0.0.6 for release
- *(scripts)* Tag the full image for v0.0.7
- Initialize and update frontend submodule before image build
- Use RELEASE_TOKEN to push chart into ghrc.io repo
- Avoid SSH fetch when verifying frontend submodule

### 💼 Other

- *(gradle)* Reorder Maven repositories and comment out unused repos
## [0.0.7] - 2026-11-21

### 🐛 Bug Fixes

- *(deps)* Update flyway to v13.13.0 (#1460)
- Update dependency io.micrometer:micrometer-registry-prometheus to v1.18.0 (#1459)
- *(deps)* Update spring boot to v4.2.0 (#1462)
- Prevent SQL injection in order list query (#1466)

### ⚙️ Miscellaneous Tasks

- Initialize and update frontend submodule before image build
- *(release)* V0.0.7
## [0.0.6] - 2026-11-19

### 🚀 Features

- Store customer phones as strings and mask non-admin listings (#1449)
- 新增room_group表并为rooms表添加group_id字段 (#1456)

### 🐛 Bug Fixes

- *(deps)* Update dependency org.yaml:snakeyaml to v2.7 (#1422)
- *(deps)* Update dependency org.bouncycastle:bcpkix-jdk18on to v1.87 (#1428)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v3.2.0 (#1427)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.13.0 (#1430)
- *(deps)* Update module charm.land/bubbletea/v2 to v2.1.1 (#1443)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.14 (#1433)
- *(deps)* Update dependency commons-codec:commons-codec to v1.23.0 (#1440)
- *(deps)* Update flyway to v13.12.2 (#1442)
- *(deps)* Update dependency org.apache.commons:commons-lang3 to v3.22.0 (#1441)
- *(deps)* Update module charm.land/bubbletea/v2 to v2.1.2 (#1454)

### 🚜 Refactor

- *(task)* Optimize UnlockUserTask schedule interval and error handling
- Make stat controller dependencies final

### ⚙️ Miscellaneous Tasks

- 1.txt -> scripts/build.txt
- Publish API and full application images
- Release with latest frontend tag and GitHub token
- Add ping rate limiter support
- Add token: ${{ secrets.RELEASE_TOKEN }} in checkout
- Optimize CI workflow with parallel tests and Docker builds
- Add verify angular submodule step
- Sync, update and verify Angular submodule before Docker build
- Update remote submodule in ci/cd
- Publish API and full application images
- Release with latest frontend tag and GitHub token
- 1.txt -> scripts/build.txt
- Publish API and full application images
- Release with latest frontend tag and GitHub token
- Fix conflict from gitea repo
- Resolve release push restrictions and preserve frontend submodule
- *(release)* V0.0.6
## [0.0.6-beta.0] - 2026-11-12

### 🚀 Features

- *(migration)* Add interactive migration script list
- Migrate user id to uuid (#1431)

### 🐛 Bug Fixes

- *(ci)* Use GHCR token for helm publishing
- *(ci)* Build migration module
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.20.1 (#1429)
- *(deps)* Update flyway to v13.11.1 (#1413)
- *(deps)* Update spring boot to v4.1.2 (#1418)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.17.2 (#1416)
- *(migration)* Use uuidv7 instead of uuid_generate_v7

### ⚙️ Miscellaneous Tasks

- *(release)* Bump helm chart version to v0.0.5
- Add manual helm chart publish workflow
- Publish helm chart directly from workflow
- Add helm docs
- Publish hoteler api image on tags
- Tag dev image with full commit id
- *(migration)* Remove scripts folder
- Update github ci pipline
- Update github ci db migration pipline
- Automate release versioning and image publishing
- *(release)* V0.0.6-beta.0

### 💼 Other

- Bump go 1.27
- Update makefile and remove migration go
## [0.0.5] - 2026-08-19

### 🚀 Features

- *(helm)* Add port name to service and configure ServiceMonitor for Prometheus

### 🐛 Bug Fixes

- *(deps)* Update dependency org.postgresql:postgresql to v42.7.12 [security] (#1399)
- *(deps)* Update dependency commons-codec:commons-codec to v1.22.1 (#1400)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.13 (#1401)
- *(deps)* Update flyway to v13 (#1392)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.17.0 (#1395)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4.0.9 (#1379)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v3 (#1391)
- *(deps)* Update module github.com/spf13/cobra to v1.10.2 (#1402)
- *(deps)* Update spring boot to v4.1.0 (#1408)
- *(deps)* Update dependency org.bouncycastle:bcpkix-jdk18on to v1.85 (#1405)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.10.0 (#1407)
- *(deps)* Update dependency org.mybatis.spring.boot:mybatis-spring-boot-starter to v4.1.0 (#1406)

### 📚 Documentation

- Add repository guidelines

### ⚙️ Miscellaneous Tasks

- Bump charts version to 0.0.4
- Rename helotler helm name to hoteler-chart
- Add gitea workflows
- Dev -> master
- Disable SSL verification for checkout step
- Bump actions/checkout@v7.0.1
- *(gitea)* Bump java 25
- Bump go 1.26.5
- Add build gradle pipline
- Add CHANGELOG.md
- Use actions/checkout@3d3c42e5aac5ba805825da76410c181273ba90b1
- Use actions/checkout@3d3c42e5aac5ba805825da76410c181273ba90b1 for build-gradle
- Use china mirror in ci/cd
- Update build and publish yaml
- Prepare to git cliff
- Use git-cliff
- *(release)* V0.0.5
## [0.0.4] - 2026-05-25

### 🚀 Features

- Bump java 25 (#1307)
- *(migration)* Support POSTGRES_URL
- Bump spring boot 4 (#1352)
- Add java 26 support (#1354)
- 创建token api支持OAuth 2.0 规范
- Bump java 25.0.2

### 🐛 Bug Fixes

- *(deps)* Update spring boot to v3.5.5 (#1291)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.15.3 (#1285)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.11 (#1290)
- *(deps)* Update flyway to v11.13.2 (#1266)
- *(deps)* Update module github.com/spf13/cobra to v1.10.1 (#1299)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.19.0 (#1295)
- *(deps)* Update dependency org.yaml:snakeyaml to v2.5 (#1296)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.13 (#1297)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.15.4 (#1302)
- *(deps)* Update dependency jakarta.xml.bind:jakarta.xml.bind-api to v4.0.4 (#1303)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4.0.6 (#1305)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.8 (#1306)
- *(deps)* Update dependency org.bouncycastle:bcpkix-jdk18on to v1.82 (#1312)
- *(deps)* Update dependency org.apache.commons:commons-lang3 to v3.19.0 (#1311)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.7.6 (#1308)
- *(deps)* Update spring boot to v3.5.6 (#1309)
- *(deps)* Update spring boot to v3.5.7 (#1322)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.15.5 (#1319)
- *(deps)* Update flyway to v11.15.0 (#1317)
- *(deps)* Update spring boot to v3.5.9 (#1335)
- *(deps)* Update dependency org.apache.commons:commons-lang3 to v3.20.0 (#1340)
- *(deps)* Update flyway to v11.20.3 (#1342)
- *(deps)* Update dependency org.bouncycastle:bcpkix-jdk18on to v1.84 [security] (#1359)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.9.2 [security] (#1360)
- *(deps)* Update dependency jakarta.xml.bind:jakarta.xml.bind-api to v4.0.5 (#1361)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4.0.7 (#1362)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.10 (#1363)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.19.1 (#1365)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.11 [security] (#1375)
- *(deps)* Update dependency org.yaml:snakeyaml to v2.6 (#1373)
- *(deps)* Update dependency commons-codec:commons-codec to v1.22.0 (#1371)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.16.5 (#1372)
- *(deps)* Update spring boot to v4.0.6 (#1367)

### 📚 Documentation

- New artchitecutre docs

### ⚙️ Miscellaneous Tasks

- Update 'Extract tag name' step to deploy to k3s
- Add helm build support (#1336)
- Update helm file
- Remove deploy.yml
- Bump go 1.25.5
- Bump go 1.25.6
- Bump redis redis:8.4-alpine3.22
- Bump gradle 9.4.1
- Bump redis 8.6.2-alpine3.23
- Update docker build scripts
- Remove bazel support (#1355)
- Upgrade gradle 9.5.0
- Bump gradle wrapper 9.5.0
- *(release)* V0.0.4

### 💼 Other

- *(migration)* Bump go 1.25.0
- Add ailyun registery
- Migrate openjdk:25-slim to azul/zulu-openjdk:25.0.1-jdk (#1346)
- 修复helm中不符合标准的地方 (#1347)
- Disable checkstyle by default in maven and gradle
## [0.0.3] - 2025-08-22

### 🚀 Features

- Remove hutool

### 🐛 Bug Fixes

- *(workflows)* Force load Docker image in build-and-publish workflow
- *(deps)* Update flyway to v11.7.2 (#1224)
- *(deps)* Update spring boot to v3.5.0 (#1232)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.18.3 (#1243)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.6 (#1242)
- *(deps)* Update dependency cn.hutool:hutool-crypto to v5.8.38 (#1241)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.15.0 (#1248)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.8 (#1237)
- *(deps)* Update flyway to v11.8.2 (#1231)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.7.5 (#1244)
- *(deps)* Update dependency org.bouncycastle:bcpkix-jdk18on to v1.81 (#1251)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.15.1 (#1256)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.9 (#1257)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.7 [security] (#1258)
- *(deps)* Update spring boot to v3.5.3 (#1261)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.7 (#1260)
- *(deps)* Update flyway  from 11.8.2 to 11.9.2(#1250)
- *(deps)* Update dependency org.apache.commons:commons-lang3 to v3.18.0 (#1269)
- *(deps)* Update dependency org.mybatis.spring.boot:mybatis-spring-boot-starter to v3.0.5 (#1270)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.15.2 (#1274)
- *(deps)* Update spring boot to v3.5.4 (#1277)
- *(deps)* Update dependency commons-codec:commons-codec to v1.19.0 (#1279)
- *(deps)* Update jsonwebtoken.version to v0.13.0 (#1286)
- *(deps)* Update jsonwebtokenversion to v0.13.0 (#1287)

### 🚜 Refactor

- *(room.service)* Update list method to support optional room status
- 更新room的分页逻辑实现
- 迁移到PathPatternRequestMatcher

### 🧪 Testing

- Add a testRuntimeOnly("org.junit.platform:junit-platform-launcher") dependency (#1276)
- 修复DesensitizationUtil的单元测试

### ⚙️ Miscellaneous Tasks

- *(release)* Cut release changelog for v0.0.2
- *(release)* Reorganize release steps to generate changelog after tagging
- Build-and-push-docker-imag支持master
- Build-and-push-docker-image set push true
- *(build-and-publish.yml)* 确保部署使用构建推送的镜像标签
- *(ci.yml)* 将 Go 版本从 1.24.0 更新到 1.24.2
- Add deploy yml file
- Remove ' name: Deploy to k3s'
- Skip master brach for pushlish
- Correct typo in deployment script for CI workflow
- Correct docker load command in deployment script
- *(github action)* Update deploy workflow to use dynamic registry name
- Update ssh scripts
- *(workflow)* Enhance deployment reliability and configuration
- 支持java 24 (#1207)
- Remove spring.profile.active params
- Build linx amd64 docker image shell scripts
- Release v0.0.3

### 💼 Other

- *(migration)* Bump go 1.24.2
- Migrate https://mirror.ghproxy.com to https://ghproxy.link
## [0.0.2] - 2025-04-16

### 🐛 Bug Fixes

- *(deps)* Update dependency cn.hutool:hutool-crypto to v5.8.37 (#1220)
- *(deps)* Update flyway to v11.6.0 (#1221)
- *(deps)* Update flyway to v11.7.0 (#1223)
- *(deps)* Update dependency io.micrometer:micrometer-registry-prometheus to v1.14.6 (#1225)

### ⚙️ Miscellaneous Tasks

- Remove push branchs for build-and-push-docker-image
- 删除多余的打印语句
- *(release)* V0.0.2

### 💼 Other

- *(docker)* Upgrade base image to openjdk:24-slim and remove unnecessary `ls` command
- *(maven)* Add Aliyun Maven repositories for faster dependency resolution
- *(script)* Add multi-platform support to Docker build command
## [0.0.1] - 2025-04-05

### 🚀 Features

- Use docker compose as deployment platform
- Add ping api
- Add snowflake id worker
- Add db config
- Add list users dao
- Add singe user dao
- Add list user service
- Add graphql feature
- Add list users api
- Add swagger ui
- Add devloper api to find env var
- Add jwt util
- Add user token
- *(db:flyway)* Update table  user for create/update user/date
- Add user dao
- *(service:user)* Support get user info by user name
- *(api:token)* Add create token api
- *(service)* Add create a user service interface
- Add create a user restfull api
- *(error)* Add whole throw class
- *(web)* Add angular ui
- *(web)* Add layout module
- *(user)* Add create user method
- Create tokekn api works
- Add api error config
- Verfiy token api
- Add room service
- Fetch a room api
- Add fetch all rooms api
- Add more log config
- Room list api need sort
- Custom logger
- Add springfox3 support
- Create customer api
- Support add admin user seed script
- Add security feature
- 支持安全保护
- Web security config
- Expired jwt error return 403
- Error 404 view
- Room api support price
- Redesign the reponse struct
- 完成删除room的开发
- 更新room接口完成
- 创建客户接口完成
- Customer列表接口完成统一response对接
- 提供删除客户的api
- 修改客户接口完成
- 添加user和room的关联表
- 添加控制层拦截器
- 用户房间关联 api 完成
- 获取和删除userRoom接口使用string的id
- 支持房间状态查询房间列表
- RoomStatusTask启动
- RoomStatusTask基本完成
- Room接口添加缓存支持
- 提供统计房间状态的接口
- 给userservice添加基于caffeine的缓存
- 只校验api，不拦截其他
- 完成统计上周入住数量统计接口
- 基于go提供数据库迁移工具 (#68)
- 添加基于md5加密的密码服务
- 添加基于Base64加密的密码服务
- 添加基于DES加密的密码服务
- 添加基于sha加密的密码服务
- 添加基于HMAC加密的密码服务
- 关闭flyway的自动脚本运行
- *(migration)* Pg数据库连接的sslmode将由'POSTGRES_SSLMODE'控制
- 通过sprig自定义logback的日志level
- 从springfox迁移到springdoc以及修复AuthenticationFilter过滤失败的问题 (#146)
- 当返回404页面的时候不再返回404的状态码 (#165)
- 添加role功能 (#182)
- *(migration)* 基于使用cobra实现version命令 (#194)
- *(migration)* Seed子命令完成
- *(migration)* 利用migrate的功能去实现seed功能
- 使用自定义的错误替代原先用户未发现的错误提示
- 给用户默认添加角色信息
- 更新token的api将返回user token信息
- Cobra支持migrate命令
- *(migrate)* Migrate2命令开始启用 (#232)
- 提供获取当前用户信息的接口 (#250)
- *(migration)* Migrate中的初始化scehma表功能已经完成
- Migrate2的执行完成数据库执行功能
- 提供监控节点 (#282)
- Migate2的up功能完成
- 将room的api返回结构统一为response (#302)
- 添加ase加密实现
- 使用spring security管理jwt (#359)
- 开放创建用户接口用于创建新用户 (#382)
- 提供密码加密服务 (#435)
- Add deleted_at field for all tables (#444)
- Update the user who password type is noop password type to md5 (#446)
- 添加redis的支持 (#455)
- 支持用户角色 (#458)
- 禁止创建重名的用户
- 添加redis和数据库探活
- 配置async处理配置
- 自动更新room缓存
- *(migration)* 添加permission表的创建脚本
- 支持用户返回权限信息
- 使用Jackson2JsonRedisSerialize 替换默认序列化(默认采用的是JDK序列化)
- 为ping接口添加限流操作 (#570)
- *(migration)* 更新bazel的证书
- 首个用户默认成为管理员 (#598)
- 暴露客户的省份号码时加密部位位置的数字或字符 (#606)
- 添加graphql模块的支持 (#619)
- 用户相关接口不在返回密码等关键数据
- 将customer的身份证号码进行密文加密 (#621)
- Users列表接口支持返回角色和权限信息
- 关闭允许跨域的功能设置
- Store user token in redis
- Add quartz job (#659)
- 实现基于redis的事件发布订阅机制
- 房间的入住时间支持超过两天以上 (#677)
- 支持订购房间的定时任务
- 添加获取本地ip的工具类
- 支持动态添加ping的定时任务 (#711)
- Quartz use jdbc store
- Use MIT LICENSE (#719)
- 调整部分flyway的迁移脚本的sql语法
- Add pgbouncer to docker-compose.yml (#740)
- *(migration)* 升级到golang 1.21
- 使用k8s的HorizontalPodAutoscaler进行水平的资源缩放 (#749)
- 迁移到java 21 (#745)
- *(819)* 使用spring boot自带方式去开启virual threads (#820)
- 添加Argon2算法支持以提高密码的安全性 (#837)
- 删除DevController
- 更新ghproxy
- 将CustomerCheckinRecord中的user_id改成customer_id (#875)
- 获取所有的订单记录
- 提供获取所有基于quartz的任务的接口
- Role的相关的接口支持通用response结构
- *(migration)* 升级到go 1.22.0
- *(migration)* 升级到bazel 7
- 使用distruptor尝试去发布事件 (#958)
- 创建用户接口支持选择角色和密码加密方式
- 统计接口支持graphql
- 支持docker-compose直接启动部署
- 支持mybatis打印sql语句
- Add delete user api
- 添加定时5分钟执行的ping任务
- Order接口支持分页查询
- Order接口支持同时获取客户和房间信息
- *(migration)* 升级到go 1.23.5
- User和role接入spring security的配置
- 通过HotelerAuthenticationProvider自定义实现用户名密码登陆
- *(docker)* Bump java 23
- Add micrometer to support prometheus metrics (#1213)
- Use docker/metadata-action to get image tags

### 🐛 Bug Fixes

- Table users cloums id data type is bigint
- [**breaking**] Usermapper create don't need the whole user
- Body request need @RequestBody
- Customer api should be GET, not POST
- SpringBoot2.4.0 [allowedOriginPatterns]代替[allowedOrigins]
- Swagger ui 配置header
- 房间的状态json格式配置
- Request -> result
- Room Api全部支持CommonResponse
- 修复snowflakeService空注入的问题
- 添加jaxb-api来修复javax/xml/bind/DatatypeConverter notfound 的问题
- 修复pom.xml里一个小错误
- Dy日志路劲修复处理
- 修改更新customer的缓存设置
- IsEmpty -> hasText
- 修改判断accessToken是否存在的代码导致验证失败的问题
- 记录用户入住的时间应该为当天12点整
- 修复user-room查询数量sql的语法错误
- 修复RoomNumsStat存在可能的空指针的异常报错
- 修复对api接口过滤判断
- 修复HmacPasswordService中错误的返回
- 修复swagger-ui打不开问题
- The words beginning with capital letters will not be added '-' in Kebabcase function
- 只忽略指定的url
- 修复定时任务中房间状态不会修改为空闲的问题
- Authenticationfilter仅仅校验'api/v1/'开头的链接(不包括token的api)
- 修复flyway的migrate-->RENAME_TABLES_USERS_ROOMS_TO_CUSTOMER_CHECKIN_RECORD
- 给CustomerCheckinRecordController添加security信息 (#183)
- *(migration)* 修复add_role_table的分号错误语法
- Create token接口返回标准异常
- 获取当前登录用户接口返回结构使用统一结构
- 修复stadalone打包时没有引入xml文件导致日志配置不生效的问题 (#270)
- 修复flywag的role表创建错误
- *(deps)* Update module github.com/spf13/cobra to v1.4.0 (#306)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.15.2 (#303)
- *(deps)* Update module github.com/jackc/pgx/v4 to v4.16.1 (#304)
- *(deps)* Update module github.com/joho/godotenv to v1.4.0 (#305)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4 (#325)
- *(deps)* Update spring boot to v2.7.1 (#337)
- *(deps)* Update module github.com/spf13/cobra to v1.5.0 (#336)
- *(deps)* Update spring boot to v2.7.2 (#353)
- *(deps)* Update module github.com/jackc/pgx/v4 to v4.17.0 (#368)
- *(deps)* Update dependency org.postgresql:postgresql to v42.4.1 (#365)
- *(deps)* Update dependency org.flywaydb:flyway-core to v9 (#343)
- *(deps)* Update dependency org.flywaydb:flyway-core to v9.1.3 (#374)
- 修复当accesstoken过期时响应为500而不是401的问题 (#376)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-ui to v1.6.10 (#380)
- *(deps)* Update spring boot to v2.7.3 (#384)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-ui to v1.6.11 (#385)
- *(deps)* Update dependency org.postgresql:postgresql to v42.5.0 (#383)
- *(deps)* Update dependency org.flywaydb:flyway-core to v9.1.6 (#379)
- *(deps)* Update module github.com/jackc/pgx/v4 to v4.17.1 (#397)
- *(deps)* Update dependency org.yaml:snakeyaml to v1.31 (#396)
- *(deps)* Update dependency org.flywaydb:flyway-core to v9.2.3 (#395)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4.0.1 (#417)
- *(deps)* Update spring boot to v2.7.4 (#420)
- 修复MultipartFile的json错误 (#424)
- Migration_lib不需要main.go
- *(deps)* Update module github.com/jackc/pgx/v4 to v4.17.2 (#403)
- *(deps)* Update spring boot to v2.7.5 (#445)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-ui to v1.6.12 (#439)
- *(deps)* Update module github.com/spf13/cobra to v1.6.1 (#436)
- 修改flyway的sql迁移文件命名错误
- 修复创建用户时用户名是否重复的判断错误
- 修复客户入住记录查询中的sql语法错误
- 修复判断rooms判断为null的逻辑错误
- *(deps)* Update spring boot to v2.7.6 (#476)
- 使用新的redis配置项
- *(deps)* Update dependency org.springdoc:springdoc-openapi-ui to v1.6.14 (#495)
- *(deps)* Update dependency org.mybatis.spring.boot:mybatis-spring-boot-starter to v3.0.1 (#496)
- *(deps)* Update spring boot to v3.0.1 (#501)
- *(deps)* Update module github.com/jackc/pgx/v4 to v5 (#500)
- 修复由于升级pgxv5导致的bug
- *(deps)* Update spring boot to v3.0.2 (#516)
- *(deps)* Update module github.com/joho/godotenv to v1.5.0 (#524)
- *(deps)* Update dependency org.postgresql:postgresql to v42.5.3 (#523)
- *(deps)* Update dependency org.glassfish.jaxb:jaxb-runtime to v4.0.2 (#532)
- *(deps)* Update module github.com/joho/godotenv to v1.5.1 (#526)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.3.0 (#534)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.3.1 (#551)
- *(deps)* Update module github.com/spf13/cobra to v1.7.0 (#592)
- 修复update-crpyto-customer-id的验证问题
- Fix configure RedisCache to allow 'null' via RedisCacheConfiguration
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.16.0 (#627)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.16.1 (#632)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.16.2 (#639)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.4.0 (#645)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.4.1 (#647)
- Add quartz migrate table for flyway
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.4.3 (#665)
- *(deps)* Update dependency jakarta.xml.bind:jakarta.xml.bind-api to v4.0.1 (#728)
- *(deps)* Update jsonwebtoken.version to v0.12.3 (#771)
- 修复old.Dockerfile上的冲突
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.5.0 (#793)
- *(deps)* Update module github.com/spf13/cobra to v1.8.0 (#794)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.5.1 (#829)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.17.0 (#847)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.5.2 (#866)
- *(deps)* Update jsonwebtoken.version to v0.12.4 (#889)
- *(deps)* Update jsonwebtoken.version to v0.12.5 (#897)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.2 [security] (#923)
- 修复SecurityAuthTokenFilter解析token报错导致获取token接口401错误
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.5.4 [security] (#938)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.5.5 (#949)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.17.1 (#977)
- 创建首个用户的时候默认用户的角色应该是管理员
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.6.0 (#1012)
- *(deps)* Update module github.com/spf13/cobra to v1.8.1 (#1029)
- *(deps)* Update jsonwebtoken.version to v0.12.6 (#1042)
- *(deps)* Update jsonwebtokenversion to v0.12.6 (#1043)
- *(deps)* Update dependency org.flywaydb:flyway-database-postgresql to v10.16.0 (#1067)
- 当创建用户是没有传入roles的时候应该默认为空数组而不是空
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.18.1 (#1111)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.7.1 (#1110)
- *(deps)* Update flyway to v11 (#1154)
- *(deps)* Update dependency cn.hutool:hutool-crypto to v5.8.35 (#1167)
- *(deps)* Update spring boot to v3.4.1 (#1163)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.7.2 (#1162)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.7.0 (#1156)
- 当创建用户的时候没有users角色的时候默认添加该角色
- *(deps)* Update flyway to v11.1.1 (#1173)
- *(deps)* Update dependency commons-codec:commons-codec to v1.17.2 (#1171)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.1 (#1168)
- 修复orders表的表名错误
- 修复orderdao中的orders表的拼写错误
- *(deps)* Update spring boot to v3.4.2 (#1185)
- *(deps)* Update dependency commons-codec:commons-codec to v1.18.0 (#1190)
- *(deps)* Update module github.com/golang-migrate/migrate/v4 to v4.18.2 (#1186)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.4 (#1177)
- *(deps)* Update dependency org.postgresql:postgresql to v42.7.5 (#1179)
- *(deps)* Update dependency org.bouncycastle:bcpkix-jdk18on to v1.80 (#1180)
- 修复UserDetails拿不到passowrdType的问题
- *(deps)* Update spring boot to v3.4.3 (#1199)
- *(deps)* Update module github.com/spf13/cobra to v1.9.1 (#1195)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.5 (#1196)
- *(deps)* Update dependency cn.hutool:hutool-crypto to v5.8.36 (#1197)
- *(deps)* Update dependency org.yaml:snakeyaml to v2.4 (#1194)
- *(deps)* Update flyway to v11.4.0 (#1182)
- *(deps)* Update spring boot to v3.4.4 (#1208)
- *(deps)* Update flyway to v11.4.1 (#1209)
- *(deps)* Update module github.com/jackc/pgx/v5 to v5.7.4 (#1210)
- *(deps)* Update dependency org.springdoc:springdoc-openapi-starter-webmvc-ui to v2.8.6 (#1211)
- *(deps)* Update flyway to v11.5.0 (#1214)

### 📚 Documentation

- Add roadmap docs
- Small change for graphql use
- Db migrate docs
- Add 'how to use' dooc
- Docker-compose仅启动db数据库
- 更新正确的启动数据库脚本
- 添加基于golang进行db migrate的文档说明
- 添加前端页面的截图效果
- *(migration)* 添加migrate的readme文件
- 添加架构图
- Add jetbrains loglo

### 🚜 Refactor

- Rename 'dao' package to 'repository'
- 美化lambal表达式代码
- 重写房间状态更新任务的逻辑
- 由于jdbctemplate存在过期方法，重写UserDaoImpl的实现
- List user api完成excetion捕获
- ControllerInterceptor#getMethodArgs内部使用StringBuilder去替代StringBuffer
- 将users-rooms重名为customer-checkin-record (#166)
- 重命名CustomerCheckinRecord的api
- 重构'使用自定义的错误替代原先用户未发现的错误提示'
- 抽象出统一的database实例
- Migrate和seed共用同一个DatasourceExecutor
- UserDaoImpl使用构造函数注入的方式注入JdbcTemplate
- Migrate v2命令中create重构完成
- Dao层代码添加完善的异常日志记录体系
- Remove `WebSecurityConfigurerAdapter` and use a `SecurityFilterChain` bean to configure `HttpSecurity` or a `WebSecurityCustomizer` bean to configure `WebSecurity` (#289)
- 使用时间点作为flyway的版本号 (#357)
- 使用Math.max获取长度的最大值
- 不再直接使用secret.key，而是使用ISecretPropService调用 (#434)
- Use array stream to convert pattern to RequestMatcher
- UserService 将不再直接使用roleDao而是使用roleService
- 获取用户api内部中获取userId不在使用包装类型
- 迁移SecurityFilterChain到最新使用方式
- 删除spring security的inogre写法
- 使用var语法重构YamlPropertySourceFactory
- AuthenticationFilter转正
- 删除room status statistics
- 将docker-compose中hoteler所需要配置文件直接放在项目根目录
- 优化usermapper list的sql
- Rename src/main/resources/spring-logback.xml -> src/main/resources/logback-spring.xml
- 使用ping task定期访问redis和pg的状态
- 将customer_checkin_record重命名为orders (#1172)

### 🎨 Styling

- Format application properties
- 将create user接口返回结果泛型化
- 删除多余的import的语句
- Format build.gradle and pom.xml file

### 🧪 Testing

- Make 'SnowflakeIdWorker#nextId' unit test pass
- Uni test list users dao
- Unit test singe user dao
- Unit test list user service
- Add unit test for jwt util
- *(service:token)* Token service in spring bean
- Support transaction in unit test
- 修复test中的bug
- 修复ICustomerStatServiceTest不通过的错误
- 补充Md5PasswordService解密密码单元测试
- 修复ICustomerStatServiceTest的测试用例
- 修复Md5PasswordServiceTest的测试用例
- 修复DESPasswordServiceTest的测试用例
- 修复Base64PasswordServiceTest的测试用例
- Replace @MockitoBean with @MockitoSpyBean and update test configuration
- Update test configuration in DESPasswordServiceTest
- Update test configuration in DESPasswordServiceTest
- Update test configuration and mock annotations in ICustomerStatServiceTest

### ⚙️ Miscellaneous Tasks

- *(flywaydb)* Support run flyway plugin
- *(github:pr)* Add pull request template
- *(web)* Angular ui as a sub module
- Ignore angular ui change
- 删除不必要的打印语句
- *(bot)* Add dependabot
- 添加github action的ci/cd
- Workflow -> workflows
- 针对windows做清除gradle的单独处理
- 使用‘rm -Force -Recurse’删除gradle缓存
- 取消清除缓存的step
- *(dependabot)* 添加dependabot对gradle的支持
- 添加对jdk16和gradle7的支持(#26)
- Github action添加pg数据库的测试，同时优化github action的触发逻辑 (#52)
- 删除部分代码
- Remove blank line
- 修复usercontroller里的泛型问题
- *(github action)* Build job不在执行unit test
- Github action ci support migration system based on go (#74)
- 支持maven编译
- 使用本地maven编译
- Maven编译暂时不支持windows
- Ignore bin foloder for vscode
- Add banner
- Github action删除使用jdk11和jdk16 (#130)
- 更新db的migration模块
- Verify POSTGRES connection name resolution
- Postgres基于vm而不是container (#149)
- 更新openapi部分配置
- Ignore 'hoteler' binary
- 自动退出nohup命令
- 将cmd从internal包移动到pkg包下
- *(migration)* Bump go 1.18 (#231)
- Add java 18 support (#236)
- 当master分支有更新的时候将自动构建docker镜像并推送到github容器仓库 (#251)
- 'damigerdai' -> 'damingerdai'
- 添加部署到k3s的setup
- 单独设置deploy-to-kubernetes的job
- Add build docker CI/CD (#356)
- 只要源代码改变和更新依赖才需要推送镜像 (#358)
- Bump jdk 19 and drop the support for jdk18 (#427)
- 更新到actions/checkout@v3.1.0 (#433)
- Save bazel cache in GitHub Actions (#485)
- Add jdk 20 support and remove the support for jdk19 (#577)
- 默认数据库使用postgres
- Add redis container in test job
- Bump go from 1.20 to 1.21
- Add jdk 21 support and drop jdk 20 support (#738)
- 在ci环境下动态开启数据库单元测试 (#767)
- *(gradle)* Update plugin org.flywaydb.flyway to v10.2.0 (#812)
- Actions/checkout support submodules (#850)
- 更新deploy-to-kubernetes的name为Deploy to kubernetes
- 添加两个post processor
- 撤销maven_install_json
- CI/CD支持java 22 (#955)
- Remove version in docker-compose yaml file
- Remove hoteler-web submodule
- 删除hoteler的submodule (#1021)
- Hoteler web submodule (#1022)
- Fix typo error to make sure ignore hoteler-web submodule git commit status
- 设置hoteler的容器名字
- 更新docker-compose文件配置
- *(migration)* Bump go 1.22.4
- *(migration)* Bump go 1.22.5
- Pgbouncer使用session模式
- 升级pg版本并测试flyway正常工作
- 支持linux/amd64,linux/arm64和这两个架构的镜像构建
- 删除RedisTask中定时ping任务
- 升级java 23和go 1.23.5
- 整理WebSecurityConfig，删除无用的代码
- Add checkstyle support
- ./gradlew test -x checkstyleMain -x checkstyleTest
- Add submodule update step in GitHub Actions workflow
- Skip Checkstyle during Maven build in GitHub Actions workflow
- Skip Checkstyle during Maven package stage in Dockerfile
- Remove git submodule update --init --recursive
- 使用git tag替代commit id作为docker tag
- Add changelog plugin
- Add auto release plugin
- Update changelog shell scripts
- Create release shell script to add git tag and create changelog file
- *(release)* Prepare version 0.0.1
- *(release)* V0.0.1
- Add v0.0.1 changelog
- Update release docker ci/cd

### 🛡️ Security

- 升级至spring boot 3 (#195)

### ◀️ Revert

- 默认redistemplate恢复使用ByteArrayRedisSerializer
- Roback hoteler-web repo

### 💼 Other

- Init the whole project
- Add logback config
- Support docker compose platform
- Revert hoteler api service
- Maven compiler need java11
- Add maven compiler plugin
- Set profile when start spring boot jar
- Add 'commons-codec' and 'jjwt' lib
- *(docker-compose)* Remove api service
- *(flyway)* User localhost instead db
- *(scripts)* Add some script for initing this docker env on windows
- *(gitignore)* Ignore 'src/main/resources/static' folder
- *(web)* Rename web name
- *(web)* Import angular material
- *(web)* Import mat tool bar
- Upgrade flyway-maven-plugin 7.3.1
- Upgrade postgres:13.1
- Set main class
- Use bash script to build the application
- *(deps)* Bump postgresql from 42.2.9 to 42.2.18
- *(deps)* Bump spring-boot-starter-parent from 2.3.7.RELEASE to 2.4.2
- *(deps)* Bump postgresql from 42.2.18 to 42.2.19
- Add grapdle build support
- *(deps)* Bump commons-lang3 from 3.11 to 3.12.0
- *(deps)* Bump flyway-maven-plugin from 7.3.1 to 7.6.0
- *(deps)* Bump spring-boot-starter-parent from 2.4.2 to 2.4.3
- *(deps)* Bump jaxb-runtime from 2.3.2 to 3.0.0
- *(deps)* Bump jakarta.xml.bind-api from 2.3.2 to 3.0.0
- Upgrade main dependencies
- Dump gradle 6.8.3
- *(deps)* Bump spring-boot-starter-parent from 2.4.3 to 2.4.4
- *(deps)* Bump org.springframework.boot from 2.4.3 to 2.4.4
- *(deps)* Bump spring-boot-starter-parent from 2.4.4 to 2.4.5
- *(deps)* Bump org.springframework.boot from 2.4.4 to 2.4.5
- *(deps)* Bump postgresql from 42.2.19 to 42.2.20
- *(deps)* Bump postgresql from 42.2.19 to 42.2.20
- *(deps)* Bump jaxb-runtime from 3.0.0 to 3.0.1
- *(deps)* Bump jaxb-runtime from 3.0.0 to 3.0.1
- *(deps)* Bump jakarta.xml.bind-api from 3.0.0 to 3.0.1
- *(deps)* Bump jakarta.xml.bind-api from 3.0.0 to 3.0.1
- *(deps)* Bump flyway-maven-plugin from 7.6.0 to 7.8.2
- *(deps)* Bump flyway-maven-plugin from 7.8.2 to 7.9.0
- *(deps)* Bump flyway-maven-plugin from 7.9.0 to 7.9.1
- Disable the plain archive in jar task
- 使用flyway的gradle插件完成数据迁移工作
- *(deps)* Bump mybatis-spring-boot-starter from 1.3.2 to 2.1.4
- *(deps)* Bump mybatis-spring-boot-starter from 1.3.2 to 2.1.4
- *(deps)* Bump mybatis-spring-boot-starter from 2.1.4 to 2.2.0
- *(deps)* Bump mybatis-spring-boot-starter from 2.1.4 to 2.2.0
- *(deps)* Bump org.flywaydb.flyway from 7.8.2 to 7.9.1
- *(deps)* Bump flyway-core from 7.8.2 to 7.9.1
- Hoteler镜像默认不支持angular构建
- Docker need health check
- 基于caffeine对customeer的crud进行缓存
- Update build shell script to support angular12
- *(deps)* Bump org.flywaydb.flyway from 7.9.1 to 7.9.2
- *(deps)* Bump flyway-core from 7.9.1 to 7.9.2
- *(deps)* Bump flyway-maven-plugin from 7.9.1 to 7.9.2
- 删除http的阿里maven仓库
- *(deps)* Bump spring-boot-starter-parent from 2.5.0 to 2.5.1 (#59)
- *(deps)* Bump org.springframework.boot from 2.5.0 to 2.5.1 (#57)
- *(deps)* Bump postgresql from 42.2.20 to 42.2.21 (#54)
- *(deps)* Bump postgresql from 42.2.20 to 42.2.21 (#58)
- 添加构建k8s命名空间的yaml文件
- 更新build.gradle的镜像仓库配置
- 支持k8s构建pg数据库
- *(deps)* Bump flyway-maven-plugin from 7.9.2 to 7.10.0 (#56)
- *(deps)* Bump org.flywaydb.flyway from 7.9.2 to 7.10.0 (#55)
- *(deps)* Bump flyway-core from 7.9.2 to 7.10.0 (#53)
- Upgrade gradle 7.1 (#60)
- Upgrade postgres 13.3
- *(deps)* Bump postgresql from 42.2.21 to 42.2.22 (#62)
- *(deps)* Bump postgresql from 42.2.21 to 42.2.22 (#61)
- *(deps)* Bump org.springframework.boot from 2.5.1 to 2.5.2 (#64)
- *(deps)* Bump spring-boot-starter-parent from 2.5.1 to 2.5.2 (#63)
- Upgrade gradle 7.1.1
- *(deps)* Bump flyway-maven-plugin from 7.10.0 to 7.11.0 (#65)
- *(deps)* Bump org.flywaydb.flyway from 7.10.0 to 7.11.0 (#66)
- *(deps)* Bump flyway-core from 7.10.0 to 7.11.0 (#67)
- Gradle build script use mavenLocal and mavenCentral repositories
- *(deps)* Bump postgresql from 42.2.22 to 42.2.23 (#70)
- *(deps)* Bump flyway-maven-plugin from 7.11.0 to 7.11.1 (#69)
- *(deps)* Bump flyway-core from 7.11.0 to 7.11.1 (#73)
- *(deps)* Bump postgresql from 42.2.22 to 42.2.23 (#72)
- *(deps)* Bump org.flywaydb.flyway from 7.11.0 to 7.11.1 (#71)
- *(deps)* Bump flyway-core from 7.11.1 to 7.11.2 (#78)
- *(deps)* Bump org.flywaydb.flyway from 7.11.1 to 7.11.2 (#77)
- *(deps)* Bump flyway-maven-plugin from 7.11.1 to 7.11.2 (#76)
- 添加基于RSA加密密码服务
- 修复基于k8s创建postgres中连接失败的问题
- *(deps)* Bump org.flywaydb.flyway from 7.11.2 to 7.12.0 (#87)
- *(deps)* Bump flyway-core from 7.11.2 to 7.12.0 (#86)
- *(deps)* Bump flyway-maven-plugin from 7.11.2 to 7.12.0 (#85)
- *(deps)* Bump org.springframework.boot from 2.5.2 to 2.5.3 (#83)
- *(deps)* Bump spring-boot-starter-parent from 2.5.2 to 2.5.3 (#81)
- *(deps)* Bump flyway-maven-plugin from 7.12.0 to 7.12.1 (#88)
- *(deps)* Bump jaxb-runtime from 3.0.1 to 3.0.2 (#89)
- *(deps)* Bump flyway-core from 7.12.0 to 7.12.1 (#90)
- *(deps)* Bump org.flywaydb.flyway from 7.12.0 to 7.12.1 (#91)
- *(deps)* Bump jaxb-runtime from 3.0.1 to 3.0.2 (#92)
- 基于k8s平台完成前端、后端和数据库的共同构建
- 使用yml文件代替properties文件作为配置文件格式 (#101)
- *(deps)* Bump flyway-core from 7.12.1 to 7.14.0 (#98)
- *(deps)* Bump org.springframework.boot from 2.5.3 to 2.5.4 (#100)
- *(deps)* Bump spring-boot-starter-parent from 2.5.3 to 2.5.4 (#97)
- *(deps)* Bump org.flywaydb.flyway from 7.12.1 to 7.14.0 (#99)
- *(deps)* Bump flyway-maven-plugin from 7.12.1 to 7.14.0 (#96)
- Upgrade gradle 7.2 (#102)
- *(deps)* Bump flyway-core from 7.14.0 to 7.14.1 (#105)
- *(deps)* Bump org.flywaydb.flyway from 7.14.0 to 7.14.1 (#104)
- *(deps)* Bump flyway-maven-plugin from 7.14.0 to 7.14.1 (#103)
- *(deps)* Bump org.flywaydb.flyway from 7.14.1 to 7.15.0 (#108)
- *(deps)* Bump flyway-core from 7.14.1 to 7.15.0 (#107)
- *(deps)* Bump flyway-maven-plugin from 7.14.1 to 7.15.0 (#106)
- Upgrade to jdk 17 (#109)
- *(deps)* Bump postgresql from 42.2.23 to 42.2.24 (#114)
- *(deps)* Bump postgresql from 42.2.23 to 42.2.24 (#111)
- *(deps)* Bump org.springframework.boot from 2.5.4 to 2.5.5 (#113)
- *(deps)* Bump spring-boot-starter-parent from 2.5.4 to 2.5.5 (#112)
- *(docer)* 更新docker构建基础镜像的版本到jdk17
- Upgrade maven wrapper 0.5.6
- *(deps)* Bump org.flywaydb.flyway from 7.15.0 to 8.0.1 (#120)
- *(deps)* Bump flyway-core from 7.15.0 to 8.0.1 (#119)
- *(deps)* Bump flyway-maven-plugin from 7.15.0 to 8.0.1 (#118)
- 提供standalone编译模式(仅支持maven)
- *(deps)* Bump org.springframework.boot from 2.5.5 to 2.5.6 (#126)
- *(deps)* Bump spring-boot-starter-parent from 2.5.5 to 2.5.6 (#121)
- 提供针对gradle的standalone编译模式
- *(deps)* Bump flyway-maven-plugin from 8.0.1 to 8.0.2 (#122)
- *(deps)* Bump postgresql from 42.2.24 to 42.3.0 (#123)
- *(deps)* Bump postgresql from 42.2.24 to 42.3.0 (#124)
- *(deps)* Bump flyway-core from 8.0.1 to 8.0.2 (#125)
- *(deps)* Bump org.flywaydb.flyway from 8.0.1 to 8.0.2 (#127)
- Gradle和maven最低使用jdk17
- *(deps)* Bump postgresql from 42.3.0 to 42.3.1 (#129)
- *(deps)* Bump postgresql from 42.3.0 to 42.3.1 (#128)
- *(deps)* Bump flyway-core from 8.0.2 to 8.0.3 (#133)
- *(deps)* Bump org.flywaydb.flyway from 8.0.2 to 8.0.3 (#132)
- *(deps)* Bump flyway-maven-plugin from 8.0.2 to 8.0.3 (#131)
- Upgrade gradle 7.3 (#134)
- *(deps)* Bump org.flywaydb.flyway from 8.0.3 to 8.0.4 (#137)
- *(deps)* Bump flyway-core from 8.0.3 to 8.0.4 (#136)
- *(deps)* Bump flyway-maven-plugin from 8.0.3 to 8.0.4 (#135)
- *(deps)* Bump spring boot 2.6 (#138)
- *(deps)* Bump org.springframework.boot from 2.5.6 to 2.6.0 (#143)
- *(deps)* Bump spring-boot-starter-parent from 2.5.6 to 2.6.0 (#141)
- *(deps)* Bump org.flywaydb.flyway from 8.0.4 to 8.1.0 (#147)
- *(deps)* Bump flyway-core from 8.0.4 to 8.0.5 (#144)
- *(deps)* Bump flyway-maven-plugin from 8.0.4 to 8.0.5 (#142)
- Api在docker-compose导出port为8443而不是8080
- 移除build.gradle内的sourceSets错误
- 添加spring boot的部署脚本 (#148)
- Bump postgres 14
- *(deps)* Bump flyway-core from 8.0.5 to 8.1.0 (#151)
- *(deps)* Bump flyway-maven-plugin from 8.0.5 to 8.1.0 (#150)
- Docker的编译流程使用gradle实现 (#152)
- Bump spring 2.6.1 (#153)
- *(deps)* Bump springdoc-openapi-ui from 1.5.12 to 1.5.13 (#154)
- *(deps)* Bump flyway-maven-plugin from 8.1.0 to 8.2.0 (#155)
- *(deps)* Bump flyway-core from 8.1.0 to 8.2.0 (#156)
- *(deps)* Bump org.flywaydb.flyway from 8.1.0 to 8.2.0 (#158)
- *(deps)* Bump springdoc-openapi-ui from 1.5.12 to 1.5.13 (#157)
- Bump spring 2.6.1 (#159)
- *(deps)* Bump springdoc-openapi-ui from 1.5.13 to 1.6.0 (#160)
- *(deps)* Bump springdoc-openapi-ui from 1.5.13 to 1.6.0 (#162)
- 更新go的依赖
- *(deps)* Bump flyway-core from 8.2.0 to 8.2.1 (#164)
- *(deps)* Bump flyway-maven-plugin from 8.2.0 to 8.2.1 (#161)
- *(deps)* Bump org.flywaydb.flyway from 8.2.0 to 8.2.1 (#163)
- *(deps)* Bump springdoc-openapi-ui from 1.6.0 to 1.6.2 (#168)
- *(deps)* Bump springdoc-openapi-ui from 1.6.0 to 1.6.2 (#171)
- *(deps)* Bump snakeyaml from 1.29 to 1.30 (#172)
- *(deps)* Bump snakeyaml from 1.29 to 1.30 (#169)
- Bump gradle 7.3.2
- 更新angular部分
- *(deps)* Bump spring-boot-starter-parent from 2.6.1 to 2.6.2 (#177)
- *(deps)* Bump org.springframework.boot from 2.6.1 to 2.6.2 (#180)
- *(deps)* Bump springdoc-openapi-ui from 1.6.2 to 1.6.3 (#175)
- *(deps)* Bump flyway-maven-plugin from 8.2.1 to 8.3.0 (#176)
- *(deps)* Bump flyway-core from 8.2.1 to 8.3.0 (#178)
- *(deps)* Bump org.flywaydb.flyway from 8.2.1 to 8.3.0 (#181)
- *(deps)* Bump springdoc-openapi-ui from 1.6.2 to 1.6.3 (#179)
- *(migration)* Bump go 1.17
- *(deps)* Bump mybatis-spring-boot-starter from 2.2.0 to 2.2.1 (#185)
- *(deps)* Bump mybatis-spring-boot-starter from 2.2.0 to 2.2.1 (#184)
- *(deps)* Bump org.flywaydb.flyway from 8.3.0 to 8.4.0 (#190)
- *(deps)* Bump flyway-core from 8.3.0 to 8.4.0 (#189)
- *(deps)* Bump springdoc-openapi-ui from 1.6.3 to 1.6.4 (#188)
- *(deps)* Bump springdoc-openapi-ui from 1.6.3 to 1.6.4 (#187)
- *(deps)* Bump flyway-maven-plugin from 8.3.0 to 8.4.0 (#186)
- *(migration)* 支持bazel编译
- *(migration)* 保存一些可能必要的脚本
- *(deps)* Bump flyway-core from 8.4.0 to 8.4.1 (#193)
- *(deps)* Bump org.flywaydb.flyway from 8.4.0 to 8.4.1 (#192)
- *(deps)* Bump flyway-maven-plugin from 8.4.0 to 8.4.1 (#191)
- *(deps)* Bump spring-boot-starter-parent from 2.6.2 to 2.6.3 (#196)
- *(deps)* Bump org.springframework.boot from 2.6.2 to 2.6.3 (#200)
- *(deps)* Bump flyway-maven-plugin from 8.4.1 to 8.4.3 (#201)
- *(deps)* Bump org.flywaydb.flyway from 8.4.1 to 8.4.3 (#202)
- *(deps)* Bump flyway-core from 8.4.1 to 8.4.3 (#203)
- *(deps)* Bump mybatis-spring-boot-starter from 2.2.1 to 2.2.2 (#204)
- *(deps)* Bump postgresql from 42.3.1 to 42.3.2 (#208)
- *(deps)* Bump mybatis-spring-boot-starter from 2.2.1 to 2.2.2 (#207)
- *(deps)* Bump springdoc-openapi-ui from 1.6.4 to 1.6.6 (#209)
- *(deps)* Bump postgresql from 42.3.1 to 42.3.2 (#212)
- *(deps)* Bump flyway-maven-plugin from 8.4.3 to 8.5.0 (#216)
- *(deps)* Bump org.flywaydb.flyway from 8.4.3 to 8.5.0 (#219)
- *(deps)* Bump postgresql from 42.3.2 to 42.3.3 (#217)
- *(deps)* Bump flyway-core from 8.4.3 to 8.5.0 (#218)
- *(deps)* Bump springdoc-openapi-ui from 1.6.4 to 1.6.6 (#215)
- *(deps)* Bump postgresql from 42.3.2 to 42.3.3 (#220)
- *(migration)* Bazel编译功能保持完整
- *(migration)* Migration_lib不需要main.go
- *(deps)* Bump spring-boot-starter-parent from 2.6.3 to 2.6.4 (#221)
- *(deps)* Bump flyway-maven-plugin from 8.5.0 to 8.5.1 (#222)
- *(deps)* Bump org.flywaydb.flyway from 8.5.0 to 8.5.1 (#223)
- *(deps)* Bump org.springframework.boot from 2.6.3 to 2.6.4 (#224)
- *(deps)* Bump flyway-core from 8.5.0 to 8.5.2 (#226)
- *(deployments)* 添加k3s的部署文件
- *(deps)* Bump jjwt from 0.9.1 to 0.11.2 (#230)
- *(deps)* Bump flyway-maven-plugin from 8.5.1 to 8.5.2 (#228)
- *(deps)* Bump org.flywaydb.flyway from 8.5.1 to 8.5.2 (#227)
- Update go mod replace part
- Docker镜像里不在指定profile
- Bazel work
- *(migration)* Add migration go file to cmd package
- *(deps)* Bump flyway-maven-plugin from 8.5.2 to 8.5.4 (#233)
- *(deps)* Bump org.flywaydb.flyway from 8.5.2 to 8.5.4 (#234)
- *(deps)* Bump flyway-core from 8.5.2 to 8.5.4 (#235)
- *(deps)* Bump org.springframework.boot from 2.6.4 to 2.6.5 (#237)
- *(deps)* Bump spring-boot-starter-parent from 2.6.4 to 2.6.5 (#238)
- *(deps)* Bump spring boot from 2.6.5 to 2.6.6 (#239)
- *(deps)* Bump org.flywaydb.flyway from 8.5.4 to 8.5.5 (#240)
- *(deps)* Bump flyway-core from 8.5.4 to 8.5.5 (#241)
- *(deps)* Bump flyway-maven-plugin from 8.5.4 to 8.5.5 (#242)
- *(deps)* Bump springdoc-openapi-ui from 1.6.6 to 1.6.7 (#245)
- *(deps)* Bump springdoc-openapi-ui from 1.6.6 to 1.6.7 (#247)
- *(deps)* Bump jakarta.xml.bind-api from 3.0.1 to 4.0.0 (#243)
- *(deps)* Bump jakarta.xml.bind-api from 3.0.1 to 4.0.0 (#249)
- *(deps)* Bump flyway-core from 8.5.5 to 8.5.7 (#248)
- *(deps)* Bump flyway-maven-plugin from 8.5.5 to 8.5.7 (#244)
- *(deps)* Bump org.flywaydb.flyway from 8.5.5 to 8.5.7 (#246)
- Update go mod file
- 更新实际部署的k3s文件
- *(deps)* Bump flyway-maven-plugin from 8.5.7 to 8.5.8 (#252)
- *(deps)* Bump postgresql from 42.3.3 to 42.3.4 (#253)
- *(deps)* Bump org.flywaydb.flyway from 8.5.7 to 8.5.8 (#254)
- *(deps)* Bump flyway-core from 8.5.7 to 8.5.8 (#256)
- *(deps)* Bump postgresql from 42.3.3 to 42.3.4 (#255)
- 更新bazel的build文件
- *(deps)* Bump jjwt-jackson from 0.11.2 to 0.11.3 (#257)
- *(deps)* Bump jjwt-impl from 0.11.2 to 0.11.3 (#258)
- *(deps)* Bump springdoc-openapi-ui from 1.6.7 to 1.6.8 (#259)
- *(deps)* Bump org.flywaydb.flyway from 8.5.8 to 8.5.9 (#260)
- *(deps)* Bump spring-boot-starter-parent from 2.6.6 to 2.6.7 (#261)
- *(deps)* Bump flyway-maven-plugin from 8.5.8 to 8.5.9 (#262)
- *(deps)* Bump org.springframework.boot from 2.6.6 to 2.6.7 (#263)
- *(deps)* Bump jjwt-api from 0.11.2 to 0.11.3 (#264)
- *(deps)* Bump springdoc-openapi-ui from 1.6.7 to 1.6.8 (#265)
- *(deps)* Bump flyway-core from 8.5.8 to 8.5.9 (#266)
- *(deps)* Bump jjwt-jackson from 0.11.2 to 0.11.3 (#267)
- *(deps)* Bump jjwt-impl from 0.11.2 to 0.11.3 (#268)
- *(deps)* Bump jjwt-api from 0.11.2 to 0.11.3 (#269)
- *(deps)* Bump jjwt-api from 0.11.3 to 0.11.5 (#271)
- *(deps)* Bump jjwt-impl from 0.11.3 to 0.11.5 (#277)
- *(deps)* Bump flyway-maven-plugin from 8.5.9 to 8.5.10 (#272)
- *(deps)* Bump jjwt-jackson from 0.11.3 to 0.11.5 (#273)
- *(deps)* Bump jjwt-impl from 0.11.3 to 0.11.5 (#274)
- *(deps)* Bump jjwt-jackson from 0.11.3 to 0.11.5 (#275)
- *(deps)* Bump org.flywaydb.flyway from 8.5.9 to 8.5.10 (#276)
- *(deps)* Bump flyway-core from 8.5.9 to 8.5.10 (#278)
- *(deps)* Bump jjwt-api from 0.11.3 to 0.11.5 (#279)
- *(deps)* Bump postgresql from 42.3.4 to 42.3.5 (#281)
- *(deps)* Bump postgresql from 42.3.4 to 42.3.5 (#280)
- 更新docker-compose中默认的数据库名字 (#283)
- *(flyway)* Flyway迁移默认默认使用hoteler
- Bump spring boot from 2.6.7 to 2.7.0 (#284)
- *(deps)* Bump flyway-maven-plugin from 8.5.10 to 8.5.11 (#285)
- *(deps)* Bump org.flywaydb.flyway from 8.5.10 to 8.5.11 (#286)
- 升级old.Dockerfile的依赖版本
- *(deps)* Bump flyway-core from 8.5.10 to 8.5.11 (#287)
- *(deps)* Bump springdoc-openapi-ui from 1.6.8 to 1.6.9 (#316)
- *(deps)* Bump springdoc-openapi-ui from 1.6.8 to 1.6.9 (#314)
- *(deps)* Bump postgresql from 42.3.5 to 42.3.6 (#313)
- *(deps)* Bump postgresql from 42.3.5 to 42.3.6 (#315)
- *(deps)* Bump flyway-maven-plugin from 8.5.11 to 8.5.12 (#324)
- *(deps)* Bump org.flywaydb.flyway from 8.5.11 to 8.5.12 (#323)
- *(deps)* Bump flyway-core from 8.5.11 to 8.5.12 (#322)
- *(deps)* Bump postgresql from 42.3.6 to 42.4.0 (#329)
- *(deps)* Bump postgresql from 42.3.6 to 42.4.0 (#330)
- 添加k8s的部署redis的文件
- Bump go 1.19 (#369)
- 更新编译前端脚本
- 添加bazel的支持 (#421)
- *(deps)* Bump org.flywaydb.flyway from 9.1.6 to 9.3.1 (#419)
- 删除多余的application的yaml文件 (#426)
- *(deps)* Bump snakeyaml from 1.31 to 1.33 (#429)
- Update go mod
- *(migration)* Rules_go and bazel_gazelle support ghproxy
- *(deps)* Bump org.flywaydb.flyway from 9.3.1 to 9.5.1 (#447)
- Update redis yaml file to support k3s
- *(deps)* Bump snakeyaml from 1.31 to 1.33 (#430)
- *(deps)* Bump flyway-core from 9.2.3 to 9.6.0 (#454)
- *(deps)* Bump org.flywaydb.flyway from 9.5.1 to 9.7.0 (#456)
- *(deps)* Bump flyway-maven-plugin from 9.1.6 to 9.7.0 (#457)
- *(deps)* Bump flyway-core from 9.6.0 to 9.7.0 (#459)
- *(deps)* Bump postgresql from 42.5.0 to 42.5.1 (#484)
- *(deps)* Bump postgresql from 42.5.0 to 42.5.1 (#482)
- *(deps)* Bump flyway-core from 9.7.0 to 9.8.3 (#483)
- *(deps)* Bump flyway-maven-plugin from 9.7.0 to 9.8.3 (#481)
- *(deps)* Bump org.flywaydb.flyway from 9.8.1 to 9.8.3 (#478)
- *(deps)* Bump postgresql from 42.5.0 to 42.5.1 (#474)
- *(deps)* Bump springdoc-openapi-ui from 1.6.12 to 1.6.13 (#472)
- *(deps)* Bump springdoc-openapi-ui from 1.6.12 to 1.6.13 (#468)
- *(bazel)* Bazel支持构建spring boot3和jdk17
- *(deps)* Bump flyway-core from 9.8.3 to 9.10.0 (#492)
- 补全k3s的namespace部署脚本
- *(deps)* Bump org.flywaydb.flyway from 9.8.3 to 9.10.2 (#502)
- *(deps)* Bump flyway-maven-plugin from 9.8.3 to 9.10.2 (#504)
- *(deps)* Bump flyway-core from 9.10.0 to 9.10.2 (#503)
- 添加redis的镜像
- *(deps)* Bump flyway-core from 9.10.2 to 9.11.0 (#513)
- *(deps)* Bump org.flywaydb.flyway from 9.10.2 to 9.11.0 (#512)
- *(deps)* Bump flyway-maven-plugin from 9.10.2 to 9.11.0 (#511)
- *(deps)* Bump org.flywaydb.flyway from 9.11.0 to 9.12.0 (#519)
- *(deps)* Bump org.flywaydb:flyway-core from 9.11.0 to 9.14.1 (#525)
- *(deps)* Bump flyway-maven-plugin from 9.11.0 to 9.12.0 (#517)
- *(deps)* Bump org.flywaydb.flyway from 9.12.0 to 9.14.1 (#527)
- *(deps)* Bump flyway-maven-plugin from 9.12.0 to 9.14.1 (#529)
- *(deps)* Bump org.flywaydb.flyway from 9.14.1 to 9.15.0 (#546)
- *(deps)* Bump org.flywaydb:flyway-core from 9.14.1 to 9.15.0 (#545)
- *(deps)* Bump org.postgresql:postgresql from 42.5.3 to 42.5.4 (#544)
- 升级bazel中的spring boot版本到3.0.2
- 添加resources的bazel配置
- *(deps)* Bump flyway-maven-plugin from 9.14.1 to 9.15.0 (#543)
- *(deps)* Bump postgresql from 42.5.3 to 42.5.4 (#542)
- *(migration)* 升级到go 1.20
- *(deps)* Bump org.springdoc:springdoc-openapi-ui (#563)
- *(deps)* Bump springdoc-openapi-ui from 1.6.14 to 1.6.15 (#562)
- *(migration)* Update go mod
- 升级k3s中的redis镜像版本到v7
- 添加pgbouncer的k8s部署模版 (#574)
- Bump gradle 8.1-rc-1 to support java 20 (#582)
- *(deps)* Bump org.springdoc:springdoc-openapi-ui (#588)
- *(deps)* Bump springdoc-openapi-ui from 1.6.15 to 1.7.0 (#587)
- 更新pgbouncer的namespace配置
- *(deps)* Update spring boot to v3.0.6 (#602)
- *(migration)* Makefile支持bazel
- *(migration)* Update deps.bzl
- *(deps)* Bump flyway-maven-plugin from 9.19.1 to 9.19.4 (#642)
- *(deps)* Bump io.spring.dependency-management from 1.1.0 to 1.1.3 (#696)
- Postgres升级到15.4-alpine3.18
- 更新old.Dockerfile的maven版本
- 更新bazel的resource信息
- Add git-changelog-maven-plugin
- 使用gradle:8.4.0-jdk21的镜像
- *(deps)* Bump jakarta.xml.bind:jakarta.xml.bind-api (#734)
- *(deps)* Bump org.flywaydb:flyway-maven-plugin from 10.0.1 to 10.2.0 (#832)
- *(deps)* Bump golang.org/x/crypto from 0.9.0 to 0.17.0 in /migration (#844)
- *(deps)* Bump org.flywaydb.flyway from 10.2.0 to 10.3.0 (#842)
- *(deps)* Bump org.flywaydb:flyway-core from 10.2.0 to 10.3.0 (#841)
- *(deps)* Bump org.apache.maven.plugins:maven-surefire-report-plugin (#840)
- *(deps)* Bump org.flywaydb:flyway-maven-plugin from 10.2.0 to 10.3.0 (#839)
- *(deps)* Bump cn.hutool:hutool-crypto from 5.8.22 to 5.8.23 (#799)
- *(deps)* Bump org.springdoc:springdoc-openapi-starter-webmvc-ui (#826)
- *(migration)* 升级到go 1.21.6
- 设置maven_install_json去优化bazel构建性能
- Bazel构建支持spring boot启动方式
- 更新workspace
- 更新全应用构建脚本
- 升级redis到7.2.5-alpine3.20
- 部署使用openjdk22
- *(deps)* Bump org.springframework.boot from 3.3.0 to 3.3.1 (#1037)
- 更新build docker脚本
- 基于maven构建的时候skip checkstyle检查
- 基于gradle构建的时候跳过checkstyle
- Bump go 1.24.0
- *(migration)* Bump go 1.24.1
- 使用gradle wrapper构建镜像 (#1216)
- 使用maven wrapper构建镜像 (#1217)
- Add flywaydb postgresql gradle plugin support in buildscript

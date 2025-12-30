[README.md](https://github.com/user-attachments/files/24381711/README.md)
# **<u>🐕 宠物店管理系统</u>**



## 📖 项目简介

​       宠物店管理系统是一个基于`Spring Boot + MyBatis`的Web应用，为宠物店提供全面的业务管理解决方案。系统包含宠物管理、会员管理、订单管理、医疗服务、美容服务和宠物用品销售等核心功能。

---



## 🛠️ 技术栈

### 后端技术

- **框架**: Spring Boot 3.4.12
- **ORM**: MyBatis 3.0.4
- **模板引擎**: Thymeleaf
- **构建工具**: Maven 3.9.9

### 前端技术

- **HTML5**: 页面结构
- **CSS3**: 样式设计（商务简约风格）
- **JavaScript**: 交互逻辑
- **Thymeleaf**: 模板渲染

### 数据库

- **MySQL**: 8.0+
- **驱动**: MySQL Connector/J

### 开发环境

- **JDK**: 21.0.9
- **IDE**: IntelliJ IDEA
- **数据库工具**: Navicat

---



## 📋 功能模块

| 🔐 用户认证  | 🐕 宠物管理      | 👥 会员管理 | 📦 订单管理 | 🏥 医疗服务  | 💅 美容服务  | 🛒 宠物用品 |
| -------- | ------------ | ------- | ------- | -------- | -------- | ------- |
| 管理员登录/登出 | 宠物信息维护（增删改查） | 会员信息管理  | 宠物销售订单  | 医疗服务类型管理 | 美容服务项目管理 | 用品库存管理  |
| 会话管理     | 宠物分类管理       | 联系方式维护  | 订单状态跟踪  | 医疗预约管理   | 美容预约管理   | 用品分类管理  |
|          | 库存管理         | 会员积分系统  | 订单统计    | 病历记录管理   | 服务价格管理   | 用品订单管理  |
|          |              |         |         | 医生排班管理   | 美容师管理    | 购物车功能   |

---



## 🗃️ 数据库设计

### 核心表结构

- `admin` - 管理员表
- `member` - 会员表
- `pet` - 宠物表
- `order` - 宠物订单表
- `medical_service` - 医疗服务表
- `medical_appointment` - 医疗预约表
- `grooming_service` - 美容服务表
- `grooming_appointment` - 美容预约表
- `pet_supplies` - 宠物用品表
- `supplies_order` - 用品订单表
- `supplies_order_item` - 用品订单明细表

---



## 🚀 快速开始

### 环境要求

- **Java 21+**
- **MySQL 8.0+**
- **Maven 3.9+**

### 数据库配置

- **数据库创建**

```sql
CREATE DATABASE pet_store;
```

- **执行SQL脚本**

```sql
-- 执行 pet_store.sql 文件
```

- **修改配置文件**

  在`application.yaml`中配置数据库连接：

  ```yaml
  spring:
    datasource:
      url: jdbc:mysql://localhost:3306/pet_store?useSSL=false&serverTimezone=Asia/Shanghai
      username: your_username
      password: your_password
  ```

### 运行项目

1. **方式一：使用IDE**
   - 打开项目根目录
   - 运行 `PetStoreApplication.java`
   - 访问 `http://localhost:8080`
2. **方式二：使用Maven**

```bash
mvn clean package
java -jar target/pet-store-management-1.0.0.jar
```

### 默认账号

- **用户名**: `admin`
- **密码**: `admin123`

---



## 📁 项目结构

```text
pet-store-management/
├── src/main/java/com/petstore/
│   ├── config/          # 配置类
│   ├── controller/      # 控制器层
│   ├── entity/          # 实体类
│   ├── dao/            # 数据访问层
│   └── service/        # 业务逻辑层
├── src/main/resources/
│   ├── templates/       # 前端页面
│   ├── static/         # 静态资源
│   └── application.yml # 配置文件
├── pom.xml            # Maven配置
└── pet_store.sql      # 数据库脚本
```

---



## 🎯 核心特性

### ✨ 商务简约设计

- 现代化的UI界面
- 响应式布局设计
- 用户体验优化

### 🔒 安全可靠

- 管理员身份验证
- 会话安全管理
- 数据完整性保障

### 📊 功能完整

- 完整的CRUD操作
- 业务逻辑完整
- 数据关联管理

### 🔄 易于扩展

- 模块化设计
- 清晰的代码结构
- 标准化的开发规范

---



## 🐛 常见问题

### Q: 启动时数据库连接失败？

A: 检查 `application.yml` 中的数据库配置，确保MySQL服务正在运行。

### Q: 页面访问404错误？

A: 确保所有HTML文件已正确放置在 `templates` 目录下对应文件夹中。

### Q: 登录失败？

A: 确认数据库中的管理员账号已正确插入，默认账号为 admin/admin123。

### Q: 静态资源加载失败？

A: 检查静态资源路径配置，确保CSS/JS文件路径正确。

---



## 📞 技术支持

如遇到问题，请检查：

1. 数据库连接配置
2. 项目依赖是否完整
3. 日志文件中的错误信息
4. 浏览器控制台输出

---



## 📄 许可证

本项目仅用于学习和演示目的。



**🎉 感谢使用宠物店管理系统！**

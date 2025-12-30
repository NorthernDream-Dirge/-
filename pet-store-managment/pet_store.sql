CREATE DATABASE IF NOT EXISTS pet_store;
USE pet_store;

-- 管理员表
CREATE TABLE admin (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password VARCHAR(100) NOT NULL,
                       name VARCHAR(50) NOT NULL,
                       created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 会员表
CREATE TABLE member (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(50) NOT NULL,
                        phone VARCHAR(20),
                        email VARCHAR(100),
                        address VARCHAR(200),
                        created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 宠物表
CREATE TABLE pet (
                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                     name VARCHAR(50) NOT NULL,
                     category VARCHAR(50) NOT NULL,
                     price DECIMAL(10,2) NOT NULL,
                     stock INT NOT NULL,
                     description TEXT,
                     created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 订单表
CREATE TABLE `order` (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         member_id BIGINT NOT NULL,
                         pet_id BIGINT NOT NULL,
                         quantity INT NOT NULL,
                         total_price DECIMAL(10,2) NOT NULL,
                         order_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         status VARCHAR(20) DEFAULT 'PENDING',
                         FOREIGN KEY (member_id) REFERENCES member(id),
                         FOREIGN KEY (pet_id) REFERENCES pet(id)
);

CREATE TABLE medical_service (
                                 id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                 name VARCHAR(100) NOT NULL,
                                 description TEXT,
                                 price DECIMAL(10,2) NOT NULL,
                                 duration INT NOT NULL,
                                 created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 医疗预约表
CREATE TABLE medical_appointment (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     member_id BIGINT NOT NULL,
                                     pet_id BIGINT NOT NULL,
                                     appointment_date DATETIME NOT NULL,
                                     service_type VARCHAR(50) NOT NULL,
                                     symptoms TEXT,
                                     status VARCHAR(20) DEFAULT 'PENDING',
                                     doctor_notes TEXT,
                                     created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                     FOREIGN KEY (member_id) REFERENCES member(id),
                                     FOREIGN KEY (pet_id) REFERENCES pet(id)
);

-- 美容服务表
CREATE TABLE grooming_service (
                                  id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                  name VARCHAR(100) NOT NULL,
                                  description TEXT,
                                  base_price DECIMAL(10,2) NOT NULL,
                                  pet_size VARCHAR(20) NOT NULL,
                                  estimated_duration INT NOT NULL,
                                  created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 美容预约表
CREATE TABLE grooming_appointment (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      member_id BIGINT NOT NULL,
                                      pet_id BIGINT NOT NULL,
                                      appointment_date DATETIME NOT NULL,
                                      service_type VARCHAR(100) NOT NULL,
                                      special_requests TEXT,
                                      status VARCHAR(20) DEFAULT 'PENDING',
                                      estimated_duration INT,
                                      actual_duration INT,
                                      total_price DECIMAL(10,2),
                                      created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                      FOREIGN KEY (member_id) REFERENCES member(id),
                                      FOREIGN KEY (pet_id) REFERENCES pet(id)
);

-- 宠物用品表
CREATE TABLE pet_supplies (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              name VARCHAR(100) NOT NULL,
                              category VARCHAR(50) NOT NULL,
                              brand VARCHAR(50),
                              price DECIMAL(10,2) NOT NULL,
                              stock INT NOT NULL,
                              description TEXT,
                              image_url VARCHAR(200),
                              created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 用品订单表
CREATE TABLE supplies_order (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                member_id BIGINT NOT NULL,
                                total_amount DECIMAL(10,2) NOT NULL,
                                delivery_address VARCHAR(200) NOT NULL,
                                contact_phone VARCHAR(20) NOT NULL,
                                status VARCHAR(20) DEFAULT 'PENDING',
                                order_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                delivery_time DATETIME,
                                notes TEXT,
                                FOREIGN KEY (member_id) REFERENCES member(id)
);

-- 用品订单明细表
CREATE TABLE supplies_order_item (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     order_id BIGINT NOT NULL,
                                     supplies_id BIGINT NOT NULL,
                                     quantity INT NOT NULL,
                                     unit_price DECIMAL(10,2) NOT NULL,
                                     subtotal DECIMAL(10,2) NOT NULL,
                                     FOREIGN KEY (order_id) REFERENCES supplies_order(id) ON DELETE CASCADE,
                                     FOREIGN KEY (supplies_id) REFERENCES pet_supplies(id)
);

-- 插入默认管理员账户
INSERT INTO admin (username, password, name) VALUES
    ('admin', 'admin123', '系统管理员');

-- 插入示例数据
INSERT INTO member (name, phone, email, address) VALUES
                                                     ('张三', '13800138000', 'zhangsan@email.com', '北京市朝阳区'),
                                                     ('李四', '13900139000', 'lisi@email.com', '上海市浦东新区');

INSERT INTO pet (name, category, price, stock, description) VALUES
                                                                ('金毛犬', '狗狗', 1500.00, 10, '温顺友好的大型犬'),
                                                                ('波斯猫', '猫咪', 800.00, 5, '优雅的长毛猫'),
                                                                ('仓鼠', '小宠', 50.00, 20, '可爱的小型宠物');

INSERT INTO medical_service (name, description, price, duration) VALUES
                                                                     ('常规体检', '全面身体检查，包括体温、心率、呼吸等', 150.00, 30),
                                                                     ('疫苗接种', '狂犬疫苗、五联疫苗等', 120.00, 20),
                                                                     ('绝育手术', '宠物绝育手术', 500.00, 120),
                                                                     ('牙齿清洁', '专业牙齿清洁服务', 200.00, 45);

INSERT INTO grooming_service (name, description, base_price, pet_size, estimated_duration) VALUES
                                                                                               ('基础洗澡', '洗澡、吹干、梳理', 80.00, 'SMALL', 60),
                                                                                               ('美容修剪', '全身修剪、造型设计', 150.00, 'SMALL', 90),
                                                                                               ('SPA护理', '精油SPA、皮肤护理', 200.00, 'SMALL', 120);

INSERT INTO pet_supplies (name, category, brand, price, stock, description) VALUES
                                                                                ('皇家狗粮', '食品', 'Royal Canin', 280.00, 50, '成犬专用狗粮'),
                                                                                ('猫咪玩具', '玩具', 'Petstages', 45.00, 100, '逗猫棒玩具套装'),
                                                                                ('宠物浴液', '护理', 'AvoDerm', 68.00, 30, '温和配方宠物浴液'),
                                                                                ('宠物笼子', '用品', 'IRIS', 320.00, 15, '便携式宠物笼子');
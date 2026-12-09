-- ============================================================
-- 尚庭公寓 · 数据库初始化脚本
-- MySQL 8.x / db: lease
-- 说明：所有业务表统一携带 id、create_time、update_time、is_deleted（逻辑删除）
-- ============================================================

DROP DATABASE IF EXISTS lease;
CREATE DATABASE lease DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE lease;

-- ------------------------- 地区 -------------------------
CREATE TABLE province_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '省份名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '省份信息';

CREATE TABLE city_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '城市名称',
    province_id BIGINT      NOT NULL COMMENT '省份id',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '城市信息';

CREATE TABLE district_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '区域名称',
    city_id     BIGINT      NOT NULL COMMENT '城市id',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '区域信息';

-- ------------------------- 公寓 / 房间 -------------------------
CREATE TABLE apartment_info (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(64)  NOT NULL COMMENT '公寓名称',
    introduction   TEXT COMMENT '公寓介绍',
    province_id    BIGINT COMMENT '省份id',
    province_name  VARCHAR(32) COMMENT '省份名称',
    city_id        BIGINT COMMENT '城市id',
    city_name      VARCHAR(32) COMMENT '城市名称',
    district_id    BIGINT COMMENT '区域id',
    district_name  VARCHAR(32) COMMENT '区域名称',
    address_detail VARCHAR(255) COMMENT '详细地址',
    longitude      VARCHAR(32) COMMENT '经度',
    latitude       VARCHAR(32) COMMENT '纬度',
    phone          VARCHAR(20) COMMENT '前台电话',
    is_release     TINYINT DEFAULT 0 COMMENT '是否发布 0未发布 1已发布',
    create_time    DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time    DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted     TINYINT DEFAULT 0,
    KEY idx_district (district_id)
) COMMENT '公寓信息';

CREATE TABLE room_info (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_number  VARCHAR(32) NOT NULL COMMENT '房间号',
    rent         DECIMAL(10, 2) NOT NULL COMMENT '租金（元/月）',
    apartment_id BIGINT      NOT NULL COMMENT '所属公寓id',
    is_release   TINYINT DEFAULT 0 COMMENT '是否发布 0未发布 1已发布',
    create_time  DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted   TINYINT DEFAULT 0,
    KEY idx_apartment (apartment_id)
) COMMENT '房间信息';

CREATE TABLE graph_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(64) COMMENT '图片名称',
    item_type   TINYINT     NOT NULL COMMENT '所属对象类型 0公寓 1房间',
    item_id     BIGINT      NOT NULL COMMENT '所属对象id',
    url         VARCHAR(500) NOT NULL COMMENT '图片地址',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0,
    KEY idx_item (item_type, item_id)
) COMMENT '图片信息';

-- ------------------------- 属性 / 配套 / 标签 / 杂费 -------------------------
CREATE TABLE label_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    type        TINYINT     NOT NULL COMMENT '标签类型 0公寓 1房间',
    name        VARCHAR(32) NOT NULL COMMENT '标签名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '标签信息';

CREATE TABLE facility_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    type        TINYINT     NOT NULL COMMENT '所属对象类型 0公寓 1房间',
    name        VARCHAR(32) NOT NULL COMMENT '配套名称',
    icon        VARCHAR(255) COMMENT '配套图标',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '配套信息';

CREATE TABLE attr_key (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '属性名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '房间属性名';

CREATE TABLE attr_value (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '属性值',
    attr_key_id BIGINT      NOT NULL COMMENT '属性名id',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '房间属性值';

CREATE TABLE fee_key (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '杂费名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '杂费名';

CREATE TABLE fee_value (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(64) COMMENT '杂费值名称',
    amount      DECIMAL(10, 2) COMMENT '金额',
    unit        VARCHAR(16) COMMENT '单位',
    fee_key_id  BIGINT      NOT NULL COMMENT '杂费名id',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '杂费值';

CREATE TABLE payment_type (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(32) NOT NULL COMMENT '支付方式名称',
    pay_in_advance  INT COMMENT '每次支付租期数',
    additional_info VARCHAR(255) COMMENT '附加信息',
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted      TINYINT DEFAULT 0
) COMMENT '支付方式';

CREATE TABLE lease_term (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    month_count INT COMMENT '租期数量',
    unit        VARCHAR(8) DEFAULT '月' COMMENT '租期单位',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '租期';

-- ------------------------- 用户 / 员工 -------------------------
CREATE TABLE system_post (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL COMMENT '岗位名称',
    description VARCHAR(255) COMMENT '岗位描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '岗位信息';

CREATE TABLE system_user (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    username        VARCHAR(64) NOT NULL COMMENT '用户名',
    password        VARCHAR(64) NOT NULL COMMENT '密码（MD5）',
    name            VARCHAR(32) COMMENT '姓名',
    type            TINYINT DEFAULT 0 COMMENT '用户类型 0管理员 1员工',
    phone           VARCHAR(20) COMMENT '手机号',
    avatar_url      VARCHAR(500) COMMENT '头像',
    additional_info VARCHAR(255) COMMENT '备注',
    post_id         BIGINT COMMENT '岗位id',
    status          TINYINT DEFAULT 1 COMMENT '状态 0禁用 1正常',
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted      TINYINT DEFAULT 0,
    UNIQUE KEY uk_username (username)
) COMMENT '后台员工';

CREATE TABLE user_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone       VARCHAR(20) NOT NULL COMMENT '手机号',
    password    VARCHAR(64) COMMENT '密码',
    avatar_url  VARCHAR(500) COMMENT '头像',
    nickname    VARCHAR(32) COMMENT '昵称',
    status      TINYINT DEFAULT 1 COMMENT '状态 0禁用 1正常',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0,
    UNIQUE KEY uk_phone (phone)
) COMMENT '移动端用户';

-- ------------------------- 预约 / 租约 / 浏览历史 -------------------------
CREATE TABLE view_appointment (
    id                 BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id            BIGINT COMMENT '用户id',
    name               VARCHAR(32) COMMENT '用户姓名',
    phone              VARCHAR(20) COMMENT '用户手机号',
    apartment_id       BIGINT COMMENT '公寓id',
    appointment_time   DATETIME COMMENT '预约时间',
    additional_info    VARCHAR(255) COMMENT '备注',
    appointment_status TINYINT DEFAULT 0 COMMENT '0待处理 1已确认 2已取消 3已完成',
    create_time        DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time        DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted         TINYINT DEFAULT 0
) COMMENT '看房预约';

CREATE TABLE lease_agreement (
    id                    BIGINT AUTO_INCREMENT PRIMARY KEY,
    phone                 VARCHAR(20) COMMENT '承租人手机号',
    name                  VARCHAR(32) COMMENT '承租人姓名',
    identification_number VARCHAR(32) COMMENT '身份证号',
    apartment_id          BIGINT COMMENT '签约公寓id',
    room_id               BIGINT COMMENT '签约房间id',
    lease_start_date      DATE COMMENT '租约开始日期',
    lease_end_date        DATE COMMENT '租约结束日期',
    lease_term_id         BIGINT COMMENT '租期id',
    rent                  DECIMAL(10, 2) COMMENT '租金',
    deposit               DECIMAL(10, 2) COMMENT '押金',
    payment_type_id       BIGINT COMMENT '支付方式id',
    status                TINYINT DEFAULT 0 COMMENT '0待签约 1已签约 2已退租 3已到期',
    source_type           TINYINT DEFAULT 0 COMMENT '0新签 1续约',
    additional_info       VARCHAR(255) COMMENT '备注',
    create_time           DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time           DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted            TINYINT DEFAULT 0
) COMMENT '租约';

CREATE TABLE browsing_history (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL COMMENT '用户id',
    room_id     BIGINT NOT NULL COMMENT '房间id',
    browse_time DATETIME COMMENT '浏览时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_deleted  TINYINT DEFAULT 0
) COMMENT '浏览历史';

-- ------------------------- 关联表 -------------------------
CREATE TABLE apartment_facility (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    apartment_id BIGINT NOT NULL,
    facility_id  BIGINT NOT NULL,
    create_time  DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '公寓-配套';

CREATE TABLE apartment_label (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    apartment_id BIGINT NOT NULL,
    label_id     BIGINT NOT NULL,
    create_time  DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '公寓-标签';

CREATE TABLE apartment_fee_value (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    apartment_id BIGINT NOT NULL,
    fee_value_id BIGINT NOT NULL,
    create_time  DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '公寓-杂费';

CREATE TABLE room_facility (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id     BIGINT NOT NULL,
    facility_id BIGINT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '房间-配套';

CREATE TABLE room_label (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id     BIGINT NOT NULL,
    label_id    BIGINT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '房间-标签';

CREATE TABLE room_attr_value (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id       BIGINT NOT NULL,
    attr_value_id BIGINT NOT NULL,
    create_time   DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '房间-属性值';

CREATE TABLE room_lease_term (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id       BIGINT NOT NULL,
    lease_term_id BIGINT NOT NULL,
    create_time   DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '房间-可选租期';

CREATE TABLE room_payment_type (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id         BIGINT NOT NULL,
    payment_type_id BIGINT NOT NULL,
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '房间-支付方式';

-- ============================================================
-- 初始数据
-- ============================================================

INSERT INTO province_info (id, name) VALUES (1, '辽宁省'), (2, '上海市');

INSERT INTO city_info (id, name, province_id) VALUES (1, '大连市', 1), (2, '上海市', 2);

INSERT INTO district_info (id, name, city_id) VALUES
(1, '中山区', 1), (2, '高新园区', 1), (3, '沙河口区', 1), (4, '浦东新区', 2), (5, '静安区', 2);

INSERT INTO apartment_info (id, name, introduction, province_id, province_name, city_id, city_name,
                            district_id, district_name, address_detail, longitude, latitude, phone, is_release) VALUES
(1, '星海云筑', '紧邻大连软件园与星海广场，步行 8 分钟到地铁 1 号线，主打精装一居与两居，配套健身房与共享厨房，适合软件园通勤的年轻人。',
 1, '辽宁省', 1, '大连市', 2, '高新园区', '高新园区软件园路 18 号', '121.5312', '38.8621', '0411-88886666', 1),
(2, '东港臻寓', '东港商务区海景公寓，落地窗看海，管家式服务，拎包入住，周边商圈成熟。',
 1, '辽宁省', 1, '大连市', 1, '中山区', '中山区港浦路 66 号', '121.6712', '38.9234', '0411-82668888', 1),
(3, '西安路青年社区', '青年合租社区，独立卫浴、公共客厅，地铁 1 号线西安路站上盖，租金友好。',
 1, '辽宁省', 1, '大连市', 3, '沙河口区', '沙河口区黄河路 620 号', '121.5923', '38.9012', '0411-84661234', 1),
(4, '中山广场公寓', '老城核心地段，历史建筑改造，安静整洁，适合在中山区上班的白领。',
 1, '辽宁省', 1, '大连市', 1, '中山区', '中山区中山广场 3 号', '121.6421', '38.9187', '0411-82881234', 0),
(5, '陆家嘴云庭', '陆家嘴金融城核心，通勤便捷，高层视野，配备会客区与健身空间。',
 2, '上海市', 2, '上海市', 4, '浦东新区', '浦东新区浦东南路 1088 号', '121.5067', '31.2389', '021-58881234', 1),
(6, '静安里弄', '静安寺商圈里弄更新公寓，梧桐树下，生活气息浓，一室户为主。',
 2, '上海市', 2, '上海市', 5, '静安区', '静安区愚园路 218 号', '121.4456', '31.2265', '021-62551234', 0);

INSERT INTO room_info (id, room_number, rent, apartment_id, is_release) VALUES
(1, 'A-101', 2600.00, 1, 1),
(2, 'A-102', 2800.00, 1, 1),
(3, 'B-201', 3200.00, 1, 1),
(4, 'B-202', 3500.00, 1, 0),
(5, '1-301', 4200.00, 2, 1),
(6, '1-302', 4500.00, 2, 1),
(7, 'C-101', 1800.00, 3, 1),
(8, 'C-102', 1900.00, 3, 1),
(9, '2-501', 3800.00, 4, 0),
(10, 'T2-2801', 6800.00, 5, 1),
(11, 'T2-2802', 7200.00, 5, 1),
(12, 'L-1201', 5200.00, 6, 0);

INSERT INTO graph_info (id, name, item_type, item_id, url) VALUES
(1, '星海云筑-外观', 0, 1, 'https://picsum.photos/seed/st-ap1/1200/800'),
(2, '星海云筑-前台', 0, 1, 'https://picsum.photos/seed/st-ap1b/1200/800'),
(3, '东港臻寓-海景', 0, 2, 'https://picsum.photos/seed/st-ap2/1200/800'),
(4, '西安路青年社区', 0, 3, 'https://picsum.photos/seed/st-ap3/1200/800'),
(5, '中山广场公寓', 0, 4, 'https://picsum.photos/seed/st-ap4/1200/800'),
(6, '陆家嘴云庭', 0, 5, 'https://picsum.photos/seed/st-ap5/1200/800'),
(7, '静安里弄', 0, 6, 'https://picsum.photos/seed/st-ap6/1200/800'),
(8, 'A-101', 1, 1, 'https://picsum.photos/seed/st-r1/1000/700'),
(9, 'A-102', 1, 2, 'https://picsum.photos/seed/st-r2/1000/700'),
(10, 'B-201', 1, 3, 'https://picsum.photos/seed/st-r3/1000/700'),
(11, 'B-202', 1, 4, 'https://picsum.photos/seed/st-r4/1000/700'),
(12, '1-301', 1, 5, 'https://picsum.photos/seed/st-r5/1000/700'),
(13, '1-302', 1, 6, 'https://picsum.photos/seed/st-r6/1000/700'),
(14, 'C-101', 1, 7, 'https://picsum.photos/seed/st-r7/1000/700'),
(15, 'C-102', 1, 8, 'https://picsum.photos/seed/st-r8/1000/700'),
(16, '2-501', 1, 9, 'https://picsum.photos/seed/st-r9/1000/700'),
(17, 'T2-2801', 1, 10, 'https://picsum.photos/seed/st-r10/1000/700'),
(18, 'T2-2802', 1, 11, 'https://picsum.photos/seed/st-r11/1000/700'),
(19, 'L-1201', 1, 12, 'https://picsum.photos/seed/st-r12/1000/700');

INSERT INTO label_info (id, type, name) VALUES
(1, 0, '近地铁'), (2, 0, '精装修'), (3, 0, '拎包入住'), (4, 0, '品质公寓'),
(5, 1, '独立卫浴'), (6, 1, '带阳台'), (7, 1, '朝南'), (8, 1, '首次出租');

INSERT INTO facility_info (id, type, name, icon) VALUES
(1, 0, '健身房', 'icon-gym'), (2, 0, '停车场', 'icon-parking'), (3, 0, '快递柜', 'icon-express'), (4, 0, '24h安保', 'icon-shield'),
(5, 1, '空调', 'icon-ac'), (6, 1, '洗衣机', 'icon-washer'), (7, 1, '冰箱', 'icon-fridge'), (8, 1, '热水器', 'icon-heater'), (9, 1, '宽带', 'icon-wifi');

INSERT INTO attr_key (id, name) VALUES (1, '朝向'), (2, '楼层'), (3, '面积'), (4, '户型');

INSERT INTO attr_value (id, name, attr_key_id) VALUES
(1, '朝南', 1), (2, '朝北', 1), (3, '中楼层', 2), (4, '高楼层', 2),
(5, '35㎡', 3), (6, '45㎡', 3), (7, '一室一厅', 4), (8, '两室一厅', 4);

INSERT INTO fee_key (id, name) VALUES (1, '物业费'), (2, '网费'), (3, '取暖费');

INSERT INTO fee_value (id, name, amount, unit, fee_key_id) VALUES
(1, '200 元/月', 200.00, '月', 1), (2, '50 元/月', 50.00, '月', 2),
(3, '300 元/季', 300.00, '季', 3), (4, '免费', 0.00, '月', 2);

INSERT INTO payment_type (id, name, pay_in_advance, additional_info) VALUES
(1, '押一付一', 1, '月付压力小'), (2, '押一付三', 3, '最常见支付方式'),
(3, '半年付', 6, '半年一付享折扣'), (4, '年付', 12, '年付最优惠');

INSERT INTO lease_term (id, month_count, unit) VALUES (1, 1, '月'), (2, 3, '月'), (3, 6, '月'), (4, 12, '月');

INSERT INTO system_post (id, name, description) VALUES
(1, '公寓管家', '负责公寓日常运营与带看'), (2, '运营专员', '负责房源维护与活动运营'), (3, '系统管理员', '负责系统配置与员工管理');

-- 默认后台账号：admin / 123456
INSERT INTO system_user (id, username, password, name, type, phone, avatar_url, post_id, status) VALUES
(1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', '桑杰逊', 0, '13800000001', NULL, 3, 1),
(2, 'manager', 'e10adc3949ba59abbe56e057f20f883e', '王管家', 1, '13800000002', NULL, 1, 1);

INSERT INTO user_info (id, phone, password, nickname, status) VALUES
(1, '13800000000', 'demo', '小星', 1);

INSERT INTO view_appointment (id, user_id, name, phone, apartment_id, appointment_time, additional_info, appointment_status) VALUES
(1, 1, '小星', '13800000000', 1, '2026-12-12 10:30:00', '想看看 A-101 和 B-201', 0),
(2, 1, '小星', '13800000000', 2, '2026-12-10 15:00:00', '周末带朋友一起看', 1);

INSERT INTO lease_agreement (id, phone, name, identification_number, apartment_id, room_id, lease_start_date, lease_end_date,
                             lease_term_id, rent, deposit, payment_type_id, status, source_type, additional_info) VALUES
(1, '13800000000', '小星', '2102********1234', 1, 1, '2026-06-01', '2027-05-31', 4, 2600.00, 2600.00, 2, 1, 0, '年租，押一付三'),
(2, '13900000000', '李先生', '3101********5678', 5, 10, '2026-09-01', '2027-08-31', 4, 6800.00, 6800.00, 1, 0, 0, '待签约');

INSERT INTO browsing_history (id, user_id, room_id, browse_time) VALUES
(1, 1, 3, '2026-12-08 21:12:00'), (2, 1, 5, '2026-12-08 21:20:00');

INSERT INTO apartment_facility (apartment_id, facility_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (2, 1), (2, 3), (2, 4), (3, 3), (4, 2), (5, 1), (5, 4), (6, 3);

INSERT INTO apartment_label (apartment_id, label_id) VALUES
(1, 1), (1, 2), (1, 3), (2, 4), (2, 2), (3, 1), (4, 4), (5, 2), (5, 4), (6, 3);

INSERT INTO apartment_fee_value (apartment_id, fee_value_id) VALUES
(1, 1), (1, 2), (2, 1), (2, 4), (3, 2), (4, 1), (5, 1), (5, 2), (6, 2);

INSERT INTO room_facility (room_id, facility_id) VALUES
(1, 5), (1, 6), (1, 7), (1, 8), (1, 9), (2, 5), (2, 6), (2, 7), (2, 8), (2, 9),
(3, 5), (3, 7), (4, 5), (5, 5), (5, 6), (5, 7), (6, 5), (7, 5), (8, 5), (10, 5), (10, 6);

INSERT INTO room_label (room_id, label_id) VALUES
(1, 5), (1, 7), (2, 6), (3, 5), (3, 7), (5, 5), (6, 6), (7, 5), (10, 7), (10, 8);

INSERT INTO room_attr_value (room_id, attr_value_id) VALUES
(1, 1), (1, 3), (1, 5), (1, 7), (2, 1), (2, 4), (2, 6), (2, 7),
(3, 1), (3, 3), (3, 6), (3, 8), (5, 1), (5, 4), (5, 6), (5, 7),
(7, 2), (7, 3), (7, 5), (7, 7), (10, 1), (10, 4), (10, 6), (10, 8);

INSERT INTO room_lease_term (room_id, lease_term_id) VALUES
(1, 2), (1, 3), (1, 4), (2, 2), (2, 4), (3, 4), (5, 4), (5, 3), (7, 1), (7, 2), (10, 4);

INSERT INTO room_payment_type (room_id, payment_type_id) VALUES
(1, 1), (1, 2), (2, 2), (2, 3), (3, 2), (3, 3), (5, 2), (5, 4), (7, 1), (7, 2), (10, 2), (10, 4);

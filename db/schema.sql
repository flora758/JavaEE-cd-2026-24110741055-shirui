-- =========================================================
--  学生信息管理系统 数据库脚本（MySQL 5.7 / 8.0 通用）
--  执行方式：mysql -u root -p < schema.sql
--  或在 MySQL 客户端 / Navicat 中全选执行
-- =========================================================

CREATE DATABASE IF NOT EXISTS student_db
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE student_db;

-- ---------- 用户表 ----------
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id          BIGINT       PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    username    VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
    password    VARCHAR(64)  NOT NULL COMMENT '密码（MD5）',
    real_name   VARCHAR(50)  COMMENT '真实姓名',
    role        VARCHAR(10)  NOT NULL DEFAULT 'user' COMMENT '角色：admin/user',
    status      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1 正常 / 0 禁用',
    create_time TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '系统用户表';

-- ---------- 学生表 ----------
DROP TABLE IF EXISTS t_student;
CREATE TABLE t_student (
    id          BIGINT       PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    stu_no      VARCHAR(20)  NOT NULL UNIQUE COMMENT '学号',
    name        VARCHAR(50)  NOT NULL COMMENT '姓名',
    gender      VARCHAR(4)   NOT NULL DEFAULT '男' COMMENT '性别',
    age         INT          COMMENT '年龄',
    class_name  VARCHAR(50)  NOT NULL COMMENT '班级',
    major       VARCHAR(50)  COMMENT '专业',
    phone       VARCHAR(20)  COMMENT '联系电话',
    email       VARCHAR(100) COMMENT '邮箱',
    address     VARCHAR(200) COMMENT '家庭住址',
    chinese     DOUBLE       NOT NULL DEFAULT 0 COMMENT '语文成绩',
    math        DOUBLE       NOT NULL DEFAULT 0 COMMENT '数学成绩',
    english     DOUBLE       NOT NULL DEFAULT 0 COMMENT '英语成绩',
    create_time TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    KEY idx_class (class_name),
    KEY idx_name (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学生信息表';

-- ---------- 初始化账号（密码为 MD5 十六进制值，与 Java 端 MD5Util.md5() 一致） ----------
-- admin123 -> 0192023a7bbd73250516f069df18b500
-- 123456   -> e10adc3949ba59abbe56e057f20f883e
INSERT INTO t_user (username, password, real_name, role, status) VALUES
    ('admin', '0192023a7bbd73250516f069df18b500', '系统管理员', 'admin', 1),
    ('user',  'e10adc3949ba59abbe56e057f20f883e', '张同学',     'user',  1);

-- ---------- 示例学生数据（可直接用于演示统计效果） ----------
INSERT INTO t_student (stu_no, name, gender, age, class_name, major, phone, email, address, chinese, math, english) VALUES
    ('2023001', '张伟',   '男', 20, '计算机1班',   '计算机科学与技术', '13800000001', 'zhangwei@stu.edu.cn',   '北京市海淀区',   92, 88, 85),
    ('2023002', '李娜',   '女', 19, '计算机1班',   '计算机科学与技术', '13800000002', 'lina@stu.edu.cn',       '上海市浦东新区', 78, 82, 90),
    ('2023003', '王强',   '男', 21, '计算机1班',   '计算机科学与技术', '13800000003', 'wangqiang@stu.edu.cn',  '广东省深圳市',   65, 70, 58),
    ('2023004', '刘洋',   '男', 20, '计算机1班',   '计算机科学与技术', '13800000004', 'liuyang@stu.edu.cn',    '浙江省杭州市',   88, 95, 91),
    ('2023005', '陈静',   '女', 19, '计算机1班',   '计算机科学与技术', '13800000005', 'chenjing@stu.edu.cn',   '江苏省南京市',   55, 62, 70),
    ('2023006', '赵敏',   '女', 20, '计算机2班',   '计算机科学与技术', '13800000006', 'zhaomin@stu.edu.cn',    '四川省成都市',   80, 76, 83),
    ('2023007', '孙浩',   '男', 21, '计算机2班',   '计算机科学与技术', '13800000007', 'sunhao@stu.edu.cn',     '湖北省武汉市',   72, 85, 79),
    ('2023008', '周琳',   '女', 19, '计算机2班',   '计算机科学与技术', '13800000008', 'zhoulin@stu.edu.cn',    '湖南省长沙市',   95, 92, 96),
    ('2023009', '吴磊',   '男', 22, '计算机2班',   '计算机科学与技术', '13800000009', 'wulei@stu.edu.cn',      '陕西省西安市',   48, 55, 60),
    ('2023010', '郑爽',   '女', 20, '计算机2班',   '计算机科学与技术', '13800000010', 'zhengshuang@stu.edu.cn','山东省青岛市',   68, 74, 71),
    ('2023011', '冯杰',   '男', 20, '软件工程1班', '软件工程',         '13800000011', 'fengjie@stu.edu.cn',    '福建省厦门市',   85, 90, 87),
    ('2023012', '许晴',   '女', 19, '软件工程1班', '软件工程',         '13800000012', 'xuqing@stu.edu.cn',     '天津市和平区',   90, 86, 93),
    ('2023013', '何军',   '男', 21, '软件工程1班', '软件工程',         '13800000013', 'hejun@stu.edu.cn',      '重庆市渝中区',   60, 66, 59),
    ('2023014', '吕萌',   '女', 20, '软件工程1班', '软件工程',         '13800000014', 'lvmeng@stu.edu.cn',     '辽宁省大连市',   77, 81, 84),
    ('2023015', '施洋',   '男', 22, '软件工程1班', '软件工程',         '13800000015', 'shiyang@stu.edu.cn',    '安徽省合肥市',   52, 49, 58),
    ('2023016', '苏航',   '男', 20, '软件工程2班', '软件工程',         '13800000016', 'suhang@stu.edu.cn',     '河南省郑州市',   83, 79, 88),
    ('2023017', '范婷',   '女', 19, '软件工程2班', '软件工程',         '13800000017', 'fanting@stu.edu.cn',    '河北省石家庄市', 91, 94, 89),
    ('2023018', '曹宇',   '男', 21, '软件工程2班', '软件工程',         '13800000018', 'caoyu@stu.edu.cn',      '云南省昆明市',   70, 68, 75),
    ('2023019', '袁莉',   '女', 20, '网络工程1班', '网络工程',         '13800000019', 'yuanli@stu.edu.cn',     '贵州省贵阳市',   86, 90, 82),
    ('2023020', '邓超',   '男', 20, '网络工程1班', '网络工程',         '13800000020', 'dengchao@stu.edu.cn',   '黑龙江省哈尔滨市',74, 71, 69),
    ('2023021', '杜若',   '女', 19, '网络工程1班', '网络工程',         '13800000021', 'duruo@stu.edu.cn',      '吉林省长春市',   97, 93, 95),
    ('2023022', '傅明',   '男', 22, '网络工程1班', '网络工程',         '13800000022', 'fuming@stu.edu.cn',     '山西省太原市',   45, 52, 50),
    ('2023023', '贾玲',   '女', 20, '网络工程1班', '网络工程',         '13800000023', 'jialing@stu.edu.cn',    '江西省南昌市',   63, 67, 72),
    ('2023024', '卢俊',   '男', 21, '网络工程2班', '网络工程',         '13800000024', 'lujun@stu.edu.cn',      '甘肃省兰州市',   81, 78, 80),
    ('2023025', '蔡敏',   '女', 19, '网络工程2班', '网络工程',         '13800000025', 'caimin@stu.edu.cn',     '海南省海口市',   89, 85, 91),
    ('2023026', '潘峰',   '男', 20, '网络工程2班', '网络工程',         '13800000026', 'panfeng@stu.edu.cn',    '内蒙古呼和浩特市',58, 61, 64);

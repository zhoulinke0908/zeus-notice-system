-- =============================================
-- 宙斯平台 系统通知模块 建表脚本
-- 数据库: MySQL 5.7+/8.0
-- =============================================

-- ----------------------------
-- 1. 通知公告表
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice` (
  `notice_id`    BIGINT       NOT NULL AUTO_INCREMENT COMMENT '通知ID',
  `notice_title` VARCHAR(255) NOT NULL                COMMENT '通知标题',
  `notice_type`  CHAR(1)      NOT NULL DEFAULT '1'    COMMENT '通知类型(1=通知 2=公告)',
  `priority`     CHAR(1)      NOT NULL DEFAULT '0'    COMMENT '优先级(0=普通 1=重要 2=紧急)',
  `target_type`  CHAR(1)      NOT NULL DEFAULT '0'    COMMENT '接收对象(0=全体 1=VIP 2=新用户)',
  `status`       CHAR(1)      NOT NULL DEFAULT '1'    COMMENT '发布状态(0=关闭 1=正常)',
  `content`      LONGTEXT                              COMMENT '通知内容(富文本HTML)',
  `create_by`    VARCHAR(64)  DEFAULT ''               COMMENT '创建者',
  `create_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by`    VARCHAR(64)  DEFAULT ''               COMMENT '更新者',
  `update_time`  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remark`       VARCHAR(500) DEFAULT ''               COMMENT '备注',
  PRIMARY KEY (`notice_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知公告表';

-- ----------------------------
-- 2. 通知阅读记录表
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice_read`;
CREATE TABLE `sys_notice_read` (
  `id`         BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
  `notice_id`  BIGINT      NOT NULL                COMMENT '通知ID',
  `user_id`    BIGINT      NOT NULL                COMMENT '用户ID',
  `user_name`  VARCHAR(64) DEFAULT ''              COMMENT '用户姓名',
  `dept_name`  VARCHAR(64) DEFAULT ''              COMMENT '部门名称',
  `read_time`  DATETIME    DEFAULT CURRENT_TIMESTAMP COMMENT '阅读时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_notice_user` (`notice_id`, `user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知阅读记录表';

-- ----------------------------
-- 3. 用户表(简化版，实际项目复用 sys_user)
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_simple`;
CREATE TABLE `sys_user_simple` (
  `user_id`   BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `user_name` VARCHAR(64)  NOT NULL                COMMENT '姓名',
  `dept_name` VARCHAR(64)  DEFAULT ''              COMMENT '部门',
  `avatar`    VARCHAR(255) DEFAULT ''              COMMENT '头像(姓氏首字母)',
  `phone`     VARCHAR(20)  DEFAULT ''              COMMENT '手机号',
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表(简化)';

-- ----------------------------
-- 初始化用户数据
-- ----------------------------
INSERT INTO `sys_user_simple` (`user_name`, `dept_name`, `avatar`, `phone`) VALUES
('周林科', '业务部', '周', '138****0001'),
('王小明', '技术部', '王', '138****0002'),
('李芳',   '产品部', '李', '138****0003'),
('张伟',   '运营部', '张', '138****0004'),
('陈静',   '客服部', '陈', '138****0005'),
('刘洋',   '风控部', '刘', '138****0006'),
('赵敏',   '财务部', '赵', '138****0007'),
('孙强',   '市场部', '孙', '138****0008');

-- ----------------------------
-- 初始化通知数据
-- ----------------------------
INSERT INTO `sys_notice` (`notice_title`, `notice_type`, `priority`, `target_type`, `status`, `content`, `create_by`) VALUES
('系统升级维护通知', '1', '2', '0', '1',
 '<p>尊敬的用户：</p><p>系统将于 <b>2026年7月25日 02:00 - 06:00</b> 进行升级维护，期间部分功能可能无法正常使用，请提前做好安排。</p><ul><li>维护期间无法登录</li><li>持仓数据不会受影响</li><li>如有疑问请联系客服</li></ul><p>给您带来的不便敬请谅解！</p>',
 'admin'),
('新版行情数据上线公告', '2', '1', '0', '1',
 '<p>全新行情数据服务已上线！本次升级带来：</p><ol><li>实时推送延迟降低至 <b>50ms</b> 以内</li><li>新增 Level-2 行情数据</li><li>支持自定义指标订阅</li></ol><p>欢迎体验，如有问题请反馈。</p>',
 '系统'),
('账户安全提醒：检测到新设备登录', '1', '2', '0', '1',
 '<p>您的账户于 <b>2026-07-19 14:23</b> 在新设备（Windows · 深圳）登录。</p><p>如非本人操作，请立即修改密码并联系客服。</p>',
 '安全中心'),
('夏季交易时间调整通知', '1', '0', '0', '1',
 '<p>自2026年8月1日起，交易时间调整为：</p><ul><li>上午：09:00 - 11:30</li><li>下午：13:30 - 15:00</li></ul><p>请合理安排交易时间。</p>',
 '运营部'),
('VIP会员专属权益升级公告', '2', '1', '1', '1',
 '<p>VIP会员权益全新升级：</p><ol><li>专属客服通道 7×24 小时响应</li><li>高级研报免费查看</li><li>交易手续费率优惠至万分之2</li></ol><p>感谢您的支持！</p>',
 '会员中心'),
('隐私政策更新通知', '1', '0', '0', '0',
 '<p>我们已更新《隐私政策》，主要变更包括数据收集范围说明与用户权利条款完善。详情请查看完整政策文档。</p>',
 '法务部');

-- ----------------------------
-- 初始化阅读记录(模拟已读数据)
-- ----------------------------
INSERT INTO `sys_notice_read` (`notice_id`, `user_id`, `user_name`, `dept_name`) VALUES
(1, 1, '周林科', '业务部'), (1, 2, '王小明', '技术部'), (1, 3, '李芳', '产品部'), (1, 4, '张伟', '运营部'), (1, 6, '刘洋', '风控部'),
(2, 1, '周林科', '业务部'), (2, 3, '李芳', '产品部'), (2, 5, '陈静', '客服部'), (2, 7, '赵敏', '财务部'),
(3, 2, '王小明', '技术部'),
(4, 1, '周林科', '业务部'), (4, 2, '王小明', '技术部'), (4, 3, '李芳', '产品部'), (4, 4, '张伟', '运营部'), (4, 5, '陈静', '客服部'), (4, 6, '刘洋', '风控部'), (4, 7, '赵敏', '财务部'), (4, 8, '孙强', '市场部'),
(5, 1, '周林科', '业务部'), (5, 3, '李芳', '产品部'), (5, 5, '陈静', '客服部'),
(6, 1, '周林科', '业务部'), (6, 2, '王小明', '技术部'), (6, 4, '张伟', '运营部'), (6, 6, '刘洋', '风控部'), (6, 8, '孙强', '市场部');

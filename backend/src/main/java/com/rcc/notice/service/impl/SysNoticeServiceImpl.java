package com.rcc.notice.service.impl;

import com.rcc.notice.common.PageResult;
import com.rcc.notice.entity.SysNotice;
import com.rcc.notice.entity.SysNoticeRead;
import com.rcc.notice.mapper.SysNoticeMapper;
import com.rcc.notice.mapper.SysNoticeReadMapper;
import com.rcc.notice.service.SysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class SysNoticeServiceImpl implements SysNoticeService {

    @Autowired
    private SysNoticeMapper noticeMapper;

    @Autowired
    private SysNoticeReadMapper noticeReadMapper;

    /* ===== PC后台 ===== */

    @Override
    @Transactional(readOnly = true)
    public PageResult selectNoticeList(String title, String noticeType, String status,
                                        int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<SysNotice> rows = noticeMapper.selectNoticeList(title, noticeType, status, offset, pageSize);
        long total = noticeMapper.selectNoticeCount(title, noticeType, status);
        return new PageResult(rows, total);
    }

    @Override
    @Transactional(readOnly = true)
    public SysNotice selectNoticeById(Long noticeId) {
        return noticeMapper.selectNoticeById(noticeId);
    }

    @Override
    @Transactional
    public int insertNotice(SysNotice notice) {
        return noticeMapper.insertNotice(notice);
    }

    @Override
    @Transactional
    public int updateNotice(SysNotice notice) {
        return noticeMapper.updateNotice(notice);
    }

    @Override
    @Transactional
    public int deleteNoticeByIds(Long[] noticeIds) {
        return noticeMapper.deleteNoticeByIds(noticeIds);
    }

    @Override
    @Transactional
    public int updateNoticeStatus(Long noticeId, String status) {
        return noticeMapper.updateNoticeStatus(noticeId, status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SysNoticeRead> selectReadersByNoticeId(Long noticeId) {
        return noticeReadMapper.selectReadersByNoticeId(noticeId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Map<String, Object>> selectUnreadByNoticeId(Long noticeId) {
        return noticeReadMapper.selectUnreadByNoticeId(noticeId);
    }

    /* ===== H5移动端 ===== */

    @Override
    @Transactional(readOnly = true)
    public PageResult selectAppNoticeList(String filter, int pageNum, int pageSize, Long userId) {
        int offset = (pageNum - 1) * pageSize;
        List<SysNotice> rows = noticeMapper.selectAppNoticeList(filter, userId, offset, pageSize);
        long total = noticeMapper.selectAppNoticeCount(filter, userId);
        return new PageResult(rows, total);
    }

    @Override
    @Transactional
    public SysNotice selectAppNoticeDetail(Long noticeId, Long userId) {
        SysNotice notice = noticeMapper.selectNoticeById(noticeId);
        if (notice == null) {
            return null;
        }
        // 自动插入阅读记录（已读则跳过）
        if (noticeReadMapper.checkExists(noticeId, userId) == 0) {
            SysNoticeRead read = new SysNoticeRead();
            read.setNoticeId(noticeId);
            read.setUserId(userId);
            read.setUserName("模拟用户");
            read.setDeptName("测试部门");
            noticeReadMapper.insertRead(read);
        }
        notice.setRead(true);
        return notice;
    }

    @Override
    @Transactional(readOnly = true)
    public long countUnread(Long userId) {
        return noticeReadMapper.countUnread(userId);
    }

    @Override
    @Transactional
    public void markRead(Long noticeId, Long userId) {
        if (noticeReadMapper.checkExists(noticeId, userId) == 0) {
            SysNoticeRead read = new SysNoticeRead();
            read.setNoticeId(noticeId);
            read.setUserId(userId);
            read.setUserName("模拟用户");
            read.setDeptName("测试部门");
            noticeReadMapper.insertRead(read);
        }
    }

    @Override
    @Transactional
    public void markAllRead(Long userId) {
        noticeReadMapper.insertReadAll(userId);
    }
}

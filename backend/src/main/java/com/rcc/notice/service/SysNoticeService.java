package com.rcc.notice.service;

import com.rcc.notice.common.PageResult;
import com.rcc.notice.entity.SysNotice;
import com.rcc.notice.entity.SysNoticeRead;

import java.util.List;
import java.util.Map;

public interface SysNoticeService {

    /* ===== PC后台 ===== */

    PageResult selectNoticeList(String title, String noticeType, String status, int pageNum, int pageSize);

    SysNotice selectNoticeById(Long noticeId);

    int insertNotice(SysNotice notice);

    int updateNotice(SysNotice notice);

    int deleteNoticeByIds(Long[] noticeIds);

    int updateNoticeStatus(Long noticeId, String status);

    List<SysNoticeRead> selectReadersByNoticeId(Long noticeId);

    List<Map<String, Object>> selectUnreadByNoticeId(Long noticeId);

    /* ===== H5移动端 ===== */

    PageResult selectAppNoticeList(String filter, int pageNum, int pageSize, Long userId);

    SysNotice selectAppNoticeDetail(Long noticeId, Long userId);

    long countUnread(Long userId);

    void markRead(Long noticeId, Long userId);

    void markAllRead(Long userId);
}

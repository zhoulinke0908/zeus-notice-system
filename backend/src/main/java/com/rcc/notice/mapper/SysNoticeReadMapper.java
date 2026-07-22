package com.rcc.notice.mapper;

import com.rcc.notice.entity.SysNoticeRead;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysNoticeReadMapper {

    int insertRead(SysNoticeRead read);

    int checkExists(@Param("noticeId") Long noticeId, @Param("userId") Long userId);

    List<SysNoticeRead> selectReadersByNoticeId(@Param("noticeId") Long noticeId);

    /** 未读名单：在sys_user_simple但不在sys_notice_read中 */
    List<Map<String, Object>> selectUnreadByNoticeId(@Param("noticeId") Long noticeId);

    /** 当前用户未读通知数（status=1 且 未读） */
    long countUnread(@Param("userId") Long userId);

    /** 全部标记已读：将用户未读的所有status=1通知批量插入阅读记录 */
    int insertReadAll(@Param("userId") Long userId);
}

package com.rcc.notice.mapper;

import com.rcc.notice.entity.SysNotice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysNoticeMapper {

    List<SysNotice> selectNoticeList(@Param("title") String title,
                                     @Param("noticeType") String noticeType,
                                     @Param("status") String status,
                                     @Param("offset") int offset,
                                     @Param("limit") int limit);

    long selectNoticeCount(@Param("title") String title,
                           @Param("noticeType") String noticeType,
                           @Param("status") String status);

    SysNotice selectNoticeById(@Param("noticeId") Long noticeId);

    int insertNotice(SysNotice notice);

    int updateNotice(SysNotice notice);

    int deleteNoticeByIds(@Param("noticeIds") Long[] noticeIds);

    int updateNoticeStatus(@Param("noticeId") Long noticeId,
                           @Param("status") String status);

    /** App列表：只查status=1的，关联阅读状态 */
    List<SysNotice> selectAppNoticeList(@Param("filter") String filter,
                                        @Param("userId") Long userId,
                                        @Param("offset") int offset,
                                        @Param("limit") int limit);

    long selectAppNoticeCount(@Param("filter") String filter,
                              @Param("userId") Long userId);
}

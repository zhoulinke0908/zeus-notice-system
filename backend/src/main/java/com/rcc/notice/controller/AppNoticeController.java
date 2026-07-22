package com.rcc.notice.controller;

import com.rcc.notice.common.BaseController;
import com.rcc.notice.common.R;
import com.rcc.notice.entity.SysNotice;
import com.rcc.notice.service.SysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/app/notice")
public class AppNoticeController extends BaseController {

    @Autowired
    private SysNoticeService noticeService;

    /** H5通知列表 */
    @GetMapping("/list")
    public R list(@RequestParam(defaultValue = "all") String filter,
                  @RequestParam(defaultValue = "1") int pageNum,
                  @RequestParam(defaultValue = "10") int pageSize) {
        Long userId = getUserId();
        return R.ok(noticeService.selectAppNoticeList(filter, pageNum, pageSize, userId));
    }

    /** H5通知详情（自动标记已读） */
    @GetMapping("/{noticeId}")
    public R getInfo(@PathVariable Long noticeId) {
        Long userId = getUserId();
        SysNotice notice = noticeService.selectAppNoticeDetail(noticeId, userId);
        return notice != null ? R.ok(notice) : R.fail("通知不存在");
    }

    /** 未读数量 */
    @GetMapping("/unread/count")
    public R unreadCount() {
        return R.ok(noticeService.countUnread(getUserId()));
    }

    /** 标记已读 */
    @PutMapping("/read/{noticeId}")
    public R markRead(@PathVariable Long noticeId) {
        noticeService.markRead(noticeId, getUserId());
        return R.ok();
    }

    /** 全部已读 */
    @PutMapping("/read-all")
    public R markAllRead() {
        noticeService.markAllRead(getUserId());
        return R.ok();
    }
}

package com.rcc.notice.controller;

import com.rcc.notice.common.BaseController;
import com.rcc.notice.common.R;
import com.rcc.notice.entity.SysNotice;
import com.rcc.notice.service.SysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/system/notice")
public class SysNoticeController extends BaseController {

    @Autowired
    private SysNoticeService noticeService;

    /** 通知列表（分页） */
    @GetMapping("/list")
    public R list(@RequestParam(required = false) String title,
                  @RequestParam(required = false) String noticeType,
                  @RequestParam(required = false) String status,
                  @RequestParam(defaultValue = "1") int pageNum,
                  @RequestParam(defaultValue = "10") int pageSize) {
        return R.ok(noticeService.selectNoticeList(title, noticeType, status, pageNum, pageSize));
    }

    /** 通知详情 */
    @GetMapping("/{noticeId}")
    public R getInfo(@PathVariable Long noticeId) {
        SysNotice notice = noticeService.selectNoticeById(noticeId);
        return notice != null ? R.ok(notice) : R.fail("通知不存在");
    }

    /** 新增通知 */
    @PostMapping
    public R add(@RequestBody SysNotice notice) {
        notice.setCreateBy("admin");
        return noticeService.insertNotice(notice) > 0 ? R.ok() : R.fail("新增失败");
    }

    /** 修改通知 */
    @PutMapping
    public R edit(@RequestBody SysNotice notice) {
        notice.setUpdateBy("admin");
        return noticeService.updateNotice(notice) > 0 ? R.ok() : R.fail("修改失败");
    }

    /** 删除通知（逗号分隔多ID） */
    @DeleteMapping("/{noticeIds}")
    public R remove(@PathVariable String noticeIds) {
        String[] arr = noticeIds.split(",");
        Long[] ids = new Long[arr.length];
        for (int i = 0; i < arr.length; i++) {
            ids[i] = Long.valueOf(arr[i].trim());
        }
        return noticeService.deleteNoticeByIds(ids) > 0 ? R.ok() : R.fail("删除失败");
    }

    /** 切换发布状态 */
    @PutMapping("/status/{noticeId}/{status}")
    public R changeStatus(@PathVariable Long noticeId, @PathVariable String status) {
        return noticeService.updateNoticeStatus(noticeId, status) > 0 ? R.ok() : R.fail("操作失败");
    }

    /** 已读名单 */
    @GetMapping("/readers/{noticeId}")
    public R readers(@PathVariable Long noticeId) {
        return R.ok(noticeService.selectReadersByNoticeId(noticeId));
    }

    /** 未读名单 */
    @GetMapping("/unread/{noticeId}")
    public R unread(@PathVariable Long noticeId) {
        return R.ok(noticeService.selectUnreadByNoticeId(noticeId));
    }
}

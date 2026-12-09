package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.BrowsingHistory;
import com.shangting.lease.web.mapper.BrowsingHistoryMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BrowsingHistoryService extends ServiceImpl<BrowsingHistoryMapper, BrowsingHistory> {

    public void record(Long userId, Long roomId) {
        BrowsingHistory history = getOne(new LambdaQueryWrapper<BrowsingHistory>()
                .eq(BrowsingHistory::getUserId, userId)
                .eq(BrowsingHistory::getRoomId, roomId));
        if (history == null) {
            history = new BrowsingHistory();
            history.setUserId(userId);
            history.setRoomId(roomId);
            history.setBrowseTime(LocalDateTime.now());
            save(history);
        } else {
            history.setBrowseTime(LocalDateTime.now());
            updateById(history);
        }
    }

    public List<BrowsingHistory> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<BrowsingHistory>()
                .eq(BrowsingHistory::getUserId, userId)
                .orderByDesc(BrowsingHistory::getBrowseTime)
                .last("limit 20"));
    }
}

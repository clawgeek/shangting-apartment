package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.LabelInfo;
import com.shangting.lease.web.mapper.LabelInfoMapper;
import org.springframework.stereotype.Service;

@Service
public class LabelService extends ServiceImpl<LabelInfoMapper, LabelInfo> {
}

package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.LeaseTerm;
import com.shangting.lease.web.mapper.LeaseTermMapper;
import org.springframework.stereotype.Service;

@Service
public class LeaseTermService extends ServiceImpl<LeaseTermMapper, LeaseTerm> {
}

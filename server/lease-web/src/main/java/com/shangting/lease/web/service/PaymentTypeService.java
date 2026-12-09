package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.PaymentType;
import com.shangting.lease.web.mapper.PaymentTypeMapper;
import org.springframework.stereotype.Service;

@Service
public class PaymentTypeService extends ServiceImpl<PaymentTypeMapper, PaymentType> {
}

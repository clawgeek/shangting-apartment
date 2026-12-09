package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.SystemPost;
import com.shangting.lease.web.mapper.SystemPostMapper;
import org.springframework.stereotype.Service;

@Service
public class PostService extends ServiceImpl<SystemPostMapper, SystemPost> {
}

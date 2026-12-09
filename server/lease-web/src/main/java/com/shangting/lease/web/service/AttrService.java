package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.AttrKey;
import com.shangting.lease.model.entity.AttrValue;
import com.shangting.lease.web.mapper.AttrKeyMapper;
import com.shangting.lease.web.mapper.AttrValueMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AttrService extends ServiceImpl<AttrKeyMapper, AttrKey> {

    private final AttrValueMapper attrValueMapper;

    public AttrService(AttrValueMapper attrValueMapper) {
        this.attrValueMapper = attrValueMapper;
    }

    public List<AttrKey> keyList() {
        return list(new LambdaQueryWrapper<AttrKey>().orderByAsc(AttrKey::getId));
    }

    @Transactional
    public void removeKey(Long keyId) {
        removeById(keyId);
        attrValueMapper.delete(new LambdaQueryWrapper<AttrValue>().eq(AttrValue::getAttrKeyId, keyId));
    }

    public List<AttrValue> valueList(Long keyId) {
        return attrValueMapper.selectList(new LambdaQueryWrapper<AttrValue>()
                .eq(keyId != null, AttrValue::getAttrKeyId, keyId)
                .orderByAsc(AttrValue::getId));
    }

    public void saveOrUpdateValue(AttrValue attrValue) {
        if (attrValue.getId() == null) {
            attrValueMapper.insert(attrValue);
        } else {
            attrValueMapper.updateById(attrValue);
        }
    }

    public void removeValue(Long valueId) {
        attrValueMapper.deleteById(valueId);
    }
}

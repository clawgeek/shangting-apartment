package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.model.entity.FeeKey;
import com.shangting.lease.model.entity.FeeValue;
import com.shangting.lease.web.mapper.FeeKeyMapper;
import com.shangting.lease.web.mapper.FeeValueMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FeeService extends ServiceImpl<FeeKeyMapper, FeeKey> {

    private final FeeValueMapper feeValueMapper;

    public FeeService(FeeValueMapper feeValueMapper) {
        this.feeValueMapper = feeValueMapper;
    }

    public List<FeeKey> keyList() {
        return list(new LambdaQueryWrapper<FeeKey>().orderByAsc(FeeKey::getId));
    }

    @Transactional
    public void removeKey(Long keyId) {
        removeById(keyId);
        feeValueMapper.delete(new LambdaQueryWrapper<FeeValue>().eq(FeeValue::getFeeKeyId, keyId));
    }

    public List<FeeValue> valueList(Long keyId) {
        return feeValueMapper.selectList(new LambdaQueryWrapper<FeeValue>()
                .eq(keyId != null, FeeValue::getFeeKeyId, keyId)
                .orderByAsc(FeeValue::getId));
    }

    public void saveOrUpdateValue(FeeValue feeValue) {
        if (feeValue.getId() == null) {
            feeValueMapper.insert(feeValue);
        } else {
            feeValueMapper.updateById(feeValue);
        }
    }

    public void removeValue(Long valueId) {
        feeValueMapper.deleteById(valueId);
    }
}

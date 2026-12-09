package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.common.exception.LeaseException;
import com.shangting.lease.model.entity.LeaseAgreement;
import com.shangting.lease.model.enums.LeaseSourceType;
import com.shangting.lease.model.enums.LeaseStatus;
import com.shangting.lease.model.vo.AgreementVo;
import com.shangting.lease.web.mapper.ApartmentInfoMapper;
import com.shangting.lease.web.mapper.LeaseAgreementMapper;
import com.shangting.lease.web.mapper.LeaseTermMapper;
import com.shangting.lease.web.mapper.PaymentTypeMapper;
import com.shangting.lease.web.mapper.RoomInfoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AgreementService extends ServiceImpl<LeaseAgreementMapper, LeaseAgreement> {

    private final ApartmentInfoMapper apartmentInfoMapper;
    private final RoomInfoMapper roomInfoMapper;
    private final PaymentTypeMapper paymentTypeMapper;
    private final LeaseTermMapper leaseTermMapper;

    public AgreementService(ApartmentInfoMapper apartmentInfoMapper,
                            RoomInfoMapper roomInfoMapper,
                            PaymentTypeMapper paymentTypeMapper,
                            LeaseTermMapper leaseTermMapper) {
        this.apartmentInfoMapper = apartmentInfoMapper;
        this.roomInfoMapper = roomInfoMapper;
        this.paymentTypeMapper = paymentTypeMapper;
        this.leaseTermMapper = leaseTermMapper;
    }

    public Page<AgreementVo> pageQuery(LeaseStatus status, String phone, Integer pageNum, Integer pageSize) {
        Page<LeaseAgreement> source = page(new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize),
                new LambdaQueryWrapper<LeaseAgreement>()
                        .eq(status != null, LeaseAgreement::getStatus, status)
                        .like(StringUtils.hasText(phone), LeaseAgreement::getPhone, phone)
                        .orderByDesc(LeaseAgreement::getId));
        List<AgreementVo> records = source.getRecords().stream().map(this::toVo).collect(Collectors.toList());
        Page<AgreementVo> result = new Page<>(source.getCurrent(), source.getSize(), source.getTotal());
        result.setRecords(records);
        return result;
    }

    public AgreementVo getVoById(Long id) {
        LeaseAgreement agreement = getById(id);
        if (agreement == null) {
            throw new LeaseException("租约不存在");
        }
        return toVo(agreement);
    }

    private AgreementVo toVo(LeaseAgreement agreement) {
        AgreementVo vo = new AgreementVo();
        BeanUtils.copyProperties(agreement, vo);
        vo.setApartmentInfo(apartmentInfoMapper.selectById(agreement.getApartmentId()));
        vo.setRoomInfo(roomInfoMapper.selectById(agreement.getRoomId()));
        vo.setPaymentType(paymentTypeMapper.selectById(agreement.getPaymentTypeId()));
        vo.setLeaseTerm(leaseTermMapper.selectById(agreement.getLeaseTermId()));
        return vo;
    }

    @Transactional
    public void saveAgreement(LeaseAgreement agreement) {
        if (agreement.getApartmentId() == null || agreement.getRoomId() == null) {
            throw new LeaseException("请选择签约公寓与房间");
        }
        if (agreement.getStatus() == null) {
            agreement.setStatus(LeaseStatus.WAIT_SIGN);
        }
        if (agreement.getSourceType() == null) {
            agreement.setSourceType(LeaseSourceType.NEW);
        }
        saveOrUpdate(agreement);
    }

    public void updateStatus(Long id, LeaseStatus status) {
        LeaseAgreement agreement = getById(id);
        if (agreement == null) {
            throw new LeaseException("租约不存在");
        }
        agreement.setStatus(status);
        updateById(agreement);
    }

    public List<AgreementVo> listByPhone(String phone) {
        return list(new LambdaQueryWrapper<LeaseAgreement>()
                .eq(LeaseAgreement::getPhone, phone)
                .orderByDesc(LeaseAgreement::getId))
                .stream().map(this::toVo).collect(Collectors.toList());
    }
}

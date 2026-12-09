package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.common.exception.LeaseException;
import com.shangting.lease.model.entity.ApartmentInfo;
import com.shangting.lease.model.entity.ViewAppointment;
import com.shangting.lease.model.enums.AppointmentStatus;
import com.shangting.lease.model.enums.ReleaseStatus;
import com.shangting.lease.model.vo.AppointmentVo;
import com.shangting.lease.web.mapper.ApartmentInfoMapper;
import com.shangting.lease.web.mapper.ViewAppointmentMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService extends ServiceImpl<ViewAppointmentMapper, ViewAppointment> {

    private final ApartmentInfoMapper apartmentInfoMapper;

    public AppointmentService(ApartmentInfoMapper apartmentInfoMapper) {
        this.apartmentInfoMapper = apartmentInfoMapper;
    }

    public Page<AppointmentVo> pageQuery(AppointmentStatus status, String name,
                                         Integer pageNum, Integer pageSize) {
        Page<ViewAppointment> source = page(new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize),
                new LambdaQueryWrapper<ViewAppointment>()
                        .eq(status != null, ViewAppointment::getAppointmentStatus, status)
                        .like(StringUtils.hasText(name), ViewAppointment::getName, name)
                        .orderByDesc(ViewAppointment::getId));
        List<AppointmentVo> records = source.getRecords().stream().map(this::toVo).collect(Collectors.toList());
        Page<AppointmentVo> result = new Page<>(source.getCurrent(), source.getSize(), source.getTotal());
        result.setRecords(records);
        return result;
    }

    public AppointmentVo getVoById(Long id) {
        ViewAppointment appointment = getById(id);
        if (appointment == null) {
            throw new LeaseException("预约记录不存在");
        }
        return toVo(appointment);
    }

    private AppointmentVo toVo(ViewAppointment appointment) {
        AppointmentVo vo = new AppointmentVo();
        BeanUtils.copyProperties(appointment, vo);
        vo.setApartmentInfo(apartmentInfoMapper.selectById(appointment.getApartmentId()));
        return vo;
    }

    public void submit(ViewAppointment appointment, Long userId) {
        if (appointment.getApartmentId() == null) {
            throw new LeaseException("请选择预约公寓");
        }
        ApartmentInfo apartment = apartmentInfoMapper.selectById(appointment.getApartmentId());
        if (apartment == null || apartment.getIsRelease() != ReleaseStatus.RELEASED) {
            throw new LeaseException("该公寓暂不可预约");
        }
        if (StringUtils.hasText(appointment.getPhone()) && !"".equals(appointment.getPhone())) {
            // 校验预约手机号
            if (!appointment.getPhone().matches("^1[3-9]\\d{9}$")) {
                throw new LeaseException("请输入正确的手机号码");
            }
        }
        appointment.setId(null);
        appointment.setUserId(userId);
        appointment.setAppointmentStatus(AppointmentStatus.WAITING);
        save(appointment);
    }

    public void updateStatus(Long id, AppointmentStatus status) {
        ViewAppointment appointment = getById(id);
        if (appointment == null) {
            throw new LeaseException("预约记录不存在");
        }
        appointment.setAppointmentStatus(status);
        updateById(appointment);
    }

    public List<AppointmentVo> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<ViewAppointment>()
                .eq(ViewAppointment::getUserId, userId)
                .orderByDesc(ViewAppointment::getId))
                .stream().map(this::toVo).collect(Collectors.toList());
    }

    public void cancel(Long id, Long userId) {
        ViewAppointment appointment = getById(id);
        if (appointment == null || !appointment.getUserId().equals(userId)) {
            throw new LeaseException("预约记录不存在");
        }
        if (appointment.getAppointmentStatus() == AppointmentStatus.FINISHED) {
            throw new LeaseException("已完成的预约无法取消");
        }
        appointment.setAppointmentStatus(AppointmentStatus.CANCELED);
        updateById(appointment);
    }
}

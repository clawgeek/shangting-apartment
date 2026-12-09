package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.common.exception.LeaseException;
import com.shangting.lease.model.entity.*;
import com.shangting.lease.model.enums.ItemType;
import com.shangting.lease.model.enums.ReleaseStatus;
import com.shangting.lease.model.vo.*;
import com.shangting.lease.web.mapper.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RoomService extends ServiceImpl<RoomInfoMapper, RoomInfo> {

    private final GraphInfoMapper graphInfoMapper;
    private final ApartmentInfoMapper apartmentInfoMapper;
    private final AttrValueMapper attrValueMapper;
    private final AttrKeyMapper attrKeyMapper;
    private final FacilityInfoMapper facilityInfoMapper;
    private final LabelInfoMapper labelInfoMapper;
    private final PaymentTypeMapper paymentTypeMapper;
    private final LeaseTermMapper leaseTermMapper;
    private final RelationMapper relationMapper;

    public RoomService(GraphInfoMapper graphInfoMapper,
                       ApartmentInfoMapper apartmentInfoMapper,
                       AttrValueMapper attrValueMapper,
                       AttrKeyMapper attrKeyMapper,
                       FacilityInfoMapper facilityInfoMapper,
                       LabelInfoMapper labelInfoMapper,
                       PaymentTypeMapper paymentTypeMapper,
                       LeaseTermMapper leaseTermMapper,
                       RelationMapper relationMapper) {
        this.graphInfoMapper = graphInfoMapper;
        this.apartmentInfoMapper = apartmentInfoMapper;
        this.attrValueMapper = attrValueMapper;
        this.attrKeyMapper = attrKeyMapper;
        this.facilityInfoMapper = facilityInfoMapper;
        this.labelInfoMapper = labelInfoMapper;
        this.paymentTypeMapper = paymentTypeMapper;
        this.leaseTermMapper = leaseTermMapper;
        this.relationMapper = relationMapper;
    }

    public Page<RoomInfo> pageQuery(String roomNumber, Long apartmentId, ReleaseStatus isRelease,
                                    Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<RoomInfo> wrapper = new LambdaQueryWrapper<RoomInfo>()
                .like(StringUtils.hasText(roomNumber), RoomInfo::getRoomNumber, roomNumber)
                .eq(apartmentId != null, RoomInfo::getApartmentId, apartmentId)
                .eq(isRelease != null, RoomInfo::getIsRelease, isRelease)
                .orderByDesc(RoomInfo::getId);
        return page(new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize), wrapper);
    }

    public RoomDetailVo getDetailById(Long id) {
        RoomInfo room = getById(id);
        if (room == null) {
            throw new LeaseException("房间不存在或已被删除");
        }
        RoomDetailVo vo = new RoomDetailVo();
        BeanUtils.copyProperties(room, vo);
        vo.setApartmentInfo(apartmentInfoMapper.selectById(room.getApartmentId()));
        vo.setGraphVoList(listGraphs(id));
        vo.setAttrValueVoList(listAttrValues(id));

        List<Long> facilityIds = relationMapper.selectRoomFacilityIds(id);
        vo.setFacilityInfoList(facilityIds.isEmpty() ? Collections.emptyList()
                : facilityInfoMapper.selectBatchIds(facilityIds));

        List<Long> labelIds = relationMapper.selectRoomLabelIds(id);
        vo.setLabelInfoList(labelIds.isEmpty() ? Collections.emptyList()
                : labelInfoMapper.selectBatchIds(labelIds));

        List<Long> paymentIds = relationMapper.selectRoomPaymentTypeIds(id);
        vo.setPaymentTypeList(paymentIds.isEmpty() ? Collections.emptyList()
                : paymentTypeMapper.selectBatchIds(paymentIds));

        List<Long> termIds = relationMapper.selectRoomLeaseTermIds(id);
        vo.setLeaseTermList(termIds.isEmpty() ? Collections.emptyList()
                : leaseTermMapper.selectBatchIds(termIds));
        return vo;
    }

    private List<GraphVo> listGraphs(Long roomId) {
        return graphInfoMapper.selectList(new LambdaQueryWrapper<GraphInfo>()
                        .eq(GraphInfo::getItemType, ItemType.ROOM)
                        .eq(GraphInfo::getItemId, roomId)
                        .orderByAsc(GraphInfo::getId))
                .stream().map(g -> {
                    GraphVo gv = new GraphVo();
                    gv.setId(g.getId());
                    gv.setName(g.getName());
                    gv.setUrl(g.getUrl());
                    return gv;
                }).collect(Collectors.toList());
    }

    private List<AttrValueVo> listAttrValues(Long roomId) {
        List<Long> ids = relationMapper.selectRoomAttrValueIds(roomId);
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }
        List<AttrValue> values = attrValueMapper.selectBatchIds(ids);
        Map<Long, String> keyNames = attrKeyMapper.selectBatchIds(
                        values.stream().map(AttrValue::getAttrKeyId).distinct().collect(Collectors.toList()))
                .stream().collect(Collectors.toMap(AttrKey::getId, AttrKey::getName));
        List<AttrValueVo> result = new ArrayList<>();
        for (AttrValue value : values) {
            AttrValueVo vo = new AttrValueVo();
            BeanUtils.copyProperties(value, vo);
            vo.setAttrKeyName(keyNames.get(value.getAttrKeyId()));
            result.add(vo);
        }
        return result;
    }

    @Transactional
    public void saveOrUpdateRoom(RoomSubmitVo vo) {
        boolean isUpdate = vo.getId() != null;
        saveOrUpdate(vo);
        Long id = vo.getId();

        if (isUpdate) {
            graphInfoMapper.delete(new LambdaQueryWrapper<GraphInfo>()
                    .eq(GraphInfo::getItemType, ItemType.ROOM).eq(GraphInfo::getItemId, id));
            relationMapper.deleteRoomFacility(id);
            relationMapper.deleteRoomLabel(id);
            relationMapper.deleteRoomAttrValue(id);
            relationMapper.deleteRoomPaymentType(id);
            relationMapper.deleteRoomLeaseTerm(id);
        }

        if (vo.getGraphVoList() != null) {
            for (GraphVo graphVo : vo.getGraphVoList()) {
                GraphInfo graph = new GraphInfo();
                graph.setName(graphVo.getName() == null ? "房间图片" : graphVo.getName());
                graph.setItemType(ItemType.ROOM);
                graph.setItemId(id);
                graph.setUrl(graphVo.getUrl());
                graphInfoMapper.insert(graph);
            }
        }
        if (vo.getFacilityIds() != null) {
            vo.getFacilityIds().forEach(fid -> relationMapper.insertRoomFacility(id, fid));
        }
        if (vo.getLabelIds() != null) {
            vo.getLabelIds().forEach(lid -> relationMapper.insertRoomLabel(id, lid));
        }
        if (vo.getAttrValueIds() != null) {
            vo.getAttrValueIds().forEach(aid -> relationMapper.insertRoomAttrValue(id, aid));
        }
        if (vo.getPaymentTypeIds() != null) {
            vo.getPaymentTypeIds().forEach(pid -> relationMapper.insertRoomPaymentType(id, pid));
        }
        if (vo.getLeaseTermIds() != null) {
            vo.getLeaseTermIds().forEach(tid -> relationMapper.insertRoomLeaseTerm(id, tid));
        }
    }

    @Transactional
    public void removeRoom(Long id) {
        removeById(id);
        graphInfoMapper.delete(new LambdaQueryWrapper<GraphInfo>()
                .eq(GraphInfo::getItemType, ItemType.ROOM).eq(GraphInfo::getItemId, id));
        relationMapper.deleteRoomFacility(id);
        relationMapper.deleteRoomLabel(id);
        relationMapper.deleteRoomAttrValue(id);
        relationMapper.deleteRoomPaymentType(id);
        relationMapper.deleteRoomLeaseTerm(id);
    }

    public void updateReleaseStatus(Long id, ReleaseStatus status) {
        RoomInfo room = new RoomInfo();
        room.setId(id);
        room.setIsRelease(status);
        updateById(room);
    }

    public List<RoomInfo> listByApartmentId(Long apartmentId) {
        return list(new LambdaQueryWrapper<RoomInfo>()
                .eq(RoomInfo::getApartmentId, apartmentId)
                .orderByAsc(RoomInfo::getRoomNumber));
    }

    /**
     * 移动端房源列表：按区域、租金区间、关键词筛选已发布的房间
     */
    public Page<RoomItemVo> appPage(Long districtId, BigDecimal minRent, BigDecimal maxRent,
                                    String keyword, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<ApartmentInfo> apartmentWrapper = new LambdaQueryWrapper<ApartmentInfo>()
                .eq(ApartmentInfo::getIsRelease, ReleaseStatus.RELEASED)
                .eq(districtId != null, ApartmentInfo::getDistrictId, districtId)
                .like(StringUtils.hasText(keyword), ApartmentInfo::getName, keyword);
        List<ApartmentInfo> apartments = apartmentInfoMapper.selectList(apartmentWrapper);
        if (apartments.isEmpty()) {
            return new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize, 0);
        }
        List<Long> apartmentIds = apartments.stream().map(ApartmentInfo::getId).collect(Collectors.toList());
        Map<Long, ApartmentInfo> apartmentMap = apartments.stream()
                .collect(Collectors.toMap(ApartmentInfo::getId, a -> a));

        LambdaQueryWrapper<RoomInfo> wrapper = new LambdaQueryWrapper<RoomInfo>()
                .in(RoomInfo::getApartmentId, apartmentIds)
                .eq(RoomInfo::getIsRelease, ReleaseStatus.RELEASED)
                .ge(minRent != null, RoomInfo::getRent, minRent)
                .le(maxRent != null, RoomInfo::getRent, maxRent)
                .orderByDesc(RoomInfo::getId);
        Page<RoomInfo> roomPage = page(new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize), wrapper);

        List<RoomItemVo> items = new ArrayList<>();
        for (RoomInfo room : roomPage.getRecords()) {
            ApartmentInfo apartment = apartmentMap.get(room.getApartmentId());
            items.add(buildItem(room, apartment));
        }
        Page<RoomItemVo> result = new Page<>(roomPage.getCurrent(), roomPage.getSize(), roomPage.getTotal());
        result.setRecords(items);
        return result;
    }

    private RoomItemVo buildItem(RoomInfo room, ApartmentInfo apartment) {
        RoomItemVo item = new RoomItemVo();
        item.setId(room.getId());
        item.setRoomNumber(room.getRoomNumber());
        item.setRent(room.getRent());
        item.setApartmentId(room.getApartmentId());
        if (apartment != null) {
            item.setApartmentName(apartment.getName());
            item.setDistrictName(apartment.getDistrictName());
            item.setCityName(apartment.getCityName());
        }
        List<GraphInfo> graphs = graphInfoMapper.selectList(new LambdaQueryWrapper<GraphInfo>()
                .eq(GraphInfo::getItemType, ItemType.ROOM)
                .eq(GraphInfo::getItemId, room.getId())
                .orderByAsc(GraphInfo::getId)
                .last("limit 1"));
        if (!graphs.isEmpty()) {
            item.setCoverUrl(graphs.get(0).getUrl());
        }
        List<Long> labelIds = relationMapper.selectRoomLabelIds(room.getId());
        if (!labelIds.isEmpty()) {
            item.setLabelNames(labelInfoMapper.selectBatchIds(labelIds).stream()
                    .map(LabelInfo::getName).collect(Collectors.toList()));
        } else {
            item.setLabelNames(Collections.emptyList());
        }
        return item;
    }
}

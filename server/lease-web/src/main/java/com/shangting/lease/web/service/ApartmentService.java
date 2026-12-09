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
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ApartmentService extends ServiceImpl<ApartmentInfoMapper, ApartmentInfo> {

    private final GraphInfoMapper graphInfoMapper;
    private final FacilityInfoMapper facilityInfoMapper;
    private final LabelInfoMapper labelInfoMapper;
    private final FeeValueMapper feeValueMapper;
    private final FeeKeyMapper feeKeyMapper;
    private final RelationMapper relationMapper;
    private final RoomService roomService;

    public ApartmentService(GraphInfoMapper graphInfoMapper,
                            FacilityInfoMapper facilityInfoMapper,
                            LabelInfoMapper labelInfoMapper,
                            FeeValueMapper feeValueMapper,
                            FeeKeyMapper feeKeyMapper,
                            RelationMapper relationMapper,
                            @Lazy RoomService roomService) {
        this.graphInfoMapper = graphInfoMapper;
        this.facilityInfoMapper = facilityInfoMapper;
        this.labelInfoMapper = labelInfoMapper;
        this.feeValueMapper = feeValueMapper;
        this.feeKeyMapper = feeKeyMapper;
        this.relationMapper = relationMapper;
        this.roomService = roomService;
    }

    public Page<ApartmentInfo> pageQuery(Integer pageNum, Integer pageSize, String name,
                                         Long districtId, ReleaseStatus isRelease) {
        LambdaQueryWrapper<ApartmentInfo> wrapper = new LambdaQueryWrapper<ApartmentInfo>()
                .like(StringUtils.hasText(name), ApartmentInfo::getName, name)
                .eq(districtId != null, ApartmentInfo::getDistrictId, districtId)
                .eq(isRelease != null, ApartmentInfo::getIsRelease, isRelease)
                .orderByDesc(ApartmentInfo::getId);
        return page(new Page<>(pageNum == null ? 1 : pageNum, pageSize == null ? 10 : pageSize), wrapper);
    }

    public ApartmentDetailVo getDetailById(Long id) {
        ApartmentInfo info = getById(id);
        if (info == null) {
            throw new LeaseException("公寓不存在或已被删除");
        }
        ApartmentDetailVo vo = new ApartmentDetailVo();
        BeanUtils.copyProperties(info, vo);
        vo.setGraphVoList(listGraphs(id, ItemType.APARTMENT));

        List<Long> facilityIds = relationMapper.selectApartmentFacilityIds(id);
        vo.setFacilityInfoList(facilityIds.isEmpty() ? Collections.emptyList()
                : facilityInfoMapper.selectBatchIds(facilityIds));

        List<Long> labelIds = relationMapper.selectApartmentLabelIds(id);
        vo.setLabelInfoList(labelIds.isEmpty() ? Collections.emptyList()
                : labelInfoMapper.selectBatchIds(labelIds));

        vo.setFeeValueVoList(listFeeValues(id));
        return vo;
    }

    private List<GraphVo> listGraphs(Long itemId, ItemType itemType) {
        List<GraphInfo> graphs = graphInfoMapper.selectList(new LambdaQueryWrapper<GraphInfo>()
                .eq(GraphInfo::getItemType, itemType)
                .eq(GraphInfo::getItemId, itemId)
                .orderByAsc(GraphInfo::getId));
        return graphs.stream().map(g -> {
            GraphVo gv = new GraphVo();
            gv.setId(g.getId());
            gv.setName(g.getName());
            gv.setUrl(g.getUrl());
            return gv;
        }).collect(Collectors.toList());
    }

    private List<FeeValueVo> listFeeValues(Long apartmentId) {
        List<Long> feeValueIds = relationMapper.selectApartmentFeeValueIds(apartmentId);
        if (feeValueIds.isEmpty()) {
            return Collections.emptyList();
        }
        List<FeeValue> values = feeValueMapper.selectBatchIds(feeValueIds);
        Map<Long, String> keyNames = feeKeyMapper.selectBatchIds(
                        values.stream().map(FeeValue::getFeeKeyId).distinct().collect(Collectors.toList()))
                .stream().collect(Collectors.toMap(FeeKey::getId, FeeKey::getName));
        List<FeeValueVo> result = new ArrayList<>();
        for (FeeValue value : values) {
            FeeValueVo vo = new FeeValueVo();
            BeanUtils.copyProperties(value, vo);
            vo.setFeeKeyName(keyNames.get(value.getFeeKeyId()));
            result.add(vo);
        }
        return result;
    }

    @Transactional
    public void saveOrUpdateApartment(ApartmentSubmitVo vo) {
        boolean isUpdate = vo.getId() != null;
        saveOrUpdate(vo);
        Long id = vo.getId();

        if (isUpdate) {
            graphInfoMapper.delete(new LambdaQueryWrapper<GraphInfo>()
                    .eq(GraphInfo::getItemType, ItemType.APARTMENT)
                    .eq(GraphInfo::getItemId, id));
            relationMapper.deleteApartmentFacility(id);
            relationMapper.deleteApartmentLabel(id);
            relationMapper.deleteApartmentFeeValue(id);
        }

        if (vo.getGraphVoList() != null) {
            for (GraphVo graphVo : vo.getGraphVoList()) {
                GraphInfo graph = new GraphInfo();
                graph.setName(graphVo.getName() == null ? "公寓图片" : graphVo.getName());
                graph.setItemType(ItemType.APARTMENT);
                graph.setItemId(id);
                graph.setUrl(graphVo.getUrl());
                graphInfoMapper.insert(graph);
            }
        }
        if (vo.getFacilityIds() != null) {
            vo.getFacilityIds().forEach(fid -> relationMapper.insertApartmentFacility(id, fid));
        }
        if (vo.getLabelIds() != null) {
            vo.getLabelIds().forEach(lid -> relationMapper.insertApartmentLabel(id, lid));
        }
        if (vo.getFeeValueIds() != null) {
            vo.getFeeValueIds().forEach(fid -> relationMapper.insertApartmentFeeValue(id, fid));
        }
    }

    @Transactional
    public void removeApartment(Long id) {
        List<RoomInfo> rooms = roomService.list(new LambdaQueryWrapper<RoomInfo>().eq(RoomInfo::getApartmentId, id));
        rooms.forEach(room -> roomService.removeRoom(room.getId()));
        removeById(id);
        graphInfoMapper.delete(new LambdaQueryWrapper<GraphInfo>()
                .eq(GraphInfo::getItemType, ItemType.APARTMENT).eq(GraphInfo::getItemId, id));
        relationMapper.deleteApartmentFacility(id);
        relationMapper.deleteApartmentLabel(id);
        relationMapper.deleteApartmentFeeValue(id);
    }

    public void updateReleaseStatus(Long id, ReleaseStatus status) {
        ApartmentInfo info = new ApartmentInfo();
        info.setId(id);
        info.setIsRelease(status);
        updateById(info);
    }

    public List<ApartmentInfo> listReleased() {
        return list(new LambdaQueryWrapper<ApartmentInfo>()
                .eq(ApartmentInfo::getIsRelease, ReleaseStatus.RELEASED)
                .orderByDesc(ApartmentInfo::getId));
    }

    public Map<Long, ApartmentInfo> mapByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyMap();
        }
        return listByIds(ids).stream().collect(Collectors.toMap(ApartmentInfo::getId, Function.identity()));
    }
}

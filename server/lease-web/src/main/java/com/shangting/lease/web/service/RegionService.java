package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shangting.lease.model.entity.CityInfo;
import com.shangting.lease.model.entity.DistrictInfo;
import com.shangting.lease.model.entity.ProvinceInfo;
import com.shangting.lease.web.mapper.CityInfoMapper;
import com.shangting.lease.web.mapper.DistrictInfoMapper;
import com.shangting.lease.web.mapper.ProvinceInfoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionService {

    private final ProvinceInfoMapper provinceInfoMapper;
    private final CityInfoMapper cityInfoMapper;
    private final DistrictInfoMapper districtInfoMapper;

    public RegionService(ProvinceInfoMapper provinceInfoMapper,
                         CityInfoMapper cityInfoMapper,
                         DistrictInfoMapper districtInfoMapper) {
        this.provinceInfoMapper = provinceInfoMapper;
        this.cityInfoMapper = cityInfoMapper;
        this.districtInfoMapper = districtInfoMapper;
    }

    public List<ProvinceInfo> listProvinces() {
        return provinceInfoMapper.selectList(new LambdaQueryWrapper<ProvinceInfo>().orderByAsc(ProvinceInfo::getId));
    }

    public List<CityInfo> listCities(Long provinceId) {
        return cityInfoMapper.selectList(new LambdaQueryWrapper<CityInfo>()
                .eq(provinceId != null, CityInfo::getProvinceId, provinceId)
                .orderByAsc(CityInfo::getId));
    }

    public List<DistrictInfo> listDistricts(Long cityId) {
        return districtInfoMapper.selectList(new LambdaQueryWrapper<DistrictInfo>()
                .eq(cityId != null, DistrictInfo::getCityId, cityId)
                .orderByAsc(DistrictInfo::getId));
    }
}

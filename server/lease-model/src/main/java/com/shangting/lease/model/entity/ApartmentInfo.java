package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shangting.lease.model.enums.ReleaseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "公寓信息表")
@TableName("apartment_info")
public class ApartmentInfo extends BaseEntity {

    @Schema(description = "公寓名称")
    @TableField("name")
    private String name;

    @Schema(description = "公寓介绍")
    @TableField("introduction")
    private String introduction;

    @Schema(description = "所处省份id")
    @TableField("province_id")
    private Long provinceId;

    @Schema(description = "所处省份名称")
    @TableField("province_name")
    private String provinceName;

    @Schema(description = "所处城市id")
    @TableField("city_id")
    private Long cityId;

    @Schema(description = "所处城市名称")
    @TableField("city_name")
    private String cityName;

    @Schema(description = "所处区域id")
    @TableField("district_id")
    private Long districtId;

    @Schema(description = "所处区域名称")
    @TableField("district_name")
    private String districtName;

    @Schema(description = "详细地址")
    @TableField("address_detail")
    private String addressDetail;

    @Schema(description = "经度")
    @TableField("longitude")
    private String longitude;

    @Schema(description = "纬度")
    @TableField("latitude")
    private String latitude;

    @Schema(description = "公寓前台电话")
    @TableField("phone")
    private String phone;

    @Schema(description = "是否发布")
    @TableField("is_release")
    private ReleaseStatus isRelease;
}

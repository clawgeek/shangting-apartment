package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.ApartmentInfo;
import com.shangting.lease.model.entity.FacilityInfo;
import com.shangting.lease.model.entity.LabelInfo;
import com.shangting.lease.model.entity.LeaseTerm;
import com.shangting.lease.model.entity.PaymentType;
import com.shangting.lease.model.entity.RoomInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "房间详情")
public class RoomDetailVo extends RoomInfo {

    @Schema(description = "所属公寓")
    private ApartmentInfo apartmentInfo;

    @Schema(description = "图片列表")
    private List<GraphVo> graphVoList;

    @Schema(description = "属性列表")
    private List<AttrValueVo> attrValueVoList;

    @Schema(description = "配套列表")
    private List<FacilityInfo> facilityInfoList;

    @Schema(description = "标签列表")
    private List<LabelInfo> labelInfoList;

    @Schema(description = "支付方式列表")
    private List<PaymentType> paymentTypeList;

    @Schema(description = "可选租期列表")
    private List<LeaseTerm> leaseTermList;
}

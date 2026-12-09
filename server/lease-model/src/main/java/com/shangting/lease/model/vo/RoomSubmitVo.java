package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.RoomInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "房间保存/更新参数")
public class RoomSubmitVo extends RoomInfo {

    @Schema(description = "图片列表")
    private List<GraphVo> graphVoList;

    @Schema(description = "属性值id列表")
    private List<Long> attrValueIds;

    @Schema(description = "配套id列表")
    private List<Long> facilityIds;

    @Schema(description = "标签id列表")
    private List<Long> labelIds;

    @Schema(description = "支付方式id列表")
    private List<Long> paymentTypeIds;

    @Schema(description = "可选租期id列表")
    private List<Long> leaseTermIds;
}

package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.ApartmentInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "公寓保存/更新参数")
public class ApartmentSubmitVo extends ApartmentInfo {

    @Schema(description = "图片列表")
    private List<GraphVo> graphVoList;

    @Schema(description = "配套id列表")
    private List<Long> facilityIds;

    @Schema(description = "标签id列表")
    private List<Long> labelIds;

    @Schema(description = "杂费值id列表")
    private List<Long> feeValueIds;
}

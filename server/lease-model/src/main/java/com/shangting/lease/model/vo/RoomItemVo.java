package com.shangting.lease.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "移动端房间列表项")
public class RoomItemVo {

    private Long id;
    private String roomNumber;
    private BigDecimal rent;
    private Long apartmentId;
    private String apartmentName;
    private String districtName;
    private String cityName;
    private String coverUrl;
    private List<String> labelNames;
    private Integer floor;
}

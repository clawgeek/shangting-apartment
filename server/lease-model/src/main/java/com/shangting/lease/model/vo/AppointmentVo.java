package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.ApartmentInfo;
import com.shangting.lease.model.entity.ViewAppointment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "看房预约详情")
public class AppointmentVo extends ViewAppointment {

    @Schema(description = "预约公寓")
    private ApartmentInfo apartmentInfo;
}

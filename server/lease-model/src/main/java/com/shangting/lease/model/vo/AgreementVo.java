package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.ApartmentInfo;
import com.shangting.lease.model.entity.LeaseAgreement;
import com.shangting.lease.model.entity.LeaseTerm;
import com.shangting.lease.model.entity.PaymentType;
import com.shangting.lease.model.entity.RoomInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "租约详情")
public class AgreementVo extends LeaseAgreement {

    @Schema(description = "签约公寓")
    private ApartmentInfo apartmentInfo;

    @Schema(description = "签约房间")
    private RoomInfo roomInfo;

    @Schema(description = "支付方式")
    private PaymentType paymentType;

    @Schema(description = "租期")
    private LeaseTerm leaseTerm;
}

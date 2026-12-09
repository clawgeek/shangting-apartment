package com.shangting.lease.web.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 关联表操作：公寓/房间与配套、标签、杂费、属性值、租期、支付方式的多对多关系
 */
@Mapper
public interface RelationMapper {

    @Delete("delete from apartment_facility where apartment_id = #{apartmentId}")
    void deleteApartmentFacility(@Param("apartmentId") Long apartmentId);

    @Insert("insert into apartment_facility(apartment_id, facility_id) values(#{apartmentId}, #{facilityId})")
    void insertApartmentFacility(@Param("apartmentId") Long apartmentId, @Param("facilityId") Long facilityId);

    @Select("select facility_id from apartment_facility where apartment_id = #{apartmentId}")
    List<Long> selectApartmentFacilityIds(@Param("apartmentId") Long apartmentId);

    @Delete("delete from apartment_label where apartment_id = #{apartmentId}")
    void deleteApartmentLabel(@Param("apartmentId") Long apartmentId);

    @Insert("insert into apartment_label(apartment_id, label_id) values(#{apartmentId}, #{labelId})")
    void insertApartmentLabel(@Param("apartmentId") Long apartmentId, @Param("labelId") Long labelId);

    @Select("select label_id from apartment_label where apartment_id = #{apartmentId}")
    List<Long> selectApartmentLabelIds(@Param("apartmentId") Long apartmentId);

    @Delete("delete from apartment_fee_value where apartment_id = #{apartmentId}")
    void deleteApartmentFeeValue(@Param("apartmentId") Long apartmentId);

    @Insert("insert into apartment_fee_value(apartment_id, fee_value_id) values(#{apartmentId}, #{feeValueId})")
    void insertApartmentFeeValue(@Param("apartmentId") Long apartmentId, @Param("feeValueId") Long feeValueId);

    @Select("select fee_value_id from apartment_fee_value where apartment_id = #{apartmentId}")
    List<Long> selectApartmentFeeValueIds(@Param("apartmentId") Long apartmentId);

    @Delete("delete from room_facility where room_id = #{roomId}")
    void deleteRoomFacility(@Param("roomId") Long roomId);

    @Insert("insert into room_facility(room_id, facility_id) values(#{roomId}, #{facilityId})")
    void insertRoomFacility(@Param("roomId") Long roomId, @Param("facilityId") Long facilityId);

    @Select("select facility_id from room_facility where room_id = #{roomId}")
    List<Long> selectRoomFacilityIds(@Param("roomId") Long roomId);

    @Delete("delete from room_label where room_id = #{roomId}")
    void deleteRoomLabel(@Param("roomId") Long roomId);

    @Insert("insert into room_label(room_id, label_id) values(#{roomId}, #{labelId})")
    void insertRoomLabel(@Param("roomId") Long roomId, @Param("labelId") Long labelId);

    @Select("select label_id from room_label where room_id = #{roomId}")
    List<Long> selectRoomLabelIds(@Param("roomId") Long roomId);

    @Delete("delete from room_attr_value where room_id = #{roomId}")
    void deleteRoomAttrValue(@Param("roomId") Long roomId);

    @Insert("insert into room_attr_value(room_id, attr_value_id) values(#{roomId}, #{attrValueId})")
    void insertRoomAttrValue(@Param("roomId") Long roomId, @Param("attrValueId") Long attrValueId);

    @Select("select attr_value_id from room_attr_value where room_id = #{roomId}")
    List<Long> selectRoomAttrValueIds(@Param("roomId") Long roomId);

    @Delete("delete from room_lease_term where room_id = #{roomId}")
    void deleteRoomLeaseTerm(@Param("roomId") Long roomId);

    @Insert("insert into room_lease_term(room_id, lease_term_id) values(#{roomId}, #{leaseTermId})")
    void insertRoomLeaseTerm(@Param("roomId") Long roomId, @Param("leaseTermId") Long leaseTermId);

    @Select("select lease_term_id from room_lease_term where room_id = #{roomId}")
    List<Long> selectRoomLeaseTermIds(@Param("roomId") Long roomId);

    @Delete("delete from room_payment_type where room_id = #{roomId}")
    void deleteRoomPaymentType(@Param("roomId") Long roomId);

    @Insert("insert into room_payment_type(room_id, payment_type_id) values(#{roomId}, #{paymentTypeId})")
    void insertRoomPaymentType(@Param("roomId") Long roomId, @Param("paymentTypeId") Long paymentTypeId);

    @Select("select payment_type_id from room_payment_type where room_id = #{roomId}")
    List<Long> selectRoomPaymentTypeIds(@Param("roomId") Long roomId);
}

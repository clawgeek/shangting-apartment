package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shangting.lease.model.enums.ItemType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "图片信息表")
@TableName("graph_info")
public class GraphInfo extends BaseEntity {

    @Schema(description = "图片名称")
    @TableField("name")
    private String name;

    @Schema(description = "图片所属对象类型")
    @TableField("item_type")
    private ItemType itemType;

    @Schema(description = "图片所属对象id")
    @TableField("item_id")
    private Long itemId;

    @Schema(description = "图片地址")
    @TableField("url")
    private String url;
}

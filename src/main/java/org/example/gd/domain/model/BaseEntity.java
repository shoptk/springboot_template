package org.example.gd.domain.model;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;


@Data
public abstract class BaseEntity  {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField(fill = FieldFill.INSERT)
    private Long createTime;

    @Version
    private Long version;

    @TableLogic(value = "0", delval = "1")
    private Integer deleted;


    public String getCreateTimeStr() {
        if (createTime == null) {
            return "";
        }
        return DateUtil.formatDateTime(new Date(createTime));
    }


}

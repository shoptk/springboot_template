package org.example.gd.domain.model;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("user")
@Data
public class User extends BaseEntity {

        private String username;

        private String password;

}

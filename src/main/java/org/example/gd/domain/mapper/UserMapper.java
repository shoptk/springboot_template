package org.example.gd.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.gd.domain.model.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}

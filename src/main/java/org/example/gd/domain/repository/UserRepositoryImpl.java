package org.example.gd.domain.repository;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.gd.domain.mapper.UserMapper;
import org.example.gd.domain.model.User;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl extends ServiceImpl<UserMapper, User> implements UserRepository {
}

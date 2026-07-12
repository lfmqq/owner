package com.example.monolith.mapper;

import com.example.monolith.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper {

    @Select("""
            select id, username, password, nickname, avatar_url, status, last_login_at, created_at, updated_at
            from sys_user
            where username = #{username}
            limit 1
            """)
    User findByUsername(String username);

    @Select("select count(*) from sys_user")
    long countUsers();

    @Insert("""
            insert into sys_user (username, password, nickname, avatar_url, status)
            values (#{username}, #{password}, #{nickname}, #{avatarUrl}, 1)
            """)
    int insertUser(
            @Param("username") String username,
            @Param("password") String password,
            @Param("nickname") String nickname,
            @Param("avatarUrl") String avatarUrl);

    @Update("update sys_user set last_login_at = now(), updated_at = now() where id = #{id}")
    int updateLastLoginAt(Long id);
}

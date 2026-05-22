package com.xdd.xhs.auth;

import com.xdd.xhs.auth.domain.User;
import com.xdd.xhs.auth.mapper.UserMapper;
import com.xdd.xhs.framwwork.common.util.JsonUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@Slf4j
@SpringBootTest
class XhsAuthApplicationTests {
    @Resource
    private UserMapper userMapper;

    /**
     * 测试插入数据
     */
    @Test
    void testInsert() {
        User userDO = User.builder()
                .username("犬小哈")
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        userMapper.insert(userDO);
    }

    /**
     * 查询数据
     */
    @Test
    void testSelect() {
        // 查询主键 ID 为 4 的记录
        User userDO = userMapper.selectByPrimaryKey(1L);
        log.info("User: {}", JsonUtils.toJsonString(userDO));
    }

}

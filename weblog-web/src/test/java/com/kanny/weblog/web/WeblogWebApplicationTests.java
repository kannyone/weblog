package com.kanny.weblog.web;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static jdk.nashorn.internal.runtime.regexp.joni.Config.log;

@SpringBootTest
@Slf4j
class WeblogWebApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void testLog(){
        log.info("这是一行Info级别的日志");
        log.error("这是一行Error级别的日志");
        log.warn("这是一行Warn级别的日志");

        //占位符
        String author = "kanny";
        log.info("作者：{}", author);
    }
}

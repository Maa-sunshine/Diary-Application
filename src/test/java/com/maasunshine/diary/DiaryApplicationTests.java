package com.maasunshine.diary;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@Tag("db")
@SpringBootTest
@ActiveProfiles("dbtest")
class DiaryApplicationTests {

    @Test
    @DisplayName("PostgreSQL に接続して起動できる")
    void contextLoads() {
    }
}

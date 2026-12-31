package com.maasunshine.diary;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

/** Flyway が作った diaries テーブルの制約を、本物の PostgreSQL で確認する。 */
@Tag("db")
@SpringBootTest
@ActiveProfiles("dbtest")
@Transactional
class DiariesTableTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @DisplayName("必須項目だけで登録でき、ID と作成日時が自動で入る")
    void insertsWithRequiredColumnsOnly() {
        Map<String, Object> row = jdbcTemplate.queryForMap("""
                INSERT INTO diaries (entry_date, mood, fact, interpretation)
                VALUES ('2026-12-28', 'GREAT', '事実', '解釈')
                RETURNING *
                """);

        assertThat(row.get("id")).isNotNull();
        assertThat(row.get("created_at")).isNotNull();
        assertThat(row.get("updated_at")).isNotNull();
        assertThat(row.get("analysis")).isNull();
        assertThat(row.get("next_action")).isNull();
        assertThat(row.get("self_praise")).isNull();
    }

    @Test
    @DisplayName("4択以外の気分は登録できない")
    void rejectsUnknownMood() {
        assertRejected("HAPPY", "事実", "ck_diaries_mood");
    }

    @Test
    @DisplayName("空白だけの事実は登録できない")
    void rejectsBlankFact() {
        assertRejected("GREAT", "   ", "ck_diaries_fact_not_blank");
    }

    @Test
    @DisplayName("事実は1000文字まで登録でき、1001文字は登録できない")
    void limitsFactLength() {
        assertThat(insert("GREAT", "あ".repeat(1000))).isEqualTo(1);
        assertRejected("GREAT", "あ".repeat(1001), "character varying(1000)");
    }

    private int insert(String mood, String fact) {
        return jdbcTemplate.update("""
                INSERT INTO diaries (entry_date, mood, fact, interpretation)
                VALUES ('2026-12-28', ?, ?, '解釈')
                """, mood, fact);
    }

    private void assertRejected(String mood, String fact, String reason) {
        assertThatThrownBy(() -> insert(mood, fact))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining(reason);
    }
}

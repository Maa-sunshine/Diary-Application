package com.maasunshine.diary.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import com.maasunshine.diary.entity.Diary;
import com.maasunshine.diary.entity.Mood;

/** 本物の PostgreSQL で確認する。各テストの変更は、終了時に取り消される。 */
@Tag("db")
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("dbtest")
class DiaryRepositoryTest {

    private static final Instant CREATED = Instant.parse("2026-12-30T12:00:00Z");
    private static final Instant UPDATED = Instant.parse("2026-12-31T01:00:00Z");

    @Autowired
    private DiaryRepository diaryRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("保存した日記の全項目を、そのまま取り出せる")
    void savesAndFindsAllFields() {
        Diary saved = diaryRepository.save(new Diary(LocalDate.of(2026, 12, 30), Mood.TIRED,
                "事実\n2行目", "解釈", "分析", "次の一手", "よく頑張った", CREATED));
        entityManager.flush();
        entityManager.clear();

        Diary found = diaryRepository.findById(saved.getId()).orElseThrow();

        assertThat(found).isNotSameAs(saved);
        assertThat(found.getEntryDate()).isEqualTo(LocalDate.of(2026, 12, 30));
        assertThat(found.getMood()).isEqualTo(Mood.TIRED);
        assertThat(found.getFact()).isEqualTo("事実\n2行目");
        assertThat(found.getInterpretation()).isEqualTo("解釈");
        assertThat(found.getAnalysis()).isEqualTo("分析");
        assertThat(found.getNextAction()).isEqualTo("次の一手");
        assertThat(found.getSelfPraise()).isEqualTo("よく頑張った");
        assertThat(found.getCreatedAt()).isEqualTo(CREATED);
        assertThat(found.getUpdatedAt()).isEqualTo(CREATED);
    }

    @Test
    @DisplayName("更新すると更新日時だけが変わり、作成日時は変わらない")
    void updateKeepsCreatedAt() {
        Diary diary = diaryRepository.save(diary(LocalDate.of(2026, 12, 30), "変更前"));
        entityManager.flush();

        diary.update(diary.getEntryDate(), Mood.GREAT, "変更後", "解釈", null, null, null, UPDATED);
        entityManager.flush();
        entityManager.clear();

        Diary found = diaryRepository.findById(diary.getId()).orElseThrow();
        assertThat(found.getFact()).isEqualTo("変更後");
        assertThat(found.getMood()).isEqualTo(Mood.GREAT);
        assertThat(found.getCreatedAt()).isEqualTo(CREATED);
        assertThat(found.getUpdatedAt()).isEqualTo(UPDATED);
    }

    @Test
    @DisplayName("記録日の新しい順、同じ日は後から登録した順に、ページで分けて返す")
    void ordersByEntryDateThenIdDescending() {
        diaryRepository.save(diary(LocalDate.of(2026, 12, 30), "30日の1件目"));
        diaryRepository.save(diary(LocalDate.of(2026, 12, 31), "31日"));
        diaryRepository.save(diary(LocalDate.of(2026, 12, 29), "29日"));
        diaryRepository.save(diary(LocalDate.of(2026, 12, 30), "30日の2件目"));

        Page<Diary> first = diaryRepository.findAllByOrderByEntryDateDescIdDesc(PageRequest.of(0, 3));
        Page<Diary> second = diaryRepository.findAllByOrderByEntryDateDescIdDesc(PageRequest.of(1, 3));

        assertThat(first).extracting(Diary::getFact).containsExactly("31日", "30日の2件目", "30日の1件目");
        assertThat(second).extracting(Diary::getFact).containsExactly("29日");
        assertThat(first.getTotalElements()).isEqualTo(4);
        assertThat(first.getTotalPages()).isEqualTo(2);
    }

    private static Diary diary(LocalDate entryDate, String fact) {
        return new Diary(entryDate, Mood.NORMAL, fact, "解釈", null, null, null, CREATED);
    }
}

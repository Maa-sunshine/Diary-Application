package com.maasunshine.diary.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.maasunshine.diary.entity.Diary;

public interface DiaryRepository extends JpaRepository<Diary, Long> {

    /** 記録日の新しい順。同じ日は後から登録した順。 */
    Page<Diary> findAllByOrderByEntryDateDescIdDesc(Pageable pageable);
}

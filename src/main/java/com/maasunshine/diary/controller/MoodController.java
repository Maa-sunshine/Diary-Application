package com.maasunshine.diary.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maasunshine.diary.dto.MoodResponse;
import com.maasunshine.diary.entity.Mood;

/** 画面のボタンに使う、気分の選択肢を返す。 */
@RestController
@RequestMapping("/api/moods")
public class MoodController {

    @GetMapping
    public List<MoodResponse> list() {
        return Arrays.stream(Mood.values())
                .map(MoodResponse::from)
                .toList();
    }
}

package com.maasunshine.diary.dto;

import com.maasunshine.diary.entity.Mood;

/** 気分の選択肢1件分の JSON。value は日記を保存するときに送る値。 */
public record MoodResponse(String value, String label, String emoji) {

    public static MoodResponse from(Mood mood) {
        return new MoodResponse(mood.name(), mood.getLabel(), mood.getEmoji());
    }
}

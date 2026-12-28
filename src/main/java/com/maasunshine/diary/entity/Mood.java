package com.maasunshine.diary.entity;

/** 気分・体調の選択肢。宣言した順に画面へ並べる。 */
public enum Mood {

    GREAT("絶好調", "😆"),
    NORMAL("普通", "🙂"),
    TIRED("疲れ気味", "😮‍💨"),
    NEED_REST("休息が必要", "🧟");

    private final String label;
    private final String emoji;

    Mood(String label, String emoji) {
        this.label = label;
        this.emoji = emoji;
    }

    public String getLabel() {
        return label;
    }

    public String getEmoji() {
        return emoji;
    }
}

package com.maasunshine.diary.entity;

import java.time.Instant;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** diaries テーブルの1行。 */
@Entity
@Table(name = "diaries")
public class Diary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate entryDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Mood mood;

    @Column(nullable = false, length = 1000)
    private String fact;

    @Column(nullable = false, length = 1000)
    private String interpretation;

    @Column(length = 1000)
    private String analysis;

    @Column(length = 500)
    private String nextAction;

    @Column(length = 200)
    private String selfPraise;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    /** JPA が使うコンストラクタ。 */
    protected Diary() {
    }

    public Diary(LocalDate entryDate, Mood mood, String fact, String interpretation,
            String analysis, String nextAction, String selfPraise, Instant now) {
        this.createdAt = now;
        update(entryDate, mood, fact, interpretation, analysis, nextAction, selfPraise, now);
    }

    /** 入力項目をまとめて書き換え、更新日時を now にする。作成日時は変えない。 */
    public void update(LocalDate entryDate, Mood mood, String fact, String interpretation,
            String analysis, String nextAction, String selfPraise, Instant now) {
        this.entryDate = entryDate;
        this.mood = mood;
        this.fact = fact;
        this.interpretation = interpretation;
        this.analysis = analysis;
        this.nextAction = nextAction;
        this.selfPraise = selfPraise;
        this.updatedAt = now;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public Mood getMood() {
        return mood;
    }

    public String getFact() {
        return fact;
    }

    public String getInterpretation() {
        return interpretation;
    }

    public String getAnalysis() {
        return analysis;
    }

    public String getNextAction() {
        return nextAction;
    }

    public String getSelfPraise() {
        return selfPraise;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}

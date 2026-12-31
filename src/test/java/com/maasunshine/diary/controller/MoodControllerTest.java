package com.maasunshine.diary.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(MoodController.class)
class MoodControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("気分の選択肢4件を、画面に並べる順で返す")
    void returnsFourMoodsInDisplayOrder() throws Exception {
        mockMvc.perform(get("/api/moods"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [
                          {"value": "GREAT", "label": "絶好調", "emoji": "😆"},
                          {"value": "NORMAL", "label": "普通", "emoji": "🙂"},
                          {"value": "TIRED", "label": "疲れ気味", "emoji": "😮‍💨"},
                          {"value": "NEED_REST", "label": "休息が必要", "emoji": "🧟"}
                        ]
                        """, JsonCompareMode.STRICT));
    }
}

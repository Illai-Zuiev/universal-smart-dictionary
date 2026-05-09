package com.universal.smart.dictionary.model.dto.word;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WordDto implements Serializable {
    private int id;
    private String word;
    private LocalDateTime created = LocalDateTime.now();
}

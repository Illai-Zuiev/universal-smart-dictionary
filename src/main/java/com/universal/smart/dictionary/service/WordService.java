package com.universal.smart.dictionary.service;

import com.universal.smart.dictionary.model.dto.word.WordDto;
import com.universal.smart.dictionary.model.response.CustomResponse;

public interface WordService {
    CustomResponse<WordDto> findById(int id);
}

package com.universal.smart.dictionary.service.impl;

import com.universal.smart.dictionary.model.constants.ApiErrorMessage;
import com.universal.smart.dictionary.model.dto.word.WordDto;
import com.universal.smart.dictionary.model.entity.Word;
import com.universal.smart.dictionary.model.exceptions.NotFoundException;
import com.universal.smart.dictionary.model.response.CustomResponse;
import com.universal.smart.dictionary.repository.WordRepository;
import com.universal.smart.dictionary.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WordServiceImpl implements WordService {
    private final WordRepository wordRepository;

    @Override
    public CustomResponse<WordDto> findById(int id) {
        Word word = wordRepository.findById(id).orElseThrow(
                () -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(id))
        );

        WordDto wordDto = new WordDto();
        wordDto.setId(word.getId());
        wordDto.setWord(word.getWord());
        wordDto.setCreated(word.getCreated());

        return CustomResponse.createSuccessful(wordDto);
    }
}

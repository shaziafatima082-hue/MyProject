package com.dictionary.bll;

import java.util.List;

import com.dictionary.dal.PatternDTO;

public interface IPatternBO {

    // --- CRUD Operations ---
    boolean addPattern(PatternDTO pattern);
    boolean updatePattern(PatternDTO pattern);
    boolean deletePattern(String baseForm);

    // --- Read Operations ---
    List<PatternDTO> getPatterns();
    PatternDTO getPatternByBaseForm(String baseForm) throws IllegalArgumentException;
}

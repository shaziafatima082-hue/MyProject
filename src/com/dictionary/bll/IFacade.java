package com.dictionary.bll;

import com.dictionary.dal.PatternDTO;
import java.util.List;

public interface IFacade {
    // CRUD methods for Pattern
    boolean addPattern(PatternDTO pattern);
    List<PatternDTO> getAllPatterns();
    PatternDTO getPatternByBaseForm(String baseForm);
    boolean updatePattern(PatternDTO pattern);
    boolean deletePattern(String baseForm);
}


package com.dictionary.dal;

import java.util.List;

public interface IPatternDAO {

    boolean addPattern(PatternDTO pattern);

    boolean updatePattern(PatternDTO pattern);

    boolean deletePattern(String baseForm);

    List<PatternDTO> getPatterns();

    PatternDTO getPatternByBaseForm(String baseForm);
}

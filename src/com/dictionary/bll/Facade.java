package com.dictionary.bll;

import java.util.List;

import com.dictionary.dal.IPatternDAO;
import com.dictionary.dal.PatternDAO;
import com.dictionary.dal.PatternDTO;

public class Facade implements IFacade {

    private final PatternBO patternBO;

    public Facade() {
        IPatternDAO dao = new PatternDAO();
        this.patternBO = new PatternBO(dao);
    }

    @Override
    public boolean addPattern(PatternDTO pattern) {
        return patternBO.addPattern(pattern);
    }

    @Override
    public List<PatternDTO> getAllPatterns() {
        return patternBO.getPatterns();
    }

    @Override
    public PatternDTO getPatternByBaseForm(String baseForm) {
        return patternBO.getPatternByBaseForm(baseForm);
    }

    @Override
    public boolean updatePattern(PatternDTO pattern) {
        return patternBO.updatePattern(pattern);
    }

    @Override
    public boolean deletePattern(String baseForm) {
        return patternBO.deletePattern(baseForm);
    }
}

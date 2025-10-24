package com.dictionary.bll;

import java.util.List;

import com.dictionary.dal.IPatternDAO;
import com.dictionary.dal.PatternDTO;

public class PatternBO implements IPatternBO {

    private final IPatternDAO patternDAO;

    // ✅ Proper constructor
    public PatternBO(IPatternDAO patternDAO) {
        this.patternDAO = patternDAO;
    }

    // --- CRUD Methods ---
    @Override
    public boolean addPattern(PatternDTO pattern) {
        if (pattern.getBaseForm() == null || pattern.getBaseForm().trim().isEmpty()) {
            throw new IllegalArgumentException("Base Form is required!");
        }
        return patternDAO.addPattern(pattern);
    }

    @Override
    public boolean updatePattern(PatternDTO pattern) {
        if (pattern.getBaseForm() == null || pattern.getBaseForm().trim().isEmpty()) {
            throw new IllegalArgumentException("Base Form is required for update!");
        }
        return patternDAO.updatePattern(pattern);
    }

    @Override
    public boolean deletePattern(String baseForm) {
        if (baseForm == null || baseForm.trim().isEmpty()) {
            throw new IllegalArgumentException("Base Form is required for deletion!");
        }
        return patternDAO.deletePattern(baseForm);
    }

    // --- Read Operations ---
    @Override
    public List<PatternDTO> getPatterns() {
        return patternDAO.getPatterns();
    }

    @Override
    public PatternDTO getPatternByBaseForm(String baseForm) throws IllegalArgumentException {
        if (baseForm == null || baseForm.trim().isEmpty()) {
            throw new IllegalArgumentException("Base Form is required!");
        }
        return patternDAO.getPatternByBaseForm(baseForm.trim());
    }
}

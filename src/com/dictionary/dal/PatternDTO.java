package com.dictionary.dal;

import java.util.ArrayList;
import java.util.List;

public class PatternDTO {

    private int id;
    private String baseForm;
    private String description;
    private int wordCount;
    private List<WordDTO> words; // list of words belonging to this pattern

    // ---------- Constructors ----------

    public PatternDTO() {
        this.words = new ArrayList<>();
    }

    // Constructor used by GUI: new PatternDTO(base, new ArrayList<>())
    public PatternDTO(String baseForm, List<WordDTO> words) {
        this.baseForm = baseForm;
        // ensure words list is never null
        this.words = (words != null) ? words : new ArrayList<>();
    }

    // Full constructor
    public PatternDTO(int id, String baseForm, String description, int wordCount, List<WordDTO> words) {
        this.id = id;
        this.baseForm = baseForm;
        this.description = description;
        this.wordCount = wordCount;
        this.words = (words != null) ? words : new ArrayList<>();
    }

    // Convenience constructor (base+description)
    public PatternDTO(String baseForm, String description, int wordCount) {
        this.baseForm = baseForm;
        this.description = description;
        this.wordCount = wordCount;
        this.words = new ArrayList<>();
    }

    // ---------- Getters & Setters ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBaseForm() {
        return baseForm;
    }

    public void setBaseForm(String baseForm) {
        this.baseForm = baseForm;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getWordCount() {
        // prefer returned value consistent with words size if words present
        if (words != null && !words.isEmpty()) {
            return words.size();
        }
        return wordCount;
    }

    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }

    public List<WordDTO> getWords() {
        if (words == null) words = new ArrayList<>();
        return words;
    }

    public void setWords(List<WordDTO> words) {
        this.words = (words != null) ? words : new ArrayList<>();
    }
    

   

    // ---------- toString ----------
    @Override
    public String toString() {
        return "PatternDTO{" +
                "id=" + id +
                ", baseForm='" + baseForm + '\'' +
                ", description='" + description + '\'' +
                ", wordCount=" + getWordCount() +
                ", words=" + ((words != null) ? words.size() : 0) +
                '}';
    }
}

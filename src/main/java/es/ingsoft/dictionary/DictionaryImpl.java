package es.ingsoft.dictionary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {

    private final Map<String, List<String>> entries = new HashMap<>();

    @Override
    public void defineWord(String word, String definition) {
        if (word == null || word.isBlank()) {
            throw new IllegalArgumentException("Word cannot be null or empty");
        }
        if (definition == null || definition.isBlank()) {
            throw new IllegalArgumentException("Definition cannot be null or empty");
        }
        entries.computeIfAbsent(word, w -> new ArrayList<>()).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        List<String> definitions = entries.get(word);
        if (definitions == null) {
            throw new NotDefinedException("Word not defined: " + word);
        }
        return List.copyOf(definitions);
    }
}

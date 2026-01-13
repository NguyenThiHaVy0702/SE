package a1_2301040204;

import java.util.ArrayList;
import java.util.List;

public class Doc {
    private final List<Word> label;
    private final List<Word> mainText;

    // Constructor
    public Doc(String content) {
        if (content == null ) {
            throw new NullPointerException("Null content received! ");
        }
        if(content.isEmpty()){
            throw new IllegalArgumentException("Content is Empty! ");
        }

        // Split content into two parts: title (first line) and body (rest)
        String[] line = content.split("\n", 2);
        String lineTitle = line[0];
        String lineBody = (line.length > 1) ? line[1] : "";

        // Convert raw strings into Word objects
        this.label = parseWords(lineTitle);
        this.mainText = parseWords(lineBody);
    }
//  Helper Methods

    private List<Word> parseWords(String line) {
        List<Word> result = new ArrayList<>();
        if (line == null || line.isEmpty()) {
            return result;
        }

        // Split by one or more whitespace characters
        String[] rawWords = line.split("\\s+");
        for (String raw : rawWords) {
            if (!raw.isEmpty()) {
                // Create a Word object from raw string
                Word w = Word.createWord(raw);
                result.add(w);
            }
        }
        return result;
    }


    private List<Word> filterKeywords(List<Word> words) {
        List<Word> result = new ArrayList<>();
        for (Word w : words) {
            if (w.isKeyword()) result.add(w); // keep only keywords
        }
        return result;
    }

    //  Public Methods
    // Get the full list of Word objects in the title
    public List<Word> getTitle() {
        return label;
    }

    //Get the full list of Word objects in the body
    public List<Word> getBody() {
        return mainText;
    }

    //Get only keywords from the title
    public List<Word> getTitleKeywords() {
        return filterKeywords(label);
    }

    //Get only keywords from the body
    public List<Word> getBodyKeywords() {
        return filterKeywords(mainText);
    }

    // Equality
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Doc docConvert = (Doc) o;
        return this.label.equals(docConvert.label)
                && this.mainText.equals(docConvert.mainText);

    }
}




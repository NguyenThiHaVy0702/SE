package a1_2301040204;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Query {
    private final List<Word> keywords = new ArrayList<>();

    public Query(String searchPhrase) {
        if(searchPhrase == null) {
            throw new NullPointerException("Search query is null");
        }
        String[] splitWords = searchPhrase.split("\\s+");
        for (String split : splitWords) {
            Word word = Word.createWord(split);
            if (word.isKeyword() && !Word.stopWords.contains(word.getText().toLowerCase())) {
                keywords.add(word);

            }
        }

    }
    public List<Word> getKeywords() {
        return this.keywords;
    }


    public List<Match> matchAgainst(Doc d) {
        if(d == null){
            throw new NullPointerException("Doc is null");
        }
        // Combine all words from the title and body into a single list
        List<Word> allWords = new ArrayList<>();
        allWords.addAll(d.getTitle());
        allWords.addAll(d.getBody());

        List<Match> matches = new ArrayList<>();

        // Iterate through each keyword in the query
        for (Word keyword : keywords) {
            int frequency = 0;
            int firstIndex = -1;

            // Count occurrences and find the first position
            for (int i = 0; i < allWords.size(); i++) {

                if (allWords.get(i).equals(keyword)) {
                    frequency++;
                    if (firstIndex < 0) {
                        firstIndex = i;
                    }
                }
            }

            // If the keyword appears at least once, create a Match and add it to the list

            if (frequency > 0) {
                matches.add(new Match(d, keyword, frequency, firstIndex));
            }
        }

        // Sort matches according to the order defined in the Match class
        return matches.stream()
                .sorted()
                .collect(Collectors.toList());
    }

}

package a1_2301040204;

public class Match implements Comparable<Match>{
    private final Doc document;
    private final int occurrences;
    private final int firstIndex;
    private final Word word;

    public Match(Doc d, Word w, int freq, int firstIndex){
        if (d == null) {
            throw new NullPointerException("Doc is null");
        }
        if (w == null) {
            throw new NullPointerException("Word is null");
        }
        this.document = d;
        this.occurrences = freq;
        this.firstIndex = firstIndex;
        this.word = w;

        }

    public int getFreq() {
        return occurrences;
    }

    public int getFirstIndex() {
        return firstIndex;
    }

    public Word getWord() {
        return word;
    }
    public Doc getDoc() {
        return document;
    }
    // Compare this Match with another Match based on the firstIndex
    @Override
    public int compareTo(Match o) {
        return Integer.compare(this.firstIndex, o.firstIndex);
    }
    // Convert the Match object to a readable string for debugging
    @Override
    public String toString() {
        return String.format("Doc: %s | Word: %s | Frequency: %d | FirstIndex: %d",
                document, word, occurrences, firstIndex);
    }


}



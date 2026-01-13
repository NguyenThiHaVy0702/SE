package a1_2301040204;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class Result implements Comparable<Result> {
    private final int numOfMatch;
    private final Doc document;
    private final int sumOfFreq;
    private final double avg1stIndex;
    private final List<Match> matches;

    public Result(Doc d, List<Match> matches) {
        if(d == null){
            throw new NullPointerException("Doc is null");
        }
        if(matches == null ) {
            throw new NullPointerException("List match is null");
        }
        this.numOfMatch = matches.size();
        this.document = d;
        this.sumOfFreq = getTotalFrequency();
        this.avg1stIndex =  getAverageFirstIndex();
        this.matches = matches;
    }
    public Doc getDoc() {
        return document;
    }

    public List<Match> getMatches() {
        return matches;
    }

    public int getTotalFrequency() {
        int sum = 0;
        if (matches != null) {
            for (Match match : matches) {
                if (match != null) {
                    sum += match.getFreq();
                }
            }
        }
        return sum;
    }

    public double  getAverageFirstIndex() {
        if (matches == null || matches.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Match match : matches) {
            if (match != null) {
                sum += match.getFirstIndex();
            }
        }
        return sum / matches.size();
    }

    public int getMatchCount() {
        return matches.size();
    }

    public String htmlHighlight() {
        List<Word> titleList = getDoc().getTitle();
        List<Word> bodyList = getDoc().getBody();

        //Collect the matched words (compare in lowercase to make it case-insensitive)
        Set<String> matchSet = new java.util.HashSet<>();
        for (Match m : getMatches()) {
            if (m != null && m.getWord() != null) {
                matchSet.add(m.getWord().getText().toLowerCase());
            }
        }
        // Highlight title với <u>, body với <b>
        String titleContent = tagMatches(titleList, matchSet, "u");
        String bodyContent  = tagMatches(bodyList, matchSet, "b");

        return "<h3>" + titleContent + "</h3>"
                + "<p>" + bodyContent + "</p>";
    }

    // Hàm phụ xử lý highlight cho một list Word
    private String tagMatches(List<Word> words, Set<String> matchSet, String highlightTag) {
        return words.stream()
                .map(word -> {
                    String core = word.getText();
                    if (matchSet.contains(core.toLowerCase())) {
                        return word.getPrefix()
                                + "<" + highlightTag + ">" + core + "</" + highlightTag + ">"
                                + word.getSuffix();
                    } else {
                        return word.toString();
                    }
                })
                .collect(Collectors.joining(" "));
    }


    @Override
    public int hashCode() {
        return Objects.hash(document, matches);
    }
    @Override
    public String toString() {
        return "Result{" +
                "doc=" + document +
                ", matches=" + matches +
                ", matchCount=" + numOfMatch +
                ", totalFrequency=" + sumOfFreq +
                ", averageFirstIndex=" + avg1stIndex +
                '}';
    }
    @Override
    public int compareTo(Result o) {
        if (o == null) {
            throw new NullPointerException("Compared result object is null");
        }
        int comparisonResult = Integer.compare(o.getMatchCount(), this.getMatchCount());
        if (comparisonResult != 0) {
            return comparisonResult;
        }
        comparisonResult = Integer.compare(o.getTotalFrequency(), this.getTotalFrequency());
        if (comparisonResult != 0) {
            return comparisonResult;
        }
        return Double.compare(this. getAverageFirstIndex(), o. getAverageFirstIndex());
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Result finalResult = (Result) o;
        return document.equals(finalResult.document) &&
                matches.equals(finalResult.matches);
    }

}

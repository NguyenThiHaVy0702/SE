package a1_2301040204;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
 public class Word {
    // Constant for an empty string
    public static final String EMPTY = "";

    // Components of a word
    private final String prefix;
    private final String text;
    private final String suffix;

    //  Global set of stop words, loaded from a file
    public static Set<String> stopWords;

    //Private constructor
    private Word(String prefix, String text, String suffix) {
        this.prefix = prefix;
        this.text = text;
        this.suffix = suffix;
    }

     public boolean isKeyword() {
         String lowerText = text.toLowerCase();
         if (stopWords == null) {
             stopWords = new HashSet<>();
         }
         return isValid(lowerText) && !stopWords.contains(lowerText);
     }
     // Getters
     public String getPrefix() {
         return prefix;
     }

     public String getText() {
         return text;
     }

     public String getSuffix() {
         return suffix;
     }
     // Two Word objects are equal if their text parts are equal ignoring case.
     @Override
     public boolean equals(Object o) {
         if (this == o) {
             return true;
         }
         if (!(o instanceof Word)) {
             return false;
         }
         Word wordConvert = (Word) o;
         return this.text.equalsIgnoreCase(wordConvert.text);
     }

     @Override
     public int hashCode() {
         return text == null ? 0 : text.toLowerCase().hashCode();
     }

     @Override
     public String toString() {
         return prefix + text + suffix;
     }
     // Static helper methods
     private static boolean isValid(String txt) {
         if (txt == null || txt.isEmpty()) return false;
         // Regex allows sequences of letters, optionally separated by '-' or ''
         return txt.matches("(?i)[a-z]+(?:[-'][a-z]+)*");
     }

     public static Word createWord(String rawText) {
         if (rawText == null) throw new NullPointerException("Raw text is null");

         if(rawText.isEmpty()) {
             return new Word(EMPTY, EMPTY, EMPTY);
         }

         // Multi quotes ending with s/d
         Matcher multiQuote = Pattern.compile("('+)([sdSD])").matcher(rawText);
         if (multiQuote.matches()) {
             String prefix = multiQuote.group(1);
             String suffix = "'" + multiQuote.group(2);
             return new Word(prefix, EMPTY, suffix);
         }
         // Identify prefix and suffix
         String prefix = getLeadingNonAlphaNum(rawText);
         String suffix = getTrailingNonAlphaNum(rawText);

         // Extract core part
         int coreStart = prefix.length();
         int coreEnd = rawText.length() - suffix.length();
         String coreText = (coreEnd > coreStart) ? rawText.substring(coreStart, coreEnd) : EMPTY;

          // Normal 's/'d endings
          if ((coreText.endsWith("'s") || coreText.endsWith("'d")) && coreText.length() > 2) {
             String suffixPart = coreText.substring(coreText.length() - 2);
             suffix = suffixPart + suffix;
             coreText = coreText.substring(0, coreText.length() - 2);
         }

         if (coreText.isEmpty() || !isValid(coreText)) {
             return new Word(EMPTY, rawText, EMPTY);
         }

         return new Word(prefix, coreText, suffix);
     }

     private static String getLeadingNonAlphaNum(String text) {
         Matcher m = Pattern.compile("^[^a-zA-Z0-9]+").matcher(text);
         return m.find() ? m.group() : EMPTY;
     }

     private static String getTrailingNonAlphaNum(String text) {
         Matcher m = Pattern.compile("[^a-zA-Z0-9]+$").matcher(text);
         return m.find() ? m.group() : EMPTY;
     }
     // Load stop words from a file (each line contains one stop word).
     //Words are converted to lowercase for case-insensitive matching.
     public static boolean loadStopWords(String fileName) {
             stopWords = new HashSet<>();
         try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
             String line;
             while ((line = reader.readLine()) != null) {
                 if (!line.trim().isEmpty()) {
                     stopWords.add(line.trim().toLowerCase());
                 }
             }
             return true;
         } catch (IOException exception) {
             return false;
         }
     }

 }


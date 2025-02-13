package EvaluaterStudent;

public class EmailEvaluator implements Evaluator {
    /** Returns true, if s contains a valid email address. */
    @Override
    public boolean isValid(String s) {
        String[] splittedByAt = s.split("@", -1);
        if(splittedByAt.length != 2){
            return false;
        }

        String[] firstSplittedByDot = splittedByAt[0].split("\\.", -1);
        if (!areAllStringsWords(firstSplittedByDot)) {
            return false;
        }

        String[] secondSplittedByDot = splittedByAt[1].split("\\.", -1);
        if(secondSplittedByDot.length < 2){
            return false;
        }
        if (!areAllStringsWords(secondSplittedByDot)) {
            return false;
        }

        return true;
    }

    /**
     * Returns true, if s is an acceptable word.
     * That is, s is not empty, and all letters
     * are in 'A'..'Z', 'a'..'z' or '0'..'9'.
     */
    private boolean isWord(String s) {
        if(s.isEmpty()){
            return false;
        }
        for(char c : s.toCharArray()){
            if(!isWordCharacter(c)){
                return false;
            }
        }
        return true;
    }

    private boolean isWordCharacter(char c){
        return Character.isUpperCase(c) || Character.isLowerCase(c) || Character.isDigit(c);
    }

    private boolean areAllStringsWords(String[] firstSplittedByDot) {
        for(String str : firstSplittedByDot){
            if(!isWord(str)){
                return false;
            }
        }
        return true;
    }
}

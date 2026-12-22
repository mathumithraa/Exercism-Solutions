class SqueakyClean {
    static String clean(String identifier) {
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = false;

        for(int i = 0; i< identifier.length(); i++){
            char c = identifier.charAt(i);

            if(Character.isWhitespace(c)){
                result.append('_');
                capitalizeNext = false;
                continue;
            }

            if(c == '-'){
                capitalizeNext = true;
                continue;
            }

            c = switch (c) {
                case '4' -> 'a';
                case '3' -> 'e';
                case '0' -> 'o';
                case '1' -> 'l';
                case '7' -> 't';
                default -> c;
            };

            if(Character.isLetter(c)){
                if(capitalizeNext){
                    result.append(Character.toUpperCase(c));
                    capitalizeNext = false;
                }else {
                    result.append(c);
                }
            }
        }
        return result.toString();
        
    }
}

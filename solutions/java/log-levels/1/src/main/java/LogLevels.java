public class LogLevels {
    
    public static String message(String logLine) {
        String message = logLine.split(":")[1].trim();
        return message;
    }

    public static String logLevel(String logLine) {
        String logLevel = logLine.split(":")[0].replace("[","").replace("]","").toLowerCase();
        return logLevel;
    }

    public static String reformat(String logLine) {
        String message = message(logLine);
        String logLevel = logLevel(logLine);
        String reformattedMessage = message + " (" + logLevel + ")";
        return reformattedMessage;
    }
}

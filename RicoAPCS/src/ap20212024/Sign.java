package ap20212024;

public class Sign {
    private String message;
    private int width;

    public Sign(String msg, int w) {
        message = msg;
        width = w;
    }

    /** Returns number of full-width lines needed */
    public int numberOfLines() {
        if (message.length() == 0) return 0;
        return (message.length() + width - 1) / width;
    }

    /** Returns message split by width with semicolons (no trailing semicolon) */
    public String getLines() {
        if (message.length() == 0) return null;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < message.length(); i += width) {
            int end = Math.min(i + width, message.length());
            if (result.length() > 0) result.append(";");
            result.append(message.substring(i, end));
        }
        return result.toString();
    }
}

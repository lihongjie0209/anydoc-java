import dev.firecrawl.anydoc.Anydoc;
import dev.firecrawl.anydoc.Format;
import java.nio.charset.StandardCharsets;

public final class JarSmoke {
    public static void main(String[] args) {
        byte[] csv = "key,value\nhello,42\n".getBytes(StandardCharsets.UTF_8);
        String markdown = Anydoc.toMarkdownBytes(csv, Format.CSV);
        if (!markdown.contains("hello") || !markdown.contains("42")) {
            throw new AssertionError(markdown);
        }
    }
}

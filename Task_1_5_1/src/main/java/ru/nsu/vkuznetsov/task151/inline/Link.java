package ru.nsu.vkuznetsov.task151.inline;

import java.util.Objects;
import ru.nsu.vkuznetsov.task151.core.Element;

/**
 * Ссылка с необязательной подсказкой.
 */
public final class Link extends Element {

    private final String text;
    private final String url;
    private final String title;

    /**
     * Создаёт ссылку без подсказки.
     *
     * @param text видимый текст
     * @param url адрес ссылки
     */
    public Link(String text, String url) {
        this(text, url, null);
    }

    /**
     * Создаёт ссылку с подсказкой.
     *
     * @param text видимый текст
     * @param url адрес ссылки
     * @param title текст подсказки
     */
    public Link(String text, String url, String title) {
        this.text = Objects.requireNonNull(text);
        this.url = Objects.requireNonNull(url);
        this.title = title == null ? "" : title;
    }

    @Override
    public String toMarkdown() {
        String label = text.replace("[", "\\[").replace("]", "\\]");
        String address = url.replace(" ", "%20").replace("(", "\\(").replace(")", "\\)");
        String hint = title.isEmpty() ? "" : " \"" + title.replace("\"", "\\\"") + "\"";
        return "[" + label + "](" + address + hint + ")";
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Link other && text.equals(other.text)
            && url.equals(other.url) && title.equals(other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url, title);
    }
}

package ru.nsu.vkuznetsov.task151.inline;

import ru.nsu.vkuznetsov.task151.core.Element;

/**
 * Изображение с альтернативным текстом.
 */
public final class Image extends Element {

    private final Link link;

    /**
     * Создаёт изображение без подсказки.
     *
     * @param altText альтернативный текст
     * @param url адрес изображения
     */
    public Image(String altText, String url) {
        this(altText, url, null);
    }

    /**
     * Создаёт изображение с подсказкой.
     *
     * @param altText альтернативный текст
     * @param url адрес изображения
     * @param title текст подсказки
     */
    public Image(String altText, String url, String title) {
        link = new Link(altText, url, title);
    }

    @Override
    public String toMarkdown() {
        return "!" + link.toMarkdown();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Image other && link.equals(other.link);
    }

    @Override
    public int hashCode() {
        return link.hashCode();
    }
}

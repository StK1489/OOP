package ru.nsu.vkuznetsov.task151.core;

/**
 * Общий класс элементов Markdown.
 */
public abstract class Element {

    /** Создаёт основу для конкретного элемента разметки. */
    protected Element() {
    }

    /**
     * Формирует разметку элемента.
     *
     * @return строка в формате Markdown
     */
    public abstract String toMarkdown();

    @Override
    public final String toString() {
        return toMarkdown();
    }

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}

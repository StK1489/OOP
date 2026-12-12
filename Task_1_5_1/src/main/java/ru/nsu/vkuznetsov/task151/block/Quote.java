package ru.nsu.vkuznetsov.task151.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import ru.nsu.vkuznetsov.task151.core.Element;

/**
 * Цитата из одного или нескольких элементов Markdown.
 */
public final class Quote extends Element {

    private final List<Element> elements;

    private Quote(QuoteBuilder builder) {
        elements = List.copyOf(builder.elements);
    }

    /** Строитель цитаты. */
    public static class QuoteBuilder {

        private final List<Element> elements = new ArrayList<>();

        /** Начинает цитату без элементов. */
        public QuoteBuilder() {
        }

        /**
         * Добавляет элемент в конец цитаты.
         *
         * @param element элемент разметки
         * @return текущий строитель
         */
        public QuoteBuilder addElement(Element element) {
            elements.add(Objects.requireNonNull(element));
            return this;
        }

        /**
         * Добавляет несколько элементов в порядке их следования.
         *
         * @param newElements элементы разметки
         * @return текущий строитель
         */
        public QuoteBuilder addElements(List<? extends Element> newElements) {
            elements.addAll(List.copyOf(newElements));
            return this;
        }

        /**
         * Создаёт цитату.
         *
         * @return готовая цитата
         */
        public Quote build() {
            return new Quote(this);
        }
    }

    @Override
    public String toMarkdown() {
        StringJoiner result = new StringJoiner("\n");
        for (Element element : elements) {
            result.add("> " + element.toMarkdown().replace("\n", "\n> "));
        }
        return result.toString();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Quote other && elements.equals(other.elements);
    }

    @Override
    public int hashCode() {
        return elements.hashCode();
    }
}

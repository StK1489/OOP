package ru.nsu.vkuznetsov.task151.container;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import ru.nsu.vkuznetsov.task151.core.Element;
import ru.nsu.vkuznetsov.task151.utils.ListType;

/**
 * Нумерованный или маркированный список элементов Markdown.
 */
public final class MarkdownList extends Element {

    private final ListType type;
    private final List<Element> elements;

    private MarkdownList(MarkdownListBuilder builder) {
        type = builder.type;
        elements = List.copyOf(builder.elements);
    }

    /** Строитель списка. */
    public static class MarkdownListBuilder {

        private final ListType type;
        private final List<Element> elements = new ArrayList<>();

        /**
         * Задаёт способ нумерации пунктов.
         *
         * @param type тип списка
         */
        public MarkdownListBuilder(ListType type) {
            this.type = Objects.requireNonNull(type);
        }

        /**
         * Добавляет пункт в конец списка.
         *
         * @param element содержимое пункта
         * @return текущий строитель
         */
        public MarkdownListBuilder addElement(Element element) {
            elements.add(Objects.requireNonNull(element));
            return this;
        }

        /**
         * Добавляет несколько пунктов.
         *
         * @param newElements содержимое пунктов
         * @return текущий строитель
         */
        public MarkdownListBuilder addElements(List<? extends Element> newElements) {
            elements.addAll(List.copyOf(newElements));
            return this;
        }

        /**
         * Создаёт список.
         *
         * @return готовый список
         */
        public MarkdownList build() {
            return new MarkdownList(this);
        }
    }

    @Override
    public String toMarkdown() {
        StringJoiner result = new StringJoiner("\n");
        for (int i = 0; i < elements.size(); i++) {
            String prefix = type == ListType.ORDERED ? (i + 1) + ". " : "- ";
            String indent = " ".repeat(prefix.length());
            String content = elements.get(i).toMarkdown().replace("\n", "\n" + indent);
            result.add(prefix + content);
        }
        return result.toString();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof MarkdownList other && type == other.type
            && elements.equals(other.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, elements);
    }
}

package ru.nsu.vkuznetsov.task151.inline;

import java.util.Objects;
import ru.nsu.vkuznetsov.task151.core.Element;
import ru.nsu.vkuznetsov.task151.utils.MarkdownBacktick;

/**
 * Обычный текст и варианты его форматирования.
 */
public class Text extends Element {

    private final String content;

    /**
     * Создаёт текст без форматирования.
     *
     * @param content содержимое
     */
    public Text(String content) {
        this.content = Objects.requireNonNull(content);
    }

    @Override
    public String toMarkdown() {
        return content;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Text other && getClass() == other.getClass()
            && content.equals(other.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

    /** Полужирный текст. */
    public static final class Bold extends Text {

        /**
         * Создаёт полужирный текст.
         *
         * @param content содержимое
         */
        public Bold(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "**" + super.toMarkdown() + "**";
        }
    }

    /** Курсив. */
    public static final class Italic extends Text {

        /**
         * Выделяет текст курсивом.
         *
         * @param content содержимое
         */
        public Italic(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "*" + super.toMarkdown() + "*";
        }
    }

    /** Зачёркнутый текст. */
    public static final class Strikethrough extends Text {

        /**
         * Создаёт зачёркнутый текст.
         *
         * @param content содержимое
         */
        public Strikethrough(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "~~" + super.toMarkdown() + "~~";
        }
    }

    /** Однострочный фрагмент кода. */
    public static final class Code extends Text {

        /**
         * Создаёт фрагмент кода внутри строки.
         *
         * @param content код
         */
        public Code(String content) {
            super(content);
            if (content.isEmpty() || content.contains("\n") || content.contains("\r")) {
                throw new IllegalArgumentException("Expected a single non-empty line of code");
            }
        }

        @Override
        public String toMarkdown() {
            String code = super.toMarkdown();
            String delimiter = MarkdownBacktick.delimiter(code, 1);
            boolean spaces = code.startsWith(" ") && code.endsWith(" ") && !code.isBlank();
            if (code.startsWith("`") || code.endsWith("`") || spaces) {
                code = " " + code + " ";
            }
            return delimiter + code + delimiter;
        }
    }
}

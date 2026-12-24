package ru.nsu.vkuznetsov.task151.block;

import java.util.Objects;
import ru.nsu.vkuznetsov.task151.core.Element;
import ru.nsu.vkuznetsov.task151.utils.MarkdownBacktick;

/**
 * Блок кода с необязательным указанием языка.
 */
public final class CodeBlock extends Element {

    private final String code;
    private final String language;

    private CodeBlock(CodeBlockBuilder builder) {
        code = Objects.requireNonNull(builder.code, "Code is required");
        language = builder.language;
    }

    /** Строитель блока кода. */
    public static class CodeBlockBuilder {

        private String code;
        private String language = "";

        /** Начинает блок кода без подсветки синтаксиса. */
        public CodeBlockBuilder() {
        }

        /**
         * Задаёт исходный код.
         *
         * @param code содержимое блока
         * @return текущий строитель
         */
        public CodeBlockBuilder withCode(String code) {
            this.code = code;
            return this;
        }

        /**
         * Задаёт язык подсветки синтаксиса.
         *
         * @param language название языка
         * @return текущий строитель
         */
        public CodeBlockBuilder withLanguage(String language) {
            String name = language == null ? "" : language.strip();
            if (name.contains("`") || name.contains("\n") || name.contains("\r")) {
                throw new IllegalArgumentException("Invalid language name");
            }
            this.language = name;
            return this;
        }

        /**
         * Создаёт блок кода.
         *
         * @return готовый блок
         */
        public CodeBlock build() {
            return new CodeBlock(this);
        }
    }

    @Override
    public String toMarkdown() {
        String fence = MarkdownBacktick.delimiter(code, 3);
        String lineBreak = code.isEmpty() || code.endsWith("\n") ? "" : "\n";
        return fence + language + "\n" + code + lineBreak + fence;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof CodeBlock other && code.equals(other.code)
            && language.equals(other.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }
}

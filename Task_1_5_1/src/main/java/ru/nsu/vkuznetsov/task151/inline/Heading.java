package ru.nsu.vkuznetsov.task151.inline;

import java.util.Objects;
import ru.nsu.vkuznetsov.task151.core.Element;
import ru.nsu.vkuznetsov.task151.utils.HeadingLevel;

/**
 * Заголовок одного из шести уровней.
 */
public final class Heading extends Element {

    private final HeadingLevel level;
    private final String text;

    /**
     * Создаёт заголовок.
     *
     * @param level уровень заголовка
     * @param text текст заголовка
     */
    public Heading(HeadingLevel level, String text) {
        this.level = Objects.requireNonNull(level);
        this.text = Objects.requireNonNull(text);
    }

    @Override
    public String toMarkdown() {
        return "#".repeat(level.getValue()) + " " + text;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Heading other && level == other.level && text.equals(other.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, text);
    }
}

package ru.nsu.vkuznetsov.task151.inline;

import java.util.Objects;
import ru.nsu.vkuznetsov.task151.core.Element;

/**
 * Задача с отметкой о выполнении. Маркер пункта добавляет список.
 */
public final class Task extends Element {

    private final String text;
    private final boolean completed;

    /**
     * Создаёт невыполненную задачу.
     *
     * @param text описание задачи
     */
    public Task(String text) {
        this(text, false);
    }

    /**
     * Создаёт задачу с заданным состоянием.
     *
     * @param text описание задачи
     * @param completed выполнена ли задача
     */
    public Task(String text, boolean completed) {
        this.text = Objects.requireNonNull(text);
        this.completed = completed;
    }

    @Override
    public String toMarkdown() {
        return (completed ? "[x] " : "[ ] ") + text;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Task other && completed == other.completed
            && text.equals(other.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, completed);
    }
}

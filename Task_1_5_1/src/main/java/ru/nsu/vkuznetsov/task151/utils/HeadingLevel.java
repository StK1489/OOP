package ru.nsu.vkuznetsov.task151.utils;

/**
 * Уровни заголовков.
 */
public enum HeadingLevel {
    /** Заголовок уровня 1. */
    ONE(1),
    /** Заголовок уровня 2. */
    TWO(2),
    /** Заголовок уровня 3. */
    THREE(3),
    /** Заголовок уровня 4. */
    FOUR(4),
    /** Заголовок уровня 5. */
    FIVE(5),
    /** Заголовок уровня 6. */
    SIX(6);

    private final int value;

    HeadingLevel(int value) {
        this.value = value;
    }

    /**
     * Возвращает количество решёток перед заголовком.
     *
     * @return уровень от 1 до 6
     */
    public int getValue() {
        return value;
    }
}

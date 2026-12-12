package ru.nsu.vkuznetsov.task151.utils;

/**
 * Подбирает разделитель для однострочного кода и блоков кода.
 */
public final class MarkdownBacktick {

    private MarkdownBacktick() {
    }

    /**
     * Возвращает разделитель длиннее любой группы обратных кавычек внутри кода.
     *
     * @param code исходный код
     * @param minimum минимальная длина разделителя
     * @return последовательность обратных кавычек
     */
    public static String delimiter(String code, int minimum) {
        int length = minimum;
        int consecutive = 0;
        for (int i = 0; i < code.length(); i++) {
            if (code.charAt(i) == '`') {
                consecutive++;
                length = Math.max(length, consecutive + 1);
            } else {
                consecutive = 0;
            }
        }
        return "`".repeat(length);
    }
}

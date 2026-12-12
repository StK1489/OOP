package ru.nsu.vkuznetsov.task151.container;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import ru.nsu.vkuznetsov.task151.core.Element;
import ru.nsu.vkuznetsov.task151.inline.Text;
import ru.nsu.vkuznetsov.task151.utils.TableAlignment;

/**
 * Таблица Markdown. Первая строка содержит заголовки столбцов.
 */
public final class Table extends Element {

    /** Выравнивание по левому краю. */
    public static final TableAlignment ALIGN_LEFT = TableAlignment.ALIGN_LEFT;
    /** Выравнивание по правому краю. */
    public static final TableAlignment ALIGN_RIGHT = TableAlignment.ALIGN_RIGHT;
    /** Выравнивание по центру. */
    public static final TableAlignment ALIGN_CENTER = TableAlignment.ALIGN_CENTER;

    private static final int MIN_WIDTH = 3;

    private final List<List<Element>> rows;
    private final List<TableAlignment> alignments;

    private Table(Builder builder) {
        int count = Math.min(builder.rows.size(), builder.rowLimit);
        rows = List.copyOf(builder.rows.subList(0, count));
        alignments = builder.alignments;
    }

    /** Строитель таблицы. */
    public static class Builder {

        private final List<List<Element>> rows = new ArrayList<>();
        private List<TableAlignment> alignments = List.of();
        private int rowLimit = Integer.MAX_VALUE;

        /** Создаёт пустую таблицу без ограничения числа строк. */
        public Builder() {
        }

        /**
         * Задаёт выравнивание столбцов слева направо.
         * Остальные столбцы выравниваются по левому краю.
         *
         * @param alignments варианты выравнивания
         * @return текущий строитель
         */
        public Builder withAlignments(TableAlignment... alignments) {
            this.alignments = List.of(alignments);
            return this;
        }

        /**
         * Ограничивает число выводимых строк с учётом заголовка.
         *
         * @param limit максимальное число строк
         * @return текущий строитель
         * @throws IllegalArgumentException если лимит отрицательный
         */
        public Builder withRowLimit(int limit) {
            if (limit < 0) {
                throw new IllegalArgumentException("Row limit must be non-negative");
            }
            rowLimit = limit;
            return this;
        }

        /**
         * Добавляет строку из элементов Markdown, строк или чисел.
         *
         * @param cells содержимое ячеек
         * @return текущий строитель
         */
        public Builder addRow(Object... cells) {
            return addRow(List.of(cells));
        }

        /**
         * Добавляет список ячеек. Первая строка задаёт число столбцов.
         *
         * @param cells ячейки строки
         * @return текущий строитель
         * @throws IllegalArgumentException если строка пуста или число ячеек отличается
         */
        public Builder addRow(List<?> cells) {
            if (cells.isEmpty() || (!rows.isEmpty() && cells.size() != rows.get(0).size())) {
                throw new IllegalArgumentException("All rows must have the same nonzero size");
            }
            List<Element> row = new ArrayList<>();
            for (Object cell : cells) {
                row.add(cell instanceof Element element ? element : new Text(cell.toString()));
            }
            rows.add(List.copyOf(row));
            return this;
        }

        /**
         * Создаёт таблицу с текущими строками и настройками.
         *
         * @return готовая таблица
         */
        public Table build() {
            return new Table(this);
        }
    }

    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }

        StringJoiner result = new StringJoiner("\n");
        result.add(formatRow(rows.get(0)));
        result.add(separator());
        for (int i = 1; i < rows.size(); i++) {
            result.add(formatRow(rows.get(i)));
        }
        return result.toString();
    }

    private String formatRow(List<Element> row) {
        StringJoiner result = new StringJoiner(" | ", "| ", " |");
        for (Element cell : row) {
            String text = cell.toMarkdown().replace("|", "\\|");
            result.add(text.replace("\r\n", "\n").replace("\n", "<br>"));
        }
        return result.toString();
    }

    private String separator() {
        StringBuilder result = new StringBuilder("|");
        List<Element> header = rows.get(0);
        for (int i = 0; i < header.size(); i++) {
            int width = Math.max(MIN_WIDTH, header.get(i).toMarkdown().length());
            String dashes = "-".repeat(width);
            TableAlignment alignment = i < alignments.size() ? alignments.get(i) : ALIGN_LEFT;
            switch (alignment) {
                case ALIGN_RIGHT -> result.append(" ").append(dashes).append(":|");
                case ALIGN_CENTER -> result.append(":").append(dashes).append(":|");
                default -> result.append(" ").append(dashes).append(" |");
            }
        }
        return result.toString();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Table other && rows.equals(other.rows)
            && alignments.equals(other.alignments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments);
    }
}

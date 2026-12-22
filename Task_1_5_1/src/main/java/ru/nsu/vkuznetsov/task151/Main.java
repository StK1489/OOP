package ru.nsu.vkuznetsov.task151;

import ru.nsu.vkuznetsov.task151.block.CodeBlock;
import ru.nsu.vkuznetsov.task151.block.Quote;
import ru.nsu.vkuznetsov.task151.container.MarkdownList;
import ru.nsu.vkuznetsov.task151.container.Table;
import ru.nsu.vkuznetsov.task151.inline.Heading;
import ru.nsu.vkuznetsov.task151.inline.Image;
import ru.nsu.vkuznetsov.task151.inline.Link;
import ru.nsu.vkuznetsov.task151.inline.Task;
import ru.nsu.vkuznetsov.task151.inline.Text;
import ru.nsu.vkuznetsov.task151.utils.HeadingLevel;
import ru.nsu.vkuznetsov.task151.utils.ListType;
import ru.nsu.vkuznetsov.task151.utils.TableAlignment;

/**
 * Пример генерации документа Markdown.
 */
public final class Main {

    private Main() {
    }

    /**
     * Выводит таблицу из задания и примеры остальных элементов.
     *
     * @param args аргументы командной строки не используются
     */
    public static void main(String[] args) {
        Table.Builder tableBuilder = new Table.Builder()
                .withAlignments(TableAlignment.ALIGN_RIGHT, TableAlignment.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");

        for (int i = 1; i <= 5; i++) {
            int value = (int) (Math.random() * 10);
            if (value > 5) {
                tableBuilder.addRow(i, new Text.Bold(String.valueOf(value)));
            } else {
                tableBuilder.addRow(i, value);
            }
        }
        System.out.println(tableBuilder.build());
        System.out.println();

        System.out.println(new Heading(HeadingLevel.TWO, "Tasks"));
        MarkdownList tasks = new MarkdownList.MarkdownListBuilder(ListType.UNORDERED)
                .addElement(new Task("Generate the table", true))
                .addElement(new Task("Review the results"))
                .build();
        System.out.println(tasks);
        System.out.println();

        Quote quote = new Quote.QuoteBuilder()
                .addElement(new Text.Italic("Values above five are shown in bold."))
                .addElement(new Link("Markdown guide", "https://www.markdownguide.org/"))
                .build();
        System.out.println(quote);
        System.out.println();
        System.out.println(new Image("Chart", "chart.png"));
        System.out.println();

        CodeBlock code = new CodeBlock.CodeBlockBuilder()
                .withLanguage("java")
                .withCode("System.out.println(tableBuilder.build());")
                .build();
        System.out.println(code);
    }
}

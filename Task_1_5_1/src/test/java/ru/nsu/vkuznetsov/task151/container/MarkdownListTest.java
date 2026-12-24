package ru.nsu.vkuznetsov.task151.container;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import ru.nsu.vkuznetsov.task151.inline.Task;
import ru.nsu.vkuznetsov.task151.inline.Text;
import ru.nsu.vkuznetsov.task151.utils.ListType;

class MarkdownListTest {

    @Test
    void rendersTasks() {
        MarkdownList tasks = new MarkdownList.MarkdownListBuilder(ListType.UNORDERED)
                .addElement(new Task("Код", true))
                .addElement(new Task("Тесты"))
                .build();
        assertEquals("- [x] Код\n- [ ] Тесты", tasks.toString());
    }

    @Test
    void numbersItemsAndIndentsNextLine() {
        List<Text> items = List.of(new Text("А\nБ"), new Text.Italic("В"));
        MarkdownList list = new MarkdownList.MarkdownListBuilder(ListType.ORDERED)
                .addElements(items).build();
        assertEquals("1. А\n   Б\n2. *В*", list.toString());
        assertNotEquals(list, new MarkdownList.MarkdownListBuilder(ListType.UNORDERED)
                .addElements(items).build());
        assertEquals(list, new MarkdownList.MarkdownListBuilder(ListType.ORDERED)
                .addElements(items).build());
    }
}

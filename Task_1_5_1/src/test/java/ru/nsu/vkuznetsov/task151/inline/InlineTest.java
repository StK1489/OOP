package ru.nsu.vkuznetsov.task151.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import ru.nsu.vkuznetsov.task151.utils.HeadingLevel;

class InlineTest {

    @Test
    void formatsText() {
        assertEquals("текст", new Text("текст").toString());
        assertEquals("**Java**", new Text.Bold("Java").toString());
        assertEquals("*Java*", new Text.Italic("Java").toString());
        assertEquals("~~Java~~", new Text.Strikethrough("Java").toString());
        assertEquals("`x + 1`", new Text.Code("x + 1").toString());
    }

    @Test
    void handlesInlineCodeBoundaries() {
        assertEquals("`` `x` ``", new Text.Code("`x`").toString());
        assertEquals("`  x  `", new Text.Code(" x ").toString());
        assertEquals("`` x` ``", new Text.Code("x`").toString());
        assertThrows(IllegalArgumentException.class, () -> new Text.Code(""));
        assertThrows(IllegalArgumentException.class, () -> new Text.Code("a\nb"));
    }

    @Test
    void comparesTextByContentAndStyle() {
        Text first = new Text.Bold("Java");
        Text second = new Text.Bold("Java");
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, new Text("Java"));
        assertNotEquals(first, new Text.Bold("C"));
    }

    @Test
    void rendersHeading() {
        Heading heading = new Heading(HeadingLevel.TWO, "Глава");
        assertEquals("## Глава", heading.toString());
        assertEquals(heading, new Heading(HeadingLevel.TWO, "Глава"));
        assertNotEquals(heading, new Heading(HeadingLevel.TWO, "Тема"));
        assertNotEquals(heading, new Heading(HeadingLevel.ONE, "Глава"));
    }

    @Test
    void rendersLinkAndImage() {
        Link link = new Link("НГУ", "https://nsu.ru");
        assertEquals("[НГУ](https://nsu.ru)", link.toString());
        assertEquals(link, new Link("НГУ", "https://nsu.ru"));
        assertNotEquals(link, new Link("НГУ", "https://nsu.ru", "Сайт"));
        Image image = new Image("Фото", "a.png", "Кампус");
        assertEquals("![Фото](a.png \"Кампус\")", image.toString());
        assertEquals(image, new Image("Фото", "a.png", "Кампус"));
        assertNotEquals(image, link);
        assertNotEquals(image, new Image("Фото", "b.png"));
    }

    @Test
    void distinguishesTaskStates() {
        assertEquals(new Task("Сдать"), new Task("Сдать", false));
        assertNotEquals(new Task("Сдать"), new Task("Сдать", true));
    }
}

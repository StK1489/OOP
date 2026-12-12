package ru.nsu.vkuznetsov.task151.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;
import ru.nsu.vkuznetsov.task151.inline.Text;

class BlockTest {

    @Test
    void quotesEachLine() {
        Quote.QuoteBuilder builder = new Quote.QuoteBuilder()
                .addElement(new Text("Один\nДва"));
        Quote first = builder.build();
        builder.addElements(List.of(new Text.Bold("Три")));
        assertEquals("> Один\n> Два", first.toString());
        assertEquals("> Один\n> Два\n> **Три**", builder.build().toString());
        assertEquals(first, new Quote.QuoteBuilder().addElement(new Text("Один\nДва")).build());
        assertNotEquals(first, builder.build());
    }

    @Test
    void rendersCodeWithLanguage() {
        CodeBlock.CodeBlockBuilder builder = new CodeBlock.CodeBlockBuilder()
                .withLanguage("java")
                .withCode("int x = 1;");
        CodeBlock block = builder.build();
        assertEquals("```java\nint x = 1;\n```", block.toString());
        assertEquals(block, builder.build());
        assertNotEquals(block, builder.withLanguage("c").build());
    }

    @Test
    void keepsBackticksInsideBlock() {
        CodeBlock block = new CodeBlock.CodeBlockBuilder().withCode("```\n").build();
        assertEquals("````\n```\n````", block.toString());
        assertThrows(IllegalArgumentException.class,
                () -> new CodeBlock.CodeBlockBuilder().withLanguage("java\ncode"));
    }
}

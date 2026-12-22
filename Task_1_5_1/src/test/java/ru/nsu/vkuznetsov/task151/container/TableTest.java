package ru.nsu.vkuznetsov.task151.container;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;
import ru.nsu.vkuznetsov.task151.inline.Text;
import ru.nsu.vkuznetsov.task151.utils.TableAlignment;

class TableTest {

    @Test
    void rendersTableFromAssignment() {
        Table table = new Table.Builder()
                .withAlignments(TableAlignment.ALIGN_RIGHT, TableAlignment.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .build();
        assertEquals("| Index | Random |\n| -----:| ------ |\n| 1 | **8** |\n| 2 | 2 |",
                table.toString());
    }

    @Test
    void limitsRowsIncludingHeader() {
        Table table = new Table.Builder().withRowLimit(2)
                .addRow("Key").addRow(1).addRow(2).build();
        assertEquals("| Key |\n| --- |\n| 1 |", table.toMarkdown());
    }

    @Test
    void preservesCellContents() {
        Table table = new Table.Builder().withAlignments(TableAlignment.ALIGN_CENTER)
                .addRow("Key").addRow(List.of(new Text("a|b\nc"))).build();
        assertEquals("| Key |\n|:---:|\n| a\\|b<br>c |", table.toString());
    }

    @Test
    void rejectsInvalidRowsAndLimits() {
        Table.Builder builder = new Table.Builder();
        assertEquals("", builder.build().toString());
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(-1));
        assertThrows(IllegalArgumentException.class, () -> builder.addRow());
        builder.addRow("A", "B");
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(1));
    }

    @Test
    void reusingBuilderPreservesFirstTable() {
        Table.Builder builder = new Table.Builder().addRow("Key");
        Table first = builder.build();
        Table second = builder.addRow(1).build();
        Table copy = new Table.Builder().addRow("Key").build();
        assertEquals(copy, first);
        assertEquals(copy.hashCode(), first.hashCode());
        assertNotEquals(first, second);
    }
}

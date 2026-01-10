package com.example.learn.common.util;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class StreamsUtilTest {

    @Test
    void countByInitial_countsProperly() {
        var names = List.of("alice", "  Alex ", "bob", "", "  ", null, "Brian");
        Map<Character, Long> counts = StreamsUtil.countByInitial(names);
        assertThat(counts.get('A')).isEqualTo(2);
        assertThat(counts.get('B')).isEqualTo(2);
        assertThat(counts).doesNotContainKey(' ');
    }

    @Test
    void sumByCategory_and_topCategories() {
        var items = List.of(
                new StreamsUtil.Item("food", 10),
                new StreamsUtil.Item("book", 7),
                new StreamsUtil.Item("food", 5),
                new StreamsUtil.Item("toy", 3)
        );
        var sums = StreamsUtil.sumByCategory(items);
        assertThat(sums).containsEntry("food", 15);
        assertThat(sums).containsEntry("book", 7);

        var top = StreamsUtil.topCategories(items, 2);
        assertThat(top).hasSize(2);
        assertThat(top.get(0).getKey()).isEqualTo("food");
        assertThat(top.get(0).getValue()).isEqualTo(15);
    }
}


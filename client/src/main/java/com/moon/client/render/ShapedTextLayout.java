package com.moon.client.render;

import java.util.List;

public record ShapedTextLayout(float width, List<StyledTextRun> runs, boolean obfuscated) {
}

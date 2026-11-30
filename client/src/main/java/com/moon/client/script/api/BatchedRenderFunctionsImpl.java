package com.moon.client.script.api;

import com.moon.client.script.MoonClass_ya;
import com.moon.scripting.api.enums.TemplateType;
import com.moon.scripting.api.functions.render.BatchedRenderFunctions;
import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;

public class BatchedRenderFunctionsImpl implements BatchedRenderFunctions {
    @Override
    public RenderBatch prepare_batch(TemplateType type) {
        return new RenderBatchImpl(MoonClass_ya.a(type));
    }

    @Override
    public void render_batch(TemplateType type, RenderTemplate[] templates) {
        RenderBatchImpl batch = new RenderBatchImpl(MoonClass_ya.a(type));

        for (RenderTemplate template : templates) {
            batch.add(template);
        }

        batch.render();
    }
}

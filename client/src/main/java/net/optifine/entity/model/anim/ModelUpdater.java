package net.optifine.entity.model.anim;

public class ModelUpdater {
    private final ModelVariableUpdater[] modelVariableUpdaters;

    public ModelUpdater(ModelVariableUpdater[] var1) {
        this.modelVariableUpdaters = var1;
    }

    public void update() {
        for (ModelVariableUpdater var4 : this.modelVariableUpdaters) {
            var4.update();
        }
    }

    public boolean initialize(IModelResolver var1) {
        for (ModelVariableUpdater var5 : this.modelVariableUpdaters) {
            if (!var5.initialize(var1)) {
                return false;
            }
        }

        return true;
    }
}

package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.CameraModule;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;

public class ModifiableAttributeInstance implements IAttributeInstance {
    private final BaseAttributeMap attributeMap;
    private final IAttribute genericAttribute;
    private final Map<Integer, Set<AttributeModifier>> mapByOperation = Maps.newHashMap();
    private final Map<String, Set<AttributeModifier>> mapByName = Maps.newHashMap();
    private final Map<UUID, AttributeModifier> mapByUUID = Maps.newHashMap();
    private double baseValue;
    private boolean needsUpdate = true;
    private boolean needsUpdateSpeed = true;
    private double cachedValue;
    private double cachedValueSpeed;
    private CameraModule moduleCamera;

    public ModifiableAttributeInstance(BaseAttributeMap attributeMapIn, IAttribute genericAttributeIn) {
        this.attributeMap = attributeMapIn;
        this.genericAttribute = genericAttributeIn;
        this.baseValue = genericAttributeIn.getDefaultValue();

        for (int i = 0; i < 3; i++) {
            this.mapByOperation.put(i, Sets.newHashSet());
        }
    }

    @Override
    public IAttribute getAttribute() {
        return this.genericAttribute;
    }

    @Override
    public double getBaseValue() {
        return this.baseValue;
    }

    @Override
    public void setBaseValue(double baseValue) {
        if (baseValue != this.getBaseValue()) {
            this.baseValue = baseValue;
            this.flagForUpdate();
        }
    }

    @Override
    public Collection<AttributeModifier> getModifiersByOperation(int operation) {
        return this.mapByOperation.get(operation);
    }

    @Override
    public Collection<AttributeModifier> func_111122_c() {
        HashSet set = Sets.newHashSet();

        for (int i = 0; i < 3; i++) {
            set.addAll(this.getModifiersByOperation(i));
        }

        return set;
    }

    @Override
    public AttributeModifier getModifier(UUID uuid) {
        return this.mapByUUID.get(uuid);
    }

    @Override
    public boolean hasModifier(AttributeModifier modifier) {
        return this.mapByUUID.get(modifier.getID()) != null;
    }

    @Override
    public void applyModifier(AttributeModifier modifier) {
        if (this.getModifier(modifier.getID()) != null) {
            throw new IllegalArgumentException("Modifier is already applied on this attribute!");
        }

        Set set = this.mapByName.computeIfAbsent(modifier.getName(), name -> Sets.newHashSet());
        this.mapByOperation.get(modifier.getOperation()).add(modifier);
        set.add(modifier);
        this.mapByUUID.put(modifier.getID(), modifier);
        this.flagForUpdate();
    }

    protected void flagForUpdate() {
        this.needsUpdate = true;
        this.needsUpdateSpeed = true;
        this.attributeMap.func_180794_a(this);
    }

    @Override
    public void removeModifier(AttributeModifier modifier) {
        for (int i = 0; i < 3; i++) {
            Set set = this.mapByOperation.get(i);
            set.remove(modifier);
        }

        Set set1 = this.mapByName.get(modifier.getName());
        if (set1 != null) {
            set1.remove(modifier);
            if (set1.isEmpty()) {
                this.mapByName.remove(modifier.getName());
            }
        }

        this.mapByUUID.remove(modifier.getID());
        this.flagForUpdate();
    }

    @Override
    public void removeAllModifiers() {
        Collection collection = this.func_111122_c();
        if (collection != null) {
            for (AttributeModifier attributemodifier : (Iterable<AttributeModifier>)(Object)Lists.newArrayList(collection)) {
                this.removeModifier(attributemodifier);
            }
        }
    }

    @Override
    public void a(boolean includeSprinting, Collection<AttributeModifier> modifiers) {
        Collection currentModifiers = this.func_111122_c();
        if (currentModifiers != null) {
            for (AttributeModifier modifier : (Iterable<AttributeModifier>)(Object)Lists.newArrayList(currentModifiers)) {
                if (modifier.getID() != EntityLivingBase.sprintingSpeedBoostModifierUUID || includeSprinting || this.d(modifiers)) {
                    this.removeModifier(modifier);
                }
            }
        }
    }

    private boolean d(Collection<AttributeModifier> modifiers) {
        for (AttributeModifier modifier : modifiers) {
            if (modifier.getID().equals(EntityLivingBase.sprintingSpeedBoostModifierUUID)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public double getAttributeValue() {
        if (this.needsUpdate) {
            this.cachedValue = this.bX(false);
            this.needsUpdate = false;
        }

        return this.cachedValue;
    }

    @Override
    public double computeValue() {
        if (this.needsUpdateSpeed) {
            this.cachedValueSpeed = this.bX(true);
            this.needsUpdateSpeed = false;
        }

        return this.cachedValueSpeed;
    }

    private double bX(boolean ignoreSprintBoost) {
        double d0 = this.getBaseValue();

        for (AttributeModifier modifierOp0 : this.func_180375_b(0)) {
            d0 += modifierOp0.getAmount();
        }

        double d1 = d0;

        for (AttributeModifier modifierOp1 : this.func_180375_b(1)) {
            d1 += d0 * modifierOp1.getAmount();
        }

        for (AttributeModifier modifierOp2 : this.func_180375_b(2)) {
            if (modifierOp2.getAmount() % 0.2F != 0.0 || this.afE() || !ignoreSprintBoost) {
                d1 *= 1.0 + modifierOp2.getAmount();
            }
        }

        return this.genericAttribute.clampValue(d1);
    }

    private Collection<AttributeModifier> func_180375_b(int operation) {
        HashSet set = Sets.newHashSet(this.getModifiersByOperation(operation));

        for (IAttribute iattribute = this.genericAttribute.func_180372_d(); iattribute != null; iattribute = iattribute.func_180372_d()) {
            IAttributeInstance iattributeinstance = this.attributeMap.getAttributeInstance(iattribute);
            if (iattributeinstance != null) {
                set.addAll(iattributeinstance.getModifiersByOperation(operation));
            }
        }

        return set;
    }

    private boolean afE() {
        if (this.moduleCamera == null) {
            this.moduleCamera = MoonClass_ah.aJ().ak().f(CameraModule.class);
        }

        return !this.moduleCamera.cT() || !this.moduleCamera.qd.value();
    }
}

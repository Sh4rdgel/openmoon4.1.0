package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public abstract class ChatComponentStyle implements IChatComponent {
    protected List<IChatComponent> siblings = Lists.newArrayList();
    private ChatStyle style;

    @Override
    public IChatComponent appendSibling(IChatComponent component) {
        component.getChatStyle().setParentStyle(this.getChatStyle());
        this.siblings.add(component);
        return this;
    }

    @Override
    public List<IChatComponent> getSiblings() {
        return this.siblings;
    }

    @Override
    public IChatComponent appendText(String text) {
        return this.appendSibling(new ChatComponentText(text));
    }

    @Override
    public IChatComponent setChatStyle(ChatStyle style) {
        this.style = style;

        for (IChatComponent ichatcomponent : this.siblings) {
            ichatcomponent.getChatStyle().setParentStyle(this.getChatStyle());
        }

        return this;
    }

    @Override
    public ChatStyle getChatStyle() {
        if (this.style == null) {
            this.style = new ChatStyle();

            for (IChatComponent ichatcomponent : this.siblings) {
                ichatcomponent.getChatStyle().setParentStyle(this.style);
            }
        }

        return this.style;
    }

    @Override
    public Iterator<IChatComponent> iterator() {
        return Iterators.concat(Iterators.forArray(this), createDeepCopyIterator(this.siblings));
    }

    @Override
    public final String getUnformattedText() {
        StringBuilder stringbuilder = new StringBuilder();
        this.a(stringbuilder, false);
        return stringbuilder.toString();
    }

    @Override
    public final String getFormattedText() {
        StringBuilder stringbuilder = new StringBuilder();
        this.a(stringbuilder, true);
        return stringbuilder.toString();
    }

    protected void a(StringBuilder builder, boolean formatted) {
        a(builder, this, formatted);
        a(builder, this.siblings, formatted);
    }

    protected static void a(StringBuilder builder, List<IChatComponent> components, boolean formatted) {
        int i = 0;

        for (int size = components.size(); i < size; i++) {
            IChatComponent component = (IChatComponent)components.get(i);
            if (component instanceof ChatComponentStyle componentStyle) {
                componentStyle.a(builder, formatted);
            } else {
                for (IChatComponent child : component) {
                    a(builder, child, formatted);
                }
            }
        }
    }

    private static void a(StringBuilder builder, IChatComponent component, boolean formatted) {
        if (formatted) {
            builder.append(component.getChatStyle().getFormattingCode());
            builder.append(component.getUnformattedTextForChat());
            builder.append(EnumChatFormatting.RESET);
        } else {
            builder.append(component.getUnformattedTextForChat());
        }
    }

    public static Iterator<IChatComponent> createDeepCopyIterator(Iterable<IChatComponent> components) {
        Iterator<IChatComponent> iterator = Iterators.concat(Iterators.transform(components.iterator(), IChatComponent::iterator));
        return Iterators.transform(iterator, component -> {
            IChatComponent copy = component.createCopy();
            copy.setChatStyle(copy.getChatStyle().createDeepCopy());
            return copy;
        });
    }

    @Override
    public boolean equals(Object p_equals_1_) {
        if (this == p_equals_1_) {
            return true;
        } else {
            return !(p_equals_1_ instanceof ChatComponentStyle chatcomponentstyle) ? false : this.siblings.equals(chatcomponentstyle.siblings) && this.getChatStyle().equals(chatcomponentstyle.getChatStyle());
        }
    }

    @Override
    public int hashCode() {
        return 31 * this.style.hashCode() + this.siblings.hashCode();
    }

    @Override
    public String toString() {
        return "BaseComponent{style=" + this.style + ", siblings=" + this.siblings + "}";
    }
}

package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/data/details/DiscountBadge;", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "mark", "Lcom/expedia/cars/data/details/Mark;", TextNodeElement.JSON_PROPERTY_TEXT, "", "theme", "<init>", "(Lcom/expedia/cars/data/details/Icon;Lcom/expedia/cars/data/details/Mark;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getMark", "()Lcom/expedia/cars/data/details/Mark;", "getText", "()Ljava/lang/String;", "getTheme", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DiscountBadge {
    public static final int $stable = 8;
    private final Icon icon;

    @NotNull
    private final Mark mark;

    @NotNull
    private final String text;

    @NotNull
    private final String theme;

    public DiscountBadge(Icon icon, @NotNull Mark mark, @NotNull String text, @NotNull String theme) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.icon = icon;
        this.mark = mark;
        this.text = text;
        this.theme = theme;
    }

    public static /* synthetic */ DiscountBadge copy$default(DiscountBadge discountBadge, Icon icon, Mark mark, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            icon = discountBadge.icon;
        }
        if ((i14 & 2) != 0) {
            mark = discountBadge.mark;
        }
        if ((i14 & 4) != 0) {
            str = discountBadge.text;
        }
        if ((i14 & 8) != 0) {
            str2 = discountBadge.theme;
        }
        return discountBadge.copy(icon, mark, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Mark getMark() {
        return this.mark;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final DiscountBadge copy(Icon icon, @NotNull Mark mark, @NotNull String text, @NotNull String theme) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(theme, "theme");
        return new DiscountBadge(icon, mark, text, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountBadge)) {
            return false;
        }
        DiscountBadge discountBadge = (DiscountBadge) other;
        return Intrinsics.m123810e(this.icon, discountBadge.icon) && Intrinsics.m123810e(this.mark, discountBadge.mark) && Intrinsics.m123810e(this.text, discountBadge.text) && Intrinsics.m123810e(this.theme, discountBadge.theme);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final Mark getMark() {
        return this.mark;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    public int hashCode() {
        Icon icon = this.icon;
        return ((((((icon == null ? 0 : icon.hashCode()) * 31) + this.mark.hashCode()) * 31) + this.text.hashCode()) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscountBadge(icon=" + this.icon + ", mark=" + this.mark + ", text=" + this.text + ", theme=" + this.theme + ")";
    }
}

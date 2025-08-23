package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lxe3/c;", "", "", "iconToken", "iconTint", "Lpc3/a;", "iconSize", "", PillElement.JSON_PROPERTY_LABEL, "Lmd3/a;", "style", "<init>", "(IILpc3/a;Ljava/lang/String;Lmd3/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lpc3/a;", "()Lpc3/a;", "d", "Ljava/lang/String;", "e", "Lmd3/a;", "()Lmd3/a;", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.c, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class IconTextMessage {

    /* renamed from: f */
    public static final int f341233f = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int iconToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int iconTint;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC59867a iconSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a style;

    public IconTextMessage(int i14, int i15, @NotNull EnumC59867a iconSize, @NotNull String label, @NotNull AbstractC52073a style) {
        Intrinsics.checkNotNullParameter(iconSize, "iconSize");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(style, "style");
        this.iconToken = i14;
        this.iconTint = i15;
        this.iconSize = iconSize;
        this.label = label;
        this.style = style;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC59867a getIconSize() {
        return this.iconSize;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconTint() {
        return this.iconTint;
    }

    /* renamed from: c, reason: from getter */
    public final int getIconToken() {
        return this.iconToken;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC52073a getStyle() {
        return this.style;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconTextMessage)) {
            return false;
        }
        IconTextMessage iconTextMessage = (IconTextMessage) other;
        return this.iconToken == iconTextMessage.iconToken && this.iconTint == iconTextMessage.iconTint && this.iconSize == iconTextMessage.iconSize && Intrinsics.m123810e(this.label, iconTextMessage.label) && Intrinsics.m123810e(this.style, iconTextMessage.style);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.iconToken) * 31) + Integer.hashCode(this.iconTint)) * 31) + this.iconSize.hashCode()) * 31) + this.label.hashCode()) * 31) + this.style.hashCode();
    }

    @NotNull
    public String toString() {
        return "IconTextMessage(iconToken=" + this.iconToken + ", iconTint=" + this.iconTint + ", iconSize=" + this.iconSize + ", label=" + this.label + ", style=" + this.style + ")";
    }
}

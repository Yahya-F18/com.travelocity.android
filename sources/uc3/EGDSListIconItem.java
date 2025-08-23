package uc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uc3.AbstractC75455g;

/* compiled from: EGDSListContent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Luc3/c;", "", "", "iconRes", "", TextNodeElement.JSON_PROPERTY_TEXT, "Luc3/g;", "itemStyle", "<init>", "(ILjava/lang/String;Luc3/g;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luc3/g;", "()Luc3/g;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: uc3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSListIconItem implements InterfaceC75450b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int iconRes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC75455g itemStyle;

    public EGDSListIconItem(int i14, @NotNull String text, @NotNull AbstractC75455g itemStyle) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(itemStyle, "itemStyle");
        this.iconRes = i14;
        this.text = text;
        this.itemStyle = itemStyle;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC75455g getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSListIconItem)) {
            return false;
        }
        EGDSListIconItem eGDSListIconItem = (EGDSListIconItem) other;
        return this.iconRes == eGDSListIconItem.iconRes && Intrinsics.m123810e(this.text, eGDSListIconItem.text) && Intrinsics.m123810e(this.itemStyle, eGDSListIconItem.itemStyle);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.iconRes) * 31) + this.text.hashCode()) * 31) + this.itemStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSListIconItem(iconRes=" + this.iconRes + ", text=" + this.text + ", itemStyle=" + this.itemStyle + ")";
    }

    public /* synthetic */ EGDSListIconItem(int i14, String str, AbstractC75455g abstractC75455g, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, (i15 & 4) != 0 ? AbstractC75455g.e.f305540a : abstractC75455g);
    }
}

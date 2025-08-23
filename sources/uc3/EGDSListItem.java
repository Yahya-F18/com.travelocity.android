package uc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uc3.AbstractC75455g;

/* compiled from: EGDSListContent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luc3/d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Luc3/g;", "itemStyle", "<init>", "(Ljava/lang/String;Luc3/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luc3/g;", "()Luc3/g;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: uc3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSListItem implements InterfaceC75450b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC75455g itemStyle;

    public EGDSListItem(@NotNull String text, @NotNull AbstractC75455g itemStyle) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(itemStyle, "itemStyle");
        this.text = text;
        this.itemStyle = itemStyle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC75455g getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSListItem)) {
            return false;
        }
        EGDSListItem eGDSListItem = (EGDSListItem) other;
        return Intrinsics.m123810e(this.text, eGDSListItem.text) && Intrinsics.m123810e(this.itemStyle, eGDSListItem.itemStyle);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.itemStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSListItem(text=" + this.text + ", itemStyle=" + this.itemStyle + ")";
    }

    public /* synthetic */ EGDSListItem(String str, AbstractC75455g abstractC75455g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? AbstractC75455g.e.f305540a : abstractC75455g);
    }
}

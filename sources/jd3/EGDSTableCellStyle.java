package jd3;

import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, m122960d2 = {"Ljd3/i;", "", "Landroidx/compose/ui/c;", "alignment", "", TextElement.JSON_PROPERTY_WEIGHT, "Ll2/h;", "widthForScrollableCell", "<init>", "(Landroidx/compose/ui/c;FLl2/h;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/c;", "()Landroidx/compose/ui/c;", "b", "F", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/h;", "()Ll2/h;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.i, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableCellStyle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3070c alignment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float weight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C42759h widthForScrollableCell;

    public /* synthetic */ EGDSTableCellStyle(InterfaceC3070c interfaceC3070c, float f14, C42759h c42759h, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3070c, f14, c42759h);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    /* renamed from: b, reason: from getter */
    public final float getWeight() {
        return this.weight;
    }

    /* renamed from: c, reason: from getter */
    public final C42759h getWidthForScrollableCell() {
        return this.widthForScrollableCell;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTableCellStyle)) {
            return false;
        }
        EGDSTableCellStyle eGDSTableCellStyle = (EGDSTableCellStyle) other;
        return Intrinsics.m123810e(this.alignment, eGDSTableCellStyle.alignment) && Float.compare(this.weight, eGDSTableCellStyle.weight) == 0 && Intrinsics.m123810e(this.widthForScrollableCell, eGDSTableCellStyle.widthForScrollableCell);
    }

    public int hashCode() {
        int iHashCode = ((this.alignment.hashCode() * 31) + Float.hashCode(this.weight)) * 31;
        C42759h c42759h = this.widthForScrollableCell;
        return iHashCode + (c42759h == null ? 0 : C42759h.m134765t(c42759h.m134769v()));
    }

    @NotNull
    public String toString() {
        return "EGDSTableCellStyle(alignment=" + this.alignment + ", weight=" + this.weight + ", widthForScrollableCell=" + this.widthForScrollableCell + ")";
    }

    public EGDSTableCellStyle(InterfaceC3070c alignment, float f14, C42759h c42759h) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.alignment = alignment;
        this.weight = f14;
        this.widthForScrollableCell = c42759h;
    }

    public /* synthetic */ EGDSTableCellStyle(InterfaceC3070c interfaceC3070c, float f14, C42759h c42759h, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c, (i14 & 2) != 0 ? 1.0f : f14, (i14 & 4) != 0 ? null : c42759h, null);
    }
}

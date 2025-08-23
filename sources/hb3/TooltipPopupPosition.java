package hb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;

/* compiled from: EGDSToolTip.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, m122960d2 = {"Lhb3/j;", "", "Ll2/n;", "offset", "Lhb3/h;", "alignment", "", "centerPositionX", "<init>", "(JLhb3/h;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "b", "Lhb3/h;", "()Lhb3/h;", "F", "()F", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hb3.j, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TooltipPopupPosition {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long offset;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC31811h alignment;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float centerPositionX;

    public /* synthetic */ TooltipPopupPosition(long j14, EnumC31811h enumC31811h, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, enumC31811h, f14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC31811h getAlignment() {
        return this.alignment;
    }

    /* renamed from: b, reason: from getter */
    public final float getCenterPositionX() {
        return this.centerPositionX;
    }

    /* renamed from: c, reason: from getter */
    public final long getOffset() {
        return this.offset;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipPopupPosition)) {
            return false;
        }
        TooltipPopupPosition tooltipPopupPosition = (TooltipPopupPosition) other;
        return C42765n.m134809i(this.offset, tooltipPopupPosition.offset) && this.alignment == tooltipPopupPosition.alignment && Float.compare(this.centerPositionX, tooltipPopupPosition.centerPositionX) == 0;
    }

    public int hashCode() {
        return (((C42765n.m134812l(this.offset) * 31) + this.alignment.hashCode()) * 31) + Float.hashCode(this.centerPositionX);
    }

    @NotNull
    public String toString() {
        return "TooltipPopupPosition(offset=" + C42765n.m134815o(this.offset) + ", alignment=" + this.alignment + ", centerPositionX=" + this.centerPositionX + ")";
    }

    public TooltipPopupPosition(long j14, EnumC31811h alignment, float f14) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.offset = j14;
        this.alignment = alignment;
        this.centerPositionX = f14;
    }

    public /* synthetic */ TooltipPopupPosition(long j14, EnumC31811h enumC31811h, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C42766o.m134819a(0, 0) : j14, (i14 & 2) != 0 ? EnumC31811h.f119552e : enumC31811h, (i14 & 4) != 0 ? 0.0f : f14, null);
    }
}

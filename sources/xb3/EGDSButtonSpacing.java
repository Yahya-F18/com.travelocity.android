package xb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSButtonSize.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxb3/i;", "", "Lxb3/j;", "outerSpacing", "innerSpacing", "<init>", "(Lxb3/j;Lxb3/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxb3/j;", "b", "()Lxb3/j;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xb3.i, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSButtonSpacing {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSButtonSpacingDimens outerSpacing;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSButtonSpacingDimens innerSpacing;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSButtonSpacing() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final EGDSButtonSpacingDimens getInnerSpacing() {
        return this.innerSpacing;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSButtonSpacingDimens getOuterSpacing() {
        return this.outerSpacing;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSButtonSpacing)) {
            return false;
        }
        EGDSButtonSpacing eGDSButtonSpacing = (EGDSButtonSpacing) other;
        return Intrinsics.m123810e(this.outerSpacing, eGDSButtonSpacing.outerSpacing) && Intrinsics.m123810e(this.innerSpacing, eGDSButtonSpacing.innerSpacing);
    }

    public int hashCode() {
        EGDSButtonSpacingDimens eGDSButtonSpacingDimens = this.outerSpacing;
        int iHashCode = (eGDSButtonSpacingDimens == null ? 0 : eGDSButtonSpacingDimens.hashCode()) * 31;
        EGDSButtonSpacingDimens eGDSButtonSpacingDimens2 = this.innerSpacing;
        return iHashCode + (eGDSButtonSpacingDimens2 != null ? eGDSButtonSpacingDimens2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSButtonSpacing(outerSpacing=" + this.outerSpacing + ", innerSpacing=" + this.innerSpacing + ")";
    }

    public EGDSButtonSpacing(EGDSButtonSpacingDimens eGDSButtonSpacingDimens, EGDSButtonSpacingDimens eGDSButtonSpacingDimens2) {
        this.outerSpacing = eGDSButtonSpacingDimens;
        this.innerSpacing = eGDSButtonSpacingDimens2;
    }

    public /* synthetic */ EGDSButtonSpacing(EGDSButtonSpacingDimens eGDSButtonSpacingDimens, EGDSButtonSpacingDimens eGDSButtonSpacingDimens2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSButtonSpacingDimens, (i14 & 2) != 0 ? null : eGDSButtonSpacingDimens2);
    }
}

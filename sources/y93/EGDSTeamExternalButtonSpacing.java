package y93;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamExternalButtonSize.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Ly93/f;", "", "Ly93/g;", "outerSpacing", "innerSpacing", "<init>", "(Ly93/g;Ly93/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly93/g;", "getOuterSpacing", "()Ly93/g;", "b", "getInnerSpacing", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: y93.f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTeamExternalButtonSpacing {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSTeamExternalButtonSpacingDimens outerSpacing;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSTeamExternalButtonSpacingDimens innerSpacing;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamExternalButtonSpacing() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamExternalButtonSpacing)) {
            return false;
        }
        EGDSTeamExternalButtonSpacing eGDSTeamExternalButtonSpacing = (EGDSTeamExternalButtonSpacing) other;
        return Intrinsics.m123810e(this.outerSpacing, eGDSTeamExternalButtonSpacing.outerSpacing) && Intrinsics.m123810e(this.innerSpacing, eGDSTeamExternalButtonSpacing.innerSpacing);
    }

    public int hashCode() {
        EGDSTeamExternalButtonSpacingDimens eGDSTeamExternalButtonSpacingDimens = this.outerSpacing;
        int iHashCode = (eGDSTeamExternalButtonSpacingDimens == null ? 0 : eGDSTeamExternalButtonSpacingDimens.hashCode()) * 31;
        EGDSTeamExternalButtonSpacingDimens eGDSTeamExternalButtonSpacingDimens2 = this.innerSpacing;
        return iHashCode + (eGDSTeamExternalButtonSpacingDimens2 != null ? eGDSTeamExternalButtonSpacingDimens2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamExternalButtonSpacing(outerSpacing=" + this.outerSpacing + ", innerSpacing=" + this.innerSpacing + ")";
    }

    public EGDSTeamExternalButtonSpacing(EGDSTeamExternalButtonSpacingDimens eGDSTeamExternalButtonSpacingDimens, EGDSTeamExternalButtonSpacingDimens eGDSTeamExternalButtonSpacingDimens2) {
        this.outerSpacing = eGDSTeamExternalButtonSpacingDimens;
        this.innerSpacing = eGDSTeamExternalButtonSpacingDimens2;
    }

    public /* synthetic */ EGDSTeamExternalButtonSpacing(EGDSTeamExternalButtonSpacingDimens eGDSTeamExternalButtonSpacingDimens, EGDSTeamExternalButtonSpacingDimens eGDSTeamExternalButtonSpacingDimens2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSTeamExternalButtonSpacingDimens, (i14 & 2) != 0 ? null : eGDSTeamExternalButtonSpacingDimens2);
    }
}

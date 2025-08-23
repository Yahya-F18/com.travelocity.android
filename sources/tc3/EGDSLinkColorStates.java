package tc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkType.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ltc3/e;", "", "Ltc3/f;", "defaultColors", "visitedColors", "<init>", "(Ltc3/f;Ltc3/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltc3/f;", "()Ltc3/f;", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSLinkColorStates {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSLinkColors defaultColors;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSLinkColors visitedColors;

    public EGDSLinkColorStates(@NotNull EGDSLinkColors defaultColors, EGDSLinkColors eGDSLinkColors) {
        Intrinsics.checkNotNullParameter(defaultColors, "defaultColors");
        this.defaultColors = defaultColors;
        this.visitedColors = eGDSLinkColors;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSLinkColors getDefaultColors() {
        return this.defaultColors;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSLinkColors getVisitedColors() {
        return this.visitedColors;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSLinkColorStates)) {
            return false;
        }
        EGDSLinkColorStates eGDSLinkColorStates = (EGDSLinkColorStates) other;
        return Intrinsics.m123810e(this.defaultColors, eGDSLinkColorStates.defaultColors) && Intrinsics.m123810e(this.visitedColors, eGDSLinkColorStates.visitedColors);
    }

    public int hashCode() {
        int iHashCode = this.defaultColors.hashCode() * 31;
        EGDSLinkColors eGDSLinkColors = this.visitedColors;
        return iHashCode + (eGDSLinkColors == null ? 0 : eGDSLinkColors.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSLinkColorStates(defaultColors=" + this.defaultColors + ", visitedColors=" + this.visitedColors + ")";
    }

    public /* synthetic */ EGDSLinkColorStates(EGDSLinkColors eGDSLinkColors, EGDSLinkColors eGDSLinkColors2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSLinkColors, (i14 & 2) != 0 ? null : eGDSLinkColors2);
    }
}

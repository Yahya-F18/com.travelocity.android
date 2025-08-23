package gc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailsCardData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lgc2/h;", "", "Lge/r7;", "badge", "Lgc2/g;", "primary", "Lge/c9;", "airlineName", "<init>", "(Lge/r7;Lgc2/g;Lge/c9;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/r7;", "b", "()Lge/r7;", "Lgc2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lgc2/g;", "Lge/c9;", "()Lge/c9;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc2.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SelectedBundlePrimarySection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge badge;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductContentsPrimary primary;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText airlineName;

    public SelectedBundlePrimarySection(EgdsStandardBadge egdsStandardBadge, @NotNull ProductContentsPrimary primary, EgdsStylizedText egdsStylizedText) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.badge = egdsStandardBadge;
        this.primary = primary;
        this.airlineName = egdsStylizedText;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStylizedText getAirlineName() {
        return this.airlineName;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStandardBadge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ProductContentsPrimary getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedBundlePrimarySection)) {
            return false;
        }
        SelectedBundlePrimarySection selectedBundlePrimarySection = (SelectedBundlePrimarySection) other;
        return Intrinsics.m123810e(this.badge, selectedBundlePrimarySection.badge) && Intrinsics.m123810e(this.primary, selectedBundlePrimarySection.primary) && Intrinsics.m123810e(this.airlineName, selectedBundlePrimarySection.airlineName);
    }

    public int hashCode() {
        EgdsStandardBadge egdsStandardBadge = this.badge;
        int iHashCode = (((egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode()) * 31) + this.primary.hashCode()) * 31;
        EgdsStylizedText egdsStylizedText = this.airlineName;
        return iHashCode + (egdsStylizedText != null ? egdsStylizedText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelectedBundlePrimarySection(badge=" + this.badge + ", primary=" + this.primary + ", airlineName=" + this.airlineName + ")";
    }
}

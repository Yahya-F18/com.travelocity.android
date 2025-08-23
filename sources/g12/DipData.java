package g12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DipData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lg12/b;", "", "", "dipHeading", "Lke/l;", "dipAnalytics", "", "Lg12/c;", "dipPopularDestinations", "<init>", "(Ljava/lang/String;Lke/l;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g12.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DipData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipHeading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics dipAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DipDestinations> dipPopularDestinations;

    public DipData(@NotNull String dipHeading, @NotNull ClientSideAnalytics dipAnalytics, @NotNull List<DipDestinations> dipPopularDestinations) {
        Intrinsics.checkNotNullParameter(dipHeading, "dipHeading");
        Intrinsics.checkNotNullParameter(dipAnalytics, "dipAnalytics");
        Intrinsics.checkNotNullParameter(dipPopularDestinations, "dipPopularDestinations");
        this.dipHeading = dipHeading;
        this.dipAnalytics = dipAnalytics;
        this.dipPopularDestinations = dipPopularDestinations;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getDipAnalytics() {
        return this.dipAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDipHeading() {
        return this.dipHeading;
    }

    @NotNull
    /* renamed from: c */
    public final List<DipDestinations> m85592c() {
        return this.dipPopularDestinations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DipData)) {
            return false;
        }
        DipData dipData = (DipData) other;
        return Intrinsics.m123810e(this.dipHeading, dipData.dipHeading) && Intrinsics.m123810e(this.dipAnalytics, dipData.dipAnalytics) && Intrinsics.m123810e(this.dipPopularDestinations, dipData.dipPopularDestinations);
    }

    public int hashCode() {
        return (((this.dipHeading.hashCode() * 31) + this.dipAnalytics.hashCode()) * 31) + this.dipPopularDestinations.hashCode();
    }

    @NotNull
    public String toString() {
        return "DipData(dipHeading=" + this.dipHeading + ", dipAnalytics=" + this.dipAnalytics + ", dipPopularDestinations=" + this.dipPopularDestinations + ")";
    }
}

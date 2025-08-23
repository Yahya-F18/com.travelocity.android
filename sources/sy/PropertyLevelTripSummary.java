package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyLevelTripSummary.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsy/tl;", "Lma/m0;", "Lsy/tl$a;", "tripSummary", "<init>", "(Lsy/tl$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/tl$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/tl$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.tl, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyLevelTripSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripSummary tripSummary;

    /* compiled from: PropertyLevelTripSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/tl$a;", "", "", "__typename", "Lsy/sz;", "tripSummaryContent", "<init>", "(Ljava/lang/String;Lsy/sz;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/sz;", "()Lsy/sz;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.tl$a, reason: from toString */
    public static final /* data */ class TripSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripSummaryContent tripSummaryContent;

        public TripSummary(@NotNull String __typename, @NotNull TripSummaryContent tripSummaryContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripSummaryContent, "tripSummaryContent");
            this.__typename = __typename;
            this.tripSummaryContent = tripSummaryContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripSummaryContent getTripSummaryContent() {
            return this.tripSummaryContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripSummary)) {
                return false;
            }
            TripSummary tripSummary = (TripSummary) other;
            return Intrinsics.m123810e(this.__typename, tripSummary.__typename) && Intrinsics.m123810e(this.tripSummaryContent, tripSummary.tripSummaryContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripSummaryContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripSummary(__typename=" + this.__typename + ", tripSummaryContent=" + this.tripSummaryContent + ")";
        }
    }

    public PropertyLevelTripSummary(TripSummary tripSummary) {
        this.tripSummary = tripSummary;
    }

    /* renamed from: a, reason: from getter */
    public final TripSummary getTripSummary() {
        return this.tripSummary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PropertyLevelTripSummary) && Intrinsics.m123810e(this.tripSummary, ((PropertyLevelTripSummary) other).tripSummary);
    }

    public int hashCode() {
        TripSummary tripSummary = this.tripSummary;
        if (tripSummary == null) {
            return 0;
        }
        return tripSummary.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyLevelTripSummary(tripSummary=" + this.tripSummary + ")";
    }
}

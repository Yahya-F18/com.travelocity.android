package p517pq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsStandardFareLoadingFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/o0;", "Lma/m0;", "", "Lpq/o0$a;", "journeyHighlights", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.o0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsStandardFareLoadingFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyHighlight> journeyHighlights;

    /* compiled from: FlightsStandardFareLoadingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/o0$a;", "", "", "__typename", "Lpq/i1;", "standardOfferJourneyHighlights", "<init>", "(Ljava/lang/String;Lpq/i1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpq/i1;", "()Lpq/i1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.o0$a, reason: from toString */
    public static final /* data */ class JourneyHighlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final StandardOfferJourneyHighlights standardOfferJourneyHighlights;

        public JourneyHighlight(@NotNull String __typename, @NotNull StandardOfferJourneyHighlights standardOfferJourneyHighlights) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(standardOfferJourneyHighlights, "standardOfferJourneyHighlights");
            this.__typename = __typename;
            this.standardOfferJourneyHighlights = standardOfferJourneyHighlights;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final StandardOfferJourneyHighlights getStandardOfferJourneyHighlights() {
            return this.standardOfferJourneyHighlights;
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
            if (!(other instanceof JourneyHighlight)) {
                return false;
            }
            JourneyHighlight journeyHighlight = (JourneyHighlight) other;
            return Intrinsics.m123810e(this.__typename, journeyHighlight.__typename) && Intrinsics.m123810e(this.standardOfferJourneyHighlights, journeyHighlight.standardOfferJourneyHighlights);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.standardOfferJourneyHighlights.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyHighlight(__typename=" + this.__typename + ", standardOfferJourneyHighlights=" + this.standardOfferJourneyHighlights + ")";
        }
    }

    public FlightsStandardFareLoadingFragment(@NotNull List<JourneyHighlight> journeyHighlights) {
        Intrinsics.checkNotNullParameter(journeyHighlights, "journeyHighlights");
        this.journeyHighlights = journeyHighlights;
    }

    @NotNull
    /* renamed from: a */
    public final List<JourneyHighlight> m190111a() {
        return this.journeyHighlights;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsStandardFareLoadingFragment) && Intrinsics.m123810e(this.journeyHighlights, ((FlightsStandardFareLoadingFragment) other).journeyHighlights);
    }

    public int hashCode() {
        return this.journeyHighlights.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsStandardFareLoadingFragment(journeyHighlights=" + this.journeyHighlights + ")";
    }
}

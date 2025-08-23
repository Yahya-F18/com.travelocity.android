package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;

/* compiled from: FlightsChangeAndCancellationFeesFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001eB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006 "}, m122960d2 = {"Lwr/d5;", "Lma/m0;", "", "heading", "", "Lwr/d5$a;", "changeAndCancellationDetails", "Lwr/d5$b;", "displayAnalytics", "__typename", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.d5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsChangeAndCancellationFeesFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ChangeAndCancellationDetail> changeAndCancellationDetails;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsChangeAndCancellationFeesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/d5$a;", "", "", "__typename", "Lwr/aa;", "flightsJourneySummaryLabelAndValueFragment", "<init>", "(Ljava/lang/String;Lwr/aa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/aa;", "()Lwr/aa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.d5$a, reason: from toString */
    public static final /* data */ class ChangeAndCancellationDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySummaryLabelAndValueFragment flightsJourneySummaryLabelAndValueFragment;

        public ChangeAndCancellationDetail(@NotNull String __typename, @NotNull FlightsJourneySummaryLabelAndValueFragment flightsJourneySummaryLabelAndValueFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySummaryLabelAndValueFragment, "flightsJourneySummaryLabelAndValueFragment");
            this.__typename = __typename;
            this.flightsJourneySummaryLabelAndValueFragment = flightsJourneySummaryLabelAndValueFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneySummaryLabelAndValueFragment getFlightsJourneySummaryLabelAndValueFragment() {
            return this.flightsJourneySummaryLabelAndValueFragment;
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
            if (!(other instanceof ChangeAndCancellationDetail)) {
                return false;
            }
            ChangeAndCancellationDetail changeAndCancellationDetail = (ChangeAndCancellationDetail) other;
            return Intrinsics.m123810e(this.__typename, changeAndCancellationDetail.__typename) && Intrinsics.m123810e(this.flightsJourneySummaryLabelAndValueFragment, changeAndCancellationDetail.flightsJourneySummaryLabelAndValueFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySummaryLabelAndValueFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeAndCancellationDetail(__typename=" + this.__typename + ", flightsJourneySummaryLabelAndValueFragment=" + this.flightsJourneySummaryLabelAndValueFragment + ")";
        }
    }

    /* compiled from: FlightsChangeAndCancellationFeesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/d5$b;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.d5$b, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.flightsAnalytics, displayAnalytic.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    public FlightsChangeAndCancellationFeesFragment(@NotNull String heading, @NotNull List<ChangeAndCancellationDetail> changeAndCancellationDetails, List<DisplayAnalytic> list, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(changeAndCancellationDetails, "changeAndCancellationDetails");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.heading = heading;
        this.changeAndCancellationDetails = changeAndCancellationDetails;
        this.displayAnalytics = list;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final List<ChangeAndCancellationDetail> m253962a() {
        return this.changeAndCancellationDetails;
    }

    /* renamed from: b */
    public final List<DisplayAnalytic> m253963b() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsChangeAndCancellationFeesFragment)) {
            return false;
        }
        FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment = (FlightsChangeAndCancellationFeesFragment) other;
        return Intrinsics.m123810e(this.heading, flightsChangeAndCancellationFeesFragment.heading) && Intrinsics.m123810e(this.changeAndCancellationDetails, flightsChangeAndCancellationFeesFragment.changeAndCancellationDetails) && Intrinsics.m123810e(this.displayAnalytics, flightsChangeAndCancellationFeesFragment.displayAnalytics) && Intrinsics.m123810e(this.__typename, flightsChangeAndCancellationFeesFragment.__typename);
    }

    public int hashCode() {
        int iHashCode = ((this.heading.hashCode() * 31) + this.changeAndCancellationDetails.hashCode()) * 31;
        List<DisplayAnalytic> list = this.displayAnalytics;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsChangeAndCancellationFeesFragment(heading=" + this.heading + ", changeAndCancellationDetails=" + this.changeAndCancellationDetails + ", displayAnalytics=" + this.displayAnalytics + ", __typename=" + this.__typename + ")";
    }
}

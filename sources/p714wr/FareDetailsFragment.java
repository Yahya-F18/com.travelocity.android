package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.BaggageInformation;

/* compiled from: FareDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001b\u001fB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lwr/j1;", "Lma/m0;", "Lwr/j1$c;", "fareSummary", "Lwr/j1$a;", "changeAndCancellationFees", "Lwr/j1$b;", "defaultBaggageInformation", "<init>", "(Lwr/j1$c;Lwr/j1$a;Lwr/j1$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/j1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/j1$c;", "e", "Lwr/j1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/j1$a;", PhoneLaunchActivity.TAG, "Lwr/j1$b;", "b", "()Lwr/j1$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.j1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FareDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FareSummary fareSummary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ChangeAndCancellationFees changeAndCancellationFees;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DefaultBaggageInformation defaultBaggageInformation;

    /* compiled from: FareDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/j1$a;", "", "", "__typename", "Lwr/d5;", "flightsChangeAndCancellationFeesFragment", "<init>", "(Ljava/lang/String;Lwr/d5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/d5;", "()Lwr/d5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.j1$a, reason: from toString */
    public static final /* data */ class ChangeAndCancellationFees {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment;

        public ChangeAndCancellationFees(@NotNull String __typename, @NotNull FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsChangeAndCancellationFeesFragment, "flightsChangeAndCancellationFeesFragment");
            this.__typename = __typename;
            this.flightsChangeAndCancellationFeesFragment = flightsChangeAndCancellationFeesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsChangeAndCancellationFeesFragment getFlightsChangeAndCancellationFeesFragment() {
            return this.flightsChangeAndCancellationFeesFragment;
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
            if (!(other instanceof ChangeAndCancellationFees)) {
                return false;
            }
            ChangeAndCancellationFees changeAndCancellationFees = (ChangeAndCancellationFees) other;
            return Intrinsics.m123810e(this.__typename, changeAndCancellationFees.__typename) && Intrinsics.m123810e(this.flightsChangeAndCancellationFeesFragment, changeAndCancellationFees.flightsChangeAndCancellationFeesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsChangeAndCancellationFeesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeAndCancellationFees(__typename=" + this.__typename + ", flightsChangeAndCancellationFeesFragment=" + this.flightsChangeAndCancellationFeesFragment + ")";
        }
    }

    /* compiled from: FareDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/j1$b;", "", "", "__typename", "Llq/a;", "baggageInformation", "<init>", "(Ljava/lang/String;Llq/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a;", "()Llq/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.j1$b, reason: from toString */
    public static final /* data */ class DefaultBaggageInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaggageInformation baggageInformation;

        public DefaultBaggageInformation(@NotNull String __typename, @NotNull BaggageInformation baggageInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(baggageInformation, "baggageInformation");
            this.__typename = __typename;
            this.baggageInformation = baggageInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BaggageInformation getBaggageInformation() {
            return this.baggageInformation;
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
            if (!(other instanceof DefaultBaggageInformation)) {
                return false;
            }
            DefaultBaggageInformation defaultBaggageInformation = (DefaultBaggageInformation) other;
            return Intrinsics.m123810e(this.__typename, defaultBaggageInformation.__typename) && Intrinsics.m123810e(this.baggageInformation, defaultBaggageInformation.baggageInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.baggageInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "DefaultBaggageInformation(__typename=" + this.__typename + ", baggageInformation=" + this.baggageInformation + ")";
        }
    }

    /* compiled from: FareDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/j1$c;", "", "", "__typename", "Lwr/s1;", "fareJourneySummaryFragment", "<init>", "(Ljava/lang/String;Lwr/s1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/s1;", "()Lwr/s1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.j1$c, reason: from toString */
    public static final /* data */ class FareSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareJourneySummaryFragment fareJourneySummaryFragment;

        public FareSummary(@NotNull String __typename, @NotNull FareJourneySummaryFragment fareJourneySummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fareJourneySummaryFragment, "fareJourneySummaryFragment");
            this.__typename = __typename;
            this.fareJourneySummaryFragment = fareJourneySummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FareJourneySummaryFragment getFareJourneySummaryFragment() {
            return this.fareJourneySummaryFragment;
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
            if (!(other instanceof FareSummary)) {
                return false;
            }
            FareSummary fareSummary = (FareSummary) other;
            return Intrinsics.m123810e(this.__typename, fareSummary.__typename) && Intrinsics.m123810e(this.fareJourneySummaryFragment, fareSummary.fareJourneySummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fareJourneySummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FareSummary(__typename=" + this.__typename + ", fareJourneySummaryFragment=" + this.fareJourneySummaryFragment + ")";
        }
    }

    public FareDetailsFragment(FareSummary fareSummary, ChangeAndCancellationFees changeAndCancellationFees, DefaultBaggageInformation defaultBaggageInformation) {
        this.fareSummary = fareSummary;
        this.changeAndCancellationFees = changeAndCancellationFees;
        this.defaultBaggageInformation = defaultBaggageInformation;
    }

    /* renamed from: a, reason: from getter */
    public final ChangeAndCancellationFees getChangeAndCancellationFees() {
        return this.changeAndCancellationFees;
    }

    /* renamed from: b, reason: from getter */
    public final DefaultBaggageInformation getDefaultBaggageInformation() {
        return this.defaultBaggageInformation;
    }

    /* renamed from: c, reason: from getter */
    public final FareSummary getFareSummary() {
        return this.fareSummary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareDetailsFragment)) {
            return false;
        }
        FareDetailsFragment fareDetailsFragment = (FareDetailsFragment) other;
        return Intrinsics.m123810e(this.fareSummary, fareDetailsFragment.fareSummary) && Intrinsics.m123810e(this.changeAndCancellationFees, fareDetailsFragment.changeAndCancellationFees) && Intrinsics.m123810e(this.defaultBaggageInformation, fareDetailsFragment.defaultBaggageInformation);
    }

    public int hashCode() {
        FareSummary fareSummary = this.fareSummary;
        int iHashCode = (fareSummary == null ? 0 : fareSummary.hashCode()) * 31;
        ChangeAndCancellationFees changeAndCancellationFees = this.changeAndCancellationFees;
        int iHashCode2 = (iHashCode + (changeAndCancellationFees == null ? 0 : changeAndCancellationFees.hashCode())) * 31;
        DefaultBaggageInformation defaultBaggageInformation = this.defaultBaggageInformation;
        return iHashCode2 + (defaultBaggageInformation != null ? defaultBaggageInformation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FareDetailsFragment(fareSummary=" + this.fareSummary + ", changeAndCancellationFees=" + this.changeAndCancellationFees + ", defaultBaggageInformation=" + this.defaultBaggageInformation + ")";
    }
}

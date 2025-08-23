package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPriceLockup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p813zj.FlightsPriceDisplayFragment;

/* compiled from: FlightsPMPJourneyFareFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0019\u001d!\u0017B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%¨\u0006&"}, m122960d2 = {"Llq/fc;", "Lma/m0;", "Llq/fc$c;", "priceMatchPromiseToggleCard", "Llq/fc$a;", "priceDisplay", "Llq/fc$b;", "priceLockupWithPMP", "Llq/fc$d;", "selectFareActionWithPMP", "<init>", "(Llq/fc$c;Llq/fc$a;Llq/fc$b;Llq/fc$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/fc$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/fc$c;", "e", "Llq/fc$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/fc$a;", PhoneLaunchActivity.TAG, "Llq/fc$b;", "b", "()Llq/fc$b;", "g", "Llq/fc$d;", "()Llq/fc$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.fc, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsPMPJourneyFareFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PriceMatchPromiseToggleCard priceMatchPromiseToggleCard;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PriceDisplay priceDisplay;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceLockupWithPMP priceLockupWithPMP;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectFareActionWithPMP selectFareActionWithPMP;

    /* compiled from: FlightsPMPJourneyFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/fc$a;", "", "", "__typename", "Lzj/o0;", "flightsPriceDisplayFragment", "<init>", "(Ljava/lang/String;Lzj/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/o0;", "()Lzj/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.fc$a, reason: from toString */
    public static final /* data */ class PriceDisplay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPriceDisplayFragment flightsPriceDisplayFragment;

        public PriceDisplay(@NotNull String __typename, @NotNull FlightsPriceDisplayFragment flightsPriceDisplayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPriceDisplayFragment, "flightsPriceDisplayFragment");
            this.__typename = __typename;
            this.flightsPriceDisplayFragment = flightsPriceDisplayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPriceDisplayFragment getFlightsPriceDisplayFragment() {
            return this.flightsPriceDisplayFragment;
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
            if (!(other instanceof PriceDisplay)) {
                return false;
            }
            PriceDisplay priceDisplay = (PriceDisplay) other;
            return Intrinsics.m123810e(this.__typename, priceDisplay.__typename) && Intrinsics.m123810e(this.flightsPriceDisplayFragment, priceDisplay.flightsPriceDisplayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPriceDisplayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDisplay(__typename=" + this.__typename + ", flightsPriceDisplayFragment=" + this.flightsPriceDisplayFragment + ")";
        }
    }

    /* compiled from: FlightsPMPJourneyFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/fc$b;", "", "", "__typename", "Lge/r6;", "egdsPriceLockup", "<init>", "(Ljava/lang/String;Lge/r6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r6;", "()Lge/r6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.fc$b, reason: from toString */
    public static final /* data */ class PriceLockupWithPMP {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPriceLockup egdsPriceLockup;

        public PriceLockupWithPMP(@NotNull String __typename, @NotNull EgdsPriceLockup egdsPriceLockup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPriceLockup, "egdsPriceLockup");
            this.__typename = __typename;
            this.egdsPriceLockup = egdsPriceLockup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPriceLockup getEgdsPriceLockup() {
            return this.egdsPriceLockup;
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
            if (!(other instanceof PriceLockupWithPMP)) {
                return false;
            }
            PriceLockupWithPMP priceLockupWithPMP = (PriceLockupWithPMP) other;
            return Intrinsics.m123810e(this.__typename, priceLockupWithPMP.__typename) && Intrinsics.m123810e(this.egdsPriceLockup, priceLockupWithPMP.egdsPriceLockup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPriceLockup.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceLockupWithPMP(__typename=" + this.__typename + ", egdsPriceLockup=" + this.egdsPriceLockup + ")";
        }
    }

    /* compiled from: FlightsPMPJourneyFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/fc$c;", "", "", "__typename", "Llq/nh;", "priceMatchPromiseToggleCard", "<init>", "(Ljava/lang/String;Llq/nh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/nh;", "()Llq/nh;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.fc$c, reason: from toString */
    public static final /* data */ class PriceMatchPromiseToggleCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.PriceMatchPromiseToggleCard priceMatchPromiseToggleCard;

        public PriceMatchPromiseToggleCard(@NotNull String __typename, @NotNull p415lq.PriceMatchPromiseToggleCard priceMatchPromiseToggleCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceMatchPromiseToggleCard, "priceMatchPromiseToggleCard");
            this.__typename = __typename;
            this.priceMatchPromiseToggleCard = priceMatchPromiseToggleCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.PriceMatchPromiseToggleCard getPriceMatchPromiseToggleCard() {
            return this.priceMatchPromiseToggleCard;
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
            if (!(other instanceof PriceMatchPromiseToggleCard)) {
                return false;
            }
            PriceMatchPromiseToggleCard priceMatchPromiseToggleCard = (PriceMatchPromiseToggleCard) other;
            return Intrinsics.m123810e(this.__typename, priceMatchPromiseToggleCard.__typename) && Intrinsics.m123810e(this.priceMatchPromiseToggleCard, priceMatchPromiseToggleCard.priceMatchPromiseToggleCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceMatchPromiseToggleCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMatchPromiseToggleCard(__typename=" + this.__typename + ", priceMatchPromiseToggleCard=" + this.priceMatchPromiseToggleCard + ")";
        }
    }

    /* compiled from: FlightsPMPJourneyFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/fc$d;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.fc$d, reason: from toString */
    public static final /* data */ class SelectFareActionWithPMP {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public SelectFareActionWithPMP(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof SelectFareActionWithPMP)) {
                return false;
            }
            SelectFareActionWithPMP selectFareActionWithPMP = (SelectFareActionWithPMP) other;
            return Intrinsics.m123810e(this.__typename, selectFareActionWithPMP.__typename) && Intrinsics.m123810e(this.flightsAction, selectFareActionWithPMP.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectFareActionWithPMP(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    public FlightsPMPJourneyFareFragment(PriceMatchPromiseToggleCard priceMatchPromiseToggleCard, PriceDisplay priceDisplay, @NotNull PriceLockupWithPMP priceLockupWithPMP, @NotNull SelectFareActionWithPMP selectFareActionWithPMP) {
        Intrinsics.checkNotNullParameter(priceLockupWithPMP, "priceLockupWithPMP");
        Intrinsics.checkNotNullParameter(selectFareActionWithPMP, "selectFareActionWithPMP");
        this.priceMatchPromiseToggleCard = priceMatchPromiseToggleCard;
        this.priceDisplay = priceDisplay;
        this.priceLockupWithPMP = priceLockupWithPMP;
        this.selectFareActionWithPMP = selectFareActionWithPMP;
    }

    /* renamed from: a, reason: from getter */
    public final PriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PriceLockupWithPMP getPriceLockupWithPMP() {
        return this.priceLockupWithPMP;
    }

    /* renamed from: c, reason: from getter */
    public final PriceMatchPromiseToggleCard getPriceMatchPromiseToggleCard() {
        return this.priceMatchPromiseToggleCard;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SelectFareActionWithPMP getSelectFareActionWithPMP() {
        return this.selectFareActionWithPMP;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsPMPJourneyFareFragment)) {
            return false;
        }
        FlightsPMPJourneyFareFragment flightsPMPJourneyFareFragment = (FlightsPMPJourneyFareFragment) other;
        return Intrinsics.m123810e(this.priceMatchPromiseToggleCard, flightsPMPJourneyFareFragment.priceMatchPromiseToggleCard) && Intrinsics.m123810e(this.priceDisplay, flightsPMPJourneyFareFragment.priceDisplay) && Intrinsics.m123810e(this.priceLockupWithPMP, flightsPMPJourneyFareFragment.priceLockupWithPMP) && Intrinsics.m123810e(this.selectFareActionWithPMP, flightsPMPJourneyFareFragment.selectFareActionWithPMP);
    }

    public int hashCode() {
        PriceMatchPromiseToggleCard priceMatchPromiseToggleCard = this.priceMatchPromiseToggleCard;
        int iHashCode = (priceMatchPromiseToggleCard == null ? 0 : priceMatchPromiseToggleCard.hashCode()) * 31;
        PriceDisplay priceDisplay = this.priceDisplay;
        return ((((iHashCode + (priceDisplay != null ? priceDisplay.hashCode() : 0)) * 31) + this.priceLockupWithPMP.hashCode()) * 31) + this.selectFareActionWithPMP.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsPMPJourneyFareFragment(priceMatchPromiseToggleCard=" + this.priceMatchPromiseToggleCard + ", priceDisplay=" + this.priceDisplay + ", priceLockupWithPMP=" + this.priceLockupWithPMP + ", selectFareActionWithPMP=" + this.selectFareActionWithPMP + ")";
    }
}

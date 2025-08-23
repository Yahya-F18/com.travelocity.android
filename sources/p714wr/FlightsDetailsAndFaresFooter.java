package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPriceLockup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsActionButtonFragment;
import p813zj.FlightsPriceDisplayFragment;

/* compiled from: FlightsDetailsAndFaresFooter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001b\u001fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lwr/f6;", "Lma/m0;", "Lwr/f6$a;", "action", "Lwr/f6$b;", "priceDisplay", "Lwr/f6$c;", "priceLockup", "<init>", "(Lwr/f6$a;Lwr/f6$b;Lwr/f6$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/f6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/f6$a;", "e", "Lwr/f6$b;", "b", "()Lwr/f6$b;", PhoneLaunchActivity.TAG, "Lwr/f6$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/f6$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.f6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailsAndFaresFooter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PriceDisplay priceDisplay;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceLockup priceLockup;

    /* compiled from: FlightsDetailsAndFaresFooter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/f6$a;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "<init>", "(Ljava/lang/String;Llq/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q1;", "()Llq/q1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.f6$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        public Action(@NotNull String __typename, @NotNull FlightsActionButtonFragment flightsActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionButtonFragment, "flightsActionButtonFragment");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, action.flightsActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresFooter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/f6$b;", "", "", "__typename", "Lzj/o0;", "flightsPriceDisplayFragment", "<init>", "(Ljava/lang/String;Lzj/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/o0;", "()Lzj/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.f6$b, reason: from toString */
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

    /* compiled from: FlightsDetailsAndFaresFooter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/f6$c;", "", "", "__typename", "Lge/r6;", "egdsPriceLockup", "<init>", "(Ljava/lang/String;Lge/r6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r6;", "()Lge/r6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.f6$c, reason: from toString */
    public static final /* data */ class PriceLockup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPriceLockup egdsPriceLockup;

        public PriceLockup(@NotNull String __typename, @NotNull EgdsPriceLockup egdsPriceLockup) {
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
            if (!(other instanceof PriceLockup)) {
                return false;
            }
            PriceLockup priceLockup = (PriceLockup) other;
            return Intrinsics.m123810e(this.__typename, priceLockup.__typename) && Intrinsics.m123810e(this.egdsPriceLockup, priceLockup.egdsPriceLockup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPriceLockup.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceLockup(__typename=" + this.__typename + ", egdsPriceLockup=" + this.egdsPriceLockup + ")";
        }
    }

    public FlightsDetailsAndFaresFooter(@NotNull Action action, PriceDisplay priceDisplay, @NotNull PriceLockup priceLockup) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(priceLockup, "priceLockup");
        this.action = action;
        this.priceDisplay = priceDisplay;
        this.priceLockup = priceLockup;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final PriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PriceLockup getPriceLockup() {
        return this.priceLockup;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsAndFaresFooter)) {
            return false;
        }
        FlightsDetailsAndFaresFooter flightsDetailsAndFaresFooter = (FlightsDetailsAndFaresFooter) other;
        return Intrinsics.m123810e(this.action, flightsDetailsAndFaresFooter.action) && Intrinsics.m123810e(this.priceDisplay, flightsDetailsAndFaresFooter.priceDisplay) && Intrinsics.m123810e(this.priceLockup, flightsDetailsAndFaresFooter.priceLockup);
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        PriceDisplay priceDisplay = this.priceDisplay;
        return ((iHashCode + (priceDisplay == null ? 0 : priceDisplay.hashCode())) * 31) + this.priceLockup.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsAndFaresFooter(action=" + this.action + ", priceDisplay=" + this.priceDisplay + ", priceLockup=" + this.priceLockup + ")";
    }
}

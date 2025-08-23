package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPriceLockup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cx0;
import org.jetbrains.annotations.NotNull;
import p813zj.FlightsPriceDisplayFragment;

/* compiled from: FarePricing.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001cB'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lwr/e2;", "Lma/m0;", "Lwr/e2$a;", "priceDisplay", "Lwr/e2$b;", "priceLockup", "", "Lmd0/cx0;", "states", "<init>", "(Lwr/e2$a;Lwr/e2$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/e2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/e2$a;", "e", "Lwr/e2$b;", "b", "()Lwr/e2$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.e2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FarePricing implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PriceDisplay priceDisplay;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceLockup priceLockup;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<cx0> states;

    /* compiled from: FarePricing.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e2$a;", "", "", "__typename", "Lzj/o0;", "flightsPriceDisplayFragment", "<init>", "(Ljava/lang/String;Lzj/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/o0;", "()Lzj/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e2$a, reason: from toString */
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

    /* compiled from: FarePricing.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e2$b;", "", "", "__typename", "Lge/r6;", "egdsPriceLockup", "<init>", "(Ljava/lang/String;Lge/r6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r6;", "()Lge/r6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e2$b, reason: from toString */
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

    /* JADX WARN: Multi-variable type inference failed */
    public FarePricing(PriceDisplay priceDisplay, @NotNull PriceLockup priceLockup, @NotNull List<? extends cx0> states) {
        Intrinsics.checkNotNullParameter(priceLockup, "priceLockup");
        Intrinsics.checkNotNullParameter(states, "states");
        this.priceDisplay = priceDisplay;
        this.priceLockup = priceLockup;
        this.states = states;
    }

    /* renamed from: a, reason: from getter */
    public final PriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PriceLockup getPriceLockup() {
        return this.priceLockup;
    }

    @NotNull
    /* renamed from: c */
    public final List<cx0> m254036c() {
        return this.states;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FarePricing)) {
            return false;
        }
        FarePricing farePricing = (FarePricing) other;
        return Intrinsics.m123810e(this.priceDisplay, farePricing.priceDisplay) && Intrinsics.m123810e(this.priceLockup, farePricing.priceLockup) && Intrinsics.m123810e(this.states, farePricing.states);
    }

    public int hashCode() {
        PriceDisplay priceDisplay = this.priceDisplay;
        return ((((priceDisplay == null ? 0 : priceDisplay.hashCode()) * 31) + this.priceLockup.hashCode()) * 31) + this.states.hashCode();
    }

    @NotNull
    public String toString() {
        return "FarePricing(priceDisplay=" + this.priceDisplay + ", priceLockup=" + this.priceLockup + ", states=" + this.states + ")";
    }
}

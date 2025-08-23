package p813zj;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsEgdsStylizedText;

/* compiled from: FlightsPriceMessageItemFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001dB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lzj/r0;", "Lma/m0;", "", "__typename", "Lzj/r0$a;", "disclaimer", "Lzj/r0$b;", AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Lzj/r0$a;Lzj/r0$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lzj/r0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzj/r0$a;", PhoneLaunchActivity.TAG, "Lzj/r0$b;", "b", "()Lzj/r0$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.r0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class FlightsPriceMessageItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Disclaimer disclaimer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Price price;

    /* compiled from: FlightsPriceMessageItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/r0$a;", "", "", "__typename", "Lzj/y0;", "flightsPricingDisclaimerFragment", "<init>", "(Ljava/lang/String;Lzj/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/y0;", "()Lzj/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.r0$a, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPricingDisclaimerFragment flightsPricingDisclaimerFragment;

        public Disclaimer(@NotNull String __typename, @NotNull FlightsPricingDisclaimerFragment flightsPricingDisclaimerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPricingDisclaimerFragment, "flightsPricingDisclaimerFragment");
            this.__typename = __typename;
            this.flightsPricingDisclaimerFragment = flightsPricingDisclaimerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPricingDisclaimerFragment getFlightsPricingDisclaimerFragment() {
            return this.flightsPricingDisclaimerFragment;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.flightsPricingDisclaimerFragment, disclaimer.flightsPricingDisclaimerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPricingDisclaimerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", flightsPricingDisclaimerFragment=" + this.flightsPricingDisclaimerFragment + ")";
        }
    }

    /* compiled from: FlightsPriceMessageItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/r0$b;", "", "", "__typename", "Llq/m5;", "flightsEgdsStylizedText", "<init>", "(Ljava/lang/String;Llq/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m5;", "()Llq/m5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.r0$b, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsEgdsStylizedText flightsEgdsStylizedText;

        public Price(@NotNull String __typename, @NotNull FlightsEgdsStylizedText flightsEgdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsEgdsStylizedText, "flightsEgdsStylizedText");
            this.__typename = __typename;
            this.flightsEgdsStylizedText = flightsEgdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsEgdsStylizedText getFlightsEgdsStylizedText() {
            return this.flightsEgdsStylizedText;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.flightsEgdsStylizedText, price.flightsEgdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsEgdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", flightsEgdsStylizedText=" + this.flightsEgdsStylizedText + ")";
        }
    }

    public FlightsPriceMessageItemFragment(@NotNull String __typename, Disclaimer disclaimer, @NotNull Price price) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(price, "price");
        this.__typename = __typename;
        this.disclaimer = disclaimer;
        this.price = price;
    }

    /* renamed from: a, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsPriceMessageItemFragment)) {
            return false;
        }
        FlightsPriceMessageItemFragment flightsPriceMessageItemFragment = (FlightsPriceMessageItemFragment) other;
        return Intrinsics.m123810e(this.__typename, flightsPriceMessageItemFragment.__typename) && Intrinsics.m123810e(this.disclaimer, flightsPriceMessageItemFragment.disclaimer) && Intrinsics.m123810e(this.price, flightsPriceMessageItemFragment.price);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Disclaimer disclaimer = this.disclaimer;
        return ((iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode())) * 31) + this.price.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsPriceMessageItemFragment(__typename=" + this.__typename + ", disclaimer=" + this.disclaimer + ", price=" + this.price + ")";
    }
}

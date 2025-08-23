package com.expedia.packages.shared.data;

import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import md0.fp3;
import md0.jc3;
import md0.p01;
import md0.t11;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0004DEFGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0015\u001a\u0004\bB\u0010\u0017\"\u0004\bC\u0010\u0019¨\u0006H"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "", "<init>", "()V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "propertyPrimers", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "getPropertyPrimers", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "setPropertyPrimers", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "flightPrimers", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "getFlightPrimers", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "setFlightPrimers", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;)V", "", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts;", "pricingDetailsPrimers", "Ljava/util/List;", "getPricingDetailsPrimers", "()Ljava/util/List;", "setPricingDetailsPrimers", "(Ljava/util/List;)V", "", "stepIndicatorMultiSessionId", "Ljava/lang/String;", "getStepIndicatorMultiSessionId", "()Ljava/lang/String;", "setStepIndicatorMultiSessionId", "(Ljava/lang/String;)V", "Lcom/expedia/packages/shared/data/PrimersError;", "primersError", "Lcom/expedia/packages/shared/data/PrimersError;", "getPrimersError", "()Lcom/expedia/packages/shared/data/PrimersError;", "setPrimersError", "(Lcom/expedia/packages/shared/data/PrimersError;)V", "sessionId", "getSessionId", "setSessionId", "Lmd0/ak2;", "packageType", "Lmd0/ak2;", "getPackageType", "()Lmd0/ak2;", "setPackageType", "(Lmd0/ak2;)V", "Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "checkoutButtonPrimers", "Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "getCheckoutButtonPrimers", "()Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "setCheckoutButtonPrimers", "(Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;)V", "Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "tripSaveItemPrimer", "Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "getTripSaveItemPrimer", "()Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "setTripSaveItemPrimer", "(Lcom/expedia/packages/shared/data/TripSaveItemPrimer;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$CrossSellProductPrimers;", "crossSellPrimer", "getCrossSellPrimer", "setCrossSellPrimer", "PropertyPrimers", "CrossSellProductPrimers", "FlightPrimers", "ShoppedProducts", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingPathPrimers {
    public static final int $stable = 8;
    private CheckoutButtonPrimers checkoutButtonPrimers;
    private List<CrossSellProductPrimers> crossSellPrimer;
    private FlightPrimers flightPrimers;
    private ak2 packageType;
    private List<ShoppedProducts> pricingDetailsPrimers;
    private PrimersError primersError;
    private PropertyPrimers propertyPrimers;
    private String sessionId;
    private String stepIndicatorMultiSessionId;
    private TripSaveItemPrimer tripSaveItemPrimer;

    /* compiled from: ShoppingPathPrimers.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$CrossSellProductPrimers;", "", "<init>", "()V", "adults", "", "getAdults", "()Ljava/lang/Integer;", "setAdults", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "childAges", "", "getChildAges", "()Ljava/util/List;", "setChildAges", "(Ljava/util/List;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CrossSellProductPrimers {
        public static final int $stable = 8;
        private Integer adults;
        private List<Integer> childAges;

        public final Integer getAdults() {
            return this.adults;
        }

        public final List<Integer> getChildAges() {
            return this.childAges;
        }

        public final void setAdults(Integer num) {
            this.adults = num;
        }

        public final void setChildAges(List<Integer> list) {
            this.childAges = list;
        }
    }

    /* compiled from: ShoppingPathPrimers.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003./0B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\r\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u0011¨\u00061"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "", "<init>", "()V", "", "primaryHeading", "Ljava/lang/String;", "getPrimaryHeading", "()Ljava/lang/String;", "setPrimaryHeading", "(Ljava/lang/String;)V", "", "secondaries", "Ljava/util/List;", "getSecondaries", "()Ljava/util/List;", "setSecondaries", "(Ljava/util/List;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "detailsCriteria", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "getDetailsCriteria", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "setDetailsCriteria", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;)V", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "naturalKey", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "getNaturalKey", "()Lcom/expedia/packages/shared/data/FlightNaturalKey;", "setNaturalKey", "(Lcom/expedia/packages/shared/data/FlightNaturalKey;)V", FlightsConstants.UPSELL_OFFER_TOKEN, "getUpsellOfferToken", "setUpsellOfferToken", "Loj2/i;", "moduleFallbackError", "Loj2/i;", "getModuleFallbackError", "()Loj2/i;", "setModuleFallbackError", "(Loj2/i;)V", "Lmd0/p01;", "supportedAncillaries", "getSupportedAncillaries", "setSupportedAncillaries", "DetailsCriteria", "TravelerDetails", "JourneyCriteria", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlightPrimers {
        public static final int $stable = 8;
        private DetailsCriteria detailsCriteria;
        private PackagesError moduleFallbackError;
        private FlightNaturalKey naturalKey;
        private String primaryHeading;
        private List<String> secondaries;
        private List<? extends p01> supportedAncillaries;
        private String upsellOfferToken;

        /* compiled from: ShoppingPathPrimers.kt */
        @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "", "<init>", "()V", "travelerDetails", "", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$TravelerDetails;", "getTravelerDetails", "()Ljava/util/List;", "setTravelerDetails", "(Ljava/util/List;)V", "journeyCriteria", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$JourneyCriteria;", "getJourneyCriteria", "setJourneyCriteria", "journeyIdentifier", "", "getJourneyIdentifier", "()Ljava/lang/String;", "setJourneyIdentifier", "(Ljava/lang/String;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class DetailsCriteria {
            public static final int $stable = 8;
            private List<JourneyCriteria> journeyCriteria;
            private String journeyIdentifier;

            @NotNull
            private List<TravelerDetails> travelerDetails = C41063f.m123527n();

            public final List<JourneyCriteria> getJourneyCriteria() {
                return this.journeyCriteria;
            }

            public final String getJourneyIdentifier() {
                return this.journeyIdentifier;
            }

            @NotNull
            public final List<TravelerDetails> getTravelerDetails() {
                return this.travelerDetails;
            }

            public final void setJourneyCriteria(List<JourneyCriteria> list) {
                this.journeyCriteria = list;
            }

            public final void setJourneyIdentifier(String str) {
                this.journeyIdentifier = str;
            }

            public final void setTravelerDetails(@NotNull List<TravelerDetails> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.travelerDetails = list;
            }
        }

        /* compiled from: ShoppingPathPrimers.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$JourneyCriteria;", "", "<init>", "()V", "", "origin", "Ljava/lang/String;", "getOrigin", "()Ljava/lang/String;", "setOrigin", "(Ljava/lang/String;)V", "destination", "getDestination", "setDestination", "Lcom/expedia/packages/shared/data/Date;", "departureDate", "Lcom/expedia/packages/shared/data/Date;", "getDepartureDate", "()Lcom/expedia/packages/shared/data/Date;", "setDepartureDate", "(Lcom/expedia/packages/shared/data/Date;)V", "Lmd0/t11;", "cabinClass", "Lmd0/t11;", "getCabinClass", "()Lmd0/t11;", "setCabinClass", "(Lmd0/t11;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class JourneyCriteria {
            public static final int $stable = 8;
            private t11 cabinClass;
            private Date departureDate;
            private String destination;
            private String origin;

            public final t11 getCabinClass() {
                return this.cabinClass;
            }

            public final Date getDepartureDate() {
                return this.departureDate;
            }

            public final String getDestination() {
                return this.destination;
            }

            public final String getOrigin() {
                return this.origin;
            }

            public final void setCabinClass(t11 t11Var) {
                this.cabinClass = t11Var;
            }

            public final void setDepartureDate(Date date) {
                this.departureDate = date;
            }

            public final void setDestination(String str) {
                this.destination = str;
            }

            public final void setOrigin(String str) {
                this.origin = str;
            }
        }

        /* compiled from: ShoppingPathPrimers.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$TravelerDetails;", "", "<init>", "()V", "", "", "ages", "Ljava/util/List;", "getAges", "()Ljava/util/List;", "setAges", "(Ljava/util/List;)V", "count", "I", "getCount", "()I", "setCount", "(I)V", "Lmd0/fp3;", "type", "Lmd0/fp3;", "getType", "()Lmd0/fp3;", "setType", "(Lmd0/fp3;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class TravelerDetails {
            public static final int $stable = 8;

            @NotNull
            private List<Integer> ages = C41063f.m123527n();
            private int count;
            private fp3 type;

            @NotNull
            public final List<Integer> getAges() {
                return this.ages;
            }

            public final int getCount() {
                return this.count;
            }

            public final fp3 getType() {
                return this.type;
            }

            public final void setAges(@NotNull List<Integer> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.ages = list;
            }

            public final void setCount(int i14) {
                this.count = i14;
            }

            public final void setType(fp3 fp3Var) {
                this.type = fp3Var;
            }
        }

        public final DetailsCriteria getDetailsCriteria() {
            return this.detailsCriteria;
        }

        public final PackagesError getModuleFallbackError() {
            return this.moduleFallbackError;
        }

        public final FlightNaturalKey getNaturalKey() {
            return this.naturalKey;
        }

        public final String getPrimaryHeading() {
            return this.primaryHeading;
        }

        public final List<String> getSecondaries() {
            return this.secondaries;
        }

        public final List<p01> getSupportedAncillaries() {
            return this.supportedAncillaries;
        }

        public final String getUpsellOfferToken() {
            return this.upsellOfferToken;
        }

        public final void setDetailsCriteria(DetailsCriteria detailsCriteria) {
            this.detailsCriteria = detailsCriteria;
        }

        public final void setModuleFallbackError(PackagesError packagesError) {
            this.moduleFallbackError = packagesError;
        }

        public final void setNaturalKey(FlightNaturalKey flightNaturalKey) {
            this.naturalKey = flightNaturalKey;
        }

        public final void setPrimaryHeading(String str) {
            this.primaryHeading = str;
        }

        public final void setSecondaries(List<String> list) {
            this.secondaries = list;
        }

        public final void setSupportedAncillaries(List<? extends p01> list) {
            this.supportedAncillaries = list;
        }

        public final void setUpsellOfferToken(String str) {
            this.upsellOfferToken = str;
        }
    }

    /* compiled from: ShoppingPathPrimers.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\nR$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "", "<init>", "()V", "", "primaryHeading", "Ljava/lang/String;", "getPrimaryHeading", "()Ljava/lang/String;", "setPrimaryHeading", "(Ljava/lang/String;)V", "", "secondaries", "Ljava/util/List;", "getSecondaries", "()Ljava/util/List;", "setSecondaries", "(Ljava/util/List;)V", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "changeProperty", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getChangeProperty", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setChangeProperty", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "changeRoom", "getChangeRoom", "setChangeRoom", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "propertyNaturalKey", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "getPropertyNaturalKey", "()Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "setPropertyNaturalKey", "(Lcom/expedia/packages/shared/data/PropertyNaturalKey;)V", "changePropertyLink", "getChangePropertyLink", "setChangePropertyLink", "changeRooomLink", "getChangeRooomLink", "setChangeRooomLink", "Loj2/i;", "fallbackErrorCard", "Loj2/i;", "getFallbackErrorCard", "()Loj2/i;", "setFallbackErrorCard", "(Loj2/i;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PropertyPrimers {
        public static final int $stable = 8;
        private MultiItemSessionInfo changeProperty;
        private String changePropertyLink;
        private MultiItemSessionInfo changeRoom;
        private String changeRooomLink;
        private PackagesError fallbackErrorCard;
        private String primaryHeading;
        private PropertyNaturalKey propertyNaturalKey;
        private List<String> secondaries;

        public final MultiItemSessionInfo getChangeProperty() {
            return this.changeProperty;
        }

        public final String getChangePropertyLink() {
            return this.changePropertyLink;
        }

        public final MultiItemSessionInfo getChangeRoom() {
            return this.changeRoom;
        }

        public final String getChangeRooomLink() {
            return this.changeRooomLink;
        }

        public final PackagesError getFallbackErrorCard() {
            return this.fallbackErrorCard;
        }

        public final String getPrimaryHeading() {
            return this.primaryHeading;
        }

        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
        }

        public final List<String> getSecondaries() {
            return this.secondaries;
        }

        public final void setChangeProperty(MultiItemSessionInfo multiItemSessionInfo) {
            this.changeProperty = multiItemSessionInfo;
        }

        public final void setChangePropertyLink(String str) {
            this.changePropertyLink = str;
        }

        public final void setChangeRoom(MultiItemSessionInfo multiItemSessionInfo) {
            this.changeRoom = multiItemSessionInfo;
        }

        public final void setChangeRooomLink(String str) {
            this.changeRooomLink = str;
        }

        public final void setFallbackErrorCard(PackagesError packagesError) {
            this.fallbackErrorCard = packagesError;
        }

        public final void setPrimaryHeading(String str) {
            this.primaryHeading = str;
        }

        public final void setPropertyNaturalKey(PropertyNaturalKey propertyNaturalKey) {
            this.propertyNaturalKey = propertyNaturalKey;
        }

        public final void setSecondaries(List<String> list) {
            this.secondaries = list;
        }
    }

    /* compiled from: ShoppingPathPrimers.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts;", "", "<init>", "()V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts$MultiItemProducts;", "products", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts$MultiItemProducts;", "getProducts", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts$MultiItemProducts;", "setProducts", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts$MultiItemProducts;)V", "Lmd0/jc3;", "shoppingPath", "Lmd0/jc3;", "getShoppingPath", "()Lmd0/jc3;", "setShoppingPath", "(Lmd0/jc3;)V", "MultiItemProducts", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ShoppedProducts {
        public static final int $stable = 8;
        private MultiItemProducts products;
        private jc3 shoppingPath;

        /* compiled from: ShoppingPathPrimers.kt */
        @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/packages/shared/data/ShoppingPathPrimers$ShoppedProducts$MultiItemProducts;", "", "<init>", "()V", "flights", "", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "getFlights", "()Ljava/util/List;", "setFlights", "(Ljava/util/List;)V", "property", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "getProperty", "setProperty", "groundTransfer", "Lcom/expedia/packages/shared/data/GroundTransfersNaturalKey;", "getGroundTransfer", "setGroundTransfer", Constants.SERVICE_PACKAGES, "Lcom/expedia/packages/shared/data/PackageNaturalKey;", "getPackages", "setPackages", "activities", "Lcom/expedia/packages/shared/data/ActivityNaturalKey;", "getActivities", "setActivities", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class MultiItemProducts {
            public static final int $stable = 8;
            private List<ActivityNaturalKey> activities;
            private List<FlightNaturalKey> flights;
            private List<GroundTransfersNaturalKey> groundTransfer;
            private List<PackageNaturalKey> packages;
            private List<PropertyNaturalKey> property;

            public final List<ActivityNaturalKey> getActivities() {
                return this.activities;
            }

            public final List<FlightNaturalKey> getFlights() {
                return this.flights;
            }

            public final List<GroundTransfersNaturalKey> getGroundTransfer() {
                return this.groundTransfer;
            }

            public final List<PackageNaturalKey> getPackages() {
                return this.packages;
            }

            public final List<PropertyNaturalKey> getProperty() {
                return this.property;
            }

            public final void setActivities(List<ActivityNaturalKey> list) {
                this.activities = list;
            }

            public final void setFlights(List<FlightNaturalKey> list) {
                this.flights = list;
            }

            public final void setGroundTransfer(List<GroundTransfersNaturalKey> list) {
                this.groundTransfer = list;
            }

            public final void setPackages(List<PackageNaturalKey> list) {
                this.packages = list;
            }

            public final void setProperty(List<PropertyNaturalKey> list) {
                this.property = list;
            }
        }

        public final MultiItemProducts getProducts() {
            return this.products;
        }

        public final jc3 getShoppingPath() {
            return this.shoppingPath;
        }

        public final void setProducts(MultiItemProducts multiItemProducts) {
            this.products = multiItemProducts;
        }

        public final void setShoppingPath(jc3 jc3Var) {
            this.shoppingPath = jc3Var;
        }
    }

    public final CheckoutButtonPrimers getCheckoutButtonPrimers() {
        return this.checkoutButtonPrimers;
    }

    public final List<CrossSellProductPrimers> getCrossSellPrimer() {
        return this.crossSellPrimer;
    }

    public final FlightPrimers getFlightPrimers() {
        return this.flightPrimers;
    }

    public final ak2 getPackageType() {
        return this.packageType;
    }

    public final List<ShoppedProducts> getPricingDetailsPrimers() {
        return this.pricingDetailsPrimers;
    }

    public final PrimersError getPrimersError() {
        return this.primersError;
    }

    public final PropertyPrimers getPropertyPrimers() {
        return this.propertyPrimers;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getStepIndicatorMultiSessionId() {
        return this.stepIndicatorMultiSessionId;
    }

    public final TripSaveItemPrimer getTripSaveItemPrimer() {
        return this.tripSaveItemPrimer;
    }

    public final void setCheckoutButtonPrimers(CheckoutButtonPrimers checkoutButtonPrimers) {
        this.checkoutButtonPrimers = checkoutButtonPrimers;
    }

    public final void setCrossSellPrimer(List<CrossSellProductPrimers> list) {
        this.crossSellPrimer = list;
    }

    public final void setFlightPrimers(FlightPrimers flightPrimers) {
        this.flightPrimers = flightPrimers;
    }

    public final void setPackageType(ak2 ak2Var) {
        this.packageType = ak2Var;
    }

    public final void setPricingDetailsPrimers(List<ShoppedProducts> list) {
        this.pricingDetailsPrimers = list;
    }

    public final void setPrimersError(PrimersError primersError) {
        this.primersError = primersError;
    }

    public final void setPropertyPrimers(PropertyPrimers propertyPrimers) {
        this.propertyPrimers = propertyPrimers;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setStepIndicatorMultiSessionId(String str) {
        this.stepIndicatorMultiSessionId = str;
    }

    public final void setTripSaveItemPrimer(TripSaveItemPrimer tripSaveItemPrimer) {
        this.tripSaveItemPrimer = tripSaveItemPrimer;
    }
}

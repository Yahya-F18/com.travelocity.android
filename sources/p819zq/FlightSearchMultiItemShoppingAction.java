package p819zq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.fp3;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import s30.FlightsJourneyCriteria;
import s30.FlightsSearchPreferences;

/* compiled from: FlightSearchMultiItemShoppingAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\t!\u0015\u001e\u0019\"\u0017 \u001b\u001cB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0015\u0010\f¨\u0006#"}, m122960d2 = {"Lzq/k0;", "Lma/m0;", "Lzq/k0$h;", FlightsConstants.SHOPPING_CONTEXT, "", "journeyContinuationId", "Lzq/k0$d;", "multiItemSearchContext", "__typename", "<init>", "(Lzq/k0$h;Ljava/lang/String;Lzq/k0$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzq/k0$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzq/k0$h;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lzq/k0$d;", "b", "()Lzq/k0$d;", "g", "h", "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.k0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightSearchMultiItemShoppingAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingContext shoppingContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String journeyContinuationId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiItemSearchContext multiItemSearchContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/k0$a;", "", "", "__typename", "Lzq/a;", "carSearchCriteriaFragment", "<init>", "(Ljava/lang/String;Lzq/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/a;", "()Lzq/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$a, reason: from toString */
    public static final /* data */ class Car {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchCriteriaFragment carSearchCriteriaFragment;

        public Car(@NotNull String __typename, @NotNull CarSearchCriteriaFragment carSearchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchCriteriaFragment, "carSearchCriteriaFragment");
            this.__typename = __typename;
            this.carSearchCriteriaFragment = carSearchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchCriteriaFragment getCarSearchCriteriaFragment() {
            return this.carSearchCriteriaFragment;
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
            if (!(other instanceof Car)) {
                return false;
            }
            Car car = (Car) other;
            return Intrinsics.m123810e(this.__typename, car.__typename) && Intrinsics.m123810e(this.carSearchCriteriaFragment, car.carSearchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Car(__typename=" + this.__typename + ", carSearchCriteriaFragment=" + this.carSearchCriteriaFragment + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lzq/k0$b;", "", "Lzq/k0$e;", "primary", "", "__typename", "<init>", "(Lzq/k0$e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzq/k0$e;", "()Lzq/k0$e;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$b, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Flight(@NotNull Primary primary, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.primary = primary;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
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
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.primary, flight.primary) && Intrinsics.m123810e(this.__typename, flight.__typename);
        }

        public int hashCode() {
            return (this.primary.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(primary=" + this.primary + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/k0$c;", "", "", "__typename", "Ls30/a0;", "flightsJourneyCriteria", "<init>", "(Ljava/lang/String;Ls30/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/a0;", "()Ls30/a0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$c, reason: from toString */
    public static final /* data */ class JourneyCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyCriteria flightsJourneyCriteria;

        public JourneyCriteria(@NotNull String __typename, @NotNull FlightsJourneyCriteria flightsJourneyCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyCriteria, "flightsJourneyCriteria");
            this.__typename = __typename;
            this.flightsJourneyCriteria = flightsJourneyCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyCriteria getFlightsJourneyCriteria() {
            return this.flightsJourneyCriteria;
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
            if (!(other instanceof JourneyCriteria)) {
                return false;
            }
            JourneyCriteria journeyCriteria = (JourneyCriteria) other;
            return Intrinsics.m123810e(this.__typename, journeyCriteria.__typename) && Intrinsics.m123810e(this.flightsJourneyCriteria, journeyCriteria.flightsJourneyCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyCriteria(__typename=" + this.__typename + ", flightsJourneyCriteria=" + this.flightsJourneyCriteria + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u000e¨\u0006\u001d"}, m122960d2 = {"Lzq/k0$d;", "", "", "Lzq/k0$b;", "flights", "Lzq/k0$a;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lzq/k0$f;", "properties", "", "__typename", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$d, reason: from toString */
    public static final /* data */ class MultiItemSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flight> flights;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Car> cars;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public MultiItemSearchContext(List<Flight> list, List<Car> list2, List<Property> list3, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.flights = list;
            this.cars = list2;
            this.properties = list3;
            this.__typename = __typename;
        }

        /* renamed from: a */
        public final List<Car> m277600a() {
            return this.cars;
        }

        /* renamed from: b */
        public final List<Flight> m277601b() {
            return this.flights;
        }

        /* renamed from: c */
        public final List<Property> m277602c() {
            return this.properties;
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
            if (!(other instanceof MultiItemSearchContext)) {
                return false;
            }
            MultiItemSearchContext multiItemSearchContext = (MultiItemSearchContext) other;
            return Intrinsics.m123810e(this.flights, multiItemSearchContext.flights) && Intrinsics.m123810e(this.cars, multiItemSearchContext.cars) && Intrinsics.m123810e(this.properties, multiItemSearchContext.properties) && Intrinsics.m123810e(this.__typename, multiItemSearchContext.__typename);
        }

        public int hashCode() {
            List<Flight> list = this.flights;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Car> list2 = this.cars;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<Property> list3 = this.properties;
            return ((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemSearchContext(flights=" + this.flights + ", cars=" + this.cars + ", properties=" + this.properties + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0017\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, m122960d2 = {"Lzq/k0$e;", "", "Lmd0/ud1;", "tripType", "", "Lzq/k0$i;", "travelers", "Lzq/k0$c;", "journeyCriterias", "Lzq/k0$g;", "searchPreferences", "<init>", "(Lmd0/ud1;Ljava/util/List;Ljava/util/List;Lzq/k0$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ud1;", "d", "()Lmd0/ud1;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lzq/k0$g;", "()Lzq/k0$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$e, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ud1 tripType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Traveler> travelers;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneyCriteria> journeyCriterias;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SearchPreferences searchPreferences;

        public Primary(@NotNull ud1 tripType, @NotNull List<Traveler> travelers, @NotNull List<JourneyCriteria> journeyCriterias, SearchPreferences searchPreferences) {
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
            this.tripType = tripType;
            this.travelers = travelers;
            this.journeyCriterias = journeyCriterias;
            this.searchPreferences = searchPreferences;
        }

        @NotNull
        /* renamed from: a */
        public final List<JourneyCriteria> m277604a() {
            return this.journeyCriterias;
        }

        /* renamed from: b, reason: from getter */
        public final SearchPreferences getSearchPreferences() {
            return this.searchPreferences;
        }

        @NotNull
        /* renamed from: c */
        public final List<Traveler> m277606c() {
            return this.travelers;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ud1 getTripType() {
            return this.tripType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return this.tripType == primary.tripType && Intrinsics.m123810e(this.travelers, primary.travelers) && Intrinsics.m123810e(this.journeyCriterias, primary.journeyCriterias) && Intrinsics.m123810e(this.searchPreferences, primary.searchPreferences);
        }

        public int hashCode() {
            int iHashCode = ((((this.tripType.hashCode() * 31) + this.travelers.hashCode()) * 31) + this.journeyCriterias.hashCode()) * 31;
            SearchPreferences searchPreferences = this.searchPreferences;
            return iHashCode + (searchPreferences == null ? 0 : searchPreferences.hashCode());
        }

        @NotNull
        public String toString() {
            return "Primary(tripType=" + this.tripType + ", travelers=" + this.travelers + ", journeyCriterias=" + this.journeyCriterias + ", searchPreferences=" + this.searchPreferences + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/k0$f;", "", "", "__typename", "Lzq/d2;", "propertySearchCriteriaFragment", "<init>", "(Ljava/lang/String;Lzq/d2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/d2;", "()Lzq/d2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$f, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchCriteriaFragment propertySearchCriteriaFragment;

        public Property(@NotNull String __typename, @NotNull PropertySearchCriteriaFragment propertySearchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertySearchCriteriaFragment, "propertySearchCriteriaFragment");
            this.__typename = __typename;
            this.propertySearchCriteriaFragment = propertySearchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchCriteriaFragment getPropertySearchCriteriaFragment() {
            return this.propertySearchCriteriaFragment;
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
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return Intrinsics.m123810e(this.__typename, property.__typename) && Intrinsics.m123810e(this.propertySearchCriteriaFragment, property.propertySearchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertySearchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(__typename=" + this.__typename + ", propertySearchCriteriaFragment=" + this.propertySearchCriteriaFragment + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/k0$g;", "", "", "__typename", "Ls30/e0;", "flightsSearchPreferences", "<init>", "(Ljava/lang/String;Ls30/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/e0;", "()Ls30/e0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$g, reason: from toString */
    public static final /* data */ class SearchPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSearchPreferences flightsSearchPreferences;

        public SearchPreferences(@NotNull String __typename, @NotNull FlightsSearchPreferences flightsSearchPreferences) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSearchPreferences, "flightsSearchPreferences");
            this.__typename = __typename;
            this.flightsSearchPreferences = flightsSearchPreferences;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSearchPreferences getFlightsSearchPreferences() {
            return this.flightsSearchPreferences;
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
            if (!(other instanceof SearchPreferences)) {
                return false;
            }
            SearchPreferences searchPreferences = (SearchPreferences) other;
            return Intrinsics.m123810e(this.__typename, searchPreferences.__typename) && Intrinsics.m123810e(this.flightsSearchPreferences, searchPreferences.flightsSearchPreferences);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSearchPreferences.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchPreferences(__typename=" + this.__typename + ", flightsSearchPreferences=" + this.flightsSearchPreferences + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzq/k0$h;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$h, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext)) {
                return false;
            }
            ShoppingContext shoppingContext = (ShoppingContext) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: FlightSearchMultiItemShoppingAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lzq/k0$i;", "", "Lmd0/fp3;", "type", "", "age", "", "__typename", "<init>", "(Lmd0/fp3;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fp3;", "b", "()Lmd0/fp3;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq.k0$i, reason: from toString */
    public static final /* data */ class Traveler {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final fp3 type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer age;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Traveler(@NotNull fp3 type, Integer num, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.type = type;
            this.age = num;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final fp3 getType() {
            return this.type;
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
            if (!(other instanceof Traveler)) {
                return false;
            }
            Traveler traveler = (Traveler) other;
            return this.type == traveler.type && Intrinsics.m123810e(this.age, traveler.age) && Intrinsics.m123810e(this.__typename, traveler.__typename);
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            Integer num = this.age;
            return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Traveler(type=" + this.type + ", age=" + this.age + ", __typename=" + this.__typename + ")";
        }
    }

    public FlightSearchMultiItemShoppingAction(@NotNull ShoppingContext shoppingContext, String str, @NotNull MultiItemSearchContext multiItemSearchContext, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(multiItemSearchContext, "multiItemSearchContext");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.shoppingContext = shoppingContext;
        this.journeyContinuationId = str;
        this.multiItemSearchContext = multiItemSearchContext;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final MultiItemSearchContext getMultiItemSearchContext() {
        return this.multiItemSearchContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ShoppingContext getShoppingContext() {
        return this.shoppingContext;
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
        if (!(other instanceof FlightSearchMultiItemShoppingAction)) {
            return false;
        }
        FlightSearchMultiItemShoppingAction flightSearchMultiItemShoppingAction = (FlightSearchMultiItemShoppingAction) other;
        return Intrinsics.m123810e(this.shoppingContext, flightSearchMultiItemShoppingAction.shoppingContext) && Intrinsics.m123810e(this.journeyContinuationId, flightSearchMultiItemShoppingAction.journeyContinuationId) && Intrinsics.m123810e(this.multiItemSearchContext, flightSearchMultiItemShoppingAction.multiItemSearchContext) && Intrinsics.m123810e(this.__typename, flightSearchMultiItemShoppingAction.__typename);
    }

    public int hashCode() {
        int iHashCode = this.shoppingContext.hashCode() * 31;
        String str = this.journeyContinuationId;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.multiItemSearchContext.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightSearchMultiItemShoppingAction(shoppingContext=" + this.shoppingContext + ", journeyContinuationId=" + this.journeyContinuationId + ", multiItemSearchContext=" + this.multiItemSearchContext + ", __typename=" + this.__typename + ")";
    }
}

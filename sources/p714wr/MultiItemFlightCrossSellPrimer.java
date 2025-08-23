package p714wr;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.xx0;
import org.jetbrains.annotations.NotNull;
import s30.FlightSearchCriteria;

/* compiled from: MultiItemFlightCrossSellPrimer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001b\u0013\u0015\u0017\u0019B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lwr/si;", "Lma/m0;", "Lmd0/xx0;", "flightCrossSellProductType", "Lwr/si$c;", "multiItemSearchContext", "<init>", "(Lmd0/xx0;Lwr/si$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/xx0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/xx0;", "e", "Lwr/si$c;", "b", "()Lwr/si$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.si, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class MultiItemFlightCrossSellPrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final xx0 flightCrossSellProductType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiItemSearchContext multiItemSearchContext;

    /* compiled from: MultiItemFlightCrossSellPrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/si$a;", "", "", "__typename", "Lwr/e;", "carSearchCriteria", "<init>", "(Ljava/lang/String;Lwr/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/e;", "()Lwr/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.si$a, reason: from toString */
    public static final /* data */ class Car {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchCriteria carSearchCriteria;

        public Car(@NotNull String __typename, @NotNull CarSearchCriteria carSearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchCriteria, "carSearchCriteria");
            this.__typename = __typename;
            this.carSearchCriteria = carSearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchCriteria getCarSearchCriteria() {
            return this.carSearchCriteria;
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
            return Intrinsics.m123810e(this.__typename, car.__typename) && Intrinsics.m123810e(this.carSearchCriteria, car.carSearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Car(__typename=" + this.__typename + ", carSearchCriteria=" + this.carSearchCriteria + ")";
        }
    }

    /* compiled from: MultiItemFlightCrossSellPrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/si$b;", "", "", "__typename", "Ls30/w;", "flightSearchCriteria", "<init>", "(Ljava/lang/String;Ls30/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/w;", "()Ls30/w;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.si$b, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSearchCriteria flightSearchCriteria;

        public Flight(@NotNull String __typename, @NotNull FlightSearchCriteria flightSearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightSearchCriteria, "flightSearchCriteria");
            this.__typename = __typename;
            this.flightSearchCriteria = flightSearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSearchCriteria getFlightSearchCriteria() {
            return this.flightSearchCriteria;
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
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.flightSearchCriteria, flight.flightSearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightSearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", flightSearchCriteria=" + this.flightSearchCriteria + ")";
        }
    }

    /* compiled from: MultiItemFlightCrossSellPrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/si$c;", "", "", "__typename", "Lwr/si$d;", "onMultiItemSearchContext", "<init>", "(Ljava/lang/String;Lwr/si$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/si$d;", "()Lwr/si$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.si$c, reason: from toString */
    public static final /* data */ class MultiItemSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMultiItemSearchContext onMultiItemSearchContext;

        public MultiItemSearchContext(@NotNull String __typename, @NotNull OnMultiItemSearchContext onMultiItemSearchContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMultiItemSearchContext, "onMultiItemSearchContext");
            this.__typename = __typename;
            this.onMultiItemSearchContext = onMultiItemSearchContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMultiItemSearchContext getOnMultiItemSearchContext() {
            return this.onMultiItemSearchContext;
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
            if (!(other instanceof MultiItemSearchContext)) {
                return false;
            }
            MultiItemSearchContext multiItemSearchContext = (MultiItemSearchContext) other;
            return Intrinsics.m123810e(this.__typename, multiItemSearchContext.__typename) && Intrinsics.m123810e(this.onMultiItemSearchContext, multiItemSearchContext.onMultiItemSearchContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMultiItemSearchContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemSearchContext(__typename=" + this.__typename + ", onMultiItemSearchContext=" + this.onMultiItemSearchContext + ")";
        }
    }

    /* compiled from: MultiItemFlightCrossSellPrimer.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lwr/si$d;", "", "", "Lwr/si$a;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lwr/si$e;", "properties", "Lwr/si$b;", "flights", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.si$d, reason: from toString */
    public static final /* data */ class OnMultiItemSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Car> cars;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Flight> flights;

        public OnMultiItemSearchContext(List<Car> list, List<Property> list2, List<Flight> list3) {
            this.cars = list;
            this.properties = list2;
            this.flights = list3;
        }

        /* renamed from: a */
        public final List<Car> m255107a() {
            return this.cars;
        }

        /* renamed from: b */
        public final List<Flight> m255108b() {
            return this.flights;
        }

        /* renamed from: c */
        public final List<Property> m255109c() {
            return this.properties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMultiItemSearchContext)) {
                return false;
            }
            OnMultiItemSearchContext onMultiItemSearchContext = (OnMultiItemSearchContext) other;
            return Intrinsics.m123810e(this.cars, onMultiItemSearchContext.cars) && Intrinsics.m123810e(this.properties, onMultiItemSearchContext.properties) && Intrinsics.m123810e(this.flights, onMultiItemSearchContext.flights);
        }

        public int hashCode() {
            List<Car> list = this.cars;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Property> list2 = this.properties;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<Flight> list3 = this.flights;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSearchContext(cars=" + this.cars + ", properties=" + this.properties + ", flights=" + this.flights + ")";
        }
    }

    /* compiled from: MultiItemFlightCrossSellPrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/si$e;", "", "", "__typename", "Lwr/hj;", "propertySearchCriteria", "<init>", "(Ljava/lang/String;Lwr/hj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/hj;", "()Lwr/hj;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.si$e, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchCriteria propertySearchCriteria;

        public Property(@NotNull String __typename, @NotNull PropertySearchCriteria propertySearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertySearchCriteria, "propertySearchCriteria");
            this.__typename = __typename;
            this.propertySearchCriteria = propertySearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchCriteria getPropertySearchCriteria() {
            return this.propertySearchCriteria;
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
            return Intrinsics.m123810e(this.__typename, property.__typename) && Intrinsics.m123810e(this.propertySearchCriteria, property.propertySearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertySearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(__typename=" + this.__typename + ", propertySearchCriteria=" + this.propertySearchCriteria + ")";
        }
    }

    public MultiItemFlightCrossSellPrimer(xx0 xx0Var, @NotNull MultiItemSearchContext multiItemSearchContext) {
        Intrinsics.checkNotNullParameter(multiItemSearchContext, "multiItemSearchContext");
        this.flightCrossSellProductType = xx0Var;
        this.multiItemSearchContext = multiItemSearchContext;
    }

    /* renamed from: a, reason: from getter */
    public final xx0 getFlightCrossSellProductType() {
        return this.flightCrossSellProductType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final MultiItemSearchContext getMultiItemSearchContext() {
        return this.multiItemSearchContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemFlightCrossSellPrimer)) {
            return false;
        }
        MultiItemFlightCrossSellPrimer multiItemFlightCrossSellPrimer = (MultiItemFlightCrossSellPrimer) other;
        return this.flightCrossSellProductType == multiItemFlightCrossSellPrimer.flightCrossSellProductType && Intrinsics.m123810e(this.multiItemSearchContext, multiItemFlightCrossSellPrimer.multiItemSearchContext);
    }

    public int hashCode() {
        xx0 xx0Var = this.flightCrossSellProductType;
        return ((xx0Var == null ? 0 : xx0Var.hashCode()) * 31) + this.multiItemSearchContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiItemFlightCrossSellPrimer(flightCrossSellProductType=" + this.flightCrossSellProductType + ", multiItemSearchContext=" + this.multiItemSearchContext + ")";
    }
}

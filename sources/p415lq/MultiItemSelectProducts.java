package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p755xw.CarNaturalKey;
import p755xw.PropertyNaturalKey;

/* compiled from: MultiItemSelectProducts.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0017\u001f\u001b\u0015B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, m122960d2 = {"Llq/eg;", "Lma/m0;", "", "Llq/eg$a;", "analyticsList", "Llq/eg$c;", "flightsOfferNaturalKeys", "", "multiItemPriceToken", "<init>", "(Ljava/util/List;Llq/eg$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Llq/eg$c;", "b", "()Llq/eg$c;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.eg, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class MultiItemSelectProducts implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AnalyticsList> analyticsList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsOfferNaturalKeys flightsOfferNaturalKeys;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String multiItemPriceToken;

    /* compiled from: MultiItemSelectProducts.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/eg$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.eg$a, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analyticsList.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MultiItemSelectProducts.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/eg$b;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.eg$b, reason: from toString */
    public static final /* data */ class FlightNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p755xw.FlightNaturalKey flightNaturalKey;

        public FlightNaturalKey(@NotNull String __typename, @NotNull p755xw.FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p755xw.FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof FlightNaturalKey)) {
                return false;
            }
            FlightNaturalKey flightNaturalKey = (FlightNaturalKey) other;
            return Intrinsics.m123810e(this.__typename, flightNaturalKey.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flightNaturalKey.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightNaturalKey(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: MultiItemSelectProducts.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Llq/eg$c;", "", "Llq/eg$b;", "flightNaturalKey", "", "Llq/eg$d;", "packagedProductsNaturalKeys", "<init>", "(Llq/eg$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/eg$b;", "()Llq/eg$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.eg$c, reason: from toString */
    public static final /* data */ class FlightsOfferNaturalKeys {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<PackagedProductsNaturalKey> packagedProductsNaturalKeys;

        public FlightsOfferNaturalKeys(@NotNull FlightNaturalKey flightNaturalKey, List<PackagedProductsNaturalKey> list) {
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.flightNaturalKey = flightNaturalKey;
            this.packagedProductsNaturalKeys = list;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
        }

        /* renamed from: b */
        public final List<PackagedProductsNaturalKey> m140625b() {
            return this.packagedProductsNaturalKeys;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsOfferNaturalKeys)) {
                return false;
            }
            FlightsOfferNaturalKeys flightsOfferNaturalKeys = (FlightsOfferNaturalKeys) other;
            return Intrinsics.m123810e(this.flightNaturalKey, flightsOfferNaturalKeys.flightNaturalKey) && Intrinsics.m123810e(this.packagedProductsNaturalKeys, flightsOfferNaturalKeys.packagedProductsNaturalKeys);
        }

        public int hashCode() {
            int iHashCode = this.flightNaturalKey.hashCode() * 31;
            List<PackagedProductsNaturalKey> list = this.packagedProductsNaturalKeys;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlightsOfferNaturalKeys(flightNaturalKey=" + this.flightNaturalKey + ", packagedProductsNaturalKeys=" + this.packagedProductsNaturalKeys + ")";
        }
    }

    /* compiled from: MultiItemSelectProducts.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Llq/eg$d;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "Lxw/a;", "carNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;Lxw/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxw/y2;", "()Lxw/y2;", "Lxw/a;", "()Lxw/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.eg$d, reason: from toString */
    public static final /* data */ class PackagedProductsNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PropertyNaturalKey propertyNaturalKey;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CarNaturalKey carNaturalKey;

        public PackagedProductsNaturalKey(@NotNull String __typename, PropertyNaturalKey propertyNaturalKey, CarNaturalKey carNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
            this.carNaturalKey = carNaturalKey;
        }

        /* renamed from: a, reason: from getter */
        public final CarNaturalKey getCarNaturalKey() {
            return this.carNaturalKey;
        }

        /* renamed from: b, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof PackagedProductsNaturalKey)) {
                return false;
            }
            PackagedProductsNaturalKey packagedProductsNaturalKey = (PackagedProductsNaturalKey) other;
            return Intrinsics.m123810e(this.__typename, packagedProductsNaturalKey.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, packagedProductsNaturalKey.propertyNaturalKey) && Intrinsics.m123810e(this.carNaturalKey, packagedProductsNaturalKey.carNaturalKey);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PropertyNaturalKey propertyNaturalKey = this.propertyNaturalKey;
            int iHashCode2 = (iHashCode + (propertyNaturalKey == null ? 0 : propertyNaturalKey.hashCode())) * 31;
            CarNaturalKey carNaturalKey = this.carNaturalKey;
            return iHashCode2 + (carNaturalKey != null ? carNaturalKey.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PackagedProductsNaturalKey(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ", carNaturalKey=" + this.carNaturalKey + ")";
        }
    }

    public MultiItemSelectProducts(@NotNull List<AnalyticsList> analyticsList, @NotNull FlightsOfferNaturalKeys flightsOfferNaturalKeys, String str) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(flightsOfferNaturalKeys, "flightsOfferNaturalKeys");
        this.analyticsList = analyticsList;
        this.flightsOfferNaturalKeys = flightsOfferNaturalKeys;
        this.multiItemPriceToken = str;
    }

    @NotNull
    /* renamed from: a */
    public final List<AnalyticsList> m140617a() {
        return this.analyticsList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsOfferNaturalKeys getFlightsOfferNaturalKeys() {
        return this.flightsOfferNaturalKeys;
    }

    /* renamed from: c, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemSelectProducts)) {
            return false;
        }
        MultiItemSelectProducts multiItemSelectProducts = (MultiItemSelectProducts) other;
        return Intrinsics.m123810e(this.analyticsList, multiItemSelectProducts.analyticsList) && Intrinsics.m123810e(this.flightsOfferNaturalKeys, multiItemSelectProducts.flightsOfferNaturalKeys) && Intrinsics.m123810e(this.multiItemPriceToken, multiItemSelectProducts.multiItemPriceToken);
    }

    public int hashCode() {
        int iHashCode = ((this.analyticsList.hashCode() * 31) + this.flightsOfferNaturalKeys.hashCode()) * 31;
        String str = this.multiItemPriceToken;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "MultiItemSelectProducts(analyticsList=" + this.analyticsList + ", flightsOfferNaturalKeys=" + this.flightsOfferNaturalKeys + ", multiItemPriceToken=" + this.multiItemPriceToken + ")";
    }
}

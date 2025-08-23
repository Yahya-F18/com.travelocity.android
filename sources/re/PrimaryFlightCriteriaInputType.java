package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.fp3;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryFlightCriteriaInputType.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e!B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0018\u0010$¨\u0006%"}, m122960d2 = {"Lre/bb0;", "Lma/m0;", "", "Lre/bb0$a;", "journeyCriterias", "Lre/bb0$b;", "searchPreferences", "Lre/bb0$c;", "travelers", "Lmd0/ud1;", "tripType", "<init>", "(Ljava/util/List;Lre/bb0$b;Ljava/util/List;Lmd0/ud1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lre/bb0$b;", "b", "()Lre/bb0$b;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/ud1;", "()Lmd0/ud1;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.bb0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PrimaryFlightCriteriaInputType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyCriteria> journeyCriterias;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SearchPreferences searchPreferences;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Traveler> travelers;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ud1 tripType;

    /* compiled from: PrimaryFlightCriteriaInputType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/bb0$a;", "", "", "__typename", "Lre/pv;", "flightsJourneyCriteriaInputType", "<init>", "(Ljava/lang/String;Lre/pv;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pv;", "()Lre/pv;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.bb0$a, reason: from toString */
    public static final /* data */ class JourneyCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyCriteriaInputType flightsJourneyCriteriaInputType;

        public JourneyCriteria(@NotNull String __typename, @NotNull FlightsJourneyCriteriaInputType flightsJourneyCriteriaInputType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyCriteriaInputType, "flightsJourneyCriteriaInputType");
            this.__typename = __typename;
            this.flightsJourneyCriteriaInputType = flightsJourneyCriteriaInputType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyCriteriaInputType getFlightsJourneyCriteriaInputType() {
            return this.flightsJourneyCriteriaInputType;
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
            return Intrinsics.m123810e(this.__typename, journeyCriteria.__typename) && Intrinsics.m123810e(this.flightsJourneyCriteriaInputType, journeyCriteria.flightsJourneyCriteriaInputType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyCriteriaInputType.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyCriteria(__typename=" + this.__typename + ", flightsJourneyCriteriaInputType=" + this.flightsJourneyCriteriaInputType + ")";
        }
    }

    /* compiled from: PrimaryFlightCriteriaInputType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/bb0$b;", "", "", "__typename", "Lre/qw;", "flightsSearchPreferencesInputType", "<init>", "(Ljava/lang/String;Lre/qw;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/qw;", "()Lre/qw;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.bb0$b, reason: from toString */
    public static final /* data */ class SearchPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSearchPreferencesInputType flightsSearchPreferencesInputType;

        public SearchPreferences(@NotNull String __typename, @NotNull FlightsSearchPreferencesInputType flightsSearchPreferencesInputType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSearchPreferencesInputType, "flightsSearchPreferencesInputType");
            this.__typename = __typename;
            this.flightsSearchPreferencesInputType = flightsSearchPreferencesInputType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSearchPreferencesInputType getFlightsSearchPreferencesInputType() {
            return this.flightsSearchPreferencesInputType;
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
            return Intrinsics.m123810e(this.__typename, searchPreferences.__typename) && Intrinsics.m123810e(this.flightsSearchPreferencesInputType, searchPreferences.flightsSearchPreferencesInputType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSearchPreferencesInputType.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchPreferences(__typename=" + this.__typename + ", flightsSearchPreferencesInputType=" + this.flightsSearchPreferencesInputType + ")";
        }
    }

    /* compiled from: PrimaryFlightCriteriaInputType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lre/bb0$c;", "", "", "age", "Lmd0/fp3;", "type", "<init>", "(Ljava/lang/Integer;Lmd0/fp3;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Lmd0/fp3;", "()Lmd0/fp3;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.bb0$c, reason: from toString */
    public static final /* data */ class Traveler {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Integer age;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final fp3 type;

        public Traveler(Integer num, @NotNull fp3 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.age = num;
            this.type = type;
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

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Traveler)) {
                return false;
            }
            Traveler traveler = (Traveler) other;
            return Intrinsics.m123810e(this.age, traveler.age) && this.type == traveler.type;
        }

        public int hashCode() {
            Integer num = this.age;
            return ((num == null ? 0 : num.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "Traveler(age=" + this.age + ", type=" + this.type + ")";
        }
    }

    public PrimaryFlightCriteriaInputType(@NotNull List<JourneyCriteria> journeyCriterias, SearchPreferences searchPreferences, @NotNull List<Traveler> travelers, @NotNull ud1 tripType) {
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.journeyCriterias = journeyCriterias;
        this.searchPreferences = searchPreferences;
        this.travelers = travelers;
        this.tripType = tripType;
    }

    @NotNull
    /* renamed from: a */
    public final List<JourneyCriteria> m199478a() {
        return this.journeyCriterias;
    }

    /* renamed from: b, reason: from getter */
    public final SearchPreferences getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: c */
    public final List<Traveler> m199480c() {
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
        if (!(other instanceof PrimaryFlightCriteriaInputType)) {
            return false;
        }
        PrimaryFlightCriteriaInputType primaryFlightCriteriaInputType = (PrimaryFlightCriteriaInputType) other;
        return Intrinsics.m123810e(this.journeyCriterias, primaryFlightCriteriaInputType.journeyCriterias) && Intrinsics.m123810e(this.searchPreferences, primaryFlightCriteriaInputType.searchPreferences) && Intrinsics.m123810e(this.travelers, primaryFlightCriteriaInputType.travelers) && this.tripType == primaryFlightCriteriaInputType.tripType;
    }

    public int hashCode() {
        int iHashCode = this.journeyCriterias.hashCode() * 31;
        SearchPreferences searchPreferences = this.searchPreferences;
        return ((((iHashCode + (searchPreferences == null ? 0 : searchPreferences.hashCode())) * 31) + this.travelers.hashCode()) * 31) + this.tripType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryFlightCriteriaInputType(journeyCriterias=" + this.journeyCriterias + ", searchPreferences=" + this.searchPreferences + ", travelers=" + this.travelers + ", tripType=" + this.tripType + ")";
    }
}

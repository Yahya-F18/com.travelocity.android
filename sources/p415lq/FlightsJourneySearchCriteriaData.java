package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.t11;
import md0.td1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\"\u0018\u001c \u001a\u001eB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b\u0018\u0010\u001f¨\u0006%"}, m122960d2 = {"Llq/ba;", "Lma/m0;", "Llq/ba$c;", "flightsSearchContext", "", "Llq/ba$d;", "journeyCriteria", "Llq/ba$e;", "searchPreferences", "Llq/ba$f;", "travelerDetails", "<init>", "(Llq/ba$c;Ljava/util/List;Llq/ba$e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/ba$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/ba$c;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Llq/ba$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/ba$e;", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.ba, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySearchCriteriaData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSearchContext flightsSearchContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyCriterium> journeyCriteria;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final SearchPreferences searchPreferences;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetail> travelerDetails;

    /* compiled from: FlightsJourneySearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/ba$a;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.ba$a, reason: from toString */
    public static final /* data */ class ArrivalDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public ArrivalDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof ArrivalDate)) {
                return false;
            }
            ArrivalDate arrivalDate = (ArrivalDate) other;
            return Intrinsics.m123810e(this.__typename, arrivalDate.__typename) && Intrinsics.m123810e(this.date, arrivalDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "ArrivalDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/ba$b;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.ba$b, reason: from toString */
    public static final /* data */ class DepartureDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public DepartureDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof DepartureDate)) {
                return false;
            }
            DepartureDate departureDate = (DepartureDate) other;
            return Intrinsics.m123810e(this.__typename, departureDate.__typename) && Intrinsics.m123810e(this.date, departureDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "DepartureDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, m122960d2 = {"Llq/ba$c;", "", "Lmd0/ud1;", "tripType", "", UrlParamsAndKeys.jcidParam, "<init>", "(Lmd0/ud1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ud1;", "b", "()Lmd0/ud1;", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.ba$c, reason: from toString */
    public static final /* data */ class FlightsSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ud1 tripType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String journeysContinuationId;

        public FlightsSearchContext(@NotNull ud1 tripType, String str) {
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            this.tripType = tripType;
            this.journeysContinuationId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getJourneysContinuationId() {
            return this.journeysContinuationId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ud1 getTripType() {
            return this.tripType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsSearchContext)) {
                return false;
            }
            FlightsSearchContext flightsSearchContext = (FlightsSearchContext) other;
            return this.tripType == flightsSearchContext.tripType && Intrinsics.m123810e(this.journeysContinuationId, flightsSearchContext.journeysContinuationId);
        }

        public int hashCode() {
            int iHashCode = this.tripType.hashCode() * 31;
            String str = this.journeysContinuationId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlightsSearchContext(tripType=" + this.tripType + ", journeysContinuationId=" + this.journeysContinuationId + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Llq/ba$d;", "", "Llq/ba$a;", "arrivalDate", "Llq/ba$b;", "departureDate", "", "destination", "origin", "<init>", "(Llq/ba$a;Llq/ba$b;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/ba$a;", "()Llq/ba$a;", "b", "Llq/ba$b;", "()Llq/ba$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.ba$d, reason: from toString */
    public static final /* data */ class JourneyCriterium {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ArrivalDate arrivalDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepartureDate departureDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String destination;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String origin;

        public JourneyCriterium(ArrivalDate arrivalDate, @NotNull DepartureDate departureDate, @NotNull String destination, @NotNull String origin) {
            Intrinsics.checkNotNullParameter(departureDate, "departureDate");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.arrivalDate = arrivalDate;
            this.departureDate = departureDate;
            this.destination = destination;
            this.origin = origin;
        }

        /* renamed from: a, reason: from getter */
        public final ArrivalDate getArrivalDate() {
            return this.arrivalDate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DepartureDate getDepartureDate() {
            return this.departureDate;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getOrigin() {
            return this.origin;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyCriterium)) {
                return false;
            }
            JourneyCriterium journeyCriterium = (JourneyCriterium) other;
            return Intrinsics.m123810e(this.arrivalDate, journeyCriterium.arrivalDate) && Intrinsics.m123810e(this.departureDate, journeyCriterium.departureDate) && Intrinsics.m123810e(this.destination, journeyCriterium.destination) && Intrinsics.m123810e(this.origin, journeyCriterium.origin);
        }

        public int hashCode() {
            ArrivalDate arrivalDate = this.arrivalDate;
            return ((((((arrivalDate == null ? 0 : arrivalDate.hashCode()) * 31) + this.departureDate.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.origin.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyCriterium(arrivalDate=" + this.arrivalDate + ", departureDate=" + this.departureDate + ", destination=" + this.destination + ", origin=" + this.origin + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llq/ba$e;", "", "Lmd0/t11;", "cabinClass", "<init>", "(Lmd0/t11;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/t11;", "()Lmd0/t11;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.ba$e, reason: from toString */
    public static final /* data */ class SearchPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final t11 cabinClass;

        public SearchPreferences(@NotNull t11 cabinClass) {
            Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
            this.cabinClass = cabinClass;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final t11 getCabinClass() {
            return this.cabinClass;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchPreferences) && this.cabinClass == ((SearchPreferences) other).cabinClass;
        }

        public int hashCode() {
            return this.cabinClass.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchPreferences(cabinClass=" + this.cabinClass + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Llq/ba$f;", "", "", "", "ages", "count", "Lmd0/td1;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Ljava/util/List;ILmd0/td1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/td1;", "()Lmd0/td1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.ba$f, reason: from toString */
    public static final /* data */ class TravelerDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Integer> ages;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int count;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final td1 travelerType;

        public TravelerDetail(List<Integer> list, int i14, @NotNull td1 travelerType) {
            Intrinsics.checkNotNullParameter(travelerType, "travelerType");
            this.ages = list;
            this.count = i14;
            this.travelerType = travelerType;
        }

        /* renamed from: a */
        public final List<Integer> m140340a() {
            return this.ages;
        }

        /* renamed from: b, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final td1 getTravelerType() {
            return this.travelerType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelerDetail)) {
                return false;
            }
            TravelerDetail travelerDetail = (TravelerDetail) other;
            return Intrinsics.m123810e(this.ages, travelerDetail.ages) && this.count == travelerDetail.count && this.travelerType == travelerDetail.travelerType;
        }

        public int hashCode() {
            List<Integer> list = this.ages;
            return ((((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.travelerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelerDetail(ages=" + this.ages + ", count=" + this.count + ", travelerType=" + this.travelerType + ")";
        }
    }

    public FlightsJourneySearchCriteriaData(@NotNull FlightsSearchContext flightsSearchContext, @NotNull List<JourneyCriterium> journeyCriteria, SearchPreferences searchPreferences, @NotNull List<TravelerDetail> travelerDetails) {
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        this.flightsSearchContext = flightsSearchContext;
        this.journeyCriteria = journeyCriteria;
        this.searchPreferences = searchPreferences;
        this.travelerDetails = travelerDetails;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsSearchContext getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    /* renamed from: b */
    public final List<JourneyCriterium> m140326b() {
        return this.journeyCriteria;
    }

    /* renamed from: c, reason: from getter */
    public final SearchPreferences getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: d */
    public final List<TravelerDetail> m140328d() {
        return this.travelerDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySearchCriteriaData)) {
            return false;
        }
        FlightsJourneySearchCriteriaData flightsJourneySearchCriteriaData = (FlightsJourneySearchCriteriaData) other;
        return Intrinsics.m123810e(this.flightsSearchContext, flightsJourneySearchCriteriaData.flightsSearchContext) && Intrinsics.m123810e(this.journeyCriteria, flightsJourneySearchCriteriaData.journeyCriteria) && Intrinsics.m123810e(this.searchPreferences, flightsJourneySearchCriteriaData.searchPreferences) && Intrinsics.m123810e(this.travelerDetails, flightsJourneySearchCriteriaData.travelerDetails);
    }

    public int hashCode() {
        int iHashCode = ((this.flightsSearchContext.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31;
        SearchPreferences searchPreferences = this.searchPreferences;
        return ((iHashCode + (searchPreferences == null ? 0 : searchPreferences.hashCode())) * 31) + this.travelerDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySearchCriteriaData(flightsSearchContext=" + this.flightsSearchContext + ", journeyCriteria=" + this.journeyCriteria + ", searchPreferences=" + this.searchPreferences + ", travelerDetails=" + this.travelerDetails + ")";
    }
}

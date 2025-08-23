package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.t11;
import md0.td1;
import md0.ud1;
import md0.uz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0006#\u001a \u001e\"\u001cBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b\u001e\u0010!¨\u0006("}, m122960d2 = {"Llq/aa;", "Lma/m0;", "Llq/aa$b;", "flightsSearchContext", "", "Llq/aa$d;", "previousFlightSelections", "Llq/aa$c;", "journeyCriteria", "Llq/aa$e;", "searchPreferences", "Llq/aa$f;", "travelerDetails", "<init>", "(Llq/aa$b;Ljava/util/List;Ljava/util/List;Llq/aa$e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/aa$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/aa$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "g", "Llq/aa$e;", "()Llq/aa$e;", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.aa, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySearchCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSearchContext flightsSearchContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<PreviousFlightSelection> previousFlightSelections;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyCriterium> journeyCriteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SearchPreferences searchPreferences;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetail> travelerDetails;

    /* compiled from: FlightsJourneySearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Llq/aa$a;", "", "", "day", "month", "year", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.aa$a, reason: from toString */
    public static final /* data */ class DepartureDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int year;

        public DepartureDate(int i14, int i15, int i16) {
            this.day = i14;
            this.month = i15;
            this.year = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* renamed from: c, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DepartureDate)) {
                return false;
            }
            DepartureDate departureDate = (DepartureDate) other;
            return this.day == departureDate.day && this.month == departureDate.month && this.year == departureDate.year;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year);
        }

        @NotNull
        public String toString() {
            return "DepartureDate(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Llq/aa$b;", "", "", UrlParamsAndKeys.jcidParam, "Lmd0/ud1;", "tripType", UrlParamsAndKeys.obidParam, "previousOriginalBookingId", "<init>", "(Ljava/lang/String;Lmd0/ud1;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/ud1;", "d", "()Lmd0/ud1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.aa$b, reason: from toString */
    public static final /* data */ class FlightsSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String journeysContinuationId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ud1 tripType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String originalBookingId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String previousOriginalBookingId;

        public FlightsSearchContext(String str, @NotNull ud1 tripType, String str2, String str3) {
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            this.journeysContinuationId = str;
            this.tripType = tripType;
            this.originalBookingId = str2;
            this.previousOriginalBookingId = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getJourneysContinuationId() {
            return this.journeysContinuationId;
        }

        /* renamed from: b, reason: from getter */
        public final String getOriginalBookingId() {
            return this.originalBookingId;
        }

        /* renamed from: c, reason: from getter */
        public final String getPreviousOriginalBookingId() {
            return this.previousOriginalBookingId;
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
            if (!(other instanceof FlightsSearchContext)) {
                return false;
            }
            FlightsSearchContext flightsSearchContext = (FlightsSearchContext) other;
            return Intrinsics.m123810e(this.journeysContinuationId, flightsSearchContext.journeysContinuationId) && this.tripType == flightsSearchContext.tripType && Intrinsics.m123810e(this.originalBookingId, flightsSearchContext.originalBookingId) && Intrinsics.m123810e(this.previousOriginalBookingId, flightsSearchContext.previousOriginalBookingId);
        }

        public int hashCode() {
            String str = this.journeysContinuationId;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.tripType.hashCode()) * 31;
            String str2 = this.originalBookingId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.previousOriginalBookingId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSearchContext(journeysContinuationId=" + this.journeysContinuationId + ", tripType=" + this.tripType + ", originalBookingId=" + this.originalBookingId + ", previousOriginalBookingId=" + this.previousOriginalBookingId + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Llq/aa$c;", "", "Llq/aa$a;", "departureDate", "", "destination", "origin", "<init>", "(Llq/aa$a;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/aa$a;", "()Llq/aa$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.aa$c, reason: from toString */
    public static final /* data */ class JourneyCriterium {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepartureDate departureDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String destination;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String origin;

        public JourneyCriterium(@NotNull DepartureDate departureDate, @NotNull String destination, @NotNull String origin) {
            Intrinsics.checkNotNullParameter(departureDate, "departureDate");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.departureDate = departureDate;
            this.destination = destination;
            this.origin = origin;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DepartureDate getDepartureDate() {
            return this.departureDate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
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
            return Intrinsics.m123810e(this.departureDate, journeyCriterium.departureDate) && Intrinsics.m123810e(this.destination, journeyCriterium.destination) && Intrinsics.m123810e(this.origin, journeyCriterium.origin);
        }

        public int hashCode() {
            return (((this.departureDate.hashCode() * 31) + this.destination.hashCode()) * 31) + this.origin.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyCriterium(departureDate=" + this.departureDate + ", destination=" + this.destination + ", origin=" + this.origin + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, m122960d2 = {"Llq/aa$d;", "", "", "journeyIndex", "", "offerIdentifier", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.aa$d, reason: from toString */
    public static final /* data */ class PreviousFlightSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int journeyIndex;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerIdentifier;

        public PreviousFlightSelection(int i14, @NotNull String offerIdentifier) {
            Intrinsics.checkNotNullParameter(offerIdentifier, "offerIdentifier");
            this.journeyIndex = i14;
            this.offerIdentifier = offerIdentifier;
        }

        /* renamed from: a, reason: from getter */
        public final int getJourneyIndex() {
            return this.journeyIndex;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getOfferIdentifier() {
            return this.offerIdentifier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreviousFlightSelection)) {
                return false;
            }
            PreviousFlightSelection previousFlightSelection = (PreviousFlightSelection) other;
            return this.journeyIndex == previousFlightSelection.journeyIndex && Intrinsics.m123810e(this.offerIdentifier, previousFlightSelection.offerIdentifier);
        }

        public int hashCode() {
            return (Integer.hashCode(this.journeyIndex) * 31) + this.offerIdentifier.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreviousFlightSelection(journeyIndex=" + this.journeyIndex + ", offerIdentifier=" + this.offerIdentifier + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteria.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Llq/aa$e;", "", "", "Lmd0/uz0;", "advancedFilters", "", "airline", "Lmd0/t11;", "cabinClass", "<init>", "(Ljava/util/List;Ljava/lang/String;Lmd0/t11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/t11;", "()Lmd0/t11;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.aa$e, reason: from toString */
    public static final /* data */ class SearchPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<uz0> advancedFilters;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String airline;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final t11 cabinClass;

        /* JADX WARN: Multi-variable type inference failed */
        public SearchPreferences(List<? extends uz0> list, String str, @NotNull t11 cabinClass) {
            Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
            this.advancedFilters = list;
            this.airline = str;
            this.cabinClass = cabinClass;
        }

        /* renamed from: a */
        public final List<uz0> m140258a() {
            return this.advancedFilters;
        }

        /* renamed from: b, reason: from getter */
        public final String getAirline() {
            return this.airline;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final t11 getCabinClass() {
            return this.cabinClass;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchPreferences)) {
                return false;
            }
            SearchPreferences searchPreferences = (SearchPreferences) other;
            return Intrinsics.m123810e(this.advancedFilters, searchPreferences.advancedFilters) && Intrinsics.m123810e(this.airline, searchPreferences.airline) && this.cabinClass == searchPreferences.cabinClass;
        }

        public int hashCode() {
            List<uz0> list = this.advancedFilters;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.airline;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.cabinClass.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchPreferences(advancedFilters=" + this.advancedFilters + ", airline=" + this.airline + ", cabinClass=" + this.cabinClass + ")";
        }
    }

    /* compiled from: FlightsJourneySearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Llq/aa$f;", "", "", "", "ages", "count", "Lmd0/td1;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Ljava/util/List;ILmd0/td1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/td1;", "()Lmd0/td1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.aa$f, reason: from toString */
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
        public final List<Integer> m140261a() {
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

    public FlightsJourneySearchCriteria(@NotNull FlightsSearchContext flightsSearchContext, List<PreviousFlightSelection> list, @NotNull List<JourneyCriterium> journeyCriteria, SearchPreferences searchPreferences, @NotNull List<TravelerDetail> travelerDetails) {
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        this.flightsSearchContext = flightsSearchContext;
        this.previousFlightSelections = list;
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
    public final List<JourneyCriterium> m140242b() {
        return this.journeyCriteria;
    }

    /* renamed from: c */
    public final List<PreviousFlightSelection> m140243c() {
        return this.previousFlightSelections;
    }

    /* renamed from: d, reason: from getter */
    public final SearchPreferences getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: e */
    public final List<TravelerDetail> m140245e() {
        return this.travelerDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySearchCriteria)) {
            return false;
        }
        FlightsJourneySearchCriteria flightsJourneySearchCriteria = (FlightsJourneySearchCriteria) other;
        return Intrinsics.m123810e(this.flightsSearchContext, flightsJourneySearchCriteria.flightsSearchContext) && Intrinsics.m123810e(this.previousFlightSelections, flightsJourneySearchCriteria.previousFlightSelections) && Intrinsics.m123810e(this.journeyCriteria, flightsJourneySearchCriteria.journeyCriteria) && Intrinsics.m123810e(this.searchPreferences, flightsJourneySearchCriteria.searchPreferences) && Intrinsics.m123810e(this.travelerDetails, flightsJourneySearchCriteria.travelerDetails);
    }

    public int hashCode() {
        int iHashCode = this.flightsSearchContext.hashCode() * 31;
        List<PreviousFlightSelection> list = this.previousFlightSelections;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.journeyCriteria.hashCode()) * 31;
        SearchPreferences searchPreferences = this.searchPreferences;
        return ((iHashCode2 + (searchPreferences != null ? searchPreferences.hashCode() : 0)) * 31) + this.travelerDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySearchCriteria(flightsSearchContext=" + this.flightsSearchContext + ", previousFlightSelections=" + this.previousFlightSelections + ", journeyCriteria=" + this.journeyCriteria + ", searchPreferences=" + this.searchPreferences + ", travelerDetails=" + this.travelerDetails + ")";
    }
}

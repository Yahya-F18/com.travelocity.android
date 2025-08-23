package mp;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.p91;
import md0.td1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchCriteriaFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmp/m6;", "Lma/m0;", "Lmp/m6$a;", "flightsSearchContext", "", "Lmp/m6$b;", "travelerDetails", "<init>", "(Lmp/m6$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmp/m6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmp/m6$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.m6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class SearchCriteriaFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSearchContext flightsSearchContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetail> travelerDetails;

    /* compiled from: SearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001b\u0010\u000f¨\u0006\""}, m122960d2 = {"Lmp/m6$a;", "", "", "hasCreditRedemptionIntent", "", UrlParamsAndKeys.obidParam, "", "Lmd0/p91;", "searchCriteriaMismatch", "Lmd0/ud1;", "tripType", "previousOriginalBookingId", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lmd0/ud1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "Lmd0/ud1;", "e", "()Lmd0/ud1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.m6$a, reason: from toString */
    public static final /* data */ class FlightsSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean hasCreditRedemptionIntent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String originalBookingId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<p91> searchCriteriaMismatch;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ud1 tripType;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String previousOriginalBookingId;

        /* JADX WARN: Multi-variable type inference failed */
        public FlightsSearchContext(Boolean bool, String str, List<? extends p91> list, @NotNull ud1 tripType, String str2) {
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            this.hasCreditRedemptionIntent = bool;
            this.originalBookingId = str;
            this.searchCriteriaMismatch = list;
            this.tripType = tripType;
            this.previousOriginalBookingId = str2;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getHasCreditRedemptionIntent() {
            return this.hasCreditRedemptionIntent;
        }

        /* renamed from: b, reason: from getter */
        public final String getOriginalBookingId() {
            return this.originalBookingId;
        }

        /* renamed from: c, reason: from getter */
        public final String getPreviousOriginalBookingId() {
            return this.previousOriginalBookingId;
        }

        /* renamed from: d */
        public final List<p91> m165982d() {
            return this.searchCriteriaMismatch;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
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
            return Intrinsics.m123810e(this.hasCreditRedemptionIntent, flightsSearchContext.hasCreditRedemptionIntent) && Intrinsics.m123810e(this.originalBookingId, flightsSearchContext.originalBookingId) && Intrinsics.m123810e(this.searchCriteriaMismatch, flightsSearchContext.searchCriteriaMismatch) && this.tripType == flightsSearchContext.tripType && Intrinsics.m123810e(this.previousOriginalBookingId, flightsSearchContext.previousOriginalBookingId);
        }

        public int hashCode() {
            Boolean bool = this.hasCreditRedemptionIntent;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.originalBookingId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<p91> list = this.searchCriteriaMismatch;
            int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.tripType.hashCode()) * 31;
            String str2 = this.previousOriginalBookingId;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSearchContext(hasCreditRedemptionIntent=" + this.hasCreditRedemptionIntent + ", originalBookingId=" + this.originalBookingId + ", searchCriteriaMismatch=" + this.searchCriteriaMismatch + ", tripType=" + this.tripType + ", previousOriginalBookingId=" + this.previousOriginalBookingId + ")";
        }
    }

    /* compiled from: SearchCriteriaFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmp/m6$b;", "", "", "", "ages", "count", "Lmd0/td1;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Ljava/util/List;ILmd0/td1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/td1;", "()Lmd0/td1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.m6$b, reason: from toString */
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
        public final List<Integer> m165984a() {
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

    public SearchCriteriaFragment(@NotNull FlightsSearchContext flightsSearchContext, @NotNull List<TravelerDetail> travelerDetails) {
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        this.flightsSearchContext = flightsSearchContext;
        this.travelerDetails = travelerDetails;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsSearchContext getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    /* renamed from: b */
    public final List<TravelerDetail> m165978b() {
        return this.travelerDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchCriteriaFragment)) {
            return false;
        }
        SearchCriteriaFragment searchCriteriaFragment = (SearchCriteriaFragment) other;
        return Intrinsics.m123810e(this.flightsSearchContext, searchCriteriaFragment.flightsSearchContext) && Intrinsics.m123810e(this.travelerDetails, searchCriteriaFragment.travelerDetails);
    }

    public int hashCode() {
        return (this.flightsSearchContext.hashCode() * 31) + this.travelerDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchCriteriaFragment(flightsSearchContext=" + this.flightsSearchContext + ", travelerDetails=" + this.travelerDetails + ")";
    }
}

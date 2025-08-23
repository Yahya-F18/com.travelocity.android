package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lkb2/y;", "", "", "Lkb2/r;", "journeyCriterias", "Lkb2/s;", "searchPreferences", "Lkb2/f0;", "travelers", "Lkb2/t;", "tripType", "<init>", "(Ljava/util/List;Lkb2/s;Ljava/util/List;Lkb2/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lkb2/s;", "()Lkb2/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lkb2/t;", "()Lkb2/t;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PrimaryFlightCriteriaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaData> journeyCriterias;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsSearchPreferencesData searchPreferences;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetailsData> travelers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC39112t tripType;

    public PrimaryFlightCriteriaData(@NotNull List<FlightsJourneyCriteriaData> journeyCriterias, FlightsSearchPreferencesData flightsSearchPreferencesData, @NotNull List<TravelerDetailsData> travelers, @NotNull EnumC39112t tripType) {
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.journeyCriterias = journeyCriterias;
        this.searchPreferences = flightsSearchPreferencesData;
        this.travelers = travelers;
        this.tripType = tripType;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsJourneyCriteriaData> m116889a() {
        return this.journeyCriterias;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsSearchPreferencesData getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: c */
    public final List<TravelerDetailsData> m116891c() {
        return this.travelers;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC39112t getTripType() {
        return this.tripType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryFlightCriteriaData)) {
            return false;
        }
        PrimaryFlightCriteriaData primaryFlightCriteriaData = (PrimaryFlightCriteriaData) other;
        return Intrinsics.m123810e(this.journeyCriterias, primaryFlightCriteriaData.journeyCriterias) && Intrinsics.m123810e(this.searchPreferences, primaryFlightCriteriaData.searchPreferences) && Intrinsics.m123810e(this.travelers, primaryFlightCriteriaData.travelers) && this.tripType == primaryFlightCriteriaData.tripType;
    }

    public int hashCode() {
        int iHashCode = this.journeyCriterias.hashCode() * 31;
        FlightsSearchPreferencesData flightsSearchPreferencesData = this.searchPreferences;
        return ((((iHashCode + (flightsSearchPreferencesData == null ? 0 : flightsSearchPreferencesData.hashCode())) * 31) + this.travelers.hashCode()) * 31) + this.tripType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryFlightCriteriaData(journeyCriterias=" + this.journeyCriterias + ", searchPreferences=" + this.searchPreferences + ", travelers=" + this.travelers + ", tripType=" + this.tripType + ")";
    }
}

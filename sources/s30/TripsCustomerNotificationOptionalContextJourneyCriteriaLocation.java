package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCustomerNotificationOptionalContextJourneyCriteriaLocation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Ls30/h8;", "Lma/m0;", "", "airportTLA", "propertyId", "regionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.h8, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsCustomerNotificationOptionalContextJourneyCriteriaLocation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String airportTLA;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String propertyId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String regionId;

    public TripsCustomerNotificationOptionalContextJourneyCriteriaLocation(String str, String str2, String str3) {
        this.airportTLA = str;
        this.propertyId = str2;
        this.regionId = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirportTLA() {
        return this.airportTLA;
    }

    /* renamed from: b, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    /* renamed from: c, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCustomerNotificationOptionalContextJourneyCriteriaLocation)) {
            return false;
        }
        TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation = (TripsCustomerNotificationOptionalContextJourneyCriteriaLocation) other;
        return Intrinsics.m123810e(this.airportTLA, tripsCustomerNotificationOptionalContextJourneyCriteriaLocation.airportTLA) && Intrinsics.m123810e(this.propertyId, tripsCustomerNotificationOptionalContextJourneyCriteriaLocation.propertyId) && Intrinsics.m123810e(this.regionId, tripsCustomerNotificationOptionalContextJourneyCriteriaLocation.regionId);
    }

    public int hashCode() {
        String str = this.airportTLA;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.propertyId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.regionId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsCustomerNotificationOptionalContextJourneyCriteriaLocation(airportTLA=" + this.airportTLA + ", propertyId=" + this.propertyId + ", regionId=" + this.regionId + ")";
    }
}

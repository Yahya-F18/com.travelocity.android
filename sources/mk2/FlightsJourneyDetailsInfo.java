package mk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyDetailsSection;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u0018\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000f¨\u0006%"}, m122960d2 = {"Lmk2/h;", "Ljava/io/Serializable;", "", "Llq/l9$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Lmk2/f;", "arrivalInformation", "departureInformation", "Llq/l9$d;", "details", "", "connectionAdditionalInformation", "<init>", "(Ljava/util/List;Lmk2/f;Lmk2/f;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lmk2/f;", "b", "()Lmk2/f;", PhoneLaunchActivity.TAG, "g", "h", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightsJourneyDetailsInfo implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<FlightsJourneyDetailsSection.Amenity> amenities;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsCoordinateInformation arrivalInformation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsCoordinateInformation departureInformation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyDetailsSection.Detail> details;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String connectionAdditionalInformation;

    public FlightsJourneyDetailsInfo(List<FlightsJourneyDetailsSection.Amenity> list, @NotNull FlightsCoordinateInformation arrivalInformation, @NotNull FlightsCoordinateInformation departureInformation, @NotNull List<FlightsJourneyDetailsSection.Detail> details, String str) {
        Intrinsics.checkNotNullParameter(arrivalInformation, "arrivalInformation");
        Intrinsics.checkNotNullParameter(departureInformation, "departureInformation");
        Intrinsics.checkNotNullParameter(details, "details");
        this.amenities = list;
        this.arrivalInformation = arrivalInformation;
        this.departureInformation = departureInformation;
        this.details = details;
        this.connectionAdditionalInformation = str;
    }

    /* renamed from: a */
    public final List<FlightsJourneyDetailsSection.Amenity> m164845a() {
        return this.amenities;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsCoordinateInformation getArrivalInformation() {
        return this.arrivalInformation;
    }

    /* renamed from: c, reason: from getter */
    public final String getConnectionAdditionalInformation() {
        return this.connectionAdditionalInformation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightsCoordinateInformation getDepartureInformation() {
        return this.departureInformation;
    }

    @NotNull
    /* renamed from: e */
    public final List<FlightsJourneyDetailsSection.Detail> m164849e() {
        return this.details;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneyDetailsInfo)) {
            return false;
        }
        FlightsJourneyDetailsInfo flightsJourneyDetailsInfo = (FlightsJourneyDetailsInfo) other;
        return Intrinsics.m123810e(this.amenities, flightsJourneyDetailsInfo.amenities) && Intrinsics.m123810e(this.arrivalInformation, flightsJourneyDetailsInfo.arrivalInformation) && Intrinsics.m123810e(this.departureInformation, flightsJourneyDetailsInfo.departureInformation) && Intrinsics.m123810e(this.details, flightsJourneyDetailsInfo.details) && Intrinsics.m123810e(this.connectionAdditionalInformation, flightsJourneyDetailsInfo.connectionAdditionalInformation);
    }

    public int hashCode() {
        List<FlightsJourneyDetailsSection.Amenity> list = this.amenities;
        int iHashCode = (((((((list == null ? 0 : list.hashCode()) * 31) + this.arrivalInformation.hashCode()) * 31) + this.departureInformation.hashCode()) * 31) + this.details.hashCode()) * 31;
        String str = this.connectionAdditionalInformation;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyDetailsInfo(amenities=" + this.amenities + ", arrivalInformation=" + this.arrivalInformation + ", departureInformation=" + this.departureInformation + ", details=" + this.details + ", connectionAdditionalInformation=" + this.connectionAdditionalInformation + ")";
    }
}

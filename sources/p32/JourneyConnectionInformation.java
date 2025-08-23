package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lp32/u;", "", "Lp32/x;", "journeyInfoSection", "Lp32/m;", "flightsConnection", "Lp32/t;", "journeyAmenities", "Lp32/n;", "layoverInfo", "<init>", "(Lp32/x;Lp32/m;Lp32/t;Lp32/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp32/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lp32/x;", "b", "Lp32/m;", "()Lp32/m;", "Lp32/t;", "()Lp32/t;", "d", "Lp32/n;", "()Lp32/n;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.u, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyConnectionInformation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final JourneyInfoSection journeyInfoSection;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsConnection flightsConnection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final JourneyAmenities journeyAmenities;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsIconAndLabel layoverInfo;

    public JourneyConnectionInformation(JourneyInfoSection journeyInfoSection, FlightsConnection flightsConnection, JourneyAmenities journeyAmenities, FlightsIconAndLabel flightsIconAndLabel) {
        this.journeyInfoSection = journeyInfoSection;
        this.flightsConnection = flightsConnection;
        this.journeyAmenities = journeyAmenities;
        this.layoverInfo = flightsIconAndLabel;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsConnection getFlightsConnection() {
        return this.flightsConnection;
    }

    /* renamed from: b, reason: from getter */
    public final JourneyAmenities getJourneyAmenities() {
        return this.journeyAmenities;
    }

    /* renamed from: c, reason: from getter */
    public final JourneyInfoSection getJourneyInfoSection() {
        return this.journeyInfoSection;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsIconAndLabel getLayoverInfo() {
        return this.layoverInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyConnectionInformation)) {
            return false;
        }
        JourneyConnectionInformation journeyConnectionInformation = (JourneyConnectionInformation) other;
        return Intrinsics.m123810e(this.journeyInfoSection, journeyConnectionInformation.journeyInfoSection) && Intrinsics.m123810e(this.flightsConnection, journeyConnectionInformation.flightsConnection) && Intrinsics.m123810e(this.journeyAmenities, journeyConnectionInformation.journeyAmenities) && Intrinsics.m123810e(this.layoverInfo, journeyConnectionInformation.layoverInfo);
    }

    public int hashCode() {
        JourneyInfoSection journeyInfoSection = this.journeyInfoSection;
        int iHashCode = (journeyInfoSection == null ? 0 : journeyInfoSection.hashCode()) * 31;
        FlightsConnection flightsConnection = this.flightsConnection;
        int iHashCode2 = (iHashCode + (flightsConnection == null ? 0 : flightsConnection.hashCode())) * 31;
        JourneyAmenities journeyAmenities = this.journeyAmenities;
        int iHashCode3 = (iHashCode2 + (journeyAmenities == null ? 0 : journeyAmenities.hashCode())) * 31;
        FlightsIconAndLabel flightsIconAndLabel = this.layoverInfo;
        return iHashCode3 + (flightsIconAndLabel != null ? flightsIconAndLabel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JourneyConnectionInformation(journeyInfoSection=" + this.journeyInfoSection + ", flightsConnection=" + this.flightsConnection + ", journeyAmenities=" + this.journeyAmenities + ", layoverInfo=" + this.layoverInfo + ")";
    }
}

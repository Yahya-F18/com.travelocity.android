package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyTravelAdTrackingInfo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u001d\u0010\r¨\u0006!"}, m122960d2 = {"Loy/pd;", "Lma/m0;", "", "beaconIssued", "candidateHmGuid", "position", "rank", "slots", "testVersionOverride", "trackingData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "j", "common-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.pd, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyTravelAdTrackingInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String beaconIssued;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String candidateHmGuid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String position;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String rank;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String slots;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String testVersionOverride;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String trackingData;

    public PropertyTravelAdTrackingInfo(String str, String str2, String str3, String str4, String str5, String str6, @NotNull String trackingData) {
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        this.beaconIssued = str;
        this.candidateHmGuid = str2;
        this.position = str3;
        this.rank = str4;
        this.slots = str5;
        this.testVersionOverride = str6;
        this.trackingData = trackingData;
    }

    /* renamed from: a, reason: from getter */
    public final String getBeaconIssued() {
        return this.beaconIssued;
    }

    /* renamed from: b, reason: from getter */
    public final String getCandidateHmGuid() {
        return this.candidateHmGuid;
    }

    /* renamed from: c, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* renamed from: d, reason: from getter */
    public final String getRank() {
        return this.rank;
    }

    /* renamed from: e, reason: from getter */
    public final String getSlots() {
        return this.slots;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyTravelAdTrackingInfo)) {
            return false;
        }
        PropertyTravelAdTrackingInfo propertyTravelAdTrackingInfo = (PropertyTravelAdTrackingInfo) other;
        return Intrinsics.m123810e(this.beaconIssued, propertyTravelAdTrackingInfo.beaconIssued) && Intrinsics.m123810e(this.candidateHmGuid, propertyTravelAdTrackingInfo.candidateHmGuid) && Intrinsics.m123810e(this.position, propertyTravelAdTrackingInfo.position) && Intrinsics.m123810e(this.rank, propertyTravelAdTrackingInfo.rank) && Intrinsics.m123810e(this.slots, propertyTravelAdTrackingInfo.slots) && Intrinsics.m123810e(this.testVersionOverride, propertyTravelAdTrackingInfo.testVersionOverride) && Intrinsics.m123810e(this.trackingData, propertyTravelAdTrackingInfo.trackingData);
    }

    /* renamed from: f, reason: from getter */
    public final String getTestVersionOverride() {
        return this.testVersionOverride;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTrackingData() {
        return this.trackingData;
    }

    public int hashCode() {
        String str = this.beaconIssued;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.candidateHmGuid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.position;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rank;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.slots;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.testVersionOverride;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.trackingData.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyTravelAdTrackingInfo(beaconIssued=" + this.beaconIssued + ", candidateHmGuid=" + this.candidateHmGuid + ", position=" + this.position + ", rank=" + this.rank + ", slots=" + this.slots + ", testVersionOverride=" + this.testVersionOverride + ", trackingData=" + this.trackingData + ")";
    }
}

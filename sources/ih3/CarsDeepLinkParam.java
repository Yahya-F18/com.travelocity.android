package ih3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsDeepLinkParam.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b-\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b+\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b.\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b1\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b'\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b2\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b)\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b3\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b0\u0010\u001dR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b$\u0010\u001d¨\u00064"}, m122960d2 = {"Lih3/a;", "", "", "pickUpLocation", "pickUpRegionId", "pickUpLatitude", "pickUpLongitude", "dropOffLocation", "dropOffRegionId", "dropOffLatitude", "dropOffLongitude", "pickUpDatePrimary", "dropOffDatePrimary", "pickUpDateSecondary", "dropOffDateSecondary", "pickUpTime", "dropOffTime", "driverAge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "t", "()Z", "s", "r", "p", "q", "u", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "l", "b", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "d", "m", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "o", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih3.a, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class CarsDeepLinkParam {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String pickUpLocation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String pickUpRegionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String pickUpLatitude;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String pickUpLongitude;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String dropOffLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String dropOffRegionId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String dropOffLatitude;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String dropOffLongitude;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String pickUpDatePrimary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String dropOffDatePrimary;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String pickUpDateSecondary;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String dropOffDateSecondary;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String pickUpTime;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String dropOffTime;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String driverAge;

    public CarsDeepLinkParam() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getDriverAge() {
        return this.driverAge;
    }

    /* renamed from: b, reason: from getter */
    public final String getDropOffDatePrimary() {
        return this.dropOffDatePrimary;
    }

    /* renamed from: c, reason: from getter */
    public final String getDropOffDateSecondary() {
        return this.dropOffDateSecondary;
    }

    /* renamed from: d, reason: from getter */
    public final String getDropOffLatitude() {
        return this.dropOffLatitude;
    }

    /* renamed from: e, reason: from getter */
    public final String getDropOffLocation() {
        return this.dropOffLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarsDeepLinkParam)) {
            return false;
        }
        CarsDeepLinkParam carsDeepLinkParam = (CarsDeepLinkParam) other;
        return Intrinsics.m123810e(this.pickUpLocation, carsDeepLinkParam.pickUpLocation) && Intrinsics.m123810e(this.pickUpRegionId, carsDeepLinkParam.pickUpRegionId) && Intrinsics.m123810e(this.pickUpLatitude, carsDeepLinkParam.pickUpLatitude) && Intrinsics.m123810e(this.pickUpLongitude, carsDeepLinkParam.pickUpLongitude) && Intrinsics.m123810e(this.dropOffLocation, carsDeepLinkParam.dropOffLocation) && Intrinsics.m123810e(this.dropOffRegionId, carsDeepLinkParam.dropOffRegionId) && Intrinsics.m123810e(this.dropOffLatitude, carsDeepLinkParam.dropOffLatitude) && Intrinsics.m123810e(this.dropOffLongitude, carsDeepLinkParam.dropOffLongitude) && Intrinsics.m123810e(this.pickUpDatePrimary, carsDeepLinkParam.pickUpDatePrimary) && Intrinsics.m123810e(this.dropOffDatePrimary, carsDeepLinkParam.dropOffDatePrimary) && Intrinsics.m123810e(this.pickUpDateSecondary, carsDeepLinkParam.pickUpDateSecondary) && Intrinsics.m123810e(this.dropOffDateSecondary, carsDeepLinkParam.dropOffDateSecondary) && Intrinsics.m123810e(this.pickUpTime, carsDeepLinkParam.pickUpTime) && Intrinsics.m123810e(this.dropOffTime, carsDeepLinkParam.dropOffTime) && Intrinsics.m123810e(this.driverAge, carsDeepLinkParam.driverAge);
    }

    /* renamed from: f, reason: from getter */
    public final String getDropOffLongitude() {
        return this.dropOffLongitude;
    }

    /* renamed from: g, reason: from getter */
    public final String getDropOffRegionId() {
        return this.dropOffRegionId;
    }

    /* renamed from: h, reason: from getter */
    public final String getDropOffTime() {
        return this.dropOffTime;
    }

    public int hashCode() {
        String str = this.pickUpLocation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pickUpRegionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pickUpLatitude;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pickUpLongitude;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dropOffLocation;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dropOffRegionId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dropOffLatitude;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dropOffLongitude;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pickUpDatePrimary;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dropOffDatePrimary;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pickUpDateSecondary;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.dropOffDateSecondary;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pickUpTime;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.dropOffTime;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.driverAge;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getPickUpDatePrimary() {
        return this.pickUpDatePrimary;
    }

    /* renamed from: j, reason: from getter */
    public final String getPickUpDateSecondary() {
        return this.pickUpDateSecondary;
    }

    /* renamed from: k, reason: from getter */
    public final String getPickUpLatitude() {
        return this.pickUpLatitude;
    }

    /* renamed from: l, reason: from getter */
    public final String getPickUpLocation() {
        return this.pickUpLocation;
    }

    /* renamed from: m, reason: from getter */
    public final String getPickUpLongitude() {
        return this.pickUpLongitude;
    }

    /* renamed from: n, reason: from getter */
    public final String getPickUpRegionId() {
        return this.pickUpRegionId;
    }

    /* renamed from: o, reason: from getter */
    public final String getPickUpTime() {
        return this.pickUpTime;
    }

    /* renamed from: p */
    public final boolean m103198p() {
        String str = this.dropOffDatePrimary;
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = this.dropOffDateSecondary;
        return (str2 == null || str2.length() == 0) ? false : true;
    }

    /* renamed from: q */
    public final boolean m103199q() {
        String str = this.dropOffTime;
        return !(str == null || str.length() == 0);
    }

    /* renamed from: r */
    public final boolean m103200r() {
        String str = this.pickUpTime;
        return !(str == null || str.length() == 0);
    }

    /* renamed from: s */
    public final boolean m103201s() {
        String str = this.pickUpDatePrimary;
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = this.pickUpDateSecondary;
        return (str2 == null || str2.length() == 0) ? false : true;
    }

    /* renamed from: t */
    public final boolean m103202t() {
        String str;
        String str2 = this.pickUpLocation;
        if (str2 != null && str2.length() != 0) {
            return true;
        }
        String str3 = this.pickUpRegionId;
        if (str3 != null && str3.length() != 0) {
            return true;
        }
        String str4 = this.pickUpLatitude;
        return (str4 == null || str4.length() == 0 || (str = this.pickUpLongitude) == null || str.length() == 0) ? false : true;
    }

    @NotNull
    public String toString() {
        return "CarsDeepLinkParam(pickUpLocation=" + this.pickUpLocation + ", pickUpRegionId=" + this.pickUpRegionId + ", pickUpLatitude=" + this.pickUpLatitude + ", pickUpLongitude=" + this.pickUpLongitude + ", dropOffLocation=" + this.dropOffLocation + ", dropOffRegionId=" + this.dropOffRegionId + ", dropOffLatitude=" + this.dropOffLatitude + ", dropOffLongitude=" + this.dropOffLongitude + ", pickUpDatePrimary=" + this.pickUpDatePrimary + ", dropOffDatePrimary=" + this.dropOffDatePrimary + ", pickUpDateSecondary=" + this.pickUpDateSecondary + ", dropOffDateSecondary=" + this.dropOffDateSecondary + ", pickUpTime=" + this.pickUpTime + ", dropOffTime=" + this.dropOffTime + ", driverAge=" + this.driverAge + ")";
    }

    /* renamed from: u */
    public boolean m103203u() {
        return m103202t() && m103201s() && m103200r() && m103198p() && m103199q();
    }

    public CarsDeepLinkParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.pickUpLocation = str;
        this.pickUpRegionId = str2;
        this.pickUpLatitude = str3;
        this.pickUpLongitude = str4;
        this.dropOffLocation = str5;
        this.dropOffRegionId = str6;
        this.dropOffLatitude = str7;
        this.dropOffLongitude = str8;
        this.pickUpDatePrimary = str9;
        this.dropOffDatePrimary = str10;
        this.pickUpDateSecondary = str11;
        this.dropOffDateSecondary = str12;
        this.pickUpTime = str13;
        this.dropOffTime = str14;
        this.driverAge = str15;
    }

    public /* synthetic */ CarsDeepLinkParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7, (i14 & 128) != 0 ? null : str8, (i14 & 256) != 0 ? null : str9, (i14 & 512) != 0 ? null : str10, (i14 & 1024) != 0 ? null : str11, (i14 & 2048) != 0 ? null : str12, (i14 & 4096) != 0 ? null : str13, (i14 & Segment.SIZE) != 0 ? null : str14, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str15);
    }
}

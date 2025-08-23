package p32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailMarkPhrasesFragment;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001e\u0010\u000fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\u0017\u0010\u000f¨\u0006#"}, m122960d2 = {"Lp32/c;", "", "", "airlineName", "airlineNumber", "Lhp/d3$b;", "airlineLogo", "operatingCarrier", "", "Lp32/d;", "airlineDetailList", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lhp/d3$b;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Lhp/d3$b;", "()Lhp/d3$b;", "e", "Ljava/util/List;", "getAirlineDetailList", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AirLineInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String airlineName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String airlineNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsDetailMarkPhrasesFragment.Mark airlineLogo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String operatingCarrier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AirlineDetail> airlineDetailList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public AirLineInfo(@NotNull String airlineName, @NotNull String airlineNumber, FlightsDetailMarkPhrasesFragment.Mark mark, String str, @NotNull List<AirlineDetail> airlineDetailList, String str2) {
        Intrinsics.checkNotNullParameter(airlineName, "airlineName");
        Intrinsics.checkNotNullParameter(airlineNumber, "airlineNumber");
        Intrinsics.checkNotNullParameter(airlineDetailList, "airlineDetailList");
        this.airlineName = airlineName;
        this.airlineNumber = airlineNumber;
        this.airlineLogo = mark;
        this.operatingCarrier = str;
        this.airlineDetailList = airlineDetailList;
        this.accessibility = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsDetailMarkPhrasesFragment.Mark getAirlineLogo() {
        return this.airlineLogo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAirlineName() {
        return this.airlineName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getAirlineNumber() {
        return this.airlineNumber;
    }

    /* renamed from: e, reason: from getter */
    public final String getOperatingCarrier() {
        return this.operatingCarrier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AirLineInfo)) {
            return false;
        }
        AirLineInfo airLineInfo = (AirLineInfo) other;
        return Intrinsics.m123810e(this.airlineName, airLineInfo.airlineName) && Intrinsics.m123810e(this.airlineNumber, airLineInfo.airlineNumber) && Intrinsics.m123810e(this.airlineLogo, airLineInfo.airlineLogo) && Intrinsics.m123810e(this.operatingCarrier, airLineInfo.operatingCarrier) && Intrinsics.m123810e(this.airlineDetailList, airLineInfo.airlineDetailList) && Intrinsics.m123810e(this.accessibility, airLineInfo.accessibility);
    }

    public int hashCode() {
        int iHashCode = ((this.airlineName.hashCode() * 31) + this.airlineNumber.hashCode()) * 31;
        FlightsDetailMarkPhrasesFragment.Mark mark = this.airlineLogo;
        int iHashCode2 = (iHashCode + (mark == null ? 0 : mark.hashCode())) * 31;
        String str = this.operatingCarrier;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.airlineDetailList.hashCode()) * 31;
        String str2 = this.accessibility;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AirLineInfo(airlineName=" + this.airlineName + ", airlineNumber=" + this.airlineNumber + ", airlineLogo=" + this.airlineLogo + ", operatingCarrier=" + this.operatingCarrier + ", airlineDetailList=" + this.airlineDetailList + ", accessibility=" + this.accessibility + ")";
    }
}

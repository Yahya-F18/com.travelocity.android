package com.expedia.bookings.androidcommon.navigation;

import com.expedia.bookings.data.SuggestionResultType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SearchedTrip.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fBk\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJh\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b0\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b3\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b4\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b5\u0010\u001c¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "", "", "tripName", "displayDateRange", "imageUrl", "imageContentDescription", "startDate", "endDate", "gaiaId", "regionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripName", "getDisplayDateRange", "getImageUrl", "getImageContentDescription", "getStartDate", "getEndDate", "getGaiaId", "getRegionType", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class SearchedTrip {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String displayDateRange;

    @NotNull
    private final String endDate;

    @NotNull
    private final String gaiaId;
    private final String imageContentDescription;
    private final String imageUrl;
    private final String regionType;

    @NotNull
    private final String startDate;

    @NotNull
    private final String tripName;

    /* compiled from: SearchedTrip.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SearchedTrip> serializer() {
            return SearchedTrip$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SearchedTrip(int i14, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, C66281s2 c66281s2) {
        if (255 != (i14 & SuggestionResultType.REGION)) {
            C66206d2.m207664a(i14, SuggestionResultType.REGION, SearchedTrip$$serializer.INSTANCE.getDescriptor());
        }
        this.tripName = str;
        this.displayDateRange = str2;
        this.imageUrl = str3;
        this.imageContentDescription = str4;
        this.startDate = str5;
        this.endDate = str6;
        this.gaiaId = str7;
        this.regionType = str8;
    }

    public static /* synthetic */ SearchedTrip copy$default(SearchedTrip searchedTrip, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchedTrip.tripName;
        }
        if ((i14 & 2) != 0) {
            str2 = searchedTrip.displayDateRange;
        }
        if ((i14 & 4) != 0) {
            str3 = searchedTrip.imageUrl;
        }
        if ((i14 & 8) != 0) {
            str4 = searchedTrip.imageContentDescription;
        }
        if ((i14 & 16) != 0) {
            str5 = searchedTrip.startDate;
        }
        if ((i14 & 32) != 0) {
            str6 = searchedTrip.endDate;
        }
        if ((i14 & 64) != 0) {
            str7 = searchedTrip.gaiaId;
        }
        if ((i14 & 128) != 0) {
            str8 = searchedTrip.regionType;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return searchedTrip.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$AndroidCommon_release(SearchedTrip self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.tripName);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 1, c66302x2, self.displayDateRange);
        output.mo196987z(serialDesc, 2, c66302x2, self.imageUrl);
        output.mo196987z(serialDesc, 3, c66302x2, self.imageContentDescription);
        output.mo196984w(serialDesc, 4, self.startDate);
        output.mo196984w(serialDesc, 5, self.endDate);
        output.mo196984w(serialDesc, 6, self.gaiaId);
        output.mo196987z(serialDesc, 7, c66302x2, self.regionType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripName() {
        return this.tripName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDisplayDateRange() {
        return this.displayDateRange;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final SearchedTrip copy(@NotNull String tripName, String displayDateRange, String imageUrl, String imageContentDescription, @NotNull String startDate, @NotNull String endDate, @NotNull String gaiaId, String regionType) {
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        return new SearchedTrip(tripName, displayDateRange, imageUrl, imageContentDescription, startDate, endDate, gaiaId, regionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchedTrip)) {
            return false;
        }
        SearchedTrip searchedTrip = (SearchedTrip) other;
        return Intrinsics.m123810e(this.tripName, searchedTrip.tripName) && Intrinsics.m123810e(this.displayDateRange, searchedTrip.displayDateRange) && Intrinsics.m123810e(this.imageUrl, searchedTrip.imageUrl) && Intrinsics.m123810e(this.imageContentDescription, searchedTrip.imageContentDescription) && Intrinsics.m123810e(this.startDate, searchedTrip.startDate) && Intrinsics.m123810e(this.endDate, searchedTrip.endDate) && Intrinsics.m123810e(this.gaiaId, searchedTrip.gaiaId) && Intrinsics.m123810e(this.regionType, searchedTrip.regionType);
    }

    public final String getDisplayDateRange() {
        return this.displayDateRange;
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getTripName() {
        return this.tripName;
    }

    public int hashCode() {
        int iHashCode = this.tripName.hashCode() * 31;
        String str = this.displayDateRange;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageContentDescription;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.gaiaId.hashCode()) * 31;
        String str4 = this.regionType;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchedTrip(tripName=" + this.tripName + ", displayDateRange=" + this.displayDateRange + ", imageUrl=" + this.imageUrl + ", imageContentDescription=" + this.imageContentDescription + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", gaiaId=" + this.gaiaId + ", regionType=" + this.regionType + ")";
    }

    public SearchedTrip(@NotNull String tripName, String str, String str2, String str3, @NotNull String startDate, @NotNull String endDate, @NotNull String gaiaId, String str4) {
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        this.tripName = tripName;
        this.displayDateRange = str;
        this.imageUrl = str2;
        this.imageContentDescription = str3;
        this.startDate = startDate;
        this.endDate = endDate;
        this.gaiaId = gaiaId;
        this.regionType = str4;
    }
}

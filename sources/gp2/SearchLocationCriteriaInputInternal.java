package gp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.CoordinatesInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationCriteriaInputInternal.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJT\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b%\u0010\u0011¨\u0006&"}, m122960d2 = {"Lgp2/c;", "", "", "isDestination", "isGroundTransfersAirport", "Lmd0/m50;", "lastSearchLatLong", "", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/zl2;", "pageLocation", "searchTerm", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lmd0/m50;Ljava/lang/String;Lmd0/zl2;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lmd0/m50;Ljava/lang/String;Lmd0/zl2;Ljava/lang/String;)Lgp2/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/m50;", "()Lmd0/m50;", "d", "Ljava/lang/String;", "e", "Lmd0/zl2;", "()Lmd0/zl2;", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SearchLocationCriteriaInputInternal {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean isDestination;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean isGroundTransfersAirport;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CoordinatesInput lastSearchLatLong;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String searchTerm;

    public SearchLocationCriteriaInputInternal(Boolean bool, Boolean bool2, CoordinatesInput coordinatesInput, @NotNull String lineOfBusiness, @NotNull zl2 pageLocation, String str) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.isDestination = bool;
        this.isGroundTransfersAirport = bool2;
        this.lastSearchLatLong = coordinatesInput;
        this.lineOfBusiness = lineOfBusiness;
        this.pageLocation = pageLocation;
        this.searchTerm = str;
    }

    /* renamed from: b */
    public static /* synthetic */ SearchLocationCriteriaInputInternal m91115b(SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal, Boolean bool, Boolean bool2, CoordinatesInput coordinatesInput, String str, zl2 zl2Var, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = searchLocationCriteriaInputInternal.isDestination;
        }
        if ((i14 & 2) != 0) {
            bool2 = searchLocationCriteriaInputInternal.isGroundTransfersAirport;
        }
        if ((i14 & 4) != 0) {
            coordinatesInput = searchLocationCriteriaInputInternal.lastSearchLatLong;
        }
        if ((i14 & 8) != 0) {
            str = searchLocationCriteriaInputInternal.lineOfBusiness;
        }
        if ((i14 & 16) != 0) {
            zl2Var = searchLocationCriteriaInputInternal.pageLocation;
        }
        if ((i14 & 32) != 0) {
            str2 = searchLocationCriteriaInputInternal.searchTerm;
        }
        zl2 zl2Var2 = zl2Var;
        String str3 = str2;
        return searchLocationCriteriaInputInternal.m91116a(bool, bool2, coordinatesInput, str, zl2Var2, str3);
    }

    @NotNull
    /* renamed from: a */
    public final SearchLocationCriteriaInputInternal m91116a(Boolean isDestination, Boolean isGroundTransfersAirport, CoordinatesInput lastSearchLatLong, @NotNull String lineOfBusiness, @NotNull zl2 pageLocation, String searchTerm) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        return new SearchLocationCriteriaInputInternal(isDestination, isGroundTransfersAirport, lastSearchLatLong, lineOfBusiness, pageLocation, searchTerm);
    }

    /* renamed from: c, reason: from getter */
    public final CoordinatesInput getLastSearchLatLong() {
        return this.lastSearchLatLong;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationCriteriaInputInternal)) {
            return false;
        }
        SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal = (SearchLocationCriteriaInputInternal) other;
        return Intrinsics.m123810e(this.isDestination, searchLocationCriteriaInputInternal.isDestination) && Intrinsics.m123810e(this.isGroundTransfersAirport, searchLocationCriteriaInputInternal.isGroundTransfersAirport) && Intrinsics.m123810e(this.lastSearchLatLong, searchLocationCriteriaInputInternal.lastSearchLatLong) && Intrinsics.m123810e(this.lineOfBusiness, searchLocationCriteriaInputInternal.lineOfBusiness) && this.pageLocation == searchLocationCriteriaInputInternal.pageLocation && Intrinsics.m123810e(this.searchTerm, searchLocationCriteriaInputInternal.searchTerm);
    }

    /* renamed from: f, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* renamed from: g, reason: from getter */
    public final Boolean getIsDestination() {
        return this.isDestination;
    }

    /* renamed from: h, reason: from getter */
    public final Boolean getIsGroundTransfersAirport() {
        return this.isGroundTransfersAirport;
    }

    public int hashCode() {
        Boolean bool = this.isDestination;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isGroundTransfersAirport;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        CoordinatesInput coordinatesInput = this.lastSearchLatLong;
        int iHashCode3 = (((((iHashCode2 + (coordinatesInput == null ? 0 : coordinatesInput.hashCode())) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.pageLocation.hashCode()) * 31;
        String str = this.searchTerm;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationCriteriaInputInternal(isDestination=" + this.isDestination + ", isGroundTransfersAirport=" + this.isGroundTransfersAirport + ", lastSearchLatLong=" + this.lastSearchLatLong + ", lineOfBusiness=" + this.lineOfBusiness + ", pageLocation=" + this.pageLocation + ", searchTerm=" + this.searchTerm + ")";
    }

    public /* synthetic */ SearchLocationCriteriaInputInternal(Boolean bool, Boolean bool2, CoordinatesInput coordinatesInput, String str, zl2 zl2Var, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : bool2, (i14 & 4) != 0 ? null : coordinatesInput, str, (i14 & 16) != 0 ? zl2.f207716l : zl2Var, str2);
    }
}

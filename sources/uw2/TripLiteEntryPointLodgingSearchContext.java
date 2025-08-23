package uw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripLiteEntryPointSearchContext.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Luw2/e;", "Luw2/f;", "", "checkinDate", "checkoutDate", "destinationId", "Luw2/d;", "flexibleDatesContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luw2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCheckinDate", "b", "getCheckoutDate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getDestinationId", "d", "Luw2/d;", "getFlexibleDatesContext", "()Luw2/d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uw2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripLiteEntryPointLodgingSearchContext implements InterfaceC76746f {

    /* renamed from: e */
    public static final int f311366e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String checkinDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String checkoutDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String destinationId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripLiteEntryPointLodgingFlexibleDatesContext flexibleDatesContext;

    public TripLiteEntryPointLodgingSearchContext() {
        this(null, null, null, null, 15, null);
    }

    @Override // uw2.InterfaceC76746f
    @NotNull
    /* renamed from: a */
    public String mo240453a() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<String> listM240451b;
        Boolean mustIncludeWeekend;
        String selectedFlexibleValue;
        String str6 = this.checkinDate;
        String str7 = null;
        if (str6 != null) {
            str = "checkin=" + str6;
        } else {
            str = null;
        }
        String str8 = this.checkoutDate;
        if (str8 != null) {
            str2 = "checkout=" + str8;
        } else {
            str2 = null;
        }
        String str9 = this.destinationId;
        if (str9 != null) {
            str3 = "destination=" + str9;
        } else {
            str3 = null;
        }
        TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext = this.flexibleDatesContext;
        if (tripLiteEntryPointLodgingFlexibleDatesContext == null || (selectedFlexibleValue = tripLiteEntryPointLodgingFlexibleDatesContext.getSelectedFlexibleValue()) == null) {
            str4 = null;
        } else {
            str4 = "selectedFlexibleValue=" + selectedFlexibleValue;
        }
        TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext2 = this.flexibleDatesContext;
        if (tripLiteEntryPointLodgingFlexibleDatesContext2 == null || (mustIncludeWeekend = tripLiteEntryPointLodgingFlexibleDatesContext2.getMustIncludeWeekend()) == null) {
            str5 = null;
        } else {
            str5 = "mustIncludeWeekend=" + mustIncludeWeekend.booleanValue();
        }
        TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext3 = this.flexibleDatesContext;
        if (tripLiteEntryPointLodgingFlexibleDatesContext3 != null && (listM240451b = tripLiteEntryPointLodgingFlexibleDatesContext3.m240451b()) != null) {
            str7 = "searchRanges=" + CollectionsKt.m123302E0(listM240451b, "_", null, null, 0, null, null, 62, null);
        }
        return "eg:///lodging/search" + CollectionsKt.m123302E0(C41063f.m123532s(str, str2, str3, str4, str5, str7), "&", "?", null, 0, null, null, 60, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripLiteEntryPointLodgingSearchContext)) {
            return false;
        }
        TripLiteEntryPointLodgingSearchContext tripLiteEntryPointLodgingSearchContext = (TripLiteEntryPointLodgingSearchContext) other;
        return Intrinsics.m123810e(this.checkinDate, tripLiteEntryPointLodgingSearchContext.checkinDate) && Intrinsics.m123810e(this.checkoutDate, tripLiteEntryPointLodgingSearchContext.checkoutDate) && Intrinsics.m123810e(this.destinationId, tripLiteEntryPointLodgingSearchContext.destinationId) && Intrinsics.m123810e(this.flexibleDatesContext, tripLiteEntryPointLodgingSearchContext.flexibleDatesContext);
    }

    public int hashCode() {
        String str = this.checkinDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checkoutDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.destinationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext = this.flexibleDatesContext;
        return iHashCode3 + (tripLiteEntryPointLodgingFlexibleDatesContext != null ? tripLiteEntryPointLodgingFlexibleDatesContext.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripLiteEntryPointLodgingSearchContext(checkinDate=" + this.checkinDate + ", checkoutDate=" + this.checkoutDate + ", destinationId=" + this.destinationId + ", flexibleDatesContext=" + this.flexibleDatesContext + ")";
    }

    public TripLiteEntryPointLodgingSearchContext(String str, String str2, String str3, TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext) {
        this.checkinDate = str;
        this.checkoutDate = str2;
        this.destinationId = str3;
        this.flexibleDatesContext = tripLiteEntryPointLodgingFlexibleDatesContext;
    }

    public /* synthetic */ TripLiteEntryPointLodgingSearchContext(String str, String str2, String str3, TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : tripLiteEntryPointLodgingFlexibleDatesContext);
    }
}

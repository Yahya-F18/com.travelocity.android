package bz1;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJR\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0012¨\u0006\""}, m122960d2 = {"Lbz1/c0;", "", "", "sourceId", "destinationId", "Lbz1/a0;", "month", "", "days", ShareLogConstants.ROOMS, "travelers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbz1/a0;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lbz1/a0;III)Lbz1/c0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbz1/a0;", "e", "()Lbz1/a0;", "I", PhoneLaunchActivity.TAG, "h", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.c0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCESearchParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String sourceId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String destinationId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TCEMonth month;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int days;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int rooms;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int travelers;

    public TCESearchParams() {
        this(null, null, null, 0, 0, 0, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ TCESearchParams m30570b(TCESearchParams tCESearchParams, String str, String str2, TCEMonth tCEMonth, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            str = tCESearchParams.sourceId;
        }
        if ((i17 & 2) != 0) {
            str2 = tCESearchParams.destinationId;
        }
        if ((i17 & 4) != 0) {
            tCEMonth = tCESearchParams.month;
        }
        if ((i17 & 8) != 0) {
            i14 = tCESearchParams.days;
        }
        if ((i17 & 16) != 0) {
            i15 = tCESearchParams.rooms;
        }
        if ((i17 & 32) != 0) {
            i16 = tCESearchParams.travelers;
        }
        int i18 = i15;
        int i19 = i16;
        return tCESearchParams.m30571a(str, str2, tCEMonth, i14, i18, i19);
    }

    @NotNull
    /* renamed from: a */
    public final TCESearchParams m30571a(String sourceId, String destinationId, TCEMonth month, int days, int rooms, int travelers) {
        return new TCESearchParams(sourceId, destinationId, month, days, rooms, travelers);
    }

    /* renamed from: c, reason: from getter */
    public final int getDays() {
        return this.days;
    }

    /* renamed from: d, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    /* renamed from: e, reason: from getter */
    public final TCEMonth getMonth() {
        return this.month;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCESearchParams)) {
            return false;
        }
        TCESearchParams tCESearchParams = (TCESearchParams) other;
        return Intrinsics.m123810e(this.sourceId, tCESearchParams.sourceId) && Intrinsics.m123810e(this.destinationId, tCESearchParams.destinationId) && Intrinsics.m123810e(this.month, tCESearchParams.month) && this.days == tCESearchParams.days && this.rooms == tCESearchParams.rooms && this.travelers == tCESearchParams.travelers;
    }

    /* renamed from: f, reason: from getter */
    public final int getRooms() {
        return this.rooms;
    }

    /* renamed from: g, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* renamed from: h, reason: from getter */
    public final int getTravelers() {
        return this.travelers;
    }

    public int hashCode() {
        String str = this.sourceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.destinationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TCEMonth tCEMonth = this.month;
        return ((((((iHashCode2 + (tCEMonth != null ? tCEMonth.hashCode() : 0)) * 31) + Integer.hashCode(this.days)) * 31) + Integer.hashCode(this.rooms)) * 31) + Integer.hashCode(this.travelers);
    }

    @NotNull
    public String toString() {
        return "TCESearchParams(sourceId=" + this.sourceId + ", destinationId=" + this.destinationId + ", month=" + this.month + ", days=" + this.days + ", rooms=" + this.rooms + ", travelers=" + this.travelers + ")";
    }

    public TCESearchParams(String str, String str2, TCEMonth tCEMonth, int i14, int i15, int i16) {
        this.sourceId = str;
        this.destinationId = str2;
        this.month = tCEMonth;
        this.days = i14;
        this.rooms = i15;
        this.travelers = i16;
    }

    public /* synthetic */ TCESearchParams(String str, String str2, TCEMonth tCEMonth, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? null : str, (i17 & 2) != 0 ? null : str2, (i17 & 4) != 0 ? null : tCEMonth, (i17 & 8) != 0 ? 0 : i14, (i17 & 16) != 0 ? 0 : i15, (i17 & 32) != 0 ? 0 : i16);
    }
}

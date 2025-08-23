package com.expedia.bookings.data.hotels;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Hotel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/SearchOfferData;", "Ljava/io/Serializable;", "roomTypeId", "", "ratePlanId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRoomTypeId", "()Ljava/lang/String;", "getRatePlanId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SearchOfferData implements Serializable {

    @NotNull
    private final String ratePlanId;

    @NotNull
    private final String roomTypeId;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchOfferData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SearchOfferData copy$default(SearchOfferData searchOfferData, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchOfferData.roomTypeId;
        }
        if ((i14 & 2) != 0) {
            str2 = searchOfferData.ratePlanId;
        }
        return searchOfferData.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    @NotNull
    public final SearchOfferData copy(@NotNull String roomTypeId, @NotNull String ratePlanId) {
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        return new SearchOfferData(roomTypeId, ratePlanId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchOfferData)) {
            return false;
        }
        SearchOfferData searchOfferData = (SearchOfferData) other;
        return Intrinsics.m123810e(this.roomTypeId, searchOfferData.roomTypeId) && Intrinsics.m123810e(this.ratePlanId, searchOfferData.ratePlanId);
    }

    @NotNull
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    @NotNull
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    public int hashCode() {
        return (this.roomTypeId.hashCode() * 31) + this.ratePlanId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchOfferData(roomTypeId=" + this.roomTypeId + ", ratePlanId=" + this.ratePlanId + ")";
    }

    public SearchOfferData(@NotNull String roomTypeId, @NotNull String ratePlanId) {
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        this.roomTypeId = roomTypeId;
        this.ratePlanId = ratePlanId;
    }

    public /* synthetic */ SearchOfferData(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2);
    }
}

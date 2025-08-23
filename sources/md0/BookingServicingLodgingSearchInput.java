package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingLodgingSearchInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u000fR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001d"}, m122960d2 = {"Lmd0/as;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "changeType", "b", "orderLineId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, CancelUrlParams.orderNumber, "Lmd0/w23;", "d", "Lmd0/w23;", "()Lmd0/w23;", "searchCriteria", "e", "Ljava/lang/String;", "tripId", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.as, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingLodgingSearchInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> changeType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderLineId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderNumber;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertySearchCriteriaInput searchCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m147423a() {
        return this.changeType;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m147424b() {
        return this.orderLineId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m147425c() {
        return this.orderNumber;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PropertySearchCriteriaInput getSearchCriteria() {
        return this.searchCriteria;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingLodgingSearchInput)) {
            return false;
        }
        BookingServicingLodgingSearchInput bookingServicingLodgingSearchInput = (BookingServicingLodgingSearchInput) other;
        return Intrinsics.m123810e(this.changeType, bookingServicingLodgingSearchInput.changeType) && Intrinsics.m123810e(this.orderLineId, bookingServicingLodgingSearchInput.orderLineId) && Intrinsics.m123810e(this.orderNumber, bookingServicingLodgingSearchInput.orderNumber) && Intrinsics.m123810e(this.searchCriteria, bookingServicingLodgingSearchInput.searchCriteria) && Intrinsics.m123810e(this.tripId, bookingServicingLodgingSearchInput.tripId);
    }

    public int hashCode() {
        return (((((((this.changeType.hashCode() * 31) + this.orderLineId.hashCode()) * 31) + this.orderNumber.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.tripId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingLodgingSearchInput(changeType=" + this.changeType + ", orderLineId=" + this.orderLineId + ", orderNumber=" + this.orderNumber + ", searchCriteria=" + this.searchCriteria + ", tripId=" + this.tripId + ")";
    }
}

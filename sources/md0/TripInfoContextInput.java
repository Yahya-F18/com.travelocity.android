package md0;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripInfoContextInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u0019¨\u0006!"}, m122960d2 = {"Lmd0/dr3;", "", "Lma/w0;", "", "bookingItemId", "itineraryLink", "orderLineId", CancelUrlParams.orderNumber, "propertyId", "propertyName", "tripEndDate", "tripStartDate", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dr3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripInfoContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> bookingItemId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itineraryLink;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderLineId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderNumber;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> propertyId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> propertyName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripEndDate;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripStartDate;

    public TripInfoContextInput() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m149027a() {
        return this.bookingItemId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m149028b() {
        return this.itineraryLink;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m149029c() {
        return this.orderLineId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m149030d() {
        return this.orderNumber;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m149031e() {
        return this.propertyId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripInfoContextInput)) {
            return false;
        }
        TripInfoContextInput tripInfoContextInput = (TripInfoContextInput) other;
        return Intrinsics.m123810e(this.bookingItemId, tripInfoContextInput.bookingItemId) && Intrinsics.m123810e(this.itineraryLink, tripInfoContextInput.itineraryLink) && Intrinsics.m123810e(this.orderLineId, tripInfoContextInput.orderLineId) && Intrinsics.m123810e(this.orderNumber, tripInfoContextInput.orderNumber) && Intrinsics.m123810e(this.propertyId, tripInfoContextInput.propertyId) && Intrinsics.m123810e(this.propertyName, tripInfoContextInput.propertyName) && Intrinsics.m123810e(this.tripEndDate, tripInfoContextInput.tripEndDate) && Intrinsics.m123810e(this.tripStartDate, tripInfoContextInput.tripStartDate);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m149032f() {
        return this.propertyName;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m149033g() {
        return this.tripEndDate;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m149034h() {
        return this.tripStartDate;
    }

    public int hashCode() {
        return (((((((((((((this.bookingItemId.hashCode() * 31) + this.itineraryLink.hashCode()) * 31) + this.orderLineId.hashCode()) * 31) + this.orderNumber.hashCode()) * 31) + this.propertyId.hashCode()) * 31) + this.propertyName.hashCode()) * 31) + this.tripEndDate.hashCode()) * 31) + this.tripStartDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripInfoContextInput(bookingItemId=" + this.bookingItemId + ", itineraryLink=" + this.itineraryLink + ", orderLineId=" + this.orderLineId + ", orderNumber=" + this.orderNumber + ", propertyId=" + this.propertyId + ", propertyName=" + this.propertyName + ", tripEndDate=" + this.tripEndDate + ", tripStartDate=" + this.tripStartDate + ")";
    }

    public TripInfoContextInput(@NotNull AbstractC46506w0<String> bookingItemId, @NotNull AbstractC46506w0<String> itineraryLink, @NotNull AbstractC46506w0<String> orderLineId, @NotNull AbstractC46506w0<String> orderNumber, @NotNull AbstractC46506w0<String> propertyId, @NotNull AbstractC46506w0<String> propertyName, @NotNull AbstractC46506w0<String> tripEndDate, @NotNull AbstractC46506w0<String> tripStartDate) {
        Intrinsics.checkNotNullParameter(bookingItemId, "bookingItemId");
        Intrinsics.checkNotNullParameter(itineraryLink, "itineraryLink");
        Intrinsics.checkNotNullParameter(orderLineId, "orderLineId");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        Intrinsics.checkNotNullParameter(tripEndDate, "tripEndDate");
        Intrinsics.checkNotNullParameter(tripStartDate, "tripStartDate");
        this.bookingItemId = bookingItemId;
        this.itineraryLink = itineraryLink;
        this.orderLineId = orderLineId;
        this.orderNumber = orderNumber;
        this.propertyId = propertyId;
        this.propertyName = propertyName;
        this.tripEndDate = tripEndDate;
        this.tripStartDate = tripStartDate;
    }

    public /* synthetic */ TripInfoContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}

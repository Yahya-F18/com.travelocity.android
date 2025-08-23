package g60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIUpdateItemPriceAlertsStatePrimer.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lg60/w3;", "Lma/m0;", "", "alertEnabled", "", "itemId", "subscriptionId", "tripId", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.w3, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIUpdateItemPriceAlertsStatePrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean alertEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    public TripsUIUpdateItemPriceAlertsStatePrimer(boolean z14, @NotNull String itemId, @NotNull String subscriptionId, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.alertEnabled = z14;
        this.itemId = itemId;
        this.subscriptionId = subscriptionId;
        this.tripId = tripId;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAlertEnabled() {
        return this.alertEnabled;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIUpdateItemPriceAlertsStatePrimer)) {
            return false;
        }
        TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer = (TripsUIUpdateItemPriceAlertsStatePrimer) other;
        return this.alertEnabled == tripsUIUpdateItemPriceAlertsStatePrimer.alertEnabled && Intrinsics.m123810e(this.itemId, tripsUIUpdateItemPriceAlertsStatePrimer.itemId) && Intrinsics.m123810e(this.subscriptionId, tripsUIUpdateItemPriceAlertsStatePrimer.subscriptionId) && Intrinsics.m123810e(this.tripId, tripsUIUpdateItemPriceAlertsStatePrimer.tripId);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.alertEnabled) * 31) + this.itemId.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.tripId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIUpdateItemPriceAlertsStatePrimer(alertEnabled=" + this.alertEnabled + ", itemId=" + this.itemId + ", subscriptionId=" + this.subscriptionId + ", tripId=" + this.tripId + ")";
    }
}

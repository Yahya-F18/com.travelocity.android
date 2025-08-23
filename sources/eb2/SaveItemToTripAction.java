package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideAnalytics;

/* compiled from: SaveItemToTripAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u0015\u0010\f¨\u0006 "}, m122960d2 = {"Leb2/l;", "Leb2/p;", "Lza2/a;", "analytics", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Leb2/l0;", "tripsPlan", "tripId", "<init>", "(Lza2/a;Ljava/lang/String;Leb2/l0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Leb2/l0;", "()Leb2/l0;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SaveItemToTripAction extends AbstractC24458p {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsPlan tripsPlan;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveItemToTripAction(@NotNull ClientSideAnalytics analytics, String str, TripsPlan tripsPlan, @NotNull String tripId) {
        super(analytics, str, null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.analytics = analytics;
        this.accessibilityLabel = str;
        this.tripsPlan = tripsPlan;
        this.tripId = tripId;
    }

    @Override // eb2.AbstractC24458p
    /* renamed from: a, reason: from getter */
    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @Override // eb2.AbstractC24458p
    @NotNull
    /* renamed from: b, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: d, reason: from getter */
    public final TripsPlan getTripsPlan() {
        return this.tripsPlan;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveItemToTripAction)) {
            return false;
        }
        SaveItemToTripAction saveItemToTripAction = (SaveItemToTripAction) other;
        return Intrinsics.m123810e(this.analytics, saveItemToTripAction.analytics) && Intrinsics.m123810e(this.accessibilityLabel, saveItemToTripAction.accessibilityLabel) && Intrinsics.m123810e(this.tripsPlan, saveItemToTripAction.tripsPlan) && Intrinsics.m123810e(this.tripId, saveItemToTripAction.tripId);
    }

    public int hashCode() {
        int iHashCode = this.analytics.hashCode() * 31;
        String str = this.accessibilityLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TripsPlan tripsPlan = this.tripsPlan;
        return ((iHashCode2 + (tripsPlan != null ? tripsPlan.hashCode() : 0)) * 31) + this.tripId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SaveItemToTripAction(analytics=" + this.analytics + ", accessibilityLabel=" + this.accessibilityLabel + ", tripsPlan=" + this.tripsPlan + ", tripId=" + this.tripId + ")";
    }
}

package hc2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailsHeaderRowData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lhc2/j;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "clientSideAnalytics", "actionId", "overlayId", "<init>", "(Ljava/lang/String;Lke/l;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getActionId", "d", "getOverlayId", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hc2.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDetailsShoppingNavigateToOverlay {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String overlayId;

    public FlightDetailsShoppingNavigateToOverlay(String str, ClientSideAnalytics clientSideAnalytics, @NotNull String actionId, @NotNull String overlayId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(overlayId, "overlayId");
        this.accessibility = str;
        this.clientSideAnalytics = clientSideAnalytics;
        this.actionId = actionId;
        this.overlayId = overlayId;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsShoppingNavigateToOverlay)) {
            return false;
        }
        FlightDetailsShoppingNavigateToOverlay flightDetailsShoppingNavigateToOverlay = (FlightDetailsShoppingNavigateToOverlay) other;
        return Intrinsics.m123810e(this.accessibility, flightDetailsShoppingNavigateToOverlay.accessibility) && Intrinsics.m123810e(this.clientSideAnalytics, flightDetailsShoppingNavigateToOverlay.clientSideAnalytics) && Intrinsics.m123810e(this.actionId, flightDetailsShoppingNavigateToOverlay.actionId) && Intrinsics.m123810e(this.overlayId, flightDetailsShoppingNavigateToOverlay.overlayId);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return ((((iHashCode + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0)) * 31) + this.actionId.hashCode()) * 31) + this.overlayId.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightDetailsShoppingNavigateToOverlay(accessibility=" + this.accessibility + ", clientSideAnalytics=" + this.clientSideAnalytics + ", actionId=" + this.actionId + ", overlayId=" + this.overlayId + ")";
    }
}

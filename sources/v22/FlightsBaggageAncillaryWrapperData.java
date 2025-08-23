package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lv22/k;", "", "", "baggageWrapperToolbarTitle", "Lke/l;", "closeButtonAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getBaggageWrapperToolbarTitle", "b", "Lke/l;", "getCloseButtonAnalytics", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsBaggageAncillaryWrapperData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String baggageWrapperToolbarTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeButtonAnalytics;

    public FlightsBaggageAncillaryWrapperData(String str, ClientSideAnalytics clientSideAnalytics) {
        this.baggageWrapperToolbarTitle = str;
        this.closeButtonAnalytics = clientSideAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageAncillaryWrapperData)) {
            return false;
        }
        FlightsBaggageAncillaryWrapperData flightsBaggageAncillaryWrapperData = (FlightsBaggageAncillaryWrapperData) other;
        return Intrinsics.m123810e(this.baggageWrapperToolbarTitle, flightsBaggageAncillaryWrapperData.baggageWrapperToolbarTitle) && Intrinsics.m123810e(this.closeButtonAnalytics, flightsBaggageAncillaryWrapperData.closeButtonAnalytics);
    }

    public int hashCode() {
        String str = this.baggageWrapperToolbarTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.closeButtonAnalytics;
        return iHashCode + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageAncillaryWrapperData(baggageWrapperToolbarTitle=" + this.baggageWrapperToolbarTitle + ", closeButtonAnalytics=" + this.closeButtonAnalytics + ")";
    }
}

package ic2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hc2.FlightDetailsPopnoteContents;
import hc2.ShoppingJoinListContainerOverlayData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDisclaimerPopnoteData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lic2/a;", "", "Lhc2/i;", "popnoteContents", "Lhc2/k;", "overlayData", "<init>", "(Lhc2/i;Lhc2/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhc2/i;", "b", "()Lhc2/i;", "Lhc2/k;", "()Lhc2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDisclaimerPopnoteData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightDetailsPopnoteContents popnoteContents;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingJoinListContainerOverlayData overlayData;

    public FlightDisclaimerPopnoteData(FlightDetailsPopnoteContents flightDetailsPopnoteContents, @NotNull ShoppingJoinListContainerOverlayData overlayData) {
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        this.popnoteContents = flightDetailsPopnoteContents;
        this.overlayData = overlayData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ShoppingJoinListContainerOverlayData getOverlayData() {
        return this.overlayData;
    }

    /* renamed from: b, reason: from getter */
    public final FlightDetailsPopnoteContents getPopnoteContents() {
        return this.popnoteContents;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDisclaimerPopnoteData)) {
            return false;
        }
        FlightDisclaimerPopnoteData flightDisclaimerPopnoteData = (FlightDisclaimerPopnoteData) other;
        return Intrinsics.m123810e(this.popnoteContents, flightDisclaimerPopnoteData.popnoteContents) && Intrinsics.m123810e(this.overlayData, flightDisclaimerPopnoteData.overlayData);
    }

    public int hashCode() {
        FlightDetailsPopnoteContents flightDetailsPopnoteContents = this.popnoteContents;
        return ((flightDetailsPopnoteContents == null ? 0 : flightDetailsPopnoteContents.hashCode()) * 31) + this.overlayData.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightDisclaimerPopnoteData(popnoteContents=" + this.popnoteContents + ", overlayData=" + this.overlayData + ")";
    }
}

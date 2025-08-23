package hc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingOverlayContainer;

/* compiled from: FlightDetailsHeaderRowData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lhc2/k;", "", "Lzx/d0;", "overlayFragment", "Lhc2/j;", "flightDetailsShoppingNavigateToOverlay", "<init>", "(Lzx/d0;Lhc2/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzx/d0;", "b", "()Lzx/d0;", "Lhc2/j;", "()Lhc2/j;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hc2.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShoppingJoinListContainerOverlayData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ShoppingOverlayContainer overlayFragment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightDetailsShoppingNavigateToOverlay flightDetailsShoppingNavigateToOverlay;

    public ShoppingJoinListContainerOverlayData(ShoppingOverlayContainer shoppingOverlayContainer, FlightDetailsShoppingNavigateToOverlay flightDetailsShoppingNavigateToOverlay) {
        this.overlayFragment = shoppingOverlayContainer;
        this.flightDetailsShoppingNavigateToOverlay = flightDetailsShoppingNavigateToOverlay;
    }

    /* renamed from: a, reason: from getter */
    public final FlightDetailsShoppingNavigateToOverlay getFlightDetailsShoppingNavigateToOverlay() {
        return this.flightDetailsShoppingNavigateToOverlay;
    }

    /* renamed from: b, reason: from getter */
    public final ShoppingOverlayContainer getOverlayFragment() {
        return this.overlayFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingJoinListContainerOverlayData)) {
            return false;
        }
        ShoppingJoinListContainerOverlayData shoppingJoinListContainerOverlayData = (ShoppingJoinListContainerOverlayData) other;
        return Intrinsics.m123810e(this.overlayFragment, shoppingJoinListContainerOverlayData.overlayFragment) && Intrinsics.m123810e(this.flightDetailsShoppingNavigateToOverlay, shoppingJoinListContainerOverlayData.flightDetailsShoppingNavigateToOverlay);
    }

    public int hashCode() {
        ShoppingOverlayContainer shoppingOverlayContainer = this.overlayFragment;
        int iHashCode = (shoppingOverlayContainer == null ? 0 : shoppingOverlayContainer.hashCode()) * 31;
        FlightDetailsShoppingNavigateToOverlay flightDetailsShoppingNavigateToOverlay = this.flightDetailsShoppingNavigateToOverlay;
        return iHashCode + (flightDetailsShoppingNavigateToOverlay != null ? flightDetailsShoppingNavigateToOverlay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingJoinListContainerOverlayData(overlayFragment=" + this.overlayFragment + ", flightDetailsShoppingNavigateToOverlay=" + this.flightDetailsShoppingNavigateToOverlay + ")";
    }
}

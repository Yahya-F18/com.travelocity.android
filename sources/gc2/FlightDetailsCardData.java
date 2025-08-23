package gc2;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingProductJoinListContainer;

/* compiled from: FlightDetailsCardData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lgc2/a;", "", "Lzx/k0$b;", "shoppingJoinListContainerInvokeFunction", "Lgc2/f;", Navigation.CAR_SEARCH_PARAMS, "Lgc2/i;", "cards", "<init>", "(Lzx/k0$b;Lgc2/f;Lgc2/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzx/k0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzx/k0$b;", "b", "Lgc2/f;", "()Lgc2/f;", "Lgc2/i;", "()Lgc2/i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDetailsCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ShoppingProductJoinListContainer.OnShoppingInvokeFunction shoppingJoinListContainerInvokeFunction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ProductActionParamFragment params;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SelectedBundleProductCardFragment cards;

    public FlightDetailsCardData(ShoppingProductJoinListContainer.OnShoppingInvokeFunction onShoppingInvokeFunction, ProductActionParamFragment productActionParamFragment, SelectedBundleProductCardFragment selectedBundleProductCardFragment) {
        this.shoppingJoinListContainerInvokeFunction = onShoppingInvokeFunction;
        this.params = productActionParamFragment;
        this.cards = selectedBundleProductCardFragment;
    }

    /* renamed from: a, reason: from getter */
    public final SelectedBundleProductCardFragment getCards() {
        return this.cards;
    }

    /* renamed from: b, reason: from getter */
    public final ProductActionParamFragment getParams() {
        return this.params;
    }

    /* renamed from: c, reason: from getter */
    public final ShoppingProductJoinListContainer.OnShoppingInvokeFunction getShoppingJoinListContainerInvokeFunction() {
        return this.shoppingJoinListContainerInvokeFunction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsCardData)) {
            return false;
        }
        FlightDetailsCardData flightDetailsCardData = (FlightDetailsCardData) other;
        return Intrinsics.m123810e(this.shoppingJoinListContainerInvokeFunction, flightDetailsCardData.shoppingJoinListContainerInvokeFunction) && Intrinsics.m123810e(this.params, flightDetailsCardData.params) && Intrinsics.m123810e(this.cards, flightDetailsCardData.cards);
    }

    public int hashCode() {
        ShoppingProductJoinListContainer.OnShoppingInvokeFunction onShoppingInvokeFunction = this.shoppingJoinListContainerInvokeFunction;
        int iHashCode = (onShoppingInvokeFunction == null ? 0 : onShoppingInvokeFunction.hashCode()) * 31;
        ProductActionParamFragment productActionParamFragment = this.params;
        int iHashCode2 = (iHashCode + (productActionParamFragment == null ? 0 : productActionParamFragment.hashCode())) * 31;
        SelectedBundleProductCardFragment selectedBundleProductCardFragment = this.cards;
        return iHashCode2 + (selectedBundleProductCardFragment != null ? selectedBundleProductCardFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightDetailsCardData(shoppingJoinListContainerInvokeFunction=" + this.shoppingJoinListContainerInvokeFunction + ", params=" + this.params + ", cards=" + this.cards + ")";
    }
}

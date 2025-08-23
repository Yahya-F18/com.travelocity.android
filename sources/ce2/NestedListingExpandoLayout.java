package ce2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v20.ShoppingBannerFragment;

/* compiled from: NestedListingExpandoCardContainerData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lce2/l;", "", "Lce2/m;", "shoppingListingExpandoCardContainer", "Lv20/s;", "shoppingBanner", "<init>", "(Lce2/m;Lv20/s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lce2/m;", "b", "()Lce2/m;", "Lv20/s;", "()Lv20/s;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ce2.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class NestedListingExpandoLayout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ShoppingListingExpandoCardContainerLayout shoppingListingExpandoCardContainer;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShoppingBannerFragment shoppingBanner;

    public NestedListingExpandoLayout(ShoppingListingExpandoCardContainerLayout shoppingListingExpandoCardContainerLayout, ShoppingBannerFragment shoppingBannerFragment) {
        this.shoppingListingExpandoCardContainer = shoppingListingExpandoCardContainerLayout;
        this.shoppingBanner = shoppingBannerFragment;
    }

    /* renamed from: a, reason: from getter */
    public final ShoppingBannerFragment getShoppingBanner() {
        return this.shoppingBanner;
    }

    /* renamed from: b, reason: from getter */
    public final ShoppingListingExpandoCardContainerLayout getShoppingListingExpandoCardContainer() {
        return this.shoppingListingExpandoCardContainer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NestedListingExpandoLayout)) {
            return false;
        }
        NestedListingExpandoLayout nestedListingExpandoLayout = (NestedListingExpandoLayout) other;
        return Intrinsics.m123810e(this.shoppingListingExpandoCardContainer, nestedListingExpandoLayout.shoppingListingExpandoCardContainer) && Intrinsics.m123810e(this.shoppingBanner, nestedListingExpandoLayout.shoppingBanner);
    }

    public int hashCode() {
        ShoppingListingExpandoCardContainerLayout shoppingListingExpandoCardContainerLayout = this.shoppingListingExpandoCardContainer;
        int iHashCode = (shoppingListingExpandoCardContainerLayout == null ? 0 : shoppingListingExpandoCardContainerLayout.hashCode()) * 31;
        ShoppingBannerFragment shoppingBannerFragment = this.shoppingBanner;
        return iHashCode + (shoppingBannerFragment != null ? shoppingBannerFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NestedListingExpandoLayout(shoppingListingExpandoCardContainer=" + this.shoppingListingExpandoCardContainer + ", shoppingBanner=" + this.shoppingBanner + ")";
    }
}

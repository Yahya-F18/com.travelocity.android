package gc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p519pv.ShoppingButtonFragment;

/* compiled from: FlightDetailsCardData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lgc2/i;", "", "", "Lgc2/j;", "selectedBundleProducts", "Lpv/p2;", "actions", "<init>", "(Ljava/util/List;Lpv/p2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lpv/p2;", "()Lpv/p2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc2.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SelectedBundleProductCardFragment {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<SelectedBundleProducts> selectedBundleProducts;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShoppingButtonFragment actions;

    public SelectedBundleProductCardFragment(List<SelectedBundleProducts> list, ShoppingButtonFragment shoppingButtonFragment) {
        this.selectedBundleProducts = list;
        this.actions = shoppingButtonFragment;
    }

    /* renamed from: a, reason: from getter */
    public final ShoppingButtonFragment getActions() {
        return this.actions;
    }

    /* renamed from: b */
    public final List<SelectedBundleProducts> m87246b() {
        return this.selectedBundleProducts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedBundleProductCardFragment)) {
            return false;
        }
        SelectedBundleProductCardFragment selectedBundleProductCardFragment = (SelectedBundleProductCardFragment) other;
        return Intrinsics.m123810e(this.selectedBundleProducts, selectedBundleProductCardFragment.selectedBundleProducts) && Intrinsics.m123810e(this.actions, selectedBundleProductCardFragment.actions);
    }

    public int hashCode() {
        List<SelectedBundleProducts> list = this.selectedBundleProducts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ShoppingButtonFragment shoppingButtonFragment = this.actions;
        return iHashCode + (shoppingButtonFragment != null ? shoppingButtonFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelectedBundleProductCardFragment(selectedBundleProducts=" + this.selectedBundleProducts + ", actions=" + this.actions + ")";
    }
}

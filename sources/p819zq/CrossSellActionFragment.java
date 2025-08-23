package p819zq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrossSellActionFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lzq/j;", "Lma/m0;", "", "__typename", "Lzq/l;", "crossSellButtonActionFragment", "Lzq/x;", "crossSellLinkActionFragment", "<init>", "(Ljava/lang/String;Lzq/l;Lzq/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lzq/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzq/l;", PhoneLaunchActivity.TAG, "Lzq/x;", "b", "()Lzq/x;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.j, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CrossSellActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CrossSellButtonActionFragment crossSellButtonActionFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final CrossSellLinkActionFragment crossSellLinkActionFragment;

    public CrossSellActionFragment(@NotNull String __typename, CrossSellButtonActionFragment crossSellButtonActionFragment, CrossSellLinkActionFragment crossSellLinkActionFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.crossSellButtonActionFragment = crossSellButtonActionFragment;
        this.crossSellLinkActionFragment = crossSellLinkActionFragment;
    }

    /* renamed from: a, reason: from getter */
    public final CrossSellButtonActionFragment getCrossSellButtonActionFragment() {
        return this.crossSellButtonActionFragment;
    }

    /* renamed from: b, reason: from getter */
    public final CrossSellLinkActionFragment getCrossSellLinkActionFragment() {
        return this.crossSellLinkActionFragment;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrossSellActionFragment)) {
            return false;
        }
        CrossSellActionFragment crossSellActionFragment = (CrossSellActionFragment) other;
        return Intrinsics.m123810e(this.__typename, crossSellActionFragment.__typename) && Intrinsics.m123810e(this.crossSellButtonActionFragment, crossSellActionFragment.crossSellButtonActionFragment) && Intrinsics.m123810e(this.crossSellLinkActionFragment, crossSellActionFragment.crossSellLinkActionFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        CrossSellButtonActionFragment crossSellButtonActionFragment = this.crossSellButtonActionFragment;
        int iHashCode2 = (iHashCode + (crossSellButtonActionFragment == null ? 0 : crossSellButtonActionFragment.hashCode())) * 31;
        CrossSellLinkActionFragment crossSellLinkActionFragment = this.crossSellLinkActionFragment;
        return iHashCode2 + (crossSellLinkActionFragment != null ? crossSellLinkActionFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CrossSellActionFragment(__typename=" + this.__typename + ", crossSellButtonActionFragment=" + this.crossSellButtonActionFragment + ", crossSellLinkActionFragment=" + this.crossSellLinkActionFragment + ")";
    }
}

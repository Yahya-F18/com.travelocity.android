package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSortAndFilterFooter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lzj/fa;", "Lma/m0;", "", "__typename", "Lzj/gc;", "sortAndFilterModalFooter", "Lzj/c4;", "quickAccessFooter", "<init>", "(Ljava/lang/String;Lzj/gc;Lzj/c4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/gc;Lzj/c4;)Lzj/fa;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lzj/gc;", "()Lzj/gc;", PhoneLaunchActivity.TAG, "Lzj/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/c4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.fa, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSortAndFilterFooter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SortAndFilterModalFooter sortAndFilterModalFooter;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final QuickAccessFooter quickAccessFooter;

    public ShoppingSortAndFilterFooter(@NotNull String __typename, @NotNull SortAndFilterModalFooter sortAndFilterModalFooter, @NotNull QuickAccessFooter quickAccessFooter) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(sortAndFilterModalFooter, "sortAndFilterModalFooter");
        Intrinsics.checkNotNullParameter(quickAccessFooter, "quickAccessFooter");
        this.__typename = __typename;
        this.sortAndFilterModalFooter = sortAndFilterModalFooter;
        this.quickAccessFooter = quickAccessFooter;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingSortAndFilterFooter m275298b(ShoppingSortAndFilterFooter shoppingSortAndFilterFooter, String str, SortAndFilterModalFooter sortAndFilterModalFooter, QuickAccessFooter quickAccessFooter, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingSortAndFilterFooter.__typename;
        }
        if ((i14 & 2) != 0) {
            sortAndFilterModalFooter = shoppingSortAndFilterFooter.sortAndFilterModalFooter;
        }
        if ((i14 & 4) != 0) {
            quickAccessFooter = shoppingSortAndFilterFooter.quickAccessFooter;
        }
        return shoppingSortAndFilterFooter.m275299a(str, sortAndFilterModalFooter, quickAccessFooter);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingSortAndFilterFooter m275299a(@NotNull String __typename, @NotNull SortAndFilterModalFooter sortAndFilterModalFooter, @NotNull QuickAccessFooter quickAccessFooter) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(sortAndFilterModalFooter, "sortAndFilterModalFooter");
        Intrinsics.checkNotNullParameter(quickAccessFooter, "quickAccessFooter");
        return new ShoppingSortAndFilterFooter(__typename, sortAndFilterModalFooter, quickAccessFooter);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final QuickAccessFooter getQuickAccessFooter() {
        return this.quickAccessFooter;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SortAndFilterModalFooter getSortAndFilterModalFooter() {
        return this.sortAndFilterModalFooter;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSortAndFilterFooter)) {
            return false;
        }
        ShoppingSortAndFilterFooter shoppingSortAndFilterFooter = (ShoppingSortAndFilterFooter) other;
        return Intrinsics.m123810e(this.__typename, shoppingSortAndFilterFooter.__typename) && Intrinsics.m123810e(this.sortAndFilterModalFooter, shoppingSortAndFilterFooter.sortAndFilterModalFooter) && Intrinsics.m123810e(this.quickAccessFooter, shoppingSortAndFilterFooter.quickAccessFooter);
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.sortAndFilterModalFooter.hashCode()) * 31) + this.quickAccessFooter.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingSortAndFilterFooter(__typename=" + this.__typename + ", sortAndFilterModalFooter=" + this.sortAndFilterModalFooter + ", quickAccessFooter=" + this.quickAccessFooter + ")";
    }
}

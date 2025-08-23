package dx1;

import ax1.InterfaceC5666o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealDiscoveryListingUiModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ldx1/a0;", "", "", "Lax1/o;", "itemList", "Lkotlin/Pair;", "", "displayAnalytics", "<init>", "(Ljava/util/List;Lkotlin/Pair;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lkotlin/Pair;)Ldx1/a0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/Pair;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dx1.a0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealDiscoveryResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC5666o> itemList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Pair<String, String> displayAnalytics;

    /* JADX WARN: Multi-variable type inference failed */
    public DealDiscoveryResult(@NotNull List<? extends InterfaceC5666o> itemList, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.itemList = itemList;
        this.displayAnalytics = pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ DealDiscoveryResult m69431b(DealDiscoveryResult dealDiscoveryResult, List list, Pair pair, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = dealDiscoveryResult.itemList;
        }
        if ((i14 & 2) != 0) {
            pair = dealDiscoveryResult.displayAnalytics;
        }
        return dealDiscoveryResult.m69432a(list, pair);
    }

    @NotNull
    /* renamed from: a */
    public final DealDiscoveryResult m69432a(@NotNull List<? extends InterfaceC5666o> itemList, Pair<String, String> displayAnalytics) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new DealDiscoveryResult(itemList, displayAnalytics);
    }

    /* renamed from: c */
    public final Pair<String, String> m69433c() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final List<InterfaceC5666o> m69434d() {
        return this.itemList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealDiscoveryResult)) {
            return false;
        }
        DealDiscoveryResult dealDiscoveryResult = (DealDiscoveryResult) other;
        return Intrinsics.m123810e(this.itemList, dealDiscoveryResult.itemList) && Intrinsics.m123810e(this.displayAnalytics, dealDiscoveryResult.displayAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.itemList.hashCode() * 31;
        Pair<String, String> pair = this.displayAnalytics;
        return iHashCode + (pair == null ? 0 : pair.hashCode());
    }

    @NotNull
    public String toString() {
        return "DealDiscoveryResult(itemList=" + this.itemList + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}

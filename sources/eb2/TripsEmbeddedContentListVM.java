package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Leb2/d0;", "", "", "Leb2/c0;", "items", "", "primary", "secondaries", "Leb2/y;", "theme", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Leb2/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getPrimary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSecondaries", "d", "Leb2/y;", "getTheme", "()Leb2/y;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.d0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsEmbeddedContentListVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<TripsEmbeddedContentLineItemVM> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC24467y theme;

    public TripsEmbeddedContentListVM(List<TripsEmbeddedContentLineItemVM> list, String str, List<String> list2, @NotNull EnumC24467y theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.items = list;
        this.primary = str;
        this.secondaries = list2;
        this.theme = theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEmbeddedContentListVM)) {
            return false;
        }
        TripsEmbeddedContentListVM tripsEmbeddedContentListVM = (TripsEmbeddedContentListVM) other;
        return Intrinsics.m123810e(this.items, tripsEmbeddedContentListVM.items) && Intrinsics.m123810e(this.primary, tripsEmbeddedContentListVM.primary) && Intrinsics.m123810e(this.secondaries, tripsEmbeddedContentListVM.secondaries) && this.theme == tripsEmbeddedContentListVM.theme;
    }

    public int hashCode() {
        List<TripsEmbeddedContentLineItemVM> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.primary;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.secondaries;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsEmbeddedContentListVM(items=" + this.items + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", theme=" + this.theme + ")";
    }
}

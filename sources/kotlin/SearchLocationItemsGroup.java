package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationItemsGroup.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lfp2/e0;", "", "", "title", "", "Lfp2/d0;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;)Lfp2/e0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.e0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SearchLocationItemsGroup {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SearchLocationItem> items;

    public SearchLocationItemsGroup(String str, @NotNull List<SearchLocationItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.title = str;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ SearchLocationItemsGroup m82676b(SearchLocationItemsGroup searchLocationItemsGroup, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchLocationItemsGroup.title;
        }
        if ((i14 & 2) != 0) {
            list = searchLocationItemsGroup.items;
        }
        return searchLocationItemsGroup.m82677a(str, list);
    }

    @NotNull
    /* renamed from: a */
    public final SearchLocationItemsGroup m82677a(String title, @NotNull List<SearchLocationItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new SearchLocationItemsGroup(title, items);
    }

    @NotNull
    /* renamed from: c */
    public final List<SearchLocationItem> m82678c() {
        return this.items;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationItemsGroup)) {
            return false;
        }
        SearchLocationItemsGroup searchLocationItemsGroup = (SearchLocationItemsGroup) other;
        return Intrinsics.m123810e(this.title, searchLocationItemsGroup.title) && Intrinsics.m123810e(this.items, searchLocationItemsGroup.items);
    }

    public int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchLocationItemsGroup(title=" + this.title + ", items=" + this.items + ")";
    }
}

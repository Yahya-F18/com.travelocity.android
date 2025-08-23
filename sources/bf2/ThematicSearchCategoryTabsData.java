package bf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p519pv.ShoppingSearchCategoriesFragment;

/* compiled from: ThematicSearchCategoryTabsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbf2/g;", "", "", "Lpv/r2$e;", "categoryTabList", "", "selectedTabID", "", "selectedTabIndex", "Lpv/r2$b;", "clickstreamAnalytics", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lpv/r2$b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Lpv/r2$b;", "()Lpv/r2$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bf2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ThematicSearchCategoryTabsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<ShoppingSearchCategoriesFragment.Tab> categoryTabList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String selectedTabID;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer selectedTabIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics;

    public ThematicSearchCategoryTabsData(List<ShoppingSearchCategoriesFragment.Tab> list, String str, Integer num, ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics) {
        this.categoryTabList = list;
        this.selectedTabID = str;
        this.selectedTabIndex = num;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    /* renamed from: a */
    public final List<ShoppingSearchCategoriesFragment.Tab> m28048a() {
        return this.categoryTabList;
    }

    /* renamed from: b, reason: from getter */
    public final ShoppingSearchCategoriesFragment.ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getSelectedTabID() {
        return this.selectedTabID;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThematicSearchCategoryTabsData)) {
            return false;
        }
        ThematicSearchCategoryTabsData thematicSearchCategoryTabsData = (ThematicSearchCategoryTabsData) other;
        return Intrinsics.m123810e(this.categoryTabList, thematicSearchCategoryTabsData.categoryTabList) && Intrinsics.m123810e(this.selectedTabID, thematicSearchCategoryTabsData.selectedTabID) && Intrinsics.m123810e(this.selectedTabIndex, thematicSearchCategoryTabsData.selectedTabIndex) && Intrinsics.m123810e(this.clickstreamAnalytics, thematicSearchCategoryTabsData.clickstreamAnalytics);
    }

    public int hashCode() {
        List<ShoppingSearchCategoriesFragment.Tab> list = this.categoryTabList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.selectedTabID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.selectedTabIndex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode3 + (clickstreamAnalytics != null ? clickstreamAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ThematicSearchCategoryTabsData(categoryTabList=" + this.categoryTabList + ", selectedTabID=" + this.selectedTabID + ", selectedTabIndex=" + this.selectedTabIndex + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}

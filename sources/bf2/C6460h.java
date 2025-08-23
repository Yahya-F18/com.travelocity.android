package bf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p519pv.ShoppingSearchCategoriesFragment;

/* compiled from: ThematicSearchCategoryTabsData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lpv/r2;", "Lbf2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpv/r2;)Lbf2/g;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf2.h */
/* loaded from: classes19.dex */
public final class C6460h {
    @NotNull
    /* renamed from: a */
    public static final ThematicSearchCategoryTabsData m28052a(@NotNull ShoppingSearchCategoriesFragment shoppingSearchCategoriesFragment) {
        List<ShoppingSearchCategoriesFragment.Tab> listM190993c;
        List<ShoppingSearchCategoriesFragment.Tab> listM190993c2;
        Intrinsics.checkNotNullParameter(shoppingSearchCategoriesFragment, "<this>");
        ShoppingSearchCategoriesFragment.OnEGDSBasicTabs onEGDSBasicTabs = shoppingSearchCategoriesFragment.getCategories().getOnEGDSBasicTabs();
        Object obj = null;
        List<ShoppingSearchCategoriesFragment.Tab> listM190993c3 = onEGDSBasicTabs != null ? onEGDSBasicTabs.m190993c() : null;
        ShoppingSearchCategoriesFragment.OnEGDSBasicTabs onEGDSBasicTabs2 = shoppingSearchCategoriesFragment.getCategories().getOnEGDSBasicTabs();
        String selectedTabId = onEGDSBasicTabs2 != null ? onEGDSBasicTabs2.getSelectedTabId() : null;
        ShoppingSearchCategoriesFragment.OnEGDSBasicTabs onEGDSBasicTabs3 = shoppingSearchCategoriesFragment.getCategories().getOnEGDSBasicTabs();
        if (onEGDSBasicTabs3 != null && (listM190993c2 = onEGDSBasicTabs3.m190993c()) != null) {
            Iterator<T> it = listM190993c2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ShoppingSearchCategoriesFragment.OnEGDSBasicTab onEGDSBasicTab = ((ShoppingSearchCategoriesFragment.Tab) next).getOnEGDSBasicTab();
                if (Intrinsics.m123810e(onEGDSBasicTab != null ? onEGDSBasicTab.getTabId() : null, selectedTabId)) {
                    obj = next;
                    break;
                }
            }
            obj = (ShoppingSearchCategoriesFragment.Tab) obj;
        }
        ShoppingSearchCategoriesFragment.OnEGDSBasicTabs onEGDSBasicTabs4 = shoppingSearchCategoriesFragment.getCategories().getOnEGDSBasicTabs();
        return new ThematicSearchCategoryTabsData(listM190993c3, selectedTabId, Integer.valueOf(C41123b.m123969g((onEGDSBasicTabs4 == null || (listM190993c = onEGDSBasicTabs4.m190993c()) == null) ? 0 : CollectionsKt.m123369z0(listM190993c, obj), 0)), shoppingSearchCategoriesFragment.getClickstreamAnalytics());
    }
}

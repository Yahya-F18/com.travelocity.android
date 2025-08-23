package se2;

import cd2.AbstractC7937n1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fd2.C27010g;
import fd2.LodgingPropertiesCarouselData;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd3.EGDSTab;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p586rv.NestedListingContainerFragment;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContainerHeaderFragment;
import ue2.C75557b;
import ue2.ContainerHeadingData;

/* compiled from: RegionSearchCarouselResultData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lrv/a;", "Lcd2/n1$j;", "b", "(Lrv/a;)Lcd2/n1$j;", "Lrv/a$e;", "", "Lkd3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrv/a$e;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: se2.h */
/* loaded from: classes19.dex */
public final class C68619h {
    /* renamed from: a */
    public static final List<EGDSTab> m214560a(NestedListingContainerFragment.Layout layout) {
        EgdsBasicTabs egdsBasicTabs;
        List<EgdsBasicTabs.Tab> listM87468b;
        NestedListingContainerFragment.OnEGDSBasicTabs onEGDSBasicTabs = layout.getOnEGDSBasicTabs();
        if (onEGDSBasicTabs == null || (egdsBasicTabs = onEGDSBasicTabs.getEgdsBasicTabs()) == null || (listM87468b = egdsBasicTabs.m87468b()) == null) {
            return C41063f.m123527n();
        }
        List<EgdsBasicTabs.Tab> list = listM87468b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EgdsBasicTab egdsBasicTab = ((EgdsBasicTabs.Tab) it.next()).getEgdsBasicTab();
            String label = egdsBasicTab != null ? egdsBasicTab.getLabel() : null;
            if (label == null) {
                label = "";
            }
            arrayList.add(new EGDSTab(label, false, 2, null));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC7937n1.j m214561b(@NotNull NestedListingContainerFragment nestedListingContainerFragment) {
        ShoppingListingContainer shoppingListingContainer;
        AbstractC7937n1.l lVarM80217a;
        ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment;
        Intrinsics.checkNotNullParameter(nestedListingContainerFragment, "<this>");
        NestedListingContainerFragment.NestedContainerHeading nestedContainerHeading = nestedListingContainerFragment.getNestedContainerHeading();
        ContainerHeadingData containerHeadingDataM236789d = (nestedContainerHeading == null || (shoppingListingContainerHeaderFragment = nestedContainerHeading.getShoppingListingContainerHeaderFragment()) == null) ? null : C75557b.m236789d(shoppingListingContainerHeaderFragment);
        List<EGDSTab> listM214560a = m214560a(nestedListingContainerFragment.getLayout());
        NestedListingContainerFragment.ImpressionAnalytics impressionAnalytics = nestedListingContainerFragment.getImpressionAnalytics();
        List<NestedListingContainerFragment.Item> listM207219b = nestedListingContainerFragment.m207219b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM207219b.iterator();
        while (it.hasNext()) {
            NestedListingContainerFragment.OnShoppingListingContainer onShoppingListingContainer = ((NestedListingContainerFragment.Item) it.next()).getOnShoppingListingContainer();
            LodgingPropertiesCarouselData data = (onShoppingListingContainer == null || (shoppingListingContainer = onShoppingListingContainer.getShoppingListingContainer()) == null || (lVarM80217a = C27010g.m80217a(shoppingListingContainer)) == null) ? null : lVarM80217a.getData();
            if (data != null) {
                arrayList.add(data);
            }
        }
        return new AbstractC7937n1.j(new RegionSearchCarouselData(containerHeadingDataM236789d, listM214560a, impressionAnalytics, arrayList));
    }
}

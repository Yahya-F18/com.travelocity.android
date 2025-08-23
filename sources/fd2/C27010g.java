package fd2;

import cd2.AbstractC7937n1;
import cd2.C7963u;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p654uv.LodgingShoppingButton;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContainerHeaderFragment;
import p654uv.ShoppingListingContainerTriggerItem;
import p825zx.ShoppingProductJoinListContainer;
import te2.C72496c;
import ue2.C75557b;
import ue2.ContainerHeadingData;

/* compiled from: LodgingPropertiesCarouselData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Luv/g;", "Lcd2/n1$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luv/g;)Lcd2/n1$l;", "Luv/y;", "Lfd2/c0;", "b", "(Luv/y;)Lfd2/c0;", "", "Lfd2/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lfd2/d0;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fd2.g */
/* loaded from: classes19.dex */
public final class C27010g {
    /* renamed from: a */
    public static final AbstractC7937n1.l m80217a(@NotNull ShoppingListingContainer shoppingListingContainer) {
        ArrayList arrayList;
        ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment;
        LodgingCard lodgingCard;
        Intrinsics.checkNotNullParameter(shoppingListingContainer, "<this>");
        List<ShoppingListingContainer.Item> listM239723e = shoppingListingContainer.m239723e();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM239723e.iterator();
        while (true) {
            aVarM32795z = null;
            AbstractC7937n1.a aVarM32795z = null;
            if (!it.hasNext()) {
                break;
            }
            ShoppingListingContainer.OnLodgingCard onLodgingCard = ((ShoppingListingContainer.Item) it.next()).getOnLodgingCard();
            if (onLodgingCard != null && (lodgingCard = onLodgingCard.getLodgingCard()) != null) {
                aVarM32795z = C7963u.m32795z(lodgingCard, null, null, false, 7, null);
            }
            if (aVarM32795z != null) {
                arrayList2.add(aVarM32795z);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        List<ShoppingListingContainer.ActionItem> listM239719a = shoppingListingContainer.m239719a();
        if (listM239719a != null) {
            List<ShoppingListingContainer.ActionItem> list = listM239719a;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList3.add(m80218b(((ShoppingListingContainer.ActionItem) it4.next()).getShoppingListingContainerTriggerItem()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        ShoppingListingContainer.ContainerHeader containerHeader = shoppingListingContainer.getContainerHeader();
        ContainerHeadingData containerHeadingDataM236789d = (containerHeader == null || (shoppingListingContainerHeaderFragment = containerHeader.getShoppingListingContainerHeaderFragment()) == null) ? null : C75557b.m236789d(shoppingListingContainerHeaderFragment);
        ShoppingListingContainer.ShoppingJoinListContainer shoppingJoinListContainer = shoppingListingContainer.getShoppingJoinListContainer();
        ShoppingProductJoinListContainer shoppingProductJoinListContainer = shoppingJoinListContainer != null ? shoppingJoinListContainer.getShoppingProductJoinListContainer() : null;
        ShoppingListingContainer.ImpressionAnalytics impressionAnalytics = shoppingListingContainer.getImpressionAnalytics();
        return new AbstractC7937n1.l(new LodgingPropertiesCarouselData(containerHeadingDataM236789d, arrayList, arrayList2, shoppingProductJoinListContainer, shoppingListingContainer.getClickstreamAnalytics(), impressionAnalytics != null ? impressionAnalytics.getClientSideImpressionEventAnalytics() : null));
    }

    /* renamed from: b */
    public static final TriggerAction m80218b(ShoppingListingContainerTriggerItem shoppingListingContainerTriggerItem) {
        LodgingShoppingButton lodgingShoppingButton;
        EnumC27007d0 enumC27007d0M80219c = m80219c(shoppingListingContainerTriggerItem.getLocation());
        ShoppingListingContainerTriggerItem.OnShoppingButton onShoppingButton = shoppingListingContainerTriggerItem.getTrigger().getOnShoppingButton();
        return new TriggerAction(enumC27007d0M80219c, (onShoppingButton == null || (lodgingShoppingButton = onShoppingButton.getLodgingShoppingButton()) == null) ? null : C72496c.m226615b(lodgingShoppingButton));
    }

    /* renamed from: c */
    public static final EnumC27007d0 m80219c(String str) {
        return Intrinsics.m123810e(str, "HEADING_RIGHT") ? EnumC27007d0.f99012d : EnumC27007d0.f99012d;
    }
}

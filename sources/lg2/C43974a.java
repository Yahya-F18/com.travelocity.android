package lg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.AdditionalFeesFragment;
import p497oy.AdditionalFeesSection;
import p497oy.LodgingAdditionalFeesContent;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import sy.PropertyUnitCategorization;

/* compiled from: UnitCategorizationJoinListAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/np$k0;", "", "actionId", "", "Lsy/np$c;", "contents", "Loy/f;", "b", "(Lsy/np$k0;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Lzx/t;", "d", "(Lsy/np$k0;Ljava/lang/String;)Lzx/t;", "overlayId", "Lzx/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/np$k0;Ljava/lang/String;)Lzx/d0;", "contentId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lg2.a */
/* loaded from: classes19.dex */
public final class C43974a {
    /* renamed from: a */
    public static final List<AdditionalFeesSection> m138273a(List<PropertyUnitCategorization.Content> list, String str) {
        Object next;
        AdditionalFeesFragment additionalFeesFragment;
        AdditionalFeesFragment.Content content;
        LodgingAdditionalFeesContent lodgingAdditionalFeesContent;
        List<LodgingAdditionalFeesContent.Body> listM184530a;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((PropertyUnitCategorization.Content) next).getAdditionalFeesFragment().getContentId(), str)) {
                break;
            }
        }
        PropertyUnitCategorization.Content content2 = (PropertyUnitCategorization.Content) next;
        if (content2 == null || (additionalFeesFragment = content2.getAdditionalFeesFragment()) == null || (content = additionalFeesFragment.getContent()) == null || (lodgingAdditionalFeesContent = content.getLodgingAdditionalFeesContent()) == null || (listM184530a = lodgingAdditionalFeesContent.m184530a()) == null) {
            return null;
        }
        List<LodgingAdditionalFeesContent.Body> list2 = listM184530a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList.add(((LodgingAdditionalFeesContent.Body) it4.next()).getAdditionalFeesSection());
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List<AdditionalFeesSection> m138274b(@NotNull PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, @NotNull String actionId, List<PropertyUnitCategorization.Content> list) {
        List<PropertyUnitCategorization.Content> list2;
        ShoppingNavigateToOverlay shoppingNavigateToOverlayM138276d;
        ShoppingOverlayContainer shoppingOverlayContainerM138275c;
        Intrinsics.checkNotNullParameter(shoppingJoinListContainer, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        if (actionId.length() == 0 || (list2 = list) == null || list2.isEmpty() || (shoppingNavigateToOverlayM138276d = m138276d(shoppingJoinListContainer, actionId)) == null || (shoppingOverlayContainerM138275c = m138275c(shoppingJoinListContainer, shoppingNavigateToOverlayM138276d.getOverlayId())) == null) {
            return null;
        }
        return m138273a(list, shoppingOverlayContainerM138275c.getContentId());
    }

    /* renamed from: c */
    public static final ShoppingOverlayContainer m138275c(PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, String str) {
        Object next;
        List<ShoppingProductJoinListContainer.Overlay> listM279275b = shoppingJoinListContainer.getShoppingProductJoinListContainer().m279275b();
        if (listM279275b != null) {
            Iterator<T> it = listM279275b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((ShoppingProductJoinListContainer.Overlay) next).getShoppingOverlayContainer().getOverlayId(), str)) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Overlay overlay = (ShoppingProductJoinListContainer.Overlay) next;
            if (overlay != null) {
                return overlay.getShoppingOverlayContainer();
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final ShoppingNavigateToOverlay m138276d(PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, String str) {
        Object next;
        ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay;
        ShoppingNavigateToOverlay shoppingNavigateToOverlay;
        List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingJoinListContainer.getShoppingProductJoinListContainer().m279274a();
        if (listM279274a != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToOverlay();
                if (Intrinsics.m123810e((onShoppingNavigateToOverlay2 == null || (shoppingNavigateToOverlay = onShoppingNavigateToOverlay2.getShoppingNavigateToOverlay()) == null) ? null : shoppingNavigateToOverlay.getActionId(), str)) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Action action = (ShoppingProductJoinListContainer.Action) next;
            if (action != null && (onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay()) != null) {
                return onShoppingNavigateToOverlay.getShoppingNavigateToOverlay();
            }
        }
        return null;
    }
}

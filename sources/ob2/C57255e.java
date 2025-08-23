package ob2;

import c81.AdditionalContext;
import c81.AlgorithmListItem;
import c81.EnumC7626e;
import c81.Event;
import c81.Experience;
import c81.ProductListItem;
import c81.ProductListPresented;
import c81.SearchRequest;
import c81.UserInterface;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContentListAttributes;
import tz2.InterfaceC74590v;

/* compiled from: ClickstreamProductListPresentedEvent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltz2/v;", "tracking", "Luv/g$c;", "analytics", "", "d", "(Ltz2/v;Luv/g$c;)V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luv/g$c;)Ljava/util/List;", "productIds", "", "Lc81/f;", "b", "(Ljava/util/List;)[Lc81/f;", "productListItems", "Lc81/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luv/g$c;[Lc81/f;)Lc81/g;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ob2.e */
/* loaded from: classes19.dex */
public final class C57255e {
    @NotNull
    /* renamed from: a */
    public static final ProductListPresented m178509a(@NotNull ShoppingListingContainer.ClickstreamAnalytics analytics, @NotNull ProductListItem[] productListItems) {
        ClickStreamEventFragment clickStreamEventFragment;
        ClickStreamEventFragment clickStreamEventFragment2;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(productListItems, "productListItems");
        ProductListPresented.Companion companion = ProductListPresented.INSTANCE;
        ShoppingListingContainer.Presented presented = analytics.getPresented();
        String eventCategory = null;
        String actionLocation = (presented == null || (clickStreamEventFragment2 = presented.getClickStreamEventFragment()) == null) ? null : clickStreamEventFragment2.getActionLocation();
        ShoppingListingContainer.Presented presented2 = analytics.getPresented();
        if (presented2 != null && (clickStreamEventFragment = presented2.getClickStreamEventFragment()) != null) {
            eventCategory = clickStreamEventFragment.getEventCategory();
        }
        if (eventCategory == null) {
            eventCategory = "";
        }
        Event event = new Event(null, eventCategory, null, null, actionLocation, null, 45, null);
        Experience experience = new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE);
        UserInterface userInterface = new UserInterface(analytics.getAdditionalContext().getComponentName(), analytics.getAdditionalContext().getComponentId(), analytics.getAdditionalContext().getComponentPosition(), analytics.getAdditionalContext().getContentId(), analytics.getAdditionalContext().getComponentPlacement());
        List<ShoppingListingContainer.EventContext> listM239735c = analytics.m239735c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM239735c, 10));
        for (ShoppingListingContainer.EventContext eventContext : listM239735c) {
            arrayList.add(new AlgorithmListItem(eventContext.getShoppingListingContainerContextValue().getId(), eventContext.getShoppingListingContainerContextValue().getType()));
        }
        ProductListPresented.a aVarM31717a = companion.m31717a(event, experience, productListItems, new AdditionalContext(userInterface, (AlgorithmListItem[]) arrayList.toArray(new AlgorithmListItem[0])));
        aVarM31717a.m31716b(new SearchRequest(analytics.getSearchId()));
        return aVarM31717a.m31715a();
    }

    @NotNull
    /* renamed from: b */
    public static final ProductListItem[] m178510b(@NotNull List<String> productIds) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        List<String> list = productIds;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(new ProductListItem((String) obj, EnumC7626e.f39223d, Integer.valueOf(i15)));
            i14 = i15;
        }
        return (ProductListItem[]) arrayList.toArray(new ProductListItem[0]);
    }

    @NotNull
    /* renamed from: c */
    public static final List<String> m178511c(@NotNull ShoppingListingContainer.ClickstreamAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        List<ShoppingListingContainer.ContentListAttribute> listM239734b = analytics.m239734b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM239734b.iterator();
        while (it.hasNext()) {
            ShoppingListingContentListAttributes.OnProductListContentEventAttributes onProductListContentEventAttributes = ((ShoppingListingContainer.ContentListAttribute) it.next()).getShoppingListingContentListAttributes().getOnProductListContentEventAttributes();
            String productId = onProductListContentEventAttributes != null ? onProductListContentEventAttributes.getProductId() : null;
            if (productId != null) {
                arrayList.add(productId);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final void m178512d(@NotNull InterfaceC74590v tracking, @NotNull ShoppingListingContainer.ClickstreamAnalytics analytics) {
        ClickStreamEventFragment clickStreamEventFragment;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        ShoppingListingContainer.Presented presented = analytics.getPresented();
        if (presented == null || (clickStreamEventFragment = presented.getClickStreamEventFragment()) == null) {
            return;
        }
        tracking.track(m178509a(analytics, m178510b(m178511c(analytics))), clickStreamEventFragment.toString());
    }
}

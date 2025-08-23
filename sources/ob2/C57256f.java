package ob2;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d81.AdditionalContext;
import d81.EnumC21362e;
import d81.Event;
import d81.Experience;
import d81.ProductListItem;
import d81.ProductListViewMoreSelected;
import d81.SearchRequest;
import d81.UserInterface;
import java.util.ArrayList;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContentListAttributes;

/* compiled from: ClickstreamProductListViewMoreSelected.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lob2/f;", "", "<init>", "()V", "Luv/g$c;", "clickstreamAnalytics", "Lke/a;", "event", "Ld81/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luv/g$c;Lke/a;)Ld81/g;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ob2.f */
/* loaded from: classes19.dex */
public final class C57256f {

    /* renamed from: a */
    @NotNull
    public static final C57256f f227245a = new C57256f();

    @NotNull
    /* renamed from: a */
    public final ProductListViewMoreSelected m178513a(ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, ClickStreamEventFragment event) {
        List listM123527n;
        List<ShoppingListingContainer.ContentListAttribute> listM239734b;
        ShoppingListingContainer.AdditionalContext additionalContext;
        ShoppingListingContainer.AdditionalContext additionalContext2;
        ShoppingListingContainer.AdditionalContext additionalContext3;
        ShoppingListingContainer.AdditionalContext additionalContext4;
        ShoppingListingContainer.AdditionalContext additionalContext5;
        String eventName = event != null ? event.getEventName() : null;
        String str = eventName == null ? "" : eventName;
        String eventCategory = event != null ? event.getEventCategory() : null;
        String str2 = eventCategory == null ? "" : eventCategory;
        String eventType = event != null ? event.getEventType() : null;
        String str3 = eventType == null ? "" : eventType;
        String eventVersion = event != null ? event.getEventVersion() : null;
        String str4 = eventVersion == null ? "" : eventVersion;
        String actionLocation = event != null ? event.getActionLocation() : null;
        Event event2 = new Event(str3, str2, str, str4, actionLocation == null ? "" : actionLocation, null, 32, null);
        Experience experience = new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE);
        String contentId = (clickstreamAnalytics == null || (additionalContext5 = clickstreamAnalytics.getAdditionalContext()) == null) ? null : additionalContext5.getContentId();
        int componentPosition = (clickstreamAnalytics == null || (additionalContext4 = clickstreamAnalytics.getAdditionalContext()) == null) ? -1 : additionalContext4.getComponentPosition();
        String contentId2 = (clickstreamAnalytics == null || (additionalContext3 = clickstreamAnalytics.getAdditionalContext()) == null) ? null : additionalContext3.getContentId();
        String str5 = contentId2 == null ? "" : contentId2;
        String componentName = (clickstreamAnalytics == null || (additionalContext2 = clickstreamAnalytics.getAdditionalContext()) == null) ? null : additionalContext2.getComponentName();
        AdditionalContext additionalContext6 = new AdditionalContext(new UserInterface(contentId, componentPosition, str5, componentName == null ? "" : componentName, (clickstreamAnalytics == null || (additionalContext = clickstreamAnalytics.getAdditionalContext()) == null) ? null : additionalContext.getComponentPlacement()), null, 2, null);
        if (clickstreamAnalytics == null || (listM239734b = clickstreamAnalytics.m239734b()) == null) {
            listM123527n = null;
        } else {
            List<ShoppingListingContainer.ContentListAttribute> list = listM239734b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                EnumC21362e enumC21362e = EnumC21362e.f73661d;
                ShoppingListingContentListAttributes.OnProductListContentEventAttributes onProductListContentEventAttributes = ((ShoppingListingContainer.ContentListAttribute) obj).getShoppingListingContentListAttributes().getOnProductListContentEventAttributes();
                String productId = onProductListContentEventAttributes != null ? onProductListContentEventAttributes.getProductId() : null;
                if (productId == null) {
                    productId = "";
                }
                listM123527n.add(new ProductListItem(enumC21362e, productId, i15));
                i14 = i15;
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new ProductListViewMoreSelected(event2, experience, additionalContext6, (ProductListItem[]) listM123527n.toArray(new ProductListItem[0]), new SearchRequest(clickstreamAnalytics != null ? clickstreamAnalytics.getSearchId() : null));
    }
}

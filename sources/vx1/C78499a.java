package vx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p457nx.PriceInsightSubscriptionsQuery;
import p756xx.APIDealsTrackingCard;
import p756xx.EgcsClickStreamEvent;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingProductJoinListContainer;
import wx1.DealPriceInformation;
import wx1.DealTrackingInsightsData;
import wx1.DealTrackingItemData;
import wx1.DealsClickStreamEvent;

/* compiled from: DealsTrackingCarouselResponseExt.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lnx/c$f;", "Lwx1/d;", "b", "(Lnx/c$f;)Lwx1/d;", "Lxx/a;", "Lwx1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxx/a;)Lwx1/e;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vx1.a */
/* loaded from: classes18.dex */
public final class C78499a {
    @NotNull
    /* renamed from: a */
    public static final DealTrackingItemData m246429a(@NotNull APIDealsTrackingCard aPIDealsTrackingCard) {
        List listM123527n;
        List listM123527n2;
        APIDealsTrackingCard.SecondaryText secondaryText;
        APIDealsTrackingCard.MainPrice mainPrice;
        Boolean visible;
        EgdsBadge egdsBadge;
        ShoppingNavigateToURI.Event event;
        ClickStreamEventFragment clickStreamEventFragment;
        ShoppingNavigateToURI.Analytics analytics;
        ShoppingNavigateToURI.Resource resource;
        ShoppingNavigateToURI.OnHttpURI onHttpURI;
        ShoppingProductJoinListContainer.Action action;
        ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI;
        Intrinsics.checkNotNullParameter(aPIDealsTrackingCard, "<this>");
        List<ShoppingProductJoinListContainer.Action> listM279274a = aPIDealsTrackingCard.getDealsTrackingCardAction().getShoppingProductJoinListContainer().m279274a();
        EgdsStylizedText egdsStylizedText = null;
        ShoppingNavigateToURI shoppingNavigateToURI = (listM279274a == null || (action = (ShoppingProductJoinListContainer.Action) CollectionsKt.firstOrNull(listM279274a)) == null || (onShoppingNavigateToURI = action.getOnShoppingNavigateToURI()) == null) ? null : onShoppingNavigateToURI.getShoppingNavigateToURI();
        String value = (shoppingNavigateToURI == null || (resource = shoppingNavigateToURI.getResource()) == null || (onHttpURI = resource.getOnHttpURI()) == null) ? null : onHttpURI.getValue();
        ClientSideAnalytics clientSideAnalytics = (shoppingNavigateToURI == null || (analytics = shoppingNavigateToURI.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        EgcsClickStreamEvent egcsClickStreamEvent = aPIDealsTrackingCard.getDisplayAnalytics().getEgcsClickStreamEvent();
        DealsClickStreamEvent dealsClickStreamEvent = new DealsClickStreamEvent(egcsClickStreamEvent.getEvent().getClickStreamEventFragment().getEventName(), egcsClickStreamEvent.getEvent().getClickStreamEventFragment().getEventCategory(), egcsClickStreamEvent.getEvent().getClickStreamEventFragment().getEventType(), egcsClickStreamEvent.getEvent().getClickStreamEventFragment().getActionLocation(), egcsClickStreamEvent.getPayload());
        DealsClickStreamEvent dealsClickStreamEvent2 = (shoppingNavigateToURI == null || (event = shoppingNavigateToURI.getEvent()) == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null) ? null : new DealsClickStreamEvent(clickStreamEventFragment.getEventName(), clickStreamEventFragment.getEventCategory(), clickStreamEventFragment.getEventType(), clickStreamEventFragment.getActionLocation(), null, 16, null);
        String text = aPIDealsTrackingCard.getDealsTrackingCardPrimary().getEgdsHeading().getText();
        List<String> listM265309h = aPIDealsTrackingCard.m265309h();
        String subscriptionId = aPIDealsTrackingCard.getSubscriptionId();
        APIDealsTrackingCard.DealsBadge dealsBadge = aPIDealsTrackingCard.getDealsBadge();
        EgdsStandardBadge egdsStandardBadge = (dealsBadge == null || (egdsBadge = dealsBadge.getEgdsBadge()) == null) ? null : egdsBadge.getEgdsStandardBadge();
        APIDealsTrackingCard.NotificationBadge notificationBadge = aPIDealsTrackingCard.getNotificationBadge();
        boolean zBooleanValue = (notificationBadge == null || (visible = notificationBadge.getVisible()) == null) ? false : visible.booleanValue();
        APIDealsTrackingCard.PriceSection priceSection = aPIDealsTrackingCard.getPriceSection();
        EgdsStylizedText egdsStylizedText2 = (priceSection == null || (mainPrice = priceSection.getMainPrice()) == null) ? null : mainPrice.getEgdsStylizedText();
        APIDealsTrackingCard.PriceSection priceSection2 = aPIDealsTrackingCard.getPriceSection();
        if (priceSection2 != null && (secondaryText = priceSection2.getSecondaryText()) != null) {
            egdsStylizedText = secondaryText.getEgdsStylizedText();
        }
        DealPriceInformation dealPriceInformation = new DealPriceInformation(egdsStylizedText2, egdsStylizedText);
        if (dealsClickStreamEvent2 == null || (listM123527n = C41062e.m123518e(dealsClickStreamEvent2)) == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        if (clientSideAnalytics == null || (listM123527n2 = C41062e.m123518e(clientSideAnalytics)) == null) {
            listM123527n2 = C41063f.m123527n();
        }
        return new DealTrackingItemData(text, listM265309h, subscriptionId, egdsStandardBadge, zBooleanValue, dealPriceInformation, dealsClickStreamEvent, value, aPIDealsTrackingCard.getDealsTrackingAccessibility().getAPIClientAccessibility().getText(), listM123527n2, list);
    }

    /* renamed from: b */
    public static final DealTrackingInsightsData m246430b(@NotNull PriceInsightSubscriptionsQuery.PriceInsightsTrackingCarousel priceInsightsTrackingCarousel) {
        Intrinsics.checkNotNullParameter(priceInsightsTrackingCarousel, "<this>");
        List<PriceInsightSubscriptionsQuery.Item> listM175623c = priceInsightsTrackingCarousel.m175623c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM175623c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            APIDealsTrackingCard aPIDealsTrackingCard = ((PriceInsightSubscriptionsQuery.Item) it.next()).getAPIDealsTrackingCard();
            DealTrackingItemData dealTrackingItemDataM246429a = aPIDealsTrackingCard != null ? m246429a(aPIDealsTrackingCard) : null;
            if (dealTrackingItemDataM246429a != null) {
                arrayList.add(dealTrackingItemDataM246429a);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DealTrackingInsightsData(priceInsightsTrackingCarousel.getHeading(), arrayList);
    }
}

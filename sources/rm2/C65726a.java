package rm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d21.Event;
import d21.HighlightsPresented;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContent;
import p214em.ShoppingProductContentItem;
import p214em.ShoppingProductHeader;
import p681vt.ProductHighlight;
import p681vt.ShoppingAdaptExCampaignEvents;
import sl2.C69291v1;
import tt.ProductHighlightsQuery;
import tz2.InterfaceC74590v;

/* compiled from: ProductHighlightExtensions.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u000e*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0001H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ltt/a$b;", "Lvt/a;", PhoneLaunchActivity.TAG, "(Ltt/a$b;)Lvt/a;", "Lem/x0;", "h", "(Lvt/a;)Lem/x0;", "Lem/b3;", "i", "(Lvt/a;)Lem/b3;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvt/a;)Lke/l;", "Lem/i1;", "", "e", "(Lem/i1;)Ljava/lang/String;", "d", "b", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lvt/a;I)Ljava/lang/String;", "Lvt/f;", "g", "(Lvt/a;)Lvt/f;", "Ltz2/v;", "tracking", "", "j", "(Lem/i1;Ltz2/v;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm2.a */
/* loaded from: classes2.dex */
public final class C65726a {
    /* renamed from: a */
    public static final ClientSideAnalytics m206022a(@NotNull ProductHighlight productHighlight) {
        ShoppingProductContent.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Intrinsics.checkNotNullParameter(productHighlight, "<this>");
        ShoppingProductContent shoppingProductContentM206029h = m206029h(productHighlight);
        if (shoppingProductContentM206029h == null || (impressionAnalytics = shoppingProductContentM206029h.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return C69291v1.m216486q0(clientSideImpressionEventAnalytics, vr0.f205001h);
    }

    @NotNull
    /* renamed from: b */
    public static final String m206023b(@NotNull ShoppingProductContentItem shoppingProductContentItem) {
        Intrinsics.checkNotNullParameter(shoppingProductContentItem, "<this>");
        return m206026e(shoppingProductContentItem) + " " + m206025d(shoppingProductContentItem);
    }

    /* renamed from: c */
    public static final String m206024c(@NotNull ProductHighlight productHighlight, int i14) {
        List<ShoppingProductContent.Item> listM74776d;
        ShoppingProductContent.Item item;
        ShoppingProductContentItem shoppingProductContentItem;
        Intrinsics.checkNotNullParameter(productHighlight, "<this>");
        ShoppingProductContent shoppingProductContentM206029h = m206029h(productHighlight);
        if (shoppingProductContentM206029h == null || (listM74776d = shoppingProductContentM206029h.m74776d()) == null || (item = listM74776d.get(i14)) == null || (shoppingProductContentItem = item.getShoppingProductContentItem()) == null) {
            return null;
        }
        return m206023b(shoppingProductContentItem);
    }

    /* renamed from: d */
    public static final String m206025d(@NotNull ShoppingProductContentItem shoppingProductContentItem) {
        Intrinsics.checkNotNullParameter(shoppingProductContentItem, "<this>");
        ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = shoppingProductContentItem.getOnShoppingProductContentGraphicsItem();
        if (onShoppingProductContentGraphicsItem != null) {
            return onShoppingProductContentGraphicsItem.getSubText();
        }
        return null;
    }

    /* renamed from: e */
    public static final String m206026e(@NotNull ShoppingProductContentItem shoppingProductContentItem) {
        Intrinsics.checkNotNullParameter(shoppingProductContentItem, "<this>");
        ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = shoppingProductContentItem.getOnShoppingProductContentGraphicsItem();
        if (onShoppingProductContentGraphicsItem != null) {
            return onShoppingProductContentGraphicsItem.getText();
        }
        return null;
    }

    /* renamed from: f */
    public static final ProductHighlight m206027f(@NotNull ProductHighlightsQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        ProductHighlightsQuery.ProductHighlights productHighlights = data.getProductHighlights();
        if (productHighlights != null) {
            return productHighlights.getProductHighlight();
        }
        return null;
    }

    /* renamed from: g */
    public static final ShoppingAdaptExCampaignEvents m206028g(@NotNull ProductHighlight productHighlight) {
        ProductHighlight.AdaptExCampaignEvents adaptExCampaignEvents;
        Intrinsics.checkNotNullParameter(productHighlight, "<this>");
        ProductHighlight.OnProductHighlightsSection onProductHighlightsSection = productHighlight.getOnProductHighlightsSection();
        if (onProductHighlightsSection == null || (adaptExCampaignEvents = onProductHighlightsSection.getAdaptExCampaignEvents()) == null) {
            return null;
        }
        return adaptExCampaignEvents.getShoppingAdaptExCampaignEvents();
    }

    /* renamed from: h */
    public static final ShoppingProductContent m206029h(@NotNull ProductHighlight productHighlight) {
        ProductHighlight.Content content;
        Intrinsics.checkNotNullParameter(productHighlight, "<this>");
        ProductHighlight.OnProductHighlightsSection onProductHighlightsSection = productHighlight.getOnProductHighlightsSection();
        if (onProductHighlightsSection == null || (content = onProductHighlightsSection.getContent()) == null) {
            return null;
        }
        return content.getShoppingProductContent();
    }

    /* renamed from: i */
    public static final ShoppingProductHeader m206030i(@NotNull ProductHighlight productHighlight) {
        ShoppingProductContent.Header header;
        Intrinsics.checkNotNullParameter(productHighlight, "<this>");
        ShoppingProductContent shoppingProductContentM206029h = m206029h(productHighlight);
        if (shoppingProductContentM206029h == null || (header = shoppingProductContentM206029h.getHeader()) == null) {
            return null;
        }
        return header.getShoppingProductHeader();
    }

    /* renamed from: j */
    public static final void m206031j(@NotNull ShoppingProductContentItem shoppingProductContentItem, @NotNull InterfaceC74590v tracking) {
        String clickStreamAnalytics;
        Intrinsics.checkNotNullParameter(shoppingProductContentItem, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = shoppingProductContentItem.getOnShoppingProductContentGraphicsItem();
        if (onShoppingProductContentGraphicsItem == null || (clickStreamAnalytics = onShoppingProductContentGraphicsItem.getClickStreamAnalytics()) == null) {
            return;
        }
        tracking.track(HighlightsPresented.INSTANCE.m62284a(new Event(null, null, null, null, 15, null)).m62283a(), clickStreamAnalytics);
    }
}

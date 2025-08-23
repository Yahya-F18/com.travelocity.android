package wx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealTrackingCarouselUiExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lwx1/d;", "Lwx1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwx1/d;)Lwx1/h;", "Lwx1/e;", "Lwx1/g;", "b", "(Lwx1/e;)Lwx1/g;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wx1.c */
/* loaded from: classes18.dex */
public final class C81032c {
    @NotNull
    /* renamed from: a */
    public static final DealsTrackingCarouselData m256289a(@NotNull DealTrackingInsightsData dealTrackingInsightsData) {
        Intrinsics.checkNotNullParameter(dealTrackingInsightsData, "<this>");
        String heading = dealTrackingInsightsData.getHeading();
        List<DealTrackingItemData> listM256292b = dealTrackingInsightsData.m256292b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM256292b, 10));
        Iterator<T> it = listM256292b.iterator();
        while (it.hasNext()) {
            arrayList.add(m256290b((DealTrackingItemData) it.next()));
        }
        return new DealsTrackingCarouselData(heading, arrayList);
    }

    @NotNull
    /* renamed from: b */
    public static final DealsTrackingCardData m256290b(@NotNull DealTrackingItemData dealTrackingItemData) {
        Intrinsics.checkNotNullParameter(dealTrackingItemData, "<this>");
        String primary = dealTrackingItemData.getPrimary();
        List<String> listM256301i = dealTrackingItemData.m256301i();
        String subscriptionId = dealTrackingItemData.getSubscriptionId();
        EgdsStandardBadge dealsBadge = dealTrackingItemData.getDealsBadge();
        boolean showNotification = dealTrackingItemData.getShowNotification();
        DealPriceSection dealPriceSection = new DealPriceSection(dealTrackingItemData.getPriceSection().getMainPrice(), dealTrackingItemData.getPriceSection().getSecondaryText());
        String redirectionUrl = dealTrackingItemData.getRedirectionUrl();
        List<ClientSideAnalytics> listM256294b = dealTrackingItemData.m256294b();
        return new DealsTrackingCardData(primary, listM256301i, subscriptionId, dealsBadge, showNotification, dealPriceSection, dealTrackingItemData.getDisplayEgcsAnalytics(), redirectionUrl, dealTrackingItemData.getAccessibilityLabel(), listM256294b, dealTrackingItemData.m256295c());
    }
}

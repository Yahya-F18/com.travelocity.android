package jl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import java.util.List;
import jl2.AbstractC37071a;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wx1.DealPriceSection;
import wx1.DealsTrackingCardData;

/* compiled from: InsightCardContent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ljl2/a$a;", "Lwx1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljl2/a$a;)Lwx1/g;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.b */
/* loaded from: classes2.dex */
public final class C37073b {
    @NotNull
    /* renamed from: a */
    public static final DealsTrackingCardData m110924a(@NotNull AbstractC37071a.DealsInsightsCardContent dealsInsightsCardContent) {
        Intrinsics.checkNotNullParameter(dealsInsightsCardContent, "<this>");
        String primary = dealsInsightsCardContent.getPrimary();
        List<String> listM110911i = dealsInsightsCardContent.m110911i();
        String subscriptionId = dealsInsightsCardContent.getSubscriptionId();
        EgdsStandardBadge dealsBadge = dealsInsightsCardContent.getDealsBadge();
        boolean showNotification = dealsInsightsCardContent.getShowNotification();
        DealPriceSection priceSection = dealsInsightsCardContent.getPriceSection();
        List<ClientSideAnalytics> listM110904b = dealsInsightsCardContent.m110904b();
        return new DealsTrackingCardData(primary, listM110911i, subscriptionId, dealsBadge, showNotification, priceSection, dealsInsightsCardContent.getDisplayEgcsAnalytics(), dealsInsightsCardContent.getRedirectionUrl(), dealsInsightsCardContent.getAccessibility(), listM110904b, dealsInsightsCardContent.m110905c());
    }
}

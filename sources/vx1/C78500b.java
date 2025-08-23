package vx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ey1.InterfaceC26106b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p457nx.PriceInsightSubscriptionsQuery;
import uz2.AbstractC76863d;
import wx1.DealTrackingInsightsData;

/* compiled from: DealsTrackingInsightsResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvx1/b;", "Ley1/b;", "Lnx/c$b;", "Lwx1/d;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnx/c$b;)Lwx1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx1.b */
/* loaded from: classes18.dex */
public final class C78500b implements InterfaceC26106b<PriceInsightSubscriptionsQuery.Data, DealTrackingInsightsData> {
    @Override // ey1.InterfaceC26106b
    @NotNull
    /* renamed from: b */
    public AbstractC76863d<DealTrackingInsightsData> mo77404b(@NotNull AbstractC76863d<? extends PriceInsightSubscriptionsQuery.Data> abstractC76863d) {
        return InterfaceC26106b.a.m77405a(this, abstractC76863d);
    }

    @Override // ey1.InterfaceC26106b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public DealTrackingInsightsData mo77403a(PriceInsightSubscriptionsQuery.Data remote) {
        PriceInsightSubscriptionsQuery.PriceInsights priceInsights;
        PriceInsightSubscriptionsQuery.PriceInsightsTrackingCarousel priceInsightsTrackingCarousel;
        if (remote == null || (priceInsights = remote.getPriceInsights()) == null || (priceInsightsTrackingCarousel = priceInsights.getPriceInsightsTrackingCarousel()) == null) {
            return null;
        }
        return C78499a.m246430b(priceInsightsTrackingCarousel);
    }
}

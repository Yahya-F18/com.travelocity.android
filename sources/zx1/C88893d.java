package zx1;

import by1.DealsTrackingToggleData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ey1.InterfaceC26106b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import v30.DealsTrackingInsightsQuery;

/* compiled from: DealsTrackingToggleResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lzx1/d;", "Ley1/b;", "Lv30/b$b;", "Lby1/c;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv30/b$b;)Lby1/c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zx1.d */
/* loaded from: classes18.dex */
public final class C88893d implements InterfaceC26106b<DealsTrackingInsightsQuery.Data, DealsTrackingToggleData> {
    @Override // ey1.InterfaceC26106b
    @NotNull
    /* renamed from: b */
    public AbstractC76863d<DealsTrackingToggleData> mo77404b(@NotNull AbstractC76863d<? extends DealsTrackingInsightsQuery.Data> abstractC76863d) {
        return InterfaceC26106b.a.m77405a(this, abstractC76863d);
    }

    @Override // ey1.InterfaceC26106b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public DealsTrackingToggleData mo77403a(DealsTrackingInsightsQuery.Data remote) {
        if (remote == null) {
            return null;
        }
        DealsTrackingInsightsQuery.DealsTrackingView dealsTrackingView = remote.getDealsTrackingInsights().getDealsTrackingView();
        return C88892c.m279385b(dealsTrackingView != null ? dealsTrackingView.getDealsTrackingView() : null);
    }
}

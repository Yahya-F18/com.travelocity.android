package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: SweepstakesTrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lke/l;", "Ltz2/v;", "tracking", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;Ltz2/v;)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k12.f */
/* loaded from: classes19.dex */
public final class C38614f {
    /* renamed from: a */
    public static final void m115481a(@NotNull ClientSideAnalytics clientSideAnalytics, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        String referrerId = clientSideAnalytics.getReferrerId();
        vr0 eventType = clientSideAnalytics.getEventType();
        InterfaceC74590v.a.m234672f(tracking, referrerId, clientSideAnalytics.getLinkName(), eventType != null ? eventType.name() : null, null, 8, null);
    }
}

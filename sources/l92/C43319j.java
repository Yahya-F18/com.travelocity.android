package l92;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import nu.InsurtechClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import t21.Event;
import t21.Experience;
import t21.InsuranceLinkSelected;
import tz2.InterfaceC74590v;
import vx3.C78546a;

/* compiled from: InsurtechHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lke/l;", "Ltz2/v;", "tracking", "Ls72/s;", "identity", "", "b", "(Lke/l;Ltz2/v;Ls72/s;)V", "Lnu/r;", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Lkotlin/Pair;", "Lt21/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnu/r;Ljava/lang/String;)Lkotlin/Pair;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l92.j */
/* loaded from: classes19.dex */
public final class C43319j {
    @NotNull
    /* renamed from: a */
    public static final Pair<InsuranceLinkSelected, String> m136617a(@NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData, @NotNull String page) {
        String eventVersion;
        Intrinsics.checkNotNullParameter(insurtechClickstreamAnalyticsData, "<this>");
        Intrinsics.checkNotNullParameter(page, "page");
        if (insurtechClickstreamAnalyticsData.getEventName() != null && insurtechClickstreamAnalyticsData.getEventVersion() != null) {
            try {
                String eventName = insurtechClickstreamAnalyticsData.getEventName();
                if (eventName != null && (eventVersion = insurtechClickstreamAnalyticsData.getEventVersion()) != null) {
                    return new Pair<>(InsuranceLinkSelected.INSTANCE.m223268a(new Event(null, null, eventName, eventVersion, null, null, null, null, 243, null), new Experience(page, null, null, null, null, 30, null)).m223267a(), insurtechClickstreamAnalyticsData.getPayload());
                }
            } catch (Exception e14) {
                C78546a.INSTANCE.m246645k("payload").mo246638c(e14.toString(), new Object[0]);
            }
        }
        return new Pair<>(null, null);
    }

    /* renamed from: b */
    public static final void m136618b(ClientSideAnalytics clientSideAnalytics, @NotNull InterfaceC74590v tracking, UISPrimePageIdentity uISPrimePageIdentity) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (clientSideAnalytics != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            tracking.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, C68042r.m213547j(uISPrimePageIdentity, null, 1, null));
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m136619c(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            uISPrimePageIdentity = null;
        }
        m136618b(clientSideAnalytics, interfaceC74590v, uISPrimePageIdentity);
    }
}

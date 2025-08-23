package z12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalCarouselAnalytics;
import p485oo.ExperimentalIntersection;
import p485oo.UisPrimeClientAnalytics;
import y12.ClientSideAnalytics;
import y12.ImpressionTrackerConfig;

/* compiled from: AnalyticsMapper.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0001*\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u0001*\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0001*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00020\u001a0\u0014H\u0000¢\u0006\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Loo/v$a;", "Ly12/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/v$a;)Ly12/g;", "Loo/v$b;", "d", "(Loo/v$b;)Ly12/g;", "Loo/o2;", "Ly12/d0;", PhoneLaunchActivity.TAG, "(Loo/o2;)Ly12/d0;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;)Ly12/g;", "Lke/m4;", "b", "(Lke/m4;)Ly12/g;", "Loo/n4;", "e", "(Loo/n4;)Ly12/g;", "", "Lke/m4$a;", "", "", "g", "(Ljava/util/List;)Ljava/util/Map;", "Loo/n4$a;", "h", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.b */
/* loaded from: classes19.dex */
public final class C86505b {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m271455a(@NotNull ke.ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new ClientSideAnalytics(clientSideAnalytics.getEventType(), clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), null, 8, null);
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideAnalytics m271456b(@NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "<this>");
        return new ClientSideAnalytics(null, uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), m271461g(uisPrimeClientSideAnalytics.m120756c()), 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m271457c(@NotNull ExperimentalCarouselAnalytics.ScrollEvent scrollEvent) {
        Intrinsics.checkNotNullParameter(scrollEvent, "<this>");
        return m271455a(scrollEvent.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: d */
    public static final ClientSideAnalytics m271458d(@NotNull ExperimentalCarouselAnalytics.Viewed viewed) {
        Intrinsics.checkNotNullParameter(viewed, "<this>");
        return m271455a(viewed.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: e */
    public static final ClientSideAnalytics m271459e(@NotNull UisPrimeClientAnalytics uisPrimeClientAnalytics) {
        Intrinsics.checkNotNullParameter(uisPrimeClientAnalytics, "<this>");
        return new ClientSideAnalytics(uisPrimeClientAnalytics.getEventType(), uisPrimeClientAnalytics.getLinkName(), uisPrimeClientAnalytics.getReferrerId(), m271462h(uisPrimeClientAnalytics.m181627d()));
    }

    @NotNull
    /* renamed from: f */
    public static final ImpressionTrackerConfig m271460f(@NotNull ExperimentalIntersection experimentalIntersection) {
        Intrinsics.checkNotNullParameter(experimentalIntersection, "<this>");
        return new ImpressionTrackerConfig(m271459e(experimentalIntersection.getAnalytics().getUisPrimeClientAnalytics()), experimentalIntersection.getTrackOnce());
    }

    @NotNull
    /* renamed from: g */
    public static final Map<String, String> m271461g(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    @NotNull
    /* renamed from: h */
    public static final Map<String, String> m271462h(@NotNull List<UisPrimeClientAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }
}

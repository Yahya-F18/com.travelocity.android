package eu2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import eu2.InterfaceC25712d0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.TripsEducationCardAnalytics;
import k60.TripsEducationCardImpressionEventAnalytics;
import k60.TripsEducationCardUILinkAction;
import k60.TripsUIEducationCard;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import wt2.InterfaceC80868c;

/* compiled from: TripsEducationCardUtil.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\"\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0018\u001a\u00020\u0007*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001a\u001a\u00020\u0007*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u0000*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010!\u001a\u0004\u0018\u00010\u001e*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lk60/f;", "Lwt2/c;", "i", "(Lk60/f;)Lwt2/c;", "", "Lk60/c$a;", "", "", "j", "(Ljava/util/List;)Ljava/util/Map;", "Lk60/a;", "Lmd0/vr0;", "h", "(Lk60/a;)Lmd0/vr0;", "Ln0/u1;", "Leu2/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", PhoneLaunchActivity.TAG, "()Ln0/u1;", "LocalTripsEducationCardThemeProvider", "Lk60/s;", "d", "(Lk60/s;)Ljava/lang/String;", "imageUrl", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "contentDescription", "g", "(Lk60/s;)Lk60/f;", "uiLinkAction", "Lk60/c;", "e", "(Lk60/s;)Lk60/c;", "impressionAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eu2.g0 */
/* loaded from: classes2.dex */
public final class C25718g0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC25712d0> f92990a = C53482q.m167588d(null, new Function0() { // from class: eu2.f0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C25718g0.m76397b();
        }
    }, 1, null);

    /* renamed from: b */
    public static final InterfaceC25712d0 m76397b() {
        return InterfaceC25712d0.b.f92977a;
    }

    @NotNull
    /* renamed from: c */
    public static final String m76398c(@NotNull TripsUIEducationCard tripsUIEducationCard) {
        Intrinsics.checkNotNullParameter(tripsUIEducationCard, "<this>");
        return tripsUIEducationCard.getImage().getImage().m120541e();
    }

    @NotNull
    /* renamed from: d */
    public static final String m76399d(@NotNull TripsUIEducationCard tripsUIEducationCard) {
        Intrinsics.checkNotNullParameter(tripsUIEducationCard, "<this>");
        return tripsUIEducationCard.getImage().getImage().m120543g();
    }

    /* renamed from: e */
    public static final TripsEducationCardImpressionEventAnalytics m76400e(@NotNull TripsUIEducationCard tripsUIEducationCard) {
        Intrinsics.checkNotNullParameter(tripsUIEducationCard, "<this>");
        TripsUIEducationCard.Analytics analytics = tripsUIEducationCard.getAnalytics();
        if (analytics != null) {
            return analytics.getTripsEducationCardImpressionEventAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<InterfaceC25712d0> m76401f() {
        return f92990a;
    }

    /* renamed from: g */
    public static final TripsEducationCardUILinkAction m76402g(@NotNull TripsUIEducationCard tripsUIEducationCard) {
        Intrinsics.checkNotNullParameter(tripsUIEducationCard, "<this>");
        TripsUIEducationCard.Action action = tripsUIEducationCard.getAction();
        if (action != null) {
            return action.getTripsEducationCardUILinkAction();
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public static final vr0 m76403h(@NotNull TripsEducationCardAnalytics tripsEducationCardAnalytics) {
        Intrinsics.checkNotNullParameter(tripsEducationCardAnalytics, "<this>");
        vr0 eventType = tripsEducationCardAnalytics.getEventType();
        return eventType == null ? vr0.f205002i : eventType;
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC80868c m76404i(@NotNull TripsEducationCardUILinkAction tripsEducationCardUILinkAction) {
        Intrinsics.checkNotNullParameter(tripsEducationCardUILinkAction, "<this>");
        return new InterfaceC80868c.e(tripsEducationCardUILinkAction.getResource().getUri().getValue(), tripsEducationCardUILinkAction.getTarget() == uq4.f202406g, false, false, false, 28, null);
    }

    @NotNull
    /* renamed from: j */
    public static final Map<String, String> m76405j(@NotNull List<TripsEducationCardImpressionEventAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<TripsEducationCardImpressionEventAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (TripsEducationCardImpressionEventAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }
}

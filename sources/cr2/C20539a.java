package cr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import p813zj.UisPrimeMessages;

/* compiled from: ShoppingAnalyticsExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "Lzj/nd$a;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/Map;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.a */
/* loaded from: classes2.dex */
public final class C20539a {
    @NotNull
    /* renamed from: a */
    public static final Map<String, String> m59950a(@NotNull List<UisPrimeMessages.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return C41077t.m123590j();
        }
        List<UisPrimeMessages.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeMessages.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }
}

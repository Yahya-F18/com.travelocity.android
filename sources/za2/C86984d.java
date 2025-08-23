package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;

/* compiled from: ClientSideImpressionAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/h;", "Lza2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/h;)Lza2/c;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za2.d */
/* loaded from: classes19.dex */
public final class C86984d {
    /* renamed from: a */
    public static final ClientSideImpressionAnalytics m272987a(@NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "<this>");
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics();
        if (uisPrimeAnalytics == null) {
            return null;
        }
        vr0 eventType = uisPrimeAnalytics.getEventType();
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics = uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics();
        String linkName = clientSideIncludeUISPrimeAnalytics.getLinkName();
        String referrerId = clientSideIncludeUISPrimeAnalytics.getReferrerId();
        List<ClientSideIncludeUISPrimeAnalytics.UisPrimeMessage> listM120841d = clientSideIncludeUISPrimeAnalytics.m120841d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM120841d, 10));
        for (ClientSideIncludeUISPrimeAnalytics.UisPrimeMessage uisPrimeMessage : listM120841d) {
            arrayList.add(new EgUisMicroMessage(uisPrimeMessage.getMessageContent(), uisPrimeMessage.getSchemaName()));
        }
        return new ClientSideImpressionAnalytics(eventType, new UisPrimeClientSideAnalytics(linkName, referrerId, arrayList));
    }
}

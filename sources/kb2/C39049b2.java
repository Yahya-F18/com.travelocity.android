package kb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import eb2.C24464v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import s30.ClientSideImpressionAnalytics;
import s30.TripsSlimCard;
import za2.C86984d;

/* compiled from: TripsSlimCardVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/qm;", "Lkb2/a2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/qm;)Lkb2/a2;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.b2 */
/* loaded from: classes19.dex */
public final class C39049b2 {
    @NotNull
    /* renamed from: a */
    public static final TripsSlimCardVM m116608a(@NotNull TripsSlimCard tripsSlimCard) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        TripsSlimCard.OnIcon onIcon;
        Icon icon;
        Intrinsics.checkNotNullParameter(tripsSlimCard, "<this>");
        String primary = tripsSlimCard.getPrimary();
        List<String> listM212234h = tripsSlimCard.m212234h();
        List<TripsSlimCard.SlimCardSubText> listM212235i = tripsSlimCard.m212235i();
        C24464v c24464v = C24464v.f87091a;
        TripsSlimCard.Action action = tripsSlimCard.getAction();
        za2.ClientSideImpressionAnalytics clientSideImpressionAnalyticsM272987a = null;
        AbstractC24458p abstractC24458pM72279a = c24464v.m72279a(action != null ? action.getTripsActionOrActionContainerAction() : null);
        TripsSlimCard.Graphic graphic = tripsSlimCard.getGraphic();
        C62959d c62959dM195969j = (graphic == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
        TripsSlimCard.Accessibility accessibility = tripsSlimCard.getAccessibility();
        String label = accessibility != null ? accessibility.getLabel() : null;
        TripsSlimCard.ImpressionTracking impressionTracking = tripsSlimCard.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            clientSideImpressionAnalyticsM272987a = C86984d.m272987a(clientSideImpressionAnalytics);
        }
        return new TripsSlimCardVM(primary, listM212234h, listM212235i, abstractC24458pM72279a, c62959dM195969j, label, clientSideImpressionAnalyticsM272987a);
    }
}

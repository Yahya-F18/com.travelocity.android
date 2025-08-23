package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardSwitch;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsPriceAlertSwitchCard;
import za2.C86984d;

/* compiled from: TripsPriceAlertSwitchCardVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/wi;", "Lkb2/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/wi;)Lkb2/k1;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.l1 */
/* loaded from: classes19.dex */
public final class C39088l1 {
    @NotNull
    /* renamed from: a */
    public static final TripsPriceAlertSwitchCardVM m116747a(@NotNull TripsPriceAlertSwitchCard tripsPriceAlertSwitchCard) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Intrinsics.checkNotNullParameter(tripsPriceAlertSwitchCard, "<this>");
        EgdsStandardSwitch egdsStandardSwitch = tripsPriceAlertSwitchCard.getSwitch().getEgdsStandardSwitch();
        boolean enabled = egdsStandardSwitch.getEnabled();
        String id4 = egdsStandardSwitch.getId();
        boolean checked = egdsStandardSwitch.getChecked();
        String checkedLabel = egdsStandardSwitch.getCheckedLabel();
        String uncheckedLabel = egdsStandardSwitch.getUncheckedLabel();
        String checkedDescription = egdsStandardSwitch.getCheckedDescription();
        String uncheckedDescription = egdsStandardSwitch.getUncheckedDescription();
        String checkedAccessibilityLabel = egdsStandardSwitch.getCheckedAccessibilityLabel();
        String uncheckedAccessibilityLabel = egdsStandardSwitch.getUncheckedAccessibilityLabel();
        EgdsStandardSwitch.CheckedAnalytics checkedAnalytics = egdsStandardSwitch.getCheckedAnalytics();
        za2.ClientSideImpressionAnalytics clientSideImpressionAnalyticsM272987a = null;
        ClientSideAnalytics clientSideAnalytics = checkedAnalytics != null ? checkedAnalytics.getClientSideAnalytics() : null;
        EgdsStandardSwitch.UncheckedAnalytics uncheckedAnalytics = egdsStandardSwitch.getUncheckedAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = uncheckedAnalytics != null ? uncheckedAnalytics.getClientSideAnalytics() : null;
        TripsPriceAlertSwitchCard.ImpressionTracking impressionTracking = tripsPriceAlertSwitchCard.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            clientSideImpressionAnalyticsM272987a = C86984d.m272987a(clientSideImpressionAnalytics);
        }
        return new TripsPriceAlertSwitchCardVM(enabled, id4, checked, checkedLabel, uncheckedLabel, checkedDescription, uncheckedDescription, checkedAccessibilityLabel, uncheckedAccessibilityLabel, clientSideAnalytics, clientSideAnalytics2, clientSideImpressionAnalyticsM272987a);
    }
}

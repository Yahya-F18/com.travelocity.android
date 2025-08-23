package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import o03.ClientSideAnalytics;
import o03.IdentityAnalyticsInteractionEvent;
import o03.IdentityAnalyticsOutcomeEvent;
import o03.IdentitySocialButton;
import o03.IdentitySocialSubmitAction;
import o03.IdentitySubmitPreAction;
import org.jetbrains.annotations.NotNull;
import r03.C63528a;
import v03.EventData;

/* compiled from: IdentitySocialButtonExtension.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\n\u001a\u00020\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lo03/w4;", "Lo03/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/w4;)Lo03/p;", "interactionAnalyticsData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "successAnalyticsData", "", "d", "(Lo03/w4;)Z", "isUserConsentNeeded", "Lv03/l;", "b", "(Lo03/w4;)Lv03/l;", "popUpShownAnalytics", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z13.e */
/* loaded from: classes3.dex */
public final class C86527e {
    /* renamed from: a */
    public static final ClickstreamAnalyticsData m271545a(@NotNull IdentitySocialButton identitySocialButton) {
        IdentitySocialSubmitAction.ClickStreamAnalytic clickStreamAnalytic;
        IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent;
        Intrinsics.checkNotNullParameter(identitySocialButton, "<this>");
        List<IdentitySocialSubmitAction.ClickStreamAnalytic> listM176239f = identitySocialButton.getAction().getIdentitySocialSubmitAction().m176239f();
        if (listM176239f == null || (clickStreamAnalytic = (IdentitySocialSubmitAction.ClickStreamAnalytic) CollectionsKt.firstOrNull(listM176239f)) == null || (identityAnalyticsInteractionEvent = clickStreamAnalytic.getIdentityAnalyticsInteractionEvent()) == null) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsInteractionEvent.getEventName(), identityAnalyticsInteractionEvent.getEventVersion(), identityAnalyticsInteractionEvent.getPayload());
    }

    /* renamed from: b */
    public static final EventData m271546b(@NotNull IdentitySocialButton identitySocialButton) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(identitySocialButton, "<this>");
        IdentitySocialSubmitAction.PopupShownAnalytics popupShownAnalytics = identitySocialButton.getAction().getIdentitySocialSubmitAction().getPopupShownAnalytics();
        if (popupShownAnalytics == null || (clientSideAnalytics = popupShownAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return C63528a.m197810a(clientSideAnalytics);
    }

    /* renamed from: c */
    public static final ClickstreamAnalyticsData m271547c(@NotNull IdentitySocialButton identitySocialButton) {
        IdentitySocialSubmitAction.ClickStreamAnalytic clickStreamAnalytic;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        Intrinsics.checkNotNullParameter(identitySocialButton, "<this>");
        List<IdentitySocialSubmitAction.ClickStreamAnalytic> listM176239f = identitySocialButton.getAction().getIdentitySocialSubmitAction().m176239f();
        if (listM176239f == null || (clickStreamAnalytic = (IdentitySocialSubmitAction.ClickStreamAnalytic) CollectionsKt.m123365x0(listM176239f, 2)) == null || (identityAnalyticsOutcomeEvent = clickStreamAnalytic.getIdentityAnalyticsOutcomeEvent()) == null) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsOutcomeEvent.getEventName(), identityAnalyticsOutcomeEvent.getEventVersion(), identityAnalyticsOutcomeEvent.getPayload());
    }

    /* renamed from: d */
    public static final boolean m271548d(@NotNull IdentitySocialButton identitySocialButton) {
        IdentitySubmitPreAction identitySubmitPreAction;
        Boolean showLegalPopup;
        Intrinsics.checkNotNullParameter(identitySocialButton, "<this>");
        IdentitySocialSubmitAction.PreAction preAction = identitySocialButton.getAction().getIdentitySocialSubmitAction().getPreAction();
        if (preAction == null || (identitySubmitPreAction = preAction.getIdentitySubmitPreAction()) == null || (showLegalPopup = identitySubmitPreAction.getShowLegalPopup()) == null) {
            return false;
        }
        return showLegalPopup.booleanValue();
    }
}

package tr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsButton;
import ge.EgdsStandardLink;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg1.ActionCards;
import lg1.CommunicationCenterNotifications;
import lg1.EmptyState;
import org.jetbrains.annotations.NotNull;
import re.CommunicationCenterButton;

/* compiled from: CommunicationCenterAnalyticsExtensions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003*\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\t*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Llg1/x2;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llg1/x2;I)Lke/n;", "Llg1/s3;", "d", "(Llg1/s3;)Lke/n;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llg1/s3;)Lke/l;", "Llg1/a;", "b", "(Llg1/a;)Lke/n;", "e", "(Llg1/a;I)Lke/l;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tr1.c */
/* loaded from: classes18.dex */
public final class C74045c {
    /* renamed from: a */
    public static final ClientSideAnalytics m233501a(@NotNull EmptyState emptyState) {
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Button button;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        List<EmptyState.Action> listM138136a = emptyState.m138136a();
        if (listM138136a == null || (action = (EmptyState.Action) CollectionsKt.m123365x0(listM138136a, 0)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (button = communicationCenterButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: b */
    public static final ClientSideImpressionEventAnalytics m233502b(@NotNull ActionCards actionCards) {
        Intrinsics.checkNotNullParameter(actionCards, "<this>");
        ActionCards.ImpressionAnalytics impressionAnalytics = actionCards.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    /* renamed from: c */
    public static final ClientSideImpressionEventAnalytics m233503c(@NotNull CommunicationCenterNotifications communicationCenterNotifications, int i14) {
        CommunicationCenterNotifications.ImpressionAnalytic impressionAnalytic;
        Intrinsics.checkNotNullParameter(communicationCenterNotifications, "<this>");
        List<CommunicationCenterNotifications.ImpressionAnalytic> listM138207f = communicationCenterNotifications.m138207f();
        if (listM138207f == null || (impressionAnalytic = (CommunicationCenterNotifications.ImpressionAnalytic) CollectionsKt.m123365x0(listM138207f, i14)) == null) {
            return null;
        }
        return impressionAnalytic.getClientSideImpressionEventAnalytics();
    }

    /* renamed from: d */
    public static final ClientSideImpressionEventAnalytics m233504d(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        EmptyState.ImpressionAnalytics impressionAnalytics = emptyState.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m233505e(@NotNull ActionCards actionCards, int i14) {
        ActionCards.Link link;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(actionCards, "<this>");
        List<ActionCards.Link> listM137736e = actionCards.m137736e();
        if (listM137736e == null || (link = (ActionCards.Link) CollectionsKt.m123365x0(listM137736e, i14)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }
}

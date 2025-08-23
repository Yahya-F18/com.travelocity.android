package com.expedia.communications.data.model;

import as1.AnalyticsUiState;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.List;
import jg1.CommunicationCenterQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg1.ActionCards;
import lg1.CommunicationCenterNotifications;
import org.jetbrains.annotations.NotNull;
import qs1.PushOptInReminderModel;

/* compiled from: PushOptInReminderResource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\t\u001a\u0013\u0010\r\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\t\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000e*\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Ljg1/e$d;", "Lqs1/z;", "toPushOptInReminder", "(Ljg1/e$d;)Lqs1/z;", "Llg1/x2$a;", "pushOptInReminder", "(Ljg1/e$d;)Llg1/x2$a;", "", "title", "(Llg1/x2$a;)Ljava/lang/String;", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "enableText", "dismissText", "Las1/c;", "impressionAnalytics", "(Llg1/x2$a;)Las1/c;", "enableClickAnalytics", "dismissClickAnalytics", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PushOptInReminderResourceKt {
    private static final AnalyticsUiState dismissClickAnalytics(CommunicationCenterNotifications.ActionCard actionCard) {
        ActionCards.Link link;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        List<ActionCards.Link> listM137736e = actionCard.getActionCards().m137736e();
        if (listM137736e == null || (link = (ActionCards.Link) CollectionsKt.m123365x0(listM137736e, 1)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String dismissText(CommunicationCenterNotifications.ActionCard actionCard) {
        ActionCards.Link link;
        EgdsStandardLink egdsStandardLink;
        List<ActionCards.Link> listM137736e = actionCard.getActionCards().m137736e();
        String text = (listM137736e == null || (link = (ActionCards.Link) CollectionsKt.m123365x0(listM137736e, 1)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null) ? null : egdsStandardLink.getText();
        return text == null ? "" : text;
    }

    private static final AnalyticsUiState enableClickAnalytics(CommunicationCenterNotifications.ActionCard actionCard) {
        ActionCards.Link link;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        List<ActionCards.Link> listM137736e = actionCard.getActionCards().m137736e();
        if (listM137736e == null || (link = (ActionCards.Link) CollectionsKt.firstOrNull(listM137736e)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String enableText(CommunicationCenterNotifications.ActionCard actionCard) {
        ActionCards.Link link;
        EgdsStandardLink egdsStandardLink;
        List<ActionCards.Link> listM137736e = actionCard.getActionCards().m137736e();
        String text = (listM137736e == null || (link = (ActionCards.Link) CollectionsKt.firstOrNull(listM137736e)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null) ? null : egdsStandardLink.getText();
        return text == null ? "" : text;
    }

    private static final String imageUrl(CommunicationCenterNotifications.ActionCard actionCard) {
        Image image;
        ActionCards.Image image2 = actionCard.getActionCards().getImage();
        String strM120543g = (image2 == null || (image = image2.getImage()) == null) ? null : image.m120543g();
        return strM120543g == null ? "" : strM120543g;
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterNotifications.ActionCard actionCard) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        ActionCards.ImpressionAnalytics impressionAnalytics = actionCard.getActionCards().getImpressionAnalytics();
        if (impressionAnalytics == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String message(CommunicationCenterNotifications.ActionCard actionCard) {
        ActionCards.Body body;
        EgdsStylizedText egdsStylizedText;
        List<ActionCards.Body> listM137732a = actionCard.getActionCards().m137732a();
        String text = (listM137732a == null || (body = (ActionCards.Body) CollectionsKt.firstOrNull(listM137732a)) == null || (egdsStylizedText = body.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        return text == null ? "" : text;
    }

    private static final CommunicationCenterNotifications.ActionCard pushOptInReminder(CommunicationCenterQuery.Data data) {
        List<CommunicationCenterNotifications.ActionCard> listM138202a = data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().m138202a();
        if (listM138202a != null) {
            return (CommunicationCenterNotifications.ActionCard) CollectionsKt.firstOrNull(listM138202a);
        }
        return null;
    }

    private static final String title(CommunicationCenterNotifications.ActionCard actionCard) {
        EgdsStylizedText egdsStylizedText;
        ActionCards.Heading heading = actionCard.getActionCards().getHeading();
        String text = (heading == null || (egdsStylizedText = heading.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        return text == null ? "" : text;
    }

    public static final PushOptInReminderModel toPushOptInReminder(@NotNull CommunicationCenterQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        CommunicationCenterNotifications.ActionCard actionCardPushOptInReminder = pushOptInReminder(data);
        if (actionCardPushOptInReminder != null) {
            return new PushOptInReminderModel(title(actionCardPushOptInReminder), message(actionCardPushOptInReminder), imageUrl(actionCardPushOptInReminder), dismissText(actionCardPushOptInReminder), enableText(actionCardPushOptInReminder), impressionAnalytics(actionCardPushOptInReminder), enableClickAnalytics(actionCardPushOptInReminder), dismissClickAnalytics(actionCardPushOptInReminder));
        }
        return null;
    }
}

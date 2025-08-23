package com.expedia.communications.data.model;

import as1.AnalyticsUiState;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import ge.EgdsButton;
import ge.EgdsStylizedText;
import ge.EgdsText;
import java.util.List;
import jg1.CommunicationCenterConversationsListQuery;
import jg1.CommunicationCenterQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterConversationsList;
import lg1.EmptyState;
import md0.ss0;
import org.jetbrains.annotations.NotNull;
import qs1.EmptyStateModel;
import qs1.EnumC63000i;
import re.CommunicationCenterButton;
import re.CommunicationCenterUiLinkAction;

/* compiled from: EmptyStateResource.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\t\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0014\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0014\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0014\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0015\u001a\u0013\u0010\u000f\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0014\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0016\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\f*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ljg1/e$d;", "Lqs1/h;", "toNotificationEmptyStateModel", "(Ljg1/e$d;)Lqs1/h;", "Ljg1/b$d;", "toConversationEmptyStateModel", "(Ljg1/b$d;)Lqs1/h;", "", "title", "(Ljg1/e$d;)Ljava/lang/String;", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "Lqs1/i;", "type", "(Ljg1/e$d;)Lqs1/i;", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Las1/c;", "impressionAnalytics", "(Ljg1/e$d;)Las1/c;", "clickAnalytics", "(Ljg1/b$d;)Ljava/lang/String;", "(Ljg1/b$d;)Lqs1/i;", "(Ljg1/b$d;)Las1/c;", "Lmd0/ss0;", "toEmptyStateTypeModel", "(Lmd0/ss0;)Lqs1/i;", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EmptyStateResourceKt {

    /* compiled from: EmptyStateResource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ss0.values().length];
            try {
                iArr[ss0.f201014g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ss0.f201015h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ss0.f201016i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final String buttonText(CommunicationCenterQuery.Data data) {
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Button button;
        EgdsButton egdsButton;
        List<EmptyState.Action> listM138136a = data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().m138136a();
        String primary = (listM138136a == null || (action = (EmptyState.Action) CollectionsKt.firstOrNull(listM138136a)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (button = communicationCenterButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        return primary == null ? "" : primary;
    }

    private static final AnalyticsUiState clickAnalytics(CommunicationCenterQuery.Data data) {
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Action action2;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        List<EmptyState.Action> listM138136a = data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().m138136a();
        if (listM138136a == null || (action = (EmptyState.Action) CollectionsKt.firstOrNull(listM138136a)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (action2 = communicationCenterButton.getAction()) == null || (communicationCenterUiLinkAction = action2.getCommunicationCenterUiLinkAction()) == null || (analytics = communicationCenterUiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String imageUrl(CommunicationCenterQuery.Data data) {
        Image image;
        EmptyState.Image image2 = data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().getImage();
        String strM120543g = (image2 == null || (image = image2.getImage()) == null) ? null : image.m120543g();
        return strM120543g == null ? "" : strM120543g;
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterQuery.Data data) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        EmptyState.ImpressionAnalytics impressionAnalytics = data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().getImpressionAnalytics();
        if (impressionAnalytics == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String message(CommunicationCenterQuery.Data data) {
        EgdsText egdsText;
        EmptyState.Body body = (EmptyState.Body) CollectionsKt.firstOrNull(data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().m138137b());
        String text = (body == null || (egdsText = body.getEgdsText()) == null) ? null : egdsText.getText();
        return text == null ? "" : text;
    }

    private static final String title(CommunicationCenterQuery.Data data) {
        return data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().getTitle().getEgdsStylizedText().getText();
    }

    @NotNull
    public static final EmptyStateModel toConversationEmptyStateModel(@NotNull CommunicationCenterConversationsListQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return new EmptyStateModel(title(data), message(data), imageUrl(data), type(data), buttonText(data), impressionAnalytics(data), clickAnalytics(data));
    }

    private static final EnumC63000i toEmptyStateTypeModel(ss0 ss0Var) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[ss0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC63000i.f251360h : EnumC63000i.f251357e : EnumC63000i.f251358f : EnumC63000i.f251359g;
    }

    @NotNull
    public static final EmptyStateModel toNotificationEmptyStateModel(@NotNull CommunicationCenterQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return new EmptyStateModel(title(data), message(data), imageUrl(data), type(data), buttonText(data), impressionAnalytics(data), clickAnalytics(data));
    }

    private static final EnumC63000i type(CommunicationCenterQuery.Data data) {
        EnumC63000i emptyStateTypeModel;
        ss0 emptyStateType = data.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getEmptyState().getEmptyState().getEmptyStateType();
        return (emptyStateType == null || (emptyStateTypeModel = toEmptyStateTypeModel(emptyStateType)) == null) ? EnumC63000i.f251360h : emptyStateTypeModel;
    }

    private static final String imageUrl(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        EmptyState.Image image;
        Image image2;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        String strM120543g = (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (image = emptyState.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120543g();
        return strM120543g == null ? "" : strM120543g;
    }

    private static final String message(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        List<EmptyState.Body> listM138137b;
        EmptyState.Body body;
        EgdsText egdsText;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        String text = (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (listM138137b = emptyState.m138137b()) == null || (body = (EmptyState.Body) CollectionsKt.firstOrNull(listM138137b)) == null || (egdsText = body.getEgdsText()) == null) ? null : egdsText.getText();
        return text == null ? "" : text;
    }

    private static final String title(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        EmptyState.Title title;
        EgdsStylizedText egdsStylizedText;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        String text = (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (title = emptyState.getTitle()) == null || (egdsStylizedText = title.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        return text == null ? "" : text;
    }

    private static final EnumC63000i type(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        ss0 emptyStateType;
        EnumC63000i emptyStateTypeModel;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        return (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (emptyStateType = emptyState.getEmptyStateType()) == null || (emptyStateTypeModel = toEmptyStateTypeModel(emptyStateType)) == null) ? EnumC63000i.f251360h : emptyStateTypeModel;
    }

    private static final String buttonText(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        List<EmptyState.Action> listM138136a;
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Button button;
        EgdsButton egdsButton;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        String primary = (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (listM138136a = emptyState.m138136a()) == null || (action = (EmptyState.Action) CollectionsKt.firstOrNull(listM138136a)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (button = communicationCenterButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        return primary == null ? "" : primary;
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        EmptyState.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        if (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (impressionAnalytics = emptyState.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final AnalyticsUiState clickAnalytics(CommunicationCenterConversationsListQuery.Data data) {
        EmptyState emptyState;
        List<EmptyState.Action> listM138136a;
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Action action2;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        CommunicationCenterConversationsList.EmptyState emptyState2 = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getEmptyState();
        if (emptyState2 == null || (emptyState = emptyState2.getEmptyState()) == null || (listM138136a = emptyState.m138136a()) == null || (action = (EmptyState.Action) CollectionsKt.firstOrNull(listM138136a)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (action2 = communicationCenterButton.getAction()) == null || (communicationCenterUiLinkAction = action2.getCommunicationCenterUiLinkAction()) == null || (analytics = communicationCenterUiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
    }
}

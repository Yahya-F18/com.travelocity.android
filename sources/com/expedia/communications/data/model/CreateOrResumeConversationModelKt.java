package com.expedia.communications.data.model;

import as1.AnalyticsUiState;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.communications.data.model.CommunicationCenterError;
import com.expedia.communications.domain.NotEnoughDataException;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import ge.EgdsButton;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.List;
import jg1.CommunicationCenterQueryCreateOrResumeConversationQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg1.Banner;
import lg1.CommunicationCenterConversationCard;
import lg1.CommunicationCenterConversationEntity;
import md0.m20;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;
import qs1.EnumC62992c0;
import qs1.SupplierBadgeModel;
import qs1.SupplierViewDetailsModel;
import qs1.TopBarNavigationIconModel;
import re.CommunicationCenterButton;
import re.CommunicationCenterUiLinkAction;

/* compiled from: CreateOrResumeConversationModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\b\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\b\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\b\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\b\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010#\u001a\u0004\u0018\u00010\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001f\u001a\u0013\u0010%\u001a\u00020$*\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010'\u001a\u0004\u0018\u00010\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010\u001f\u001a\u0015\u0010(\u001a\u0004\u0018\u00010\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010\u001f\u001a\u0013\u0010*\u001a\u00020)*\u00020\u001bH\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Ljg1/f$f;", "Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "toCreateOrResumeConversationModel", "(Ljg1/f$f;)Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "notEnoughDataErrorCreateOrResumeConversation", "()Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "(Ljg1/f$f;)Ljava/lang/String;", "participantId", "Lcom/expedia/communications/data/model/CommunicationCenterError$BackEndError;", "error", "(Ljg1/f$f;)Lcom/expedia/communications/data/model/CommunicationCenterError$BackEndError;", "Lqs1/f$b;", "entityDetail", "(Ljg1/f$f;)Lqs1/f$b;", "Las1/c;", "impressionAnalytics", "(Ljg1/f$f;)Las1/c;", "backClickAnalytics", "author", "authorChannel", "sentDateTime", "", "isRead", "(Ljg1/f$f;)Z", "deeplink", "Llg1/e0;", "conversationCard", "(Ljg1/f$f;)Llg1/e0;", "name", "(Llg1/e0;)Ljava/lang/String;", "Lqs1/e0;", "navigationIcon", "(Llg1/e0;)Lqs1/e0;", "tripsDate", "Lqs1/b0;", "badge", "(Llg1/e0;)Lqs1/b0;", "badgeText", "badgeAccessibility", "Lqs1/c0;", "badgeStatus", "(Llg1/e0;)Lqs1/c0;", "Lqs1/d0;", "viewDetailsButton", "(Llg1/e0;)Lqs1/d0;", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreateOrResumeConversationModelKt {
    private static final String author(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard != null) {
            return communicationCenterConversationCardConversationCard.getAuthor();
        }
        return null;
    }

    private static final String authorChannel(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard != null) {
            return communicationCenterConversationCardConversationCard.getAuthorChannel();
        }
        return null;
    }

    private static final AnalyticsUiState backClickAnalytics(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterConversationCard.EntityDetail entityDetail;
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        List<CommunicationCenterConversationEntity.ClickAnalytic> listM138028b;
        CommunicationCenterConversationEntity.ClickAnalytic bVar;
        ClientSideAnalytics clientSideAnalyticsM138037a;
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard == null || (entityDetail = communicationCenterConversationCardConversationCard.getEntityDetail()) == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (listM138028b = communicationCenterConversationEntity.m138028b()) == null || (bVar = (CommunicationCenterConversationEntity.ClickAnalytic) CollectionsKt.firstOrNull(listM138028b)) == null || (clientSideAnalyticsM138037a = bVar.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalyticsM138037a, false, 2, (DefaultConstructorMarker) null);
    }

    private static final SupplierBadgeModel badge(CommunicationCenterConversationCard communicationCenterConversationCard) {
        String strBadgeText = badgeText(communicationCenterConversationCard);
        if (strBadgeText == null) {
            strBadgeText = "";
        }
        return new SupplierBadgeModel(strBadgeText, badgeAccessibility(communicationCenterConversationCard), badgeStatus(communicationCenterConversationCard));
    }

    private static final String badgeAccessibility(CommunicationCenterConversationCard communicationCenterConversationCard) {
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.Status fVarM138032f;
        EgdsStandardBadge egdsStandardBadgeM138045a;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        if (entityDetail == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (fVarM138032f = communicationCenterConversationEntity.getStatus()) == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) {
            return null;
        }
        return egdsStandardBadgeM138045a.getAccessibility();
    }

    private static final EnumC62992c0 badgeStatus(CommunicationCenterConversationCard communicationCenterConversationCard) {
        EnumC62992c0 enumC62992c0M196057a;
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.Status fVarM138032f;
        EgdsStandardBadge egdsStandardBadgeM138045a;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        String theme = (entityDetail == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (fVarM138032f = communicationCenterConversationEntity.getStatus()) == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) ? null : egdsStandardBadgeM138045a.getTheme();
        return (theme == null || (enumC62992c0M196057a = EnumC62992c0.INSTANCE.m196057a(theme)) == null) ? EnumC62992c0.f251302l : enumC62992c0M196057a;
    }

    private static final String badgeText(CommunicationCenterConversationCard communicationCenterConversationCard) {
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.Status fVarM138032f;
        EgdsStandardBadge egdsStandardBadgeM138045a;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        if (entityDetail == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (fVarM138032f = communicationCenterConversationEntity.getStatus()) == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) {
            return null;
        }
        return egdsStandardBadgeM138045a.getText();
    }

    private static final CommunicationCenterConversationCard conversationCard(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterQueryCreateOrResumeConversationQuery.Conversation conversation = data.getCommunicationCenter().getCommunicationCenterCreateOrResumeConversation().getConversation();
        if (conversation != null) {
            return conversation.getCommunicationCenterConversationCard();
        }
        return null;
    }

    private static final String conversationId(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) throws NotEnoughDataException {
        String cardId;
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard == null || (cardId = communicationCenterConversationCardConversationCard.getCardId()) == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        return cardId;
    }

    private static final String deeplink(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterConversationCard.EntityDetail entityDetail;
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h;
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        String value = (communicationCenterConversationCardConversationCard == null || (entityDetail = communicationCenterConversationCardConversationCard.getEntityDetail()) == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (hVarM138034h = communicationCenterConversationEntity.getViewDetailButton()) == null || (communicationCenterButtonM138049a = hVarM138034h.getCommunicationCenterButton()) == null || (action = communicationCenterButtonM138049a.getAction()) == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) ? null : resource.getValue();
        return value == null ? "" : value;
    }

    private static final AbstractC62997f.b entityDetail(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) throws NotEnoughDataException {
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        String strName = name(communicationCenterConversationCardConversationCard);
        TopBarNavigationIconModel topBarNavigationIconModelNavigationIcon = navigationIcon(communicationCenterConversationCardConversationCard);
        String strTripsDate = tripsDate(communicationCenterConversationCardConversationCard);
        if (strTripsDate == null) {
            strTripsDate = "";
        }
        return new AbstractC62997f.b(strName, strTripsDate, topBarNavigationIconModelNavigationIcon, badge(communicationCenterConversationCardConversationCard), viewDetailsButton(communicationCenterConversationCardConversationCard), deeplink(data), true);
    }

    private static final CommunicationCenterError.BackEndError error(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        Banner banner;
        CommunicationCenterQueryCreateOrResumeConversationQuery.Banner banner2 = data.getCommunicationCenter().getCommunicationCenterCreateOrResumeConversation().getBanner();
        String title = (banner2 == null || (banner = banner2.getBanner()) == null) ? null : banner.getTitle();
        if (title == null || StringsKt.m130339n0(title)) {
            return null;
        }
        return new CommunicationCenterError.BackEndError(title);
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        List<CommunicationCenterConversationCard.ImpressionAnalytic> listM137827j;
        CommunicationCenterConversationCard.ImpressionAnalytic impressionAnalytic;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard == null || (listM137827j = communicationCenterConversationCardConversationCard.m137827j()) == null || (impressionAnalytic = (CommunicationCenterConversationCard.ImpressionAnalytic) CollectionsKt.firstOrNull(listM137827j)) == null || (clientSideImpressionEventAnalytics = impressionAnalytic.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalytics, false, 2, (DefaultConstructorMarker) null);
    }

    private static final boolean isRead(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        m20 state;
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        return Intrinsics.m123810e((communicationCenterConversationCardConversationCard == null || (state = communicationCenterConversationCardConversationCard.getState()) == null) ? null : state.name(), "READ");
    }

    private static final String name(CommunicationCenterConversationCard communicationCenterConversationCard) throws NotEnoughDataException {
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.EntityName cVarM138029c;
        EgdsStylizedText egdsStylizedTextM138039a;
        String text;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        if (entityDetail == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (cVarM138029c = communicationCenterConversationEntity.getEntityName()) == null || (egdsStylizedTextM138039a = cVarM138029c.getEgdsStylizedText()) == null || (text = egdsStylizedTextM138039a.getText()) == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        return text;
    }

    private static final TopBarNavigationIconModel navigationIcon(CommunicationCenterConversationCard communicationCenterConversationCard) {
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.NavigationIcon eVarM138031e;
        Icon iconM138043a;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        return new TopBarNavigationIconModel((entityDetail == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (eVarM138031e = communicationCenterConversationEntity.getNavigationIcon()) == null || (iconM138043a = eVarM138031e.getIcon()) == null) ? null : iconM138043a.getDescription());
    }

    private static final CreateOrResumeConversationModel notEnoughDataErrorCreateOrResumeConversation() {
        return new CreateOrResumeConversationModel("", "", CommunicationCenterError.NotEnoughDataError.INSTANCE, null, null, null, null, null, null, null, 1016, null);
    }

    private static final String participantId(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard != null) {
            return communicationCenterConversationCardConversationCard.getParticipantId();
        }
        return null;
    }

    private static final String sentDateTime(CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        CommunicationCenterConversationCard communicationCenterConversationCardConversationCard = conversationCard(data);
        if (communicationCenterConversationCardConversationCard != null) {
            return communicationCenterConversationCardConversationCard.getSentDateTime();
        }
        return null;
    }

    @NotNull
    public static final CreateOrResumeConversationModel toCreateOrResumeConversationModel(@NotNull CommunicationCenterQueryCreateOrResumeConversationQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        try {
            return new CreateOrResumeConversationModel(conversationId(data), participantId(data), error(data), entityDetail(data), impressionAnalytics(data), backClickAnalytics(data), author(data), authorChannel(data), sentDateTime(data), Boolean.valueOf(isRead(data)));
        } catch (NotEnoughDataException unused) {
            return notEnoughDataErrorCreateOrResumeConversation();
        }
    }

    private static final String tripsDate(CommunicationCenterConversationCard communicationCenterConversationCard) {
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.TripDate gVarM138033g;
        EgdsStylizedText egdsStylizedTextM138047a;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        if (entityDetail == null || (communicationCenterConversationEntity = entityDetail.getCommunicationCenterConversationEntity()) == null || (gVarM138033g = communicationCenterConversationEntity.getTripDate()) == null || (egdsStylizedTextM138047a = gVarM138033g.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM138047a.getText();
    }

    private static final SupplierViewDetailsModel viewDetailsButton(CommunicationCenterConversationCard communicationCenterConversationCard) {
        CommunicationCenterConversationEntity communicationCenterConversationEntity;
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h;
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Analytics analytics;
        CommunicationCenterConversationEntity communicationCenterConversationEntity2;
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h2;
        CommunicationCenterButton communicationCenterButtonM138049a2;
        CommunicationCenterButton.Button button;
        CommunicationCenterConversationCard.EntityDetail entityDetail = communicationCenterConversationCard.getEntityDetail();
        EgdsButton egdsButton = (entityDetail == null || (communicationCenterConversationEntity2 = entityDetail.getCommunicationCenterConversationEntity()) == null || (hVarM138034h2 = communicationCenterConversationEntity2.getViewDetailButton()) == null || (communicationCenterButtonM138049a2 = hVarM138034h2.getCommunicationCenterButton()) == null || (button = communicationCenterButtonM138049a2.getButton()) == null) ? null : button.getEgdsButton();
        CommunicationCenterConversationCard.EntityDetail entityDetail2 = communicationCenterConversationCard.getEntityDetail();
        ClientSideAnalytics clientSideAnalytics = (entityDetail2 == null || (communicationCenterConversationEntity = entityDetail2.getCommunicationCenterConversationEntity()) == null || (hVarM138034h = communicationCenterConversationEntity.getViewDetailButton()) == null || (communicationCenterButtonM138049a = hVarM138034h.getCommunicationCenterButton()) == null || (action = communicationCenterButtonM138049a.getAction()) == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (analytics = communicationCenterUiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        String primary = egdsButton != null ? egdsButton.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        return new SupplierViewDetailsModel(primary, clientSideAnalytics != null ? new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null) : null);
    }
}

package com.expedia.communications.data.model;

import as1.AnalyticsUiState;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.communications.domain.NotEnoughDataException;
import ge.EgdsButton;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg1.CommunicationCenterConversationByIdQuery;
import jg1.CommunicationCenterConversationsListQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.CommunicationCenterConversationCard;
import lg1.CommunicationCenterConversationEntity;
import lg1.CommunicationCenterConversationTrip;
import lg1.CommunicationCenterConversationsList;
import lg1.CommunicationCenterTripCollaborationConversationCard;
import md0.m20;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;
import qs1.ConversationModel;
import qs1.EnumC62992c0;
import qs1.EnumC62995e;
import qs1.EnumC62998g;
import qs1.SupplierBadgeModel;
import qs1.SupplierViewDetailsModel;
import qs1.TopBarNavigationIconModel;
import re.CommunicationCenterButton;
import re.CommunicationCenterUiLinkAction;

/* compiled from: ConversationsResource.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0002*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0002*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0010\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0010\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001b*\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u00020\"*\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u000e*\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010'\u001a\u00020\u000e*\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010&\u001a\u0013\u0010(\u001a\u00020\u000e*\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010&\u001a\u0013\u0010*\u001a\u00020)*\u00020\u001fH\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020\u001fH\u0002¢\u0006\u0004\b-\u0010.\u001a\u0013\u0010/\u001a\u00020\u000e*\u00020\u001fH\u0002¢\u0006\u0004\b/\u0010&\u001a\u0015\u00100\u001a\u0004\u0018\u00010\u000e*\u00020\u001fH\u0002¢\u0006\u0004\b0\u0010&\u001a\u0013\u00102\u001a\u000201*\u00020\u001fH\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\u000204*\u00020\u001fH\u0002¢\u0006\u0004\b5\u00106\u001a\u0013\u0010\f\u001a\u00020\u0002*\u000207H\u0002¢\u0006\u0004\b\f\u00108\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u000207H\u0002¢\u0006\u0004\b\u000f\u00109\u001a\u0013\u0010\u0011\u001a\u00020\u000e*\u000207H\u0002¢\u0006\u0004\b\u0011\u00109\u001a\u0013\u0010\u0012\u001a\u00020\u000e*\u000207H\u0002¢\u0006\u0004\b\u0012\u00109\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u000207H\u0002¢\u0006\u0004\b\u0014\u0010:\u001a\u0013\u0010\u0016\u001a\u00020\u000e*\u000207H\u0002¢\u0006\u0004\b\u0016\u00109\u001a\u0013\u0010\u0017\u001a\u00020\u000e*\u000207H\u0002¢\u0006\u0004\b\u0017\u00109\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u000207H\u0002¢\u0006\u0004\b\u0019\u0010;\u001a\u0015\u0010=\u001a\u0004\u0018\u00010<*\u000207H\u0002¢\u0006\u0004\b=\u0010>\u001a\u0013\u0010?\u001a\u00020\u0018*\u00020<H\u0002¢\u0006\u0004\b?\u0010@\u001a\u0013\u0010A\u001a\u00020\u000e*\u00020<H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0013\u0010C\u001a\u00020\u000e*\u00020<H\u0002¢\u0006\u0004\bC\u0010B\u001a\u0013\u0010*\u001a\u00020)*\u00020<H\u0002¢\u0006\u0004\b*\u0010D\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u000207H\u0002¢\u0006\u0004\b\u001c\u0010E\u001a\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001b*\u000207H\u0002¢\u0006\u0004\b\u001e\u0010E\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\u0002*\u00020F2\u0006\u0010G\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010H¨\u0006I"}, m122960d2 = {"Ljg1/b$d;", "", "Lqs1/d;", "toConversationsList", "(Ljg1/b$d;)Ljava/util/List;", "", "hasError", "(Ljg1/b$d;)Z", "Llg1/i1$e;", "toConversationsModel", "(Llg1/i1$e;)Lqs1/d;", "Llg1/e0;", "toConversationModel", "(Llg1/e0;)Lqs1/d;", "", "title", "(Llg1/e0;)Ljava/lang/String;", "body", "imageUrl", "Lqs1/e;", "state", "(Llg1/e0;)Lqs1/e;", "dateText", "lastMessage", "Lqs1/f;", "topBar", "(Llg1/e0;)Lqs1/f;", "Las1/c;", "impressionAnalytics", "(Llg1/e0;)Las1/c;", "clickAnalytics", "Llg1/p0;", "entityDetail", "(Llg1/e0;)Llg1/p0;", "Lqs1/f$b;", "toConversationTopBarModel", "(Llg1/p0;)Lqs1/f$b;", "propertyName", "(Llg1/p0;)Ljava/lang/String;", "bookingDates", "viewDetailsDeeplink", "Lqs1/e0;", "backNavigationIcon", "(Llg1/p0;)Lqs1/e0;", "Lqs1/b0;", "badge", "(Llg1/p0;)Lqs1/b0;", "badgeText", "badgeAccessibility", "Lqs1/c0;", "badgeStatus", "(Llg1/p0;)Lqs1/c0;", "Lqs1/d0;", "viewDetailsButton", "(Llg1/p0;)Lqs1/d0;", "Llg1/i3;", "(Llg1/i3;)Lqs1/d;", "(Llg1/i3;)Ljava/lang/String;", "(Llg1/i3;)Lqs1/e;", "(Llg1/i3;)Lqs1/f;", "Llg1/z0;", "tripDetails", "(Llg1/i3;)Llg1/z0;", "toTopBarModel", "(Llg1/z0;)Lqs1/f;", "groupName", "(Llg1/z0;)Ljava/lang/String;", "participants", "(Llg1/z0;)Lqs1/e0;", "(Llg1/i3;)Las1/c;", "Ljg1/a$f;", "groupChatEnabled", "(Ljg1/a$f;Z)Lqs1/d;", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ConversationsResourceKt {

    /* compiled from: ConversationsResource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[m20.values().length];
            try {
                iArr[m20.f195431g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m20.f195433i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final TopBarNavigationIconModel backNavigationIcon(CommunicationCenterConversationEntity c43921p0) {
        Icon iconM138043a;
        CommunicationCenterConversationEntity.NavigationIcon eVarM138031e = c43921p0.getNavigationIcon();
        return new TopBarNavigationIconModel((eVarM138031e == null || (iconM138043a = eVarM138031e.getIcon()) == null) ? null : iconM138043a.getDescription());
    }

    private static final SupplierBadgeModel badge(CommunicationCenterConversationEntity c43921p0) {
        return new SupplierBadgeModel(badgeText(c43921p0), badgeAccessibility(c43921p0), badgeStatus(c43921p0));
    }

    private static final String badgeAccessibility(CommunicationCenterConversationEntity c43921p0) {
        EgdsStandardBadge egdsStandardBadgeM138045a;
        CommunicationCenterConversationEntity.Status fVarM138032f = c43921p0.getStatus();
        if (fVarM138032f == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) {
            return null;
        }
        return egdsStandardBadgeM138045a.getAccessibility();
    }

    private static final EnumC62992c0 badgeStatus(CommunicationCenterConversationEntity c43921p0) {
        EnumC62992c0 enumC62992c0M196057a;
        EgdsStandardBadge egdsStandardBadgeM138045a;
        CommunicationCenterConversationEntity.Status fVarM138032f = c43921p0.getStatus();
        String theme = (fVarM138032f == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) ? null : egdsStandardBadgeM138045a.getTheme();
        return (theme == null || (enumC62992c0M196057a = EnumC62992c0.INSTANCE.m196057a(theme)) == null) ? EnumC62992c0.f251302l : enumC62992c0M196057a;
    }

    private static final String badgeText(CommunicationCenterConversationEntity c43921p0) {
        EgdsStandardBadge egdsStandardBadgeM138045a;
        CommunicationCenterConversationEntity.Status fVarM138032f = c43921p0.getStatus();
        String text = (fVarM138032f == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) ? null : egdsStandardBadgeM138045a.getText();
        return text == null ? "" : text;
    }

    private static final String body(CommunicationCenterConversationCard c43866e0) throws NotEnoughDataException {
        EgdsStylizedText egdsStylizedTextM137846a;
        String text;
        CommunicationCenterConversationCard.Location gVarM137828k = c43866e0.getLocation();
        if (gVarM137828k == null || (egdsStylizedTextM137846a = gVarM137828k.getEgdsStylizedText()) == null || (text = egdsStylizedTextM137846a.getText()) == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        return text;
    }

    private static final String bookingDates(CommunicationCenterConversationEntity c43921p0) {
        EgdsStylizedText egdsStylizedTextM138047a;
        CommunicationCenterConversationEntity.TripDate gVarM138033g = c43921p0.getTripDate();
        String text = (gVarM138033g == null || (egdsStylizedTextM138047a = gVarM138033g.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM138047a.getText();
        return text == null ? "" : text;
    }

    private static final AnalyticsUiState clickAnalytics(CommunicationCenterConversationCard c43866e0) {
        CommunicationCenterConversationCard.ClickAnalytic bVar;
        ClientSideAnalytics clientSideAnalyticsM137836a;
        List<CommunicationCenterConversationCard.ClickAnalytic> listM137822e = c43866e0.m137822e();
        if (listM137822e == null || (bVar = (CommunicationCenterConversationCard.ClickAnalytic) CollectionsKt.firstOrNull(listM137822e)) == null || (clientSideAnalyticsM137836a = bVar.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalyticsM137836a, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String dateText(CommunicationCenterConversationCard c43866e0) {
        EgdsStylizedText egdsStylizedTextM137848a;
        CommunicationCenterConversationCard.TimeStamp hVarM137832o = c43866e0.getTimeStamp();
        String text = (hVarM137832o == null || (egdsStylizedTextM137848a = hVarM137832o.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM137848a.getText();
        return text == null ? "" : text;
    }

    private static final CommunicationCenterConversationEntity entityDetail(CommunicationCenterConversationCard c43866e0) {
        CommunicationCenterConversationCard.EntityDetail cVarM137824g = c43866e0.getEntityDetail();
        if (cVarM137824g != null) {
            return cVarM137824g.getCommunicationCenterConversationEntity();
        }
        return null;
    }

    private static final String groupName(CommunicationCenterConversationTrip communicationCenterConversationTrip) {
        EgdsStylizedText egdsStylizedText;
        CommunicationCenterConversationTrip.TripName tripName = communicationCenterConversationTrip.getTripName();
        String text = (tripName == null || (egdsStylizedText = tripName.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        return text == null ? "" : text;
    }

    public static final boolean hasError(@NotNull CommunicationCenterConversationsListQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        CommunicationCenterConversationsList.Banner aVarM137901a = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getBanner();
        return (aVarM137901a != null ? aVarM137901a.getBanner() : null) != null;
    }

    private static final String imageUrl(CommunicationCenterConversationCard c43866e0) {
        Image imageM137842a;
        CommunicationCenterConversationCard.Image eVarM137826i = c43866e0.getImage();
        String strM120543g = (eVarM137826i == null || (imageM137842a = eVarM137826i.getImage()) == null) ? null : imageM137842a.m120543g();
        return strM120543g == null ? "" : strM120543g;
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterConversationCard c43866e0) {
        CommunicationCenterConversationCard.ImpressionAnalytic fVar;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM137844a;
        List<CommunicationCenterConversationCard.ImpressionAnalytic> listM137827j = c43866e0.m137827j();
        if (listM137827j == null || (fVar = (CommunicationCenterConversationCard.ImpressionAnalytic) CollectionsKt.firstOrNull(listM137827j)) == null || (clientSideImpressionEventAnalyticsM137844a = fVar.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalyticsM137844a, false, 2, (DefaultConstructorMarker) null);
    }

    private static final String lastMessage(CommunicationCenterConversationCard c43866e0) {
        CommunicationCenterConversationCard.Body aVar;
        EgdsStylizedText egdsStylizedTextM137834a;
        List<CommunicationCenterConversationCard.Body> listM137820c = c43866e0.m137820c();
        if (listM137820c == null || (aVar = (CommunicationCenterConversationCard.Body) CollectionsKt.firstOrNull(listM137820c)) == null || (egdsStylizedTextM137834a = aVar.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137834a.getText();
    }

    private static final String participants(CommunicationCenterConversationTrip communicationCenterConversationTrip) {
        EgdsStylizedText egdsStylizedText;
        CommunicationCenterConversationTrip.ParticipantsName participantsName = communicationCenterConversationTrip.getParticipantsName();
        String text = (participantsName == null || (egdsStylizedText = participantsName.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        return text == null ? "" : text;
    }

    private static final String propertyName(CommunicationCenterConversationEntity c43921p0) {
        EgdsStylizedText egdsStylizedTextM138039a;
        CommunicationCenterConversationEntity.EntityName cVarM138029c = c43921p0.getEntityName();
        String text = (cVarM138029c == null || (egdsStylizedTextM138039a = cVarM138029c.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM138039a.getText();
        return text == null ? "" : text;
    }

    private static final EnumC62995e state(CommunicationCenterConversationCard c43866e0) {
        m20 m20VarM137831n = c43866e0.getState();
        int i14 = m20VarM137831n == null ? -1 : WhenMappings.$EnumSwitchMapping$0[m20VarM137831n.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC62995e.f251328g : EnumC62995e.f251327f : EnumC62995e.f251326e;
    }

    private static final String title(CommunicationCenterConversationCard c43866e0) throws NotEnoughDataException {
        EgdsStylizedText egdsStylizedTextM137850a;
        String text;
        CommunicationCenterConversationCard.Title iVarM137833p = c43866e0.getTitle();
        if (iVarM137833p == null || (egdsStylizedTextM137850a = iVarM137833p.getEgdsStylizedText()) == null || (text = egdsStylizedTextM137850a.getText()) == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        return text;
    }

    private static final ConversationModel toConversationModel(CommunicationCenterConversationCard c43866e0) throws NotEnoughDataException {
        String strM137821d = c43866e0.getCardId();
        String strM137829l = c43866e0.getParticipantId();
        if (strM137829l == null) {
            strM137829l = "";
        }
        String strTitle = title(c43866e0);
        String strBody = body(c43866e0);
        String strImageUrl = imageUrl(c43866e0);
        EnumC62998g enumC62998g = EnumC62998g.f251344d;
        EnumC62995e enumC62995eState = state(c43866e0);
        String strM137818a = c43866e0.getAuthor();
        if (strM137818a == null) {
            strM137818a = "";
        }
        String strM137819b = c43866e0.getAuthorChannel();
        if (strM137819b == null) {
            strM137819b = "";
        }
        return new ConversationModel(strM137821d, strM137829l, strTitle, strBody, strImageUrl, enumC62998g, enumC62995eState, strM137818a, strM137819b, dateText(c43866e0), lastMessage(c43866e0), c43866e0.getSentDateTime(), topBar(c43866e0), clickAnalytics(c43866e0), impressionAnalytics(c43866e0));
    }

    private static final AbstractC62997f.b toConversationTopBarModel(CommunicationCenterConversationEntity c43921p0) {
        return new AbstractC62997f.b(propertyName(c43921p0), bookingDates(c43921p0), backNavigationIcon(c43921p0), badge(c43921p0), viewDetailsButton(c43921p0), viewDetailsDeeplink(c43921p0), false, 64, null);
    }

    @NotNull
    public static final List<ConversationModel> toConversationsList(@NotNull CommunicationCenterConversationsListQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        List<CommunicationCenterConversationsList.GenericConversation> listM137905e = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().m137905e();
        if (listM137905e == null) {
            return C41063f.m123527n();
        }
        List<CommunicationCenterConversationsList.GenericConversation> list = listM137905e;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toConversationsModel((CommunicationCenterConversationsList.GenericConversation) it.next()));
        }
        return arrayList;
    }

    private static final ConversationModel toConversationsModel(CommunicationCenterConversationsList.GenericConversation eVar) throws NotEnoughDataException {
        if (eVar.getCommunicationCenterConversationCard() != null) {
            CommunicationCenterConversationCard c43866e0M137917a = eVar.getCommunicationCenterConversationCard();
            Intrinsics.m123812g(c43866e0M137917a);
            return toConversationModel(c43866e0M137917a);
        }
        if (eVar.getCommunicationCenterTripCollaborationConversationCard() == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        CommunicationCenterTripCollaborationConversationCard c43889i3M137918b = eVar.getCommunicationCenterTripCollaborationConversationCard();
        Intrinsics.m123812g(c43889i3M137918b);
        return toConversationModel(c43889i3M137918b);
    }

    private static final AbstractC62997f toTopBarModel(CommunicationCenterConversationTrip communicationCenterConversationTrip) {
        return new AbstractC62997f.a(groupName(communicationCenterConversationTrip), participants(communicationCenterConversationTrip), backNavigationIcon(communicationCenterConversationTrip), C41063f.m123527n());
    }

    private static final AbstractC62997f topBar(CommunicationCenterConversationCard c43866e0) {
        CommunicationCenterConversationEntity c43921p0EntityDetail = entityDetail(c43866e0);
        if (c43921p0EntityDetail != null) {
            return toConversationTopBarModel(c43921p0EntityDetail);
        }
        return null;
    }

    private static final CommunicationCenterConversationTrip tripDetails(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterTripCollaborationConversationCard.TripDetail hVarM137940o = c43889i3.getTripDetail();
        if (hVarM137940o != null) {
            return hVarM137940o.getCommunicationCenterConversationTrip();
        }
        return null;
    }

    private static final SupplierViewDetailsModel viewDetailsButton(CommunicationCenterConversationEntity c43921p0) {
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Analytics analytics;
        CommunicationCenterButton communicationCenterButtonM138049a2;
        CommunicationCenterButton.Button button;
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h = c43921p0.getViewDetailButton();
        EgdsButton egdsButton = (hVarM138034h == null || (communicationCenterButtonM138049a2 = hVarM138034h.getCommunicationCenterButton()) == null || (button = communicationCenterButtonM138049a2.getButton()) == null) ? null : button.getEgdsButton();
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h2 = c43921p0.getViewDetailButton();
        ClientSideAnalytics clientSideAnalytics = (hVarM138034h2 == null || (communicationCenterButtonM138049a = hVarM138034h2.getCommunicationCenterButton()) == null || (action = communicationCenterButtonM138049a.getAction()) == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (analytics = communicationCenterUiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        String primary = egdsButton != null ? egdsButton.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        return new SupplierViewDetailsModel(primary, clientSideAnalytics != null ? new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null) : null);
    }

    private static final String viewDetailsDeeplink(CommunicationCenterConversationEntity c43921p0) {
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h = c43921p0.getViewDetailButton();
        String value = (hVarM138034h == null || (communicationCenterButtonM138049a = hVarM138034h.getCommunicationCenterButton()) == null || (action = communicationCenterButtonM138049a.getAction()) == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) ? null : resource.getValue();
        return value == null ? "" : value;
    }

    private static final String body(CommunicationCenterTripCollaborationConversationCard c43889i3) throws NotEnoughDataException {
        CommunicationCenterTripCollaborationConversationCard.Body aVar;
        EgdsStylizedText egdsStylizedTextM137941a;
        String text;
        List<CommunicationCenterTripCollaborationConversationCard.Body> listM137928c = c43889i3.m137928c();
        if (listM137928c == null || (aVar = (CommunicationCenterTripCollaborationConversationCard.Body) CollectionsKt.firstOrNull(listM137928c)) == null || (egdsStylizedTextM137941a = aVar.getEgdsStylizedText()) == null || (text = egdsStylizedTextM137941a.getText()) == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        return text;
    }

    private static final String dateText(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        EgdsStylizedText egdsStylizedTextM137951a;
        CommunicationCenterTripCollaborationConversationCard.TimeStamp fVarM137938m = c43889i3.getTimeStamp();
        String text = (fVarM137938m == null || (egdsStylizedTextM137951a = fVarM137938m.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM137951a.getText();
        return text == null ? "" : text;
    }

    private static final String imageUrl(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        Image imageM137947a;
        CommunicationCenterTripCollaborationConversationCard.Image dVarM137933h = c43889i3.getImage();
        String strM120543g = (dVarM137933h == null || (imageM137947a = dVarM137933h.getImage()) == null) ? null : imageM137947a.m120543g();
        return strM120543g == null ? "" : strM120543g;
    }

    private static final String lastMessage(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterTripCollaborationConversationCard.Body aVar;
        EgdsStylizedText egdsStylizedTextM137941a;
        List<CommunicationCenterTripCollaborationConversationCard.Body> listM137928c = c43889i3.m137928c();
        String text = (listM137928c == null || (aVar = (CommunicationCenterTripCollaborationConversationCard.Body) CollectionsKt.m123365x0(listM137928c, 1)) == null || (egdsStylizedTextM137941a = aVar.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM137941a.getText();
        return text == null ? "" : text;
    }

    private static final String title(CommunicationCenterTripCollaborationConversationCard c43889i3) throws NotEnoughDataException {
        EgdsStylizedText egdsStylizedTextM137953a;
        String text;
        CommunicationCenterTripCollaborationConversationCard.Title gVarM137939n = c43889i3.getTitle();
        if (gVarM137939n == null || (egdsStylizedTextM137953a = gVarM137939n.getEgdsStylizedText()) == null || (text = egdsStylizedTextM137953a.getText()) == null) {
            throw NotEnoughDataException.INSTANCE;
        }
        return text;
    }

    private static final AbstractC62997f topBar(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterConversationTrip communicationCenterConversationTripTripDetails = tripDetails(c43889i3);
        if (communicationCenterConversationTripTripDetails != null) {
            return toTopBarModel(communicationCenterConversationTripTripDetails);
        }
        return null;
    }

    private static final AnalyticsUiState clickAnalytics(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterTripCollaborationConversationCard.ClickAnalytic bVar;
        ClientSideAnalytics clientSideAnalyticsM137943a;
        List<CommunicationCenterTripCollaborationConversationCard.ClickAnalytic> listM137930e = c43889i3.m137930e();
        if (listM137930e == null || (bVar = (CommunicationCenterTripCollaborationConversationCard.ClickAnalytic) CollectionsKt.firstOrNull(listM137930e)) == null || (clientSideAnalyticsM137943a = bVar.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideAnalyticsM137943a, false, 2, (DefaultConstructorMarker) null);
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterTripCollaborationConversationCard.ImpressionAnalytic eVar;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM137949a;
        List<CommunicationCenterTripCollaborationConversationCard.ImpressionAnalytic> listM137934i = c43889i3.m137934i();
        if (listM137934i == null || (eVar = (CommunicationCenterTripCollaborationConversationCard.ImpressionAnalytic) CollectionsKt.firstOrNull(listM137934i)) == null || (clientSideImpressionEventAnalyticsM137949a = eVar.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalyticsM137949a, false, 2, (DefaultConstructorMarker) null);
    }

    private static final TopBarNavigationIconModel backNavigationIcon(CommunicationCenterConversationTrip communicationCenterConversationTrip) {
        Icon icon;
        CommunicationCenterConversationTrip.NavigationIcon navigationIcon = communicationCenterConversationTrip.getNavigationIcon();
        return new TopBarNavigationIconModel((navigationIcon == null || (icon = navigationIcon.getIcon()) == null) ? null : icon.getDescription());
    }

    private static final EnumC62995e state(CommunicationCenterTripCollaborationConversationCard c43889i3) {
        m20 m20VarM137937l = c43889i3.getState();
        int i14 = m20VarM137937l == null ? -1 : WhenMappings.$EnumSwitchMapping$0[m20VarM137937l.ordinal()];
        if (i14 == 1) {
            return EnumC62995e.f251326e;
        }
        if (i14 != 2) {
            return EnumC62995e.f251328g;
        }
        return EnumC62995e.f251327f;
    }

    private static final ConversationModel toConversationModel(CommunicationCenterTripCollaborationConversationCard c43889i3) throws NotEnoughDataException {
        String strM137929d = c43889i3.getCardId();
        String strM137935j = c43889i3.getParticipantId();
        if (strM137935j == null) {
            strM137935j = "";
        }
        String strTitle = title(c43889i3);
        String strBody = body(c43889i3);
        String strImageUrl = imageUrl(c43889i3);
        EnumC62998g enumC62998g = EnumC62998g.f251345e;
        String strM137926a = c43889i3.getAuthor();
        String str = strM137926a == null ? "" : strM137926a;
        String strM137927b = c43889i3.getAuthorChannel();
        return new ConversationModel(strM137929d, strM137935j, strTitle, strBody, strImageUrl, enumC62998g, state(c43889i3), str, strM137927b == null ? "" : strM137927b, dateText(c43889i3), lastMessage(c43889i3), c43889i3.getSentDateTime(), topBar(c43889i3), clickAnalytics(c43889i3), impressionAnalytics(c43889i3));
    }

    public static final ConversationModel toConversationModel(@NotNull CommunicationCenterConversationByIdQuery.Data data, boolean z14) {
        CommunicationCenterTripCollaborationConversationCard communicationCenterTripCollaborationConversationCard;
        CommunicationCenterConversationCard communicationCenterConversationCard;
        CommunicationCenterConversationCard communicationCenterConversationCard2;
        Intrinsics.checkNotNullParameter(data, "<this>");
        CommunicationCenterConversationByIdQuery.Conversation conversation = data.getCommunicationCenter().getCommunicationCenterConversationById().getConversation();
        ConversationModel conversationModel = (conversation == null || (communicationCenterConversationCard2 = conversation.getCommunicationCenterConversationCard()) == null) ? null : toConversationModel(communicationCenterConversationCard2);
        CommunicationCenterConversationByIdQuery.GenericConversation genericConversation = data.getCommunicationCenter().getCommunicationCenterConversationById().getGenericConversation();
        ConversationModel conversationModel2 = (genericConversation == null || (communicationCenterConversationCard = genericConversation.getCommunicationCenterConversationCard()) == null) ? null : toConversationModel(communicationCenterConversationCard);
        ConversationModel conversationModel3 = (genericConversation == null || (communicationCenterTripCollaborationConversationCard = genericConversation.getCommunicationCenterTripCollaborationConversationCard()) == null) ? null : toConversationModel(communicationCenterTripCollaborationConversationCard);
        if (z14) {
            if (conversationModel2 != null) {
                return conversationModel2;
            }
            if (conversationModel3 != null) {
                return conversationModel3;
            }
            if (conversationModel == null) {
                return null;
            }
        }
        return conversationModel;
    }
}

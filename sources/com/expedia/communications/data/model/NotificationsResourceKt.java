package com.expedia.communications.data.model;

import as1.AnalyticsUiState;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg1.CommunicationCenterQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.CommunicationCenterNotificationCard;
import lg1.CommunicationCenterNotificationUserAction;
import lg1.CommunicationCenterNotifications;
import md0.f30;
import md0.i30;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63013v;
import qs1.AbstractC63015x;
import qs1.EnumC63016y;
import qs1.NotificationMenuItemModel;
import qs1.NotificationMenuModel;

/* compiled from: NotificationsResource.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\u0002*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\b*\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0011\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0011\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\fH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u000f*\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\u00020$*\u00020\u001bH\u0001¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\u001bH\u0002¢\u0006\u0004\b\u0016\u0010#\u001a\u0015\u0010'\u001a\u0004\u0018\u00010\u001f*\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010)\u001a\u0004\u0018\u00010\u001f*\u00020\fH\u0002¢\u0006\u0004\b)\u0010!\u001a\u0015\u0010'\u001a\u0004\u0018\u00010\u001f*\u00020\fH\u0002¢\u0006\u0004\b'\u0010!¨\u0006*"}, m122960d2 = {"Ljg1/e$d;", "", "Lqs1/x;", "toNotificationsList", "(Ljg1/e$d;)Ljava/util/List;", "", "hasError", "(Ljg1/e$d;)Z", "Lqs1/y;", "Lmd0/f30;", "toCommunicationCenterNotificationState", "(Lqs1/y;)Lmd0/f30;", "Llg1/c2;", "toNotificationModel", "(Llg1/c2;)Lqs1/x;", "", "title", "(Llg1/c2;)Ljava/lang/String;", "body", "dateText", "stateModel", "(Llg1/c2;)Lqs1/y;", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lqs1/w;", "menuModel", "(Llg1/c2;)Lqs1/w;", "deeplink", "Llg1/c2$j;", "Lqs1/u;", "toNotificationMenuItemModel", "(Llg1/c2$j;)Lqs1/u;", "Las1/c;", "menuModelClickAnalytics", "(Llg1/c2;)Las1/c;", TextNodeElement.JSON_PROPERTY_TEXT, "(Llg1/c2$j;)Ljava/lang/String;", "Lqs1/v;", "type", "(Llg1/c2$j;)Lqs1/v;", "clickAnalytics", "(Llg1/c2$j;)Las1/c;", "impressionAnalytics", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NotificationsResourceKt {

    /* compiled from: NotificationsResource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[EnumC63016y.values().length];
            try {
                iArr[EnumC63016y.f251421d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63016y.f251423f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC63016y.f251422e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC63016y.f251424g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[f30.values().length];
            try {
                iArr2[f30.f190817g.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[f30.f190818h.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[f30.f190820j.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[i30.values().length];
            try {
                iArr3[i30.f192702g.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[i30.f192703h.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[i30.f192704i.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[i30.f192705j.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private static final String body(CommunicationCenterNotificationCard c43858c2) {
        CommunicationCenterNotificationCard.Body bVar;
        EgdsStylizedText c29399c9M137786a;
        List<CommunicationCenterNotificationCard.Body> listM137772b = c43858c2.m137772b();
        String strM87434d = (listM137772b == null || (bVar = (CommunicationCenterNotificationCard.Body) CollectionsKt.firstOrNull(listM137772b)) == null || (c29399c9M137786a = bVar.getEgdsStylizedText()) == null) ? null : c29399c9M137786a.getText();
        return strM87434d == null ? "" : strM87434d;
    }

    private static final AnalyticsUiState clickAnalytics(CommunicationCenterNotificationCard.UserAction jVar) {
        CommunicationCenterNotificationUserAction.RevealAction bVar;
        ClientSideAnalytics c40191lM138120a;
        List<CommunicationCenterNotificationUserAction.RevealAction> listM138114b = jVar.getCommunicationCenterNotificationUserAction().m138114b();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (listM138114b == null || (bVar = (CommunicationCenterNotificationUserAction.RevealAction) CollectionsKt.firstOrNull(listM138114b)) == null || (c40191lM138120a = bVar.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(c40191lM138120a, false, 2, defaultConstructorMarker);
    }

    private static final String dateText(CommunicationCenterNotificationCard c43858c2) {
        EgdsStylizedText c29399c9M137798a;
        CommunicationCenterNotificationCard.TimeStamp hVarM137780j = c43858c2.getTimeStamp();
        String strM87434d = (hVarM137780j == null || (c29399c9M137798a = hVarM137780j.getEgdsStylizedText()) == null) ? null : c29399c9M137798a.getText();
        return strM87434d == null ? "" : strM87434d;
    }

    private static final String deeplink(CommunicationCenterNotificationCard c43858c2) {
        CommunicationCenterNotificationCard.Link eVar;
        EgdsStandardLink c29679x7M137792a;
        EgdsStandardLink.LinkAction aVarM88455e;
        UiLinkAction c40237s3M88459a;
        UiLinkAction.Resource bVarM120899c;
        Uri c40220p4M120903a;
        HttpURI c40261x1M120854b;
        List<CommunicationCenterNotificationCard.Link> listM137776f = c43858c2.m137776f();
        String strM120971b = (listM137776f == null || (eVar = (CommunicationCenterNotificationCard.Link) CollectionsKt.firstOrNull(listM137776f)) == null || (c29679x7M137792a = eVar.getEgdsStandardLink()) == null || (aVarM88455e = c29679x7M137792a.getLinkAction()) == null || (c40237s3M88459a = aVarM88455e.getUiLinkAction()) == null || (bVarM120899c = c40237s3M88459a.getResource()) == null || (c40220p4M120903a = bVarM120899c.getUri()) == null || (c40261x1M120854b = c40220p4M120903a.getHttpURI()) == null) ? null : c40261x1M120854b.getValue();
        return strM120971b == null ? "" : strM120971b;
    }

    public static final boolean hasError(@NotNull CommunicationCenterQuery.Data dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        CommunicationCenterNotifications.Banner bVarM138203b = dVar.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().getBanner();
        return (bVarM138203b != null ? bVarM138203b.getBanner() : null) != null;
    }

    private static final String iconId(CommunicationCenterNotificationCard c43858c2) {
        return c43858c2.getIcon().getIcon().getId();
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterNotificationCard c43858c2) {
        CommunicationCenterNotificationCard.ImpressionAnalytic dVar;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM137790a;
        List<CommunicationCenterNotificationCard.ImpressionAnalytic> listM137775e = c43858c2.m137775e();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (listM137775e == null || (dVar = (CommunicationCenterNotificationCard.ImpressionAnalytic) CollectionsKt.firstOrNull(listM137775e)) == null || (clientSideImpressionEventAnalyticsM137790a = dVar.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(clientSideImpressionEventAnalyticsM137790a, false, 2, defaultConstructorMarker);
    }

    private static final NotificationMenuModel menuModel(CommunicationCenterNotificationCard c43858c2) {
        List<CommunicationCenterNotificationCard.UserAction> listM137783m = c43858c2.m137783m();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM137783m, 10));
        Iterator<T> it = listM137783m.iterator();
        while (it.hasNext()) {
            arrayList.add(toNotificationMenuItemModel((CommunicationCenterNotificationCard.UserAction) it.next()));
        }
        return new NotificationMenuModel(arrayList, menuModelClickAnalytics(c43858c2), null, 4, null);
    }

    private static final AnalyticsUiState menuModelClickAnalytics(CommunicationCenterNotificationCard c43858c2) {
        ClientSideAnalytics c40191lM137796a;
        List<CommunicationCenterNotificationCard.RevealAction> listM137778h = c43858c2.m137778h();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (listM137778h != null) {
            boolean z14 = false;
            CommunicationCenterNotificationCard.RevealAction gVar = (CommunicationCenterNotificationCard.RevealAction) CollectionsKt.m123365x0(listM137778h, 0);
            if (gVar != null && (c40191lM137796a = gVar.getClientSideAnalytics()) != null) {
                return new AnalyticsUiState(c40191lM137796a, z14, 2, defaultConstructorMarker);
            }
        }
        return null;
    }

    private static final EnumC63016y stateModel(CommunicationCenterNotificationCard c43858c2) {
        int i14 = WhenMappings.$EnumSwitchMapping$1[c43858c2.getState().ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC63016y.f251424g : EnumC63016y.f251422e : EnumC63016y.f251423f : EnumC63016y.f251421d;
    }

    private static final String text(CommunicationCenterNotificationCard.UserAction jVar) {
        return jVar.getCommunicationCenterNotificationUserAction().getText().getEgdsStylizedText().getText();
    }

    private static final String title(CommunicationCenterNotificationCard c43858c2) {
        return c43858c2.getTitle().getEgdsStylizedText().getText();
    }

    @NotNull
    public static final f30 toCommunicationCenterNotificationState(@NotNull EnumC63016y enumC63016y) {
        Intrinsics.checkNotNullParameter(enumC63016y, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[enumC63016y.ordinal()];
        if (i14 == 1) {
            return f30.f190817g;
        }
        if (i14 == 2) {
            return f30.f190818h;
        }
        if (i14 == 3) {
            return f30.f190820j;
        }
        if (i14 == 4) {
            return f30.f190819i;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final NotificationMenuItemModel toNotificationMenuItemModel(CommunicationCenterNotificationCard.UserAction jVar) {
        return new NotificationMenuItemModel(text(jVar), type(jVar), null, clickAnalytics(jVar), 4, null);
    }

    private static final AbstractC63015x toNotificationModel(CommunicationCenterNotificationCard c43858c2) {
        return new AbstractC63015x.b(c43858c2.getCardId(), title(c43858c2), body(c43858c2), dateText(c43858c2), iconId(c43858c2), stateModel(c43858c2), menuModel(c43858c2), deeplink(c43858c2), impressionAnalytics(c43858c2), clickAnalytics(c43858c2));
    }

    @NotNull
    public static final List<AbstractC63015x> toNotificationsList(@NotNull CommunicationCenterQuery.Data dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        List<CommunicationCenterNotifications.Notification> listM138208g = dVar.getCommunicationCenter().getCommunicationCenterNotifications().getCommunicationCenterNotifications().m138208g();
        if (listM138208g == null) {
            return C41063f.m123527n();
        }
        List<CommunicationCenterNotifications.Notification> list = listM138208g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toNotificationModel(((CommunicationCenterNotifications.Notification) it.next()).getCommunicationCenterNotificationCard()));
        }
        return arrayList;
    }

    @NotNull
    public static final AbstractC63013v type(@NotNull CommunicationCenterNotificationCard.UserAction jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$2[jVar.getCommunicationCenterNotificationUserAction().getType().ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? AbstractC63013v.d.f251406b : new AbstractC63013v.e(iconId(jVar)) : new AbstractC63013v.c(iconId(jVar)) : new AbstractC63013v.b(iconId(jVar)) : new AbstractC63013v.a(iconId(jVar));
    }

    private static final String iconId(CommunicationCenterNotificationCard.UserAction jVar) {
        Icon iconM138118a;
        CommunicationCenterNotificationUserAction.Icon aVarM138113a = jVar.getCommunicationCenterNotificationUserAction().getIcon();
        String id4 = (aVarM138113a == null || (iconM138118a = aVarM138113a.getIcon()) == null) ? null : iconM138118a.getId();
        return id4 == null ? "" : id4;
    }

    private static final AnalyticsUiState clickAnalytics(CommunicationCenterNotificationCard c43858c2) {
        CommunicationCenterNotificationCard.Link eVar;
        EgdsStandardLink c29679x7M137792a;
        EgdsStandardLink.LinkAction aVarM88455e;
        UiLinkAction c40237s3M88459a;
        UiLinkAction.Analytics aVarM120898b;
        ClientSideAnalytics c40191lM120901a;
        List<CommunicationCenterNotificationCard.Link> listM137776f = c43858c2.m137776f();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (listM137776f == null || (eVar = (CommunicationCenterNotificationCard.Link) CollectionsKt.firstOrNull(listM137776f)) == null || (c29679x7M137792a = eVar.getEgdsStandardLink()) == null || (aVarM88455e = c29679x7M137792a.getLinkAction()) == null || (c40237s3M88459a = aVarM88455e.getUiLinkAction()) == null || (aVarM120898b = c40237s3M88459a.getAnalytics()) == null || (c40191lM120901a = aVarM120898b.getClientSideAnalytics()) == null) {
            return null;
        }
        return new AnalyticsUiState(c40191lM120901a, false, 2, defaultConstructorMarker);
    }
}

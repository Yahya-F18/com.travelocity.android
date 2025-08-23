package vr1;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsButton;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import ge.EgdsText;
import java.util.List;
import jg1.CommunicationCenterQuery;
import ke.Image;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.ActionCards;
import lg1.Banner;
import lg1.CommunicationCenterBookingConfirmationNotificationCard;
import lg1.CommunicationCenterNotificationCard;
import lg1.CommunicationCenterNotifications;
import lg1.EmptyState;
import ma.InterfaceC46486m0;
import md0.f30;
import md0.i30;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63013v;
import qs1.AbstractC63015x;
import qs1.BookingConfirmationModel;
import qs1.EnumC63016y;
import qs1.NotificationMenuModel;
import re.CommunicationCenterButton;
import re.CommunicationCenterUiLinkAction;

/* compiled from: CommunicationCenterExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0015\u001a\u0004\u0018\u00010\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u000b*\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a%\u0010'\u001a\u00020&*\b\u0012\u0004\u0012\u00020#0\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u00020)*\u00020\u0001H\u0000¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010,\u001a\u0004\u0018\u00010\u000b*\u00020)H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010.\u001a\u00020\u000b*\u00020)H\u0000¢\u0006\u0004\b.\u0010-\u001a\u0013\u0010/\u001a\u00020\u000b*\u00020)H\u0000¢\u0006\u0004\b/\u0010-\u001a\u0013\u00100\u001a\u00020\u000b*\u00020)H\u0000¢\u0006\u0004\b0\u0010-\u001a\u0013\u00101\u001a\u00020\u000b*\u00020)H\u0000¢\u0006\u0004\b1\u0010-\u001a\u0013\u00103\u001a\u00020$*\u000202H\u0000¢\u0006\u0004\b3\u00104\u001a\u001b\u00108\u001a\u000207*\u0002052\u0006\u00106\u001a\u00020\u000bH\u0000¢\u0006\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Ljg1/e$d;", "Llg1/x2;", "l", "(Ljg1/e$d;)Llg1/x2;", "Llg1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljg1/e$d;)Llg1/h;", "Llg1/a;", "m", "(Ljg1/e$d;)Llg1/a;", "Llg1/a$b;", "", "p", "(Llg1/a$b;)Ljava/lang/String;", "", "Llg1/a$a;", "n", "(Ljava/util/List;)Ljava/lang/String;", "Llg1/a$e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "o", "(Ljava/util/List;I)Ljava/lang/String;", "Llg1/a$c;", PhoneLaunchActivity.TAG, "(Llg1/a$c;)Ljava/lang/String;", "Llg1/x2$g;", "Llg1/c2;", "j", "(Llg1/x2$g;)Llg1/c2;", "Llg1/x2$d;", "Lma/m0;", "k", "(Llg1/x2$d;)Lma/m0;", "Ln0/i1;", "Lqs1/x;", "Lqs1/y;", "state", "", "h", "(Ln0/i1;Lqs1/y;)V", "Llg1/s3;", "d", "(Llg1/x2;)Llg1/s3;", "g", "(Llg1/s3;)Ljava/lang/String;", "q", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lmd0/f30;", "s", "(Lmd0/f30;)Lqs1/y;", "Lmd0/i30;", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lqs1/v;", "r", "(Lmd0/i30;Ljava/lang/String;)Lqs1/v;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vr1.c */
/* loaded from: classes18.dex */
public final class C78266c {

    /* compiled from: CommunicationCenterExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vr1.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f320598a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f320599b;

        static {
            int[] iArr = new int[f30.values().length];
            try {
                iArr[f30.f190818h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f30.f190820j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f30.f190817g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f320598a = iArr;
            int[] iArr2 = new int[i30.values().length];
            try {
                iArr2[i30.f192702g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[i30.f192703h.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[i30.f192704i.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[i30.f192705j.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f320599b = iArr2;
        }
    }

    /* renamed from: a */
    public static final Banner m245836a(CommunicationCenterQuery.Data data) {
        CommunicationCenterNotifications c43963x2M245847l;
        CommunicationCenterNotifications.Banner bVarM138203b;
        if (data == null || (c43963x2M245847l = m245847l(data)) == null || (bVarM138203b = c43963x2M245847l.getBanner()) == null) {
            return null;
        }
        return bVarM138203b.getBanner();
    }

    @NotNull
    /* renamed from: b */
    public static final String m245837b(@NotNull EmptyState emptyState) {
        EgdsText egdsText;
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        EmptyState.Body body = (EmptyState.Body) CollectionsKt.firstOrNull(emptyState.m138137b());
        String text = (body == null || (egdsText = body.getEgdsText()) == null) ? null : egdsText.getText();
        return text == null ? "" : text;
    }

    @NotNull
    /* renamed from: c */
    public static final String m245838c(@NotNull EmptyState emptyState) {
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Button button;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        List<EmptyState.Action> listM138136a = emptyState.m138136a();
        String primary = (listM138136a == null || (action = (EmptyState.Action) CollectionsKt.firstOrNull(listM138136a)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (button = communicationCenterButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        return primary == null ? "" : primary;
    }

    @NotNull
    /* renamed from: d */
    public static final EmptyState m245839d(@NotNull CommunicationCenterNotifications c43963x2) {
        Intrinsics.checkNotNullParameter(c43963x2, "<this>");
        return c43963x2.getEmptyState().getEmptyState();
    }

    @NotNull
    /* renamed from: e */
    public static final String m245840e(@NotNull EmptyState emptyState) {
        EmptyState.Action action;
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Action action2;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource bVarM202510c;
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        List<EmptyState.Action> listM138136a = emptyState.m138136a();
        String strM202514a = (listM138136a == null || (action = (EmptyState.Action) CollectionsKt.firstOrNull(listM138136a)) == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (action2 = communicationCenterButton.getAction()) == null || (communicationCenterUiLinkAction = action2.getCommunicationCenterUiLinkAction()) == null || (bVarM202510c = communicationCenterUiLinkAction.getResource()) == null) ? null : bVarM202510c.getValue();
        return strM202514a == null ? "" : strM202514a;
    }

    @NotNull
    /* renamed from: f */
    public static final String m245841f(@NotNull ActionCards.Image cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.getImage().m120543g();
    }

    /* renamed from: g */
    public static final String m245842g(@NotNull EmptyState emptyState) {
        Image image;
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        EmptyState.Image image2 = emptyState.getImage();
        if (image2 == null || (image = image2.getImage()) == null) {
            return null;
        }
        return image.m120543g();
    }

    /* renamed from: h */
    public static final void m245843h(@NotNull InterfaceC53449i1<AbstractC63015x> interfaceC53449i1, EnumC63016y enumC63016y) {
        AbstractC63015x bVar;
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<this>");
        if (enumC63016y == null) {
            enumC63016y = interfaceC53449i1.getValue().getState().m196154b();
        }
        EnumC63016y enumC63016y2 = enumC63016y;
        AbstractC63015x value = interfaceC53449i1.getValue();
        if (value instanceof AbstractC63015x.a) {
            String cardId = value.getCardId();
            String title = value.getTitle();
            String body = value.getBody();
            String dateText = value.getDateText();
            String iconId = value.getIconId();
            String deeplink = value.getDeeplink();
            NotificationMenuModel menu = value.getMenu();
            BookingConfirmationModel bookingConfirmation = ((AbstractC63015x.a) value).getBookingConfirmation();
            bVar = new AbstractC63015x.a(cardId, title, body, dateText, iconId, enumC63016y2, menu, deeplink, value.getImpressionAnalytics(), value.getClickAnalytic(), bookingConfirmation);
        } else {
            if (!(value instanceof AbstractC63015x.b)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = new AbstractC63015x.b(value.getCardId(), value.getTitle(), value.getBody(), value.getDateText(), value.getIconId(), enumC63016y2, value.getMenu(), value.getDeeplink(), value.getImpressionAnalytics(), value.getClickAnalytic());
        }
        interfaceC53449i1.setValue(bVar);
    }

    /* renamed from: i */
    public static /* synthetic */ void m245844i(InterfaceC53449i1 interfaceC53449i1, EnumC63016y enumC63016y, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC63016y = null;
        }
        m245843h(interfaceC53449i1, enumC63016y);
    }

    @NotNull
    /* renamed from: j */
    public static final CommunicationCenterNotificationCard m245845j(@NotNull CommunicationCenterNotifications.Notification gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return gVar.getCommunicationCenterNotificationCard();
    }

    /* renamed from: k */
    public static final InterfaceC46486m0 m245846k(@NotNull CommunicationCenterNotifications.GenericNotification dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        CommunicationCenterNotificationCard c43858c2M138219b = dVar.getCommunicationCenterNotificationCard();
        if (c43858c2M138219b != null) {
            return c43858c2M138219b;
        }
        CommunicationCenterBookingConfirmationNotificationCard c43925qM138218a = dVar.getCommunicationCenterBookingConfirmationNotificationCard();
        if (c43925qM138218a != null) {
            return c43925qM138218a;
        }
        return null;
    }

    /* renamed from: l */
    public static final CommunicationCenterNotifications m245847l(CommunicationCenterQuery.Data data) {
        CommunicationCenterQuery.CommunicationCenter communicationCenter;
        CommunicationCenterQuery.CommunicationCenterNotifications communicationCenterNotifications;
        if (data == null || (communicationCenter = data.getCommunicationCenter()) == null || (communicationCenterNotifications = communicationCenter.getCommunicationCenterNotifications()) == null) {
            return null;
        }
        return communicationCenterNotifications.getCommunicationCenterNotifications();
    }

    /* renamed from: m */
    public static final ActionCards m245848m(CommunicationCenterQuery.Data data) {
        CommunicationCenterNotifications c43963x2M245847l;
        List<CommunicationCenterNotifications.ActionCard> listM138202a = (data == null || (c43963x2M245847l = m245847l(data)) == null) ? null : c43963x2M245847l.m138202a();
        if (listM138202a == null || !(!listM138202a.isEmpty())) {
            return null;
        }
        return ((CommunicationCenterNotifications.ActionCard) CollectionsKt.m123304G0(listM138202a)).getActionCards();
    }

    /* renamed from: n */
    public static final String m245849n(@NotNull List<ActionCards.Body> list) {
        ActionCards.Body aVar;
        EgdsStylizedText egdsStylizedTextM137737a;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty() || (aVar = (ActionCards.Body) CollectionsKt.m123361v0(list)) == null || (egdsStylizedTextM137737a = aVar.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137737a.getText();
    }

    /* renamed from: o */
    public static final String m245850o(@NotNull List<ActionCards.Link> list, int i14) {
        EgdsStandardLink egdsStandardLinkM137745a;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ActionCards.Link eVar = (ActionCards.Link) CollectionsKt.m123365x0(list, i14);
        if (eVar == null || (egdsStandardLinkM137745a = eVar.getEgdsStandardLink()) == null) {
            return null;
        }
        return egdsStandardLinkM137745a.getText();
    }

    @NotNull
    /* renamed from: p */
    public static final String m245851p(@NotNull ActionCards.Heading bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return bVar.getEgdsStylizedText().getText();
    }

    @NotNull
    /* renamed from: q */
    public static final String m245852q(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "<this>");
        return emptyState.getTitle().getEgdsStylizedText().getText();
    }

    @NotNull
    /* renamed from: r */
    public static final AbstractC63013v m245853r(@NotNull i30 i30Var, @NotNull String iconId) {
        Intrinsics.checkNotNullParameter(i30Var, "<this>");
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        int i14 = a.f320599b[i30Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? AbstractC63013v.d.f251406b : new AbstractC63013v.e(iconId) : new AbstractC63013v.c(iconId) : new AbstractC63013v.b(iconId) : new AbstractC63013v.a(iconId);
    }

    @NotNull
    /* renamed from: s */
    public static final EnumC63016y m245854s(@NotNull f30 f30Var) {
        Intrinsics.checkNotNullParameter(f30Var, "<this>");
        int i14 = a.f320598a[f30Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC63016y.f251424g : EnumC63016y.f251421d : EnumC63016y.f251422e : EnumC63016y.f251423f;
    }
}

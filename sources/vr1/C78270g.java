package vr1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ds1.EnumC23086n;
import ge.EgdsButton;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jg1.CommunicationCenterConversationsListQuery;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg1.Banner;
import lg1.CommunicationCenterConversationCard;
import lg1.CommunicationCenterConversationEntity;
import lg1.CommunicationCenterConversationTrip;
import lg1.CommunicationCenterConversationsList;
import lg1.CommunicationCenterIcon;
import lg1.CommunicationCenterTripCollaborationConversationCard;
import lg1.EmptyState;
import md0.m20;
import md0.z20;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterMessagesQuery;
import qs1.AbstractC62997f;
import qs1.EnumC62992c0;
import qs1.GroupChatActionIconModel;
import qs1.InterfaceC63011t;
import qs1.SupplierBadgeModel;
import qs1.SupplierViewDetailsModel;
import qs1.TopBarNavigationIconModel;
import re.CommunicationCenterButton;
import re.CommunicationCenterUiLinkAction;
import uz2.AbstractC76863d;

/* compiled from: MessagesExtension.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u000e*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u0017*\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010(\u001a\u0004\u0018\u00010'*\u00020\u001fH\u0000¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010+\u001a\u0004\u0018\u00010**\u00020#H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u000b*\u00020*H\u0000¢\u0006\u0004\b.\u0010/\u001a\u0015\u00100\u001a\u0004\u0018\u00010\u0017*\u00020'H\u0000¢\u0006\u0004\b0\u00101\u001a\u0015\u00102\u001a\u0004\u0018\u00010\u0017*\u00020'H\u0000¢\u0006\u0004\b2\u00101\u001a\u0013\u00104\u001a\u000203*\u00020'H\u0000¢\u0006\u0004\b4\u00105\u001a\u0013\u00107\u001a\u000206*\u00020'H\u0000¢\u0006\u0004\b7\u00108\u001a\u0015\u00109\u001a\u0004\u0018\u00010\u0017*\u00020'H\u0000¢\u0006\u0004\b9\u00101\u001a\u0015\u0010:\u001a\u0004\u0018\u00010\u0017*\u00020'H\u0000¢\u0006\u0004\b:\u00101\u001a\u0013\u0010<\u001a\u00020;*\u00020'H\u0000¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010?\u001a\u00020>*\u00020'H\u0000¢\u0006\u0004\b?\u0010@\u001a\u0015\u0010A\u001a\u0004\u0018\u00010\u0017*\u00020'H\u0000¢\u0006\u0004\bA\u00101\u001a\u0015\u0010B\u001a\u0004\u0018\u00010\u0017*\u00020\u001fH\u0000¢\u0006\u0004\bB\u0010C\u001a\u0015\u0010D\u001a\u0004\u0018\u00010\u0017*\u00020#H\u0000¢\u0006\u0004\bD\u0010E\u001a\u0015\u0010F\u001a\u0004\u0018\u00010\u0017*\u00020#H\u0000¢\u0006\u0004\bF\u0010E\u001a\u001f\u0010I\u001a\u0004\u0018\u00010\u0017*\u00020\u001f2\b\b\u0002\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\bI\u0010J\u001a\u001f\u0010K\u001a\u0004\u0018\u00010\u0017*\u00020#2\b\b\u0002\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\bK\u0010L\u001a\u0015\u0010M\u001a\u0004\u0018\u00010\u0017*\u00020\u001fH\u0000¢\u0006\u0004\bM\u0010C\u001a\u0013\u0010N\u001a\u00020\u0017*\u00020#H\u0000¢\u0006\u0004\bN\u0010E\u001a\u0015\u0010P\u001a\u0004\u0018\u00010O*\u00020\u001fH\u0000¢\u0006\u0004\bP\u0010Q\u001a\u0015\u0010R\u001a\u0004\u0018\u00010O*\u00020#H\u0000¢\u0006\u0004\bR\u0010S\u001a\u0015\u0010T\u001a\u0004\u0018\u00010\u0017*\u00020\u001fH\u0000¢\u0006\u0004\bT\u0010C\u001a\u0015\u0010U\u001a\u0004\u0018\u00010\u0017*\u00020#H\u0000¢\u0006\u0004\bU\u0010E\u001a\u001f\u0010W\u001a\u0004\u0018\u00010V*\u00020\u001f2\b\b\u0002\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\bW\u0010X\u001a\u001f\u0010Y\u001a\u0004\u0018\u00010V*\u00020#2\b\b\u0002\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\bY\u0010Z\u001a\u001f\u0010[\u001a\u0004\u0018\u00010\u000f*\u00020\u001f2\b\b\u0002\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\b[\u0010\\\u001a\u001f\u0010]\u001a\u0004\u0018\u00010\u000f*\u00020#2\b\b\u0002\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\b]\u0010^\u001a\u0015\u0010`\u001a\u0004\u0018\u00010\u001c*\u00020_H\u0000¢\u0006\u0004\b`\u0010a\u001a\u0015\u0010b\u001a\u0004\u0018\u00010\u0017*\u00020\u001fH\u0000¢\u0006\u0004\bb\u0010C\u001a\u0015\u0010d\u001a\u0004\u0018\u00010\u0014*\u00020cH\u0000¢\u0006\u0004\bd\u0010e¨\u0006f"}, m122960d2 = {"Lwb/j$b;", "", "B", "(Lwb/j$b;Landroidx/compose/runtime/a;I)Z", "C", "(Lwb/j$b;)Lwb/j$b;", "Lwb/j$f;", "Lge/c9;", "u", "(Lwb/j$f;)Lge/c9;", "Luz2/d;", "", "t", "(Luz2/d;)Ljava/util/List;", "Lwb/j$d;", "Lke/n;", "D", "(Lwb/j$d;)Lke/n;", "E", "(Luz2/d;)Lwb/j$d;", "Llg1/h;", "h", "(Luz2/d;)Llg1/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llg1/h;)Ljava/lang/String;", "O", "(Ljava/lang/String;)Ljava/lang/String;", "Llg1/s3;", "q", "(Luz2/d;)Llg1/s3;", "Llg1/e0;", "Lqs1/f$b;", "s", "(Llg1/e0;)Lqs1/f$b;", "Llg1/i3;", "Lqs1/f$a;", "R", "(Llg1/i3;)Lqs1/f$a;", "Llg1/p0;", "r", "(Llg1/e0;)Llg1/p0;", "Llg1/z0;", "Q", "(Llg1/i3;)Llg1/z0;", "Lqs1/s;", "b", "(Llg1/z0;)Ljava/util/List;", "F", "(Llg1/p0;)Ljava/lang/String;", "P", "Lqs1/e0;", "G", "(Llg1/p0;)Lqs1/e0;", "Lqs1/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llg1/p0;)Lqs1/b0;", PhoneLaunchActivity.TAG, "d", "Lqs1/c0;", "e", "(Llg1/p0;)Lqs1/c0;", "Lqs1/d0;", "T", "(Llg1/p0;)Lqs1/d0;", "U", "M", "(Llg1/e0;)Ljava/lang/String;", "N", "(Llg1/i3;)Ljava/lang/String;", "H", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "i", "(Llg1/e0;I)Ljava/lang/String;", "j", "(Llg1/i3;I)Ljava/lang/String;", "w", Defaults.ABLY_VERSION_PARAM, "Lds1/n;", "I", "(Llg1/e0;)Lds1/n;", "J", "(Llg1/i3;)Lds1/n;", "K", "L", "Lke/l;", "l", "(Llg1/e0;I)Lke/l;", "m", "(Llg1/i3;I)Lke/l;", "x", "(Llg1/e0;I)Lke/n;", "y", "(Llg1/i3;I)Lke/n;", "Ljg1/b$b;", "p", "(Ljg1/b$b;)Llg1/s3;", "S", "Ljg1/b$d;", "g", "(Ljg1/b$d;)Llg1/h;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vr1.g */
/* loaded from: classes18.dex */
public final class C78270g {

    /* compiled from: MessagesExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vr1.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f320604a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f320605b;

        static {
            int[] iArr = new int[z20.values().length];
            try {
                iArr[z20.f207376g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f320604a = iArr;
            int[] iArr2 = new int[m20.values().length];
            try {
                iArr2[m20.f195431g.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[m20.f195433i.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            f320605b = iArr2;
        }
    }

    /* renamed from: A */
    public static /* synthetic */ ClientSideImpressionEventAnalytics m245867A(CommunicationCenterTripCollaborationConversationCard c43889i3, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m245912y(c43889i3, i14);
    }

    /* renamed from: B */
    public static final boolean m245868B(@NotNull CommunicationCenterMessagesQuery.Card card, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        interfaceC3048a.mo12271u(-285408007);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-285408007, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.graphhelper.isRead (MessagesExtension.kt:32)");
        }
        boolean z14 = a.f320604a[card.getState().ordinal()] == 1;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @NotNull
    /* renamed from: C */
    public static final CommunicationCenterMessagesQuery.Card m245869C(@NotNull CommunicationCenterMessagesQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getState() == z20.f207377h ? CommunicationCenterMessagesQuery.Card.m248627b(card, null, null, null, null, null, z20.f207376g, null, null, 223, null) : card;
    }

    /* renamed from: D */
    public static final ClientSideImpressionEventAnalytics m245870D(@NotNull CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews communicationCenterMessagePreviews) {
        Intrinsics.checkNotNullParameter(communicationCenterMessagePreviews, "<this>");
        CommunicationCenterMessagesQuery.ImpressionAnalytics impressionAnalytics = communicationCenterMessagePreviews.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    /* renamed from: E */
    public static final CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews m245871E(@NotNull AbstractC76863d<CommunicationCenterMessagesQuery.Data> abstractC76863d) {
        CommunicationCenterMessagesQuery.CommunicationCenter communicationCenter;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        CommunicationCenterMessagesQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null) {
            return null;
        }
        return communicationCenter.getCommunicationCenterMessagePreviews();
    }

    /* renamed from: F */
    public static final String m245872F(@NotNull CommunicationCenterConversationEntity c43921p0) {
        EgdsStylizedText egdsStylizedTextM138039a;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.EntityName cVarM138029c = c43921p0.getEntityName();
        if (cVarM138029c == null || (egdsStylizedTextM138039a = cVarM138029c.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM138039a.getText();
    }

    @NotNull
    /* renamed from: G */
    public static final TopBarNavigationIconModel m245873G(@NotNull CommunicationCenterConversationEntity c43921p0) {
        Icon iconM138043a;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.NavigationIcon eVarM138031e = c43921p0.getNavigationIcon();
        return new TopBarNavigationIconModel((eVarM138031e == null || (iconM138043a = eVarM138031e.getIcon()) == null) ? null : iconM138043a.getDescription());
    }

    /* renamed from: H */
    public static final String m245874H(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterConversationTrip.ParticipantsName participantsName;
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        CommunicationCenterConversationTrip communicationCenterConversationTripM245883Q = m245883Q(c43889i3);
        if (communicationCenterConversationTripM245883Q == null || (participantsName = communicationCenterConversationTripM245883Q.getParticipantsName()) == null || (egdsStylizedText = participantsName.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedText.getText();
    }

    /* renamed from: I */
    public static final EnumC23086n m245875I(@NotNull CommunicationCenterConversationCard c43866e0) {
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        m20 m20VarM137831n = c43866e0.getState();
        int i14 = m20VarM137831n == null ? -1 : a.f320605b[m20VarM137831n.ordinal()];
        if (i14 == 1) {
            return EnumC23086n.f80135d;
        }
        if (i14 != 2) {
            return null;
        }
        return EnumC23086n.f80136e;
    }

    /* renamed from: J */
    public static final EnumC23086n m245876J(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        m20 m20VarM137937l = c43889i3.getState();
        int i14 = m20VarM137937l == null ? -1 : a.f320605b[m20VarM137937l.ordinal()];
        if (i14 == 1) {
            return EnumC23086n.f80135d;
        }
        if (i14 != 2) {
            return null;
        }
        return EnumC23086n.f80136e;
    }

    /* renamed from: K */
    public static final String m245877K(@NotNull CommunicationCenterConversationCard c43866e0) {
        EgdsStylizedText egdsStylizedTextM137848a;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        CommunicationCenterConversationCard.TimeStamp hVarM137832o = c43866e0.getTimeStamp();
        if (hVarM137832o == null || (egdsStylizedTextM137848a = hVarM137832o.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137848a.getText();
    }

    /* renamed from: L */
    public static final String m245878L(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        EgdsStylizedText egdsStylizedTextM137951a;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        CommunicationCenterTripCollaborationConversationCard.TimeStamp fVarM137938m = c43889i3.getTimeStamp();
        if (fVarM137938m == null || (egdsStylizedTextM137951a = fVarM137938m.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137951a.getText();
    }

    /* renamed from: M */
    public static final String m245879M(@NotNull CommunicationCenterConversationCard c43866e0) {
        EgdsStylizedText egdsStylizedTextM137850a;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        CommunicationCenterConversationCard.Title iVarM137833p = c43866e0.getTitle();
        if (iVarM137833p == null || (egdsStylizedTextM137850a = iVarM137833p.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137850a.getText();
    }

    /* renamed from: N */
    public static final String m245880N(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        CommunicationCenterConversationTrip.TripName tripName;
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        CommunicationCenterConversationTrip communicationCenterConversationTripM245883Q = m245883Q(c43889i3);
        if (communicationCenterConversationTripM245883Q == null || (tripName = communicationCenterConversationTripM245883Q.getTripName()) == null || (egdsStylizedText = tripName.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedText.getText();
    }

    @NotNull
    /* renamed from: O */
    public static final String m245881O(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.m130354u1(str, '\b', '\n', '\r', '\t', ' ');
    }

    /* renamed from: P */
    public static final String m245882P(@NotNull CommunicationCenterConversationEntity c43921p0) {
        EgdsStylizedText egdsStylizedTextM138047a;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.TripDate gVarM138033g = c43921p0.getTripDate();
        if (gVarM138033g == null || (egdsStylizedTextM138047a = gVarM138033g.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM138047a.getText();
    }

    /* renamed from: Q */
    public static final CommunicationCenterConversationTrip m245883Q(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        CommunicationCenterTripCollaborationConversationCard.TripDetail hVarM137940o = c43889i3.getTripDetail();
        if (hVarM137940o != null) {
            return hVarM137940o.getCommunicationCenterConversationTrip();
        }
        return null;
    }

    /* renamed from: R */
    public static final AbstractC62997f.a m245884R(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        Icon icon;
        EgdsStylizedText egdsStylizedText;
        EgdsStylizedText egdsStylizedText2;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        CommunicationCenterConversationTrip communicationCenterConversationTripM245883Q = m245883Q(c43889i3);
        String description = null;
        if (communicationCenterConversationTripM245883Q == null) {
            return null;
        }
        CommunicationCenterConversationTrip.TripName tripName = communicationCenterConversationTripM245883Q.getTripName();
        String text = (tripName == null || (egdsStylizedText2 = tripName.getEgdsStylizedText()) == null) ? null : egdsStylizedText2.getText();
        if (text == null) {
            text = "";
        }
        CommunicationCenterConversationTrip.ParticipantsName participantsName = communicationCenterConversationTripM245883Q.getParticipantsName();
        String text2 = (participantsName == null || (egdsStylizedText = participantsName.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        String str = text2 != null ? text2 : "";
        CommunicationCenterConversationTrip.NavigationIcon navigationIcon = communicationCenterConversationTripM245883Q.getNavigationIcon();
        if (navigationIcon != null && (icon = navigationIcon.getIcon()) != null) {
            description = icon.getDescription();
        }
        return new AbstractC62997f.a(text, str, new TopBarNavigationIconModel(description), m245889b(communicationCenterConversationTripM245883Q));
    }

    /* renamed from: S */
    public static final String m245885S(@NotNull CommunicationCenterConversationCard c43866e0) {
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h;
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        CommunicationCenterConversationEntity c43921p0M245905r = m245905r(c43866e0);
        if (c43921p0M245905r == null || (hVarM138034h = c43921p0M245905r.getViewDetailButton()) == null || (communicationCenterButtonM138049a = hVarM138034h.getCommunicationCenterButton()) == null || (action = communicationCenterButtonM138049a.getAction()) == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) {
            return null;
        }
        return resource.getValue();
    }

    @NotNull
    /* renamed from: T */
    public static final SupplierViewDetailsModel m245886T(@NotNull CommunicationCenterConversationEntity c43921p0) {
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Analytics analytics;
        CommunicationCenterButton communicationCenterButtonM138049a2;
        CommunicationCenterButton.Button button;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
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

    /* renamed from: U */
    public static final String m245887U(@NotNull CommunicationCenterConversationEntity c43921p0) {
        CommunicationCenterButton communicationCenterButtonM138049a;
        CommunicationCenterButton.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.ViewDetailButton hVarM138034h = c43921p0.getViewDetailButton();
        if (hVarM138034h == null || (communicationCenterButtonM138049a = hVarM138034h.getCommunicationCenterButton()) == null || (action = communicationCenterButtonM138049a.getAction()) == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) {
            return null;
        }
        return resource.getValue();
    }

    /* renamed from: a */
    public static final String m245888a(@NotNull Banner banner) {
        CommunicationCenterButton communicationCenterButton;
        CommunicationCenterButton.Button button;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(banner, "<this>");
        Banner.Action action = banner.getAction();
        if (action == null || (communicationCenterButton = action.getCommunicationCenterButton()) == null || (button = communicationCenterButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getPrimary();
    }

    @NotNull
    /* renamed from: b */
    public static final List<GroupChatActionIconModel> m245889b(@NotNull CommunicationCenterConversationTrip communicationCenterConversationTrip) {
        CommunicationCenterIcon.Action action;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        CommunicationCenterIcon.Action action2;
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction2;
        CommunicationCenterUiLinkAction.Resource resource;
        CommunicationCenterIcon.Icon icon;
        Icon icon2;
        Icon icon3;
        Intrinsics.checkNotNullParameter(communicationCenterConversationTrip, "<this>");
        CommunicationCenterConversationTrip.TripBoardNavigationIconButton tripBoardNavigationIconButton = communicationCenterConversationTrip.getTripBoardNavigationIconButton();
        AnalyticsUiState analyticsUiState = null;
        CommunicationCenterIcon communicationCenterIcon = tripBoardNavigationIconButton != null ? tripBoardNavigationIconButton.getCommunicationCenterIcon() : null;
        CommunicationCenterConversationTrip.InviteIcon inviteIcon = communicationCenterConversationTrip.getInviteIcon();
        String id4 = (inviteIcon == null || (icon3 = inviteIcon.getIcon()) == null) ? null : icon3.getId();
        if (id4 == null) {
            id4 = "";
        }
        String tripId = communicationCenterConversationTrip.getTripId();
        if (tripId == null) {
            tripId = "";
        }
        GroupChatActionIconModel groupChatActionIconModel = new GroupChatActionIconModel(id4, new InterfaceC63011t.CreateTripInvite(tripId));
        String id5 = (communicationCenterIcon == null || (icon = communicationCenterIcon.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getId();
        if (id5 == null) {
            id5 = "";
        }
        String value = (communicationCenterIcon == null || (action2 = communicationCenterIcon.getAction()) == null || (communicationCenterUiLinkAction2 = action2.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction2.getResource()) == null) ? null : resource.getValue();
        String str = value != null ? value : "";
        if (communicationCenterIcon != null && (action = communicationCenterIcon.getAction()) != null && (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) != null && (analytics = communicationCenterUiLinkAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            analyticsUiState = new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
        }
        return C41063f.m123530q(groupChatActionIconModel, new GroupChatActionIconModel(id5, new InterfaceC63011t.TripBoardNavigation(str, analyticsUiState)));
    }

    @NotNull
    /* renamed from: c */
    public static final SupplierBadgeModel m245890c(@NotNull CommunicationCenterConversationEntity c43921p0) {
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        String strM245893f = m245893f(c43921p0);
        if (strM245893f == null) {
            strM245893f = "";
        }
        return new SupplierBadgeModel(strM245893f, m245891d(c43921p0), m245892e(c43921p0));
    }

    /* renamed from: d */
    public static final String m245891d(@NotNull CommunicationCenterConversationEntity c43921p0) {
        EgdsStandardBadge egdsStandardBadgeM138045a;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.Status fVarM138032f = c43921p0.getStatus();
        if (fVarM138032f == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) {
            return null;
        }
        return egdsStandardBadgeM138045a.getAccessibility();
    }

    @NotNull
    /* renamed from: e */
    public static final EnumC62992c0 m245892e(@NotNull CommunicationCenterConversationEntity c43921p0) {
        EnumC62992c0 enumC62992c0M196057a;
        EgdsStandardBadge egdsStandardBadgeM138045a;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.Status fVarM138032f = c43921p0.getStatus();
        String theme = (fVarM138032f == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) ? null : egdsStandardBadgeM138045a.getTheme();
        return (theme == null || (enumC62992c0M196057a = EnumC62992c0.INSTANCE.m196057a(theme)) == null) ? EnumC62992c0.f251302l : enumC62992c0M196057a;
    }

    /* renamed from: f */
    public static final String m245893f(@NotNull CommunicationCenterConversationEntity c43921p0) {
        EgdsStandardBadge egdsStandardBadgeM138045a;
        Intrinsics.checkNotNullParameter(c43921p0, "<this>");
        CommunicationCenterConversationEntity.Status fVarM138032f = c43921p0.getStatus();
        if (fVarM138032f == null || (egdsStandardBadgeM138045a = fVarM138032f.getEgdsStandardBadge()) == null) {
            return null;
        }
        return egdsStandardBadgeM138045a.getText();
    }

    /* renamed from: g */
    public static final Banner m245894g(@NotNull CommunicationCenterConversationsListQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        CommunicationCenterConversationsList.Banner aVarM137901a = data.getCommunicationCenter().getCommunicationCenterConversations().getCommunicationCenterConversationsList().getBanner();
        if (aVarM137901a != null) {
            return aVarM137901a.getBanner();
        }
        return null;
    }

    /* renamed from: h */
    public static final Banner m245895h(@NotNull AbstractC76863d<CommunicationCenterMessagesQuery.Data> abstractC76863d) {
        CommunicationCenterMessagesQuery.CommunicationCenter communicationCenter;
        CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews communicationCenterMessagePreviews;
        CommunicationCenterMessagesQuery.Banner banner;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        CommunicationCenterMessagesQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null || (communicationCenterMessagePreviews = communicationCenter.getCommunicationCenterMessagePreviews()) == null || (banner = communicationCenterMessagePreviews.getBanner()) == null) {
            return null;
        }
        return banner.getBanner();
    }

    /* renamed from: i */
    public static final String m245896i(@NotNull CommunicationCenterConversationCard c43866e0, int i14) {
        CommunicationCenterConversationCard.Body aVar;
        EgdsStylizedText egdsStylizedTextM137834a;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        List<CommunicationCenterConversationCard.Body> listM137820c = c43866e0.m137820c();
        if (listM137820c == null || (aVar = (CommunicationCenterConversationCard.Body) CollectionsKt.m123365x0(listM137820c, i14)) == null || (egdsStylizedTextM137834a = aVar.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137834a.getText();
    }

    /* renamed from: j */
    public static final String m245897j(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3, int i14) {
        CommunicationCenterTripCollaborationConversationCard.Body aVar;
        EgdsStylizedText egdsStylizedTextM137941a;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        List<CommunicationCenterTripCollaborationConversationCard.Body> listM137928c = c43889i3.m137928c();
        if (listM137928c == null || (aVar = (CommunicationCenterTripCollaborationConversationCard.Body) CollectionsKt.m123365x0(listM137928c, i14)) == null || (egdsStylizedTextM137941a = aVar.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedTextM137941a.getText();
    }

    /* renamed from: k */
    public static /* synthetic */ String m245898k(CommunicationCenterTripCollaborationConversationCard c43889i3, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m245897j(c43889i3, i14);
    }

    /* renamed from: l */
    public static final ClientSideAnalytics m245899l(@NotNull CommunicationCenterConversationCard c43866e0, int i14) {
        CommunicationCenterConversationCard.ClickAnalytic bVar;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        List<CommunicationCenterConversationCard.ClickAnalytic> listM137822e = c43866e0.m137822e();
        if (listM137822e == null || (bVar = (CommunicationCenterConversationCard.ClickAnalytic) CollectionsKt.m123365x0(listM137822e, i14)) == null) {
            return null;
        }
        return bVar.getClientSideAnalytics();
    }

    /* renamed from: m */
    public static final ClientSideAnalytics m245900m(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3, int i14) {
        CommunicationCenterTripCollaborationConversationCard.ClickAnalytic bVar;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        List<CommunicationCenterTripCollaborationConversationCard.ClickAnalytic> listM137930e = c43889i3.m137930e();
        if (listM137930e == null || (bVar = (CommunicationCenterTripCollaborationConversationCard.ClickAnalytic) CollectionsKt.m123365x0(listM137930e, i14)) == null) {
            return null;
        }
        return bVar.getClientSideAnalytics();
    }

    /* renamed from: n */
    public static /* synthetic */ ClientSideAnalytics m245901n(CommunicationCenterConversationCard c43866e0, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m245899l(c43866e0, i14);
    }

    /* renamed from: o */
    public static /* synthetic */ ClientSideAnalytics m245902o(CommunicationCenterTripCollaborationConversationCard c43889i3, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m245900m(c43889i3, i14);
    }

    /* renamed from: p */
    public static final EmptyState m245903p(@NotNull CommunicationCenterConversationsListQuery.CommunicationCenterConversations communicationCenterConversations) {
        Intrinsics.checkNotNullParameter(communicationCenterConversations, "<this>");
        CommunicationCenterConversationsList.EmptyState dVarM137904d = communicationCenterConversations.getCommunicationCenterConversationsList().getEmptyState();
        if (dVarM137904d != null) {
            return dVarM137904d.getEmptyState();
        }
        return null;
    }

    /* renamed from: q */
    public static final EmptyState m245904q(@NotNull AbstractC76863d<CommunicationCenterMessagesQuery.Data> abstractC76863d) {
        CommunicationCenterMessagesQuery.CommunicationCenter communicationCenter;
        CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews communicationCenterMessagePreviews;
        CommunicationCenterMessagesQuery.EmptyState emptyState;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        CommunicationCenterMessagesQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null || (communicationCenterMessagePreviews = communicationCenter.getCommunicationCenterMessagePreviews()) == null || (emptyState = communicationCenterMessagePreviews.getEmptyState()) == null) {
            return null;
        }
        return emptyState.getEmptyState();
    }

    /* renamed from: r */
    public static final CommunicationCenterConversationEntity m245905r(@NotNull CommunicationCenterConversationCard c43866e0) {
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        CommunicationCenterConversationCard.EntityDetail cVarM137824g = c43866e0.getEntityDetail();
        if (cVarM137824g != null) {
            return cVarM137824g.getCommunicationCenterConversationEntity();
        }
        return null;
    }

    @NotNull
    /* renamed from: s */
    public static final AbstractC62997f.b m245906s(@NotNull CommunicationCenterConversationCard c43866e0) {
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        CommunicationCenterConversationEntity c43921p0M245905r = m245905r(c43866e0);
        String strM245872F = c43921p0M245905r != null ? m245872F(c43921p0M245905r) : null;
        if (strM245872F == null) {
            strM245872F = "";
        }
        String strM245882P = c43921p0M245905r != null ? m245882P(c43921p0M245905r) : null;
        return new AbstractC62997f.b(strM245872F, strM245882P != null ? strM245882P : "", c43921p0M245905r != null ? m245873G(c43921p0M245905r) : null, c43921p0M245905r != null ? m245890c(c43921p0M245905r) : null, c43921p0M245905r != null ? m245886T(c43921p0M245905r) : null, c43921p0M245905r != null ? m245887U(c43921p0M245905r) : null, false, 64, null);
    }

    /* renamed from: t */
    public static final List<CommunicationCenterMessagesQuery.Card> m245907t(@NotNull AbstractC76863d<CommunicationCenterMessagesQuery.Data> abstractC76863d) {
        CommunicationCenterMessagesQuery.CommunicationCenter communicationCenter;
        CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews communicationCenterMessagePreviews;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        CommunicationCenterMessagesQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null || (communicationCenterMessagePreviews = communicationCenter.getCommunicationCenterMessagePreviews()) == null) {
            return null;
        }
        return communicationCenterMessagePreviews.m248639b();
    }

    /* renamed from: u */
    public static final EgdsStylizedText m245908u(@NotNull CommunicationCenterMessagesQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        CommunicationCenterMessagesQuery.Heading heading = data.getCommunicationCenter().getCommunicationCenterMessagePreviews().getHeading();
        if (heading != null) {
            return heading.getEgdsStylizedText();
        }
        return null;
    }

    @NotNull
    /* renamed from: v */
    public static final String m245909v(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3) {
        Icon iconM137945a;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        CommunicationCenterTripCollaborationConversationCard.Icon cVarM137932g = c43889i3.getIcon();
        String token = (cVarM137932g == null || (iconM137945a = cVarM137932g.getIcon()) == null) ? null : iconM137945a.getToken();
        return token == null ? "" : token;
    }

    /* renamed from: w */
    public static final String m245910w(@NotNull CommunicationCenterConversationCard c43866e0) {
        Image imageM137842a;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        CommunicationCenterConversationCard.Image eVarM137826i = c43866e0.getImage();
        if (eVarM137826i == null || (imageM137842a = eVarM137826i.getImage()) == null) {
            return null;
        }
        return imageM137842a.m120543g();
    }

    /* renamed from: x */
    public static final ClientSideImpressionEventAnalytics m245911x(@NotNull CommunicationCenterConversationCard c43866e0, int i14) {
        CommunicationCenterConversationCard.ImpressionAnalytic fVar;
        Intrinsics.checkNotNullParameter(c43866e0, "<this>");
        List<CommunicationCenterConversationCard.ImpressionAnalytic> listM137827j = c43866e0.m137827j();
        if (listM137827j == null || (fVar = (CommunicationCenterConversationCard.ImpressionAnalytic) CollectionsKt.m123365x0(listM137827j, i14)) == null) {
            return null;
        }
        return fVar.getClientSideImpressionEventAnalytics();
    }

    /* renamed from: y */
    public static final ClientSideImpressionEventAnalytics m245912y(@NotNull CommunicationCenterTripCollaborationConversationCard c43889i3, int i14) {
        CommunicationCenterTripCollaborationConversationCard.ImpressionAnalytic eVar;
        Intrinsics.checkNotNullParameter(c43889i3, "<this>");
        List<CommunicationCenterTripCollaborationConversationCard.ImpressionAnalytic> listM137934i = c43889i3.m137934i();
        if (listM137934i == null || (eVar = (CommunicationCenterTripCollaborationConversationCard.ImpressionAnalytic) CollectionsKt.m123365x0(listM137934i, i14)) == null) {
            return null;
        }
        return eVar.getClientSideImpressionEventAnalytics();
    }

    /* renamed from: z */
    public static /* synthetic */ ClientSideImpressionEventAnalytics m245913z(CommunicationCenterConversationCard c43866e0, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return m245911x(c43866e0, i14);
    }
}

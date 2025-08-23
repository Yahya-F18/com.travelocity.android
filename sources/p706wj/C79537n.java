package p706wj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47401dk;
import md0.ef1;
import md0.fq0;
import md0.h60;
import md0.p05;
import md0.q15;
import md0.r15;
import md0.sd2;
import md0.th1;
import md0.y40;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;
import p640ue.C75503d0;

/* compiled from: CreateConversationMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lwj/n;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__banner", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__icon", "d", "__fullPage", "e", "__onCreateConversationError", PhoneLaunchActivity.TAG, "__identifiers", "g", "__markerLabel", "h", "__onVirtualAgentControlActionable", "i", "__markerActionElement", "j", "__onAiAgentDisclaimerMarker", "k", "__aiAgentMarker", "l", "__onCreateConversationSuccess", "m", "__virtualAgentControlCreateConversation", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.n */
/* loaded from: classes13.dex */
public final class C79537n {

    /* renamed from: a */
    @NotNull
    public static final C79537n f328095a = new C79537n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banner;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fullPage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCreateConversationError;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __identifiers;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __markerLabel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlActionable;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __markerActionElement;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAiAgentDisclaimerMarker;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __aiAgentMarker;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCreateConversationSuccess;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __virtualAgentControlCreateConversation;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: o */
    public static final int f328109o;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("header", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("retryText", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __banner = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("header", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q2).m146484c(), new C46499t.a("retryText", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __fullPage = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("banner", q15.INSTANCE.m155964a()).m146486e(listM123530q).m146484c(), new C46499t.a("fullPage", r15.INSTANCE.m156541a()).m146486e(listM123530q3).m146484c());
        __onCreateConversationError = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("participantId", C46503v.m146498b(companion.m149368a())).m146484c());
        __identifiers = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __markerLabel = listM123518e;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlActionable", C41062e.m123518e("VirtualAgentControlActionable")).m146496c(C75503d0.f305799a.m236713a()).m146494a());
        __onVirtualAgentControlActionable = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlActionable", C41062e.m123518e("VirtualAgentControlActionable")).m146496c(listM123530q6).m146494a());
        __markerActionElement = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("markerLabel", C46503v.m146498b(fq0.INSTANCE.m150115a())).m146486e(listM123518e).m146484c(), new C46499t.a("markerActionElement", p05.INSTANCE.m155346a()).m146486e(listM123530q7).m146484c());
        __onAiAgentDisclaimerMarker = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AiAgentDisclaimerMarker", C41062e.m123518e("AiAgentDisclaimerMarker")).m146496c(listM123530q8).m146494a());
        __aiAgentMarker = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("identifiers", C46503v.m146498b(y40.INSTANCE.m162652a())).m146486e(listM123530q5).m146484c(), new C46499t.a("aiAgentMarker", C47401dk.INSTANCE.m148883a()).m146486e(listM123530q9).m146484c());
        __onCreateConversationSuccess = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreateConversationError", C41062e.m123518e("CreateConversationError")).m146496c(listM123530q4).m146494a(), new C46501u.a("CreateConversationSuccess", C41062e.m123518e("CreateConversationSuccess")).m146496c(listM123530q10).m146494a());
        __virtualAgentControlCreateConversation = listM123530q11;
        C46499t.a aVar = new C46499t.a("virtualAgentControlCreateConversation", h60.INSTANCE.m150922a());
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157650H5()).m146463b(new C46464b0("authenticationConfig")).m146462a(), new C46491p.a(companion2.m157657I5()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157664J5()).m146463b(new C46464b0("conversationInitializationConfigs")).m146462a())).m146486e(listM123530q11).m146484c());
        f328109o = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250713a() {
        return __root;
    }
}

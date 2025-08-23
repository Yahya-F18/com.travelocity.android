package tr1;

import as1.AbstractC5359b;
import as1.AnalyticsUiState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.ActionCards;
import lg1.CommunicationCenterNotifications;
import lg1.EmptyState;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterConversationViewQuery;
import p699wb.CommunicationCenterMessagesQuery;
import p699wb.CommunicationCenterSendMessageMutation;
import re.CommunicationCenterConversationMetadataFragment;
import re.CommunicationCenterMessageInputFragment;
import tz2.InterfaceC74590v;
import vr1.C78270g;
import wr1.C80805b;
import wr1.C80806c;
import wr1.C80807d;

/* compiled from: CommunicationCenterAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 K2\u00020\u0001:\u0001CB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001b\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\nH\u0000¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u000204H\u0000¢\u0006\u0004\b5\u00106J!\u0010;\u001a\u00020\n2\u0006\u00108\u001a\u0002072\b\b\u0002\u0010:\u001a\u000209H\u0000¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\n2\u0006\u00108\u001a\u00020=2\b\b\u0002\u0010:\u001a\u000209H\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u00108\u001a\u00020@H\u0000¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006L"}, m122960d2 = {"Ltr1/a;", "", "Ltz2/v;", "tracking", "Ltr1/d;", "defaultDataGenerator", "<init>", "(Ltz2/v;Ltr1/d;)V", "Ltr1/b;", "data", "", "m", "(Ltr1/b;)V", "Llg1/x2;", "y", "(Llg1/x2;)V", "Llg1/s3;", "emptyState", "D", "(Llg1/s3;)V", "C", "j", "l", "k", "g", "()V", PhoneLaunchActivity.TAG, "t", "s", "Llg1/a;", "actionCards", "B", "(Llg1/a;)V", "A", "z", "h", "Lre/mh;", "messageInput", "w", "(Lre/mh;)V", "Lwb/k$d;", ReqResponseLog.KEY_RESPONSE, Defaults.ABLY_VERSION_PARAM, "(Lwb/k$d;)V", "Lre/vg;", "conversationMetadata", "x", "(Lre/vg;)V", "Lwb/j$d;", "previews", "u", "(Lwb/j$d;)V", "Lwb/h$b;", "i", "(Lwb/h$b;)V", "Lke/n;", "analytics", "", "withCampaignId", "p", "(Lke/n;Z)V", "Lke/l;", "o", "(Lke/l;Z)V", "Las1/c;", "n", "(Las1/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/v;", "e", "()Ltz2/v;", "b", "Ltr1/d;", "getDefaultDataGenerator$communication_center_productionRelease", "()Ltr1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tr1.a */
/* loaded from: classes18.dex */
public final class C74043a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: d */
    public static final int f299159d;

    /* renamed from: e */
    @NotNull
    public static final AnalyticsUiState f299160e;

    /* renamed from: f */
    @NotNull
    public static final AnalyticsUiState f299161f;

    /* renamed from: g */
    @NotNull
    public static final AnalyticsUiState f299162g;

    /* renamed from: h */
    @NotNull
    public static final AnalyticsUiState f299163h;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74046d defaultDataGenerator;

    /* compiled from: CommunicationCenterAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, m122960d2 = {"Ltr1/a$a;", "", "<init>", "()V", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Las1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Las1/c;", "b", "(Ljava/lang/String;Ljava/lang/String;)Las1/c;", "CL_NOTIFICATIONS_TAB_IMPRESSION", "Las1/c;", "h", "()Las1/c;", "CL_NOTIFICATIONS_TAB_CLICK", "g", "CL_MESSAGES_TAB_IMPRESSION", PhoneLaunchActivity.TAG, "CL_MESSAGES_TAB_CLICK", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr1.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static /* synthetic */ AnalyticsUiState m233490d(Companion companion, String str, String str2, String str3, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            return companion.m233492c(str, str2, str3);
        }

        /* renamed from: b */
        public final AnalyticsUiState m233491b(String referrerId, String linkName) {
            return new AnalyticsUiState(new AbstractC5359b.a(linkName), referrerId, true);
        }

        /* renamed from: c */
        public final AnalyticsUiState m233492c(String referrerId, String eventName, String linkName) {
            return new AnalyticsUiState(new AbstractC5359b.b(eventName, linkName), referrerId, true);
        }

        @NotNull
        /* renamed from: e */
        public final AnalyticsUiState m233493e() {
            return C74043a.f299163h;
        }

        @NotNull
        /* renamed from: f */
        public final AnalyticsUiState m233494f() {
            return C74043a.f299162g;
        }

        @NotNull
        /* renamed from: g */
        public final AnalyticsUiState m233495g() {
            return C74043a.f299161f;
        }

        @NotNull
        /* renamed from: h */
        public final AnalyticsUiState m233496h() {
            return C74043a.f299160e;
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f299159d = 8;
        f299160e = Companion.m233490d(companion, "CommunicationCenter.NotificationsTab.<TabStatus>.Impression", "CL Notifications tab impression", null, 4, null);
        f299161f = companion.m233491b("CommunicationCenter.NotificationsTab.Click", "CL Notifications tab click");
        f299162g = Companion.m233490d(companion, "CommunicationCenter.MessagesTab.<TabStatus>.Impression", "CL Messages tab impression", null, 4, null);
        f299163h = companion.m233491b("CommunicationCenter.MessagesTab.Click", "CL Messages tab click");
    }

    public C74043a(@NotNull InterfaceC74590v tracking, @NotNull InterfaceC74046d defaultDataGenerator) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(defaultDataGenerator, "defaultDataGenerator");
        this.tracking = tracking;
        this.defaultDataGenerator = defaultDataGenerator;
    }

    /* renamed from: q */
    public static /* synthetic */ void m233463q(C74043a c74043a, ClientSideAnalytics clientSideAnalytics, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        c74043a.m233479o(clientSideAnalytics, z14);
    }

    /* renamed from: r */
    public static /* synthetic */ void m233464r(C74043a c74043a, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        c74043a.m233480p(clientSideImpressionEventAnalytics, z14);
    }

    /* renamed from: A */
    public final void m233465A(@NotNull ActionCards actionCards) {
        Intrinsics.checkNotNullParameter(actionCards, "actionCards");
        ClientSideAnalytics clientSideAnalyticsM233505e = C74045c.m233505e(actionCards, 1);
        if (clientSideAnalyticsM233505e != null) {
            m233463q(this, clientSideAnalyticsM233505e, false, 2, null);
        }
    }

    /* renamed from: B */
    public final void m233466B(@NotNull ActionCards actionCards) {
        Intrinsics.checkNotNullParameter(actionCards, "actionCards");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233502b = C74045c.m233502b(actionCards);
        if (clientSideImpressionEventAnalyticsM233502b != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM233502b, false, 2, null);
        }
    }

    /* renamed from: C */
    public final void m233467C(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideAnalytics clientSideAnalyticsM233501a = C74045c.m233501a(emptyState);
        if (clientSideAnalyticsM233501a != null) {
            m233463q(this, clientSideAnalyticsM233501a, false, 2, null);
        }
    }

    /* renamed from: D */
    public final void m233468D(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233504d = C74045c.m233504d(emptyState);
        if (clientSideImpressionEventAnalyticsM233504d != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM233504d, false, 2, null);
        }
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InterfaceC74590v getTracking() {
        return this.tracking;
    }

    /* renamed from: f */
    public final void m233470f() {
        m233477m(this.defaultDataGenerator.mo233507b());
    }

    /* renamed from: g */
    public final void m233471g() {
        m233477m(this.defaultDataGenerator.mo233509d());
    }

    /* renamed from: h */
    public final void m233472h() {
        m233477m(this.defaultDataGenerator.mo233508c());
    }

    /* renamed from: i */
    public final void m233473i(@NotNull CommunicationCenterConversationViewQuery.CommunicationCenter response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM255690a = C80805b.m255690a(response);
        if (clientSideImpressionEventAnalyticsM255690a != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM255690a, false, 2, null);
        }
    }

    /* renamed from: j */
    public final void m233474j(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233504d = C74045c.m233504d(emptyState);
        if (clientSideImpressionEventAnalyticsM233504d != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM233504d, false, 2, null);
        }
    }

    /* renamed from: k */
    public final void m233475k(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideAnalytics clientSideAnalyticsM233501a = C74045c.m233501a(emptyState);
        if (clientSideAnalyticsM233501a != null) {
            m233463q(this, clientSideAnalyticsM233501a, false, 2, null);
        }
    }

    /* renamed from: l */
    public final void m233476l(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233504d = C74045c.m233504d(emptyState);
        if (clientSideImpressionEventAnalyticsM233504d != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM233504d, false, 2, null);
        }
    }

    /* renamed from: m */
    public final void m233477m(CommunicationCenterAnalyticsData data) {
        InterfaceC74590v interfaceC74590v = this.tracking;
        String eventName = data.getEventName();
        String linkName = data.getLinkName();
        Map<String, String> mapM233500d = data.m233500d();
        vr0 eventType = data.getEventType();
        interfaceC74590v.trackEvent(eventName, linkName, eventType != null ? eventType.getRawValue() : null, mapM233500d);
    }

    /* renamed from: n */
    public final void m233478n(@NotNull AnalyticsUiState analytics) {
        String event;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        InterfaceC74590v interfaceC74590v = this.tracking;
        AbstractC5359b type = analytics.getType();
        if (type instanceof AbstractC5359b.a) {
            event = ((AbstractC5359b.a) type).getLinkName();
        } else {
            if (!(type instanceof AbstractC5359b.b)) {
                throw new NoWhenBranchMatchedException();
            }
            event = ((AbstractC5359b.b) type).getEvent();
        }
        interfaceC74590v.trackEvent(event, analytics.getType().getLinkName(), analytics.getType().getRawValue(), analytics.m24994c());
    }

    /* renamed from: o */
    public final void m233479o(@NotNull ClientSideAnalytics analytics, boolean withCampaignId) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.tracking.trackEvent(analytics.getLinkName(), analytics.getLinkName(), vr0.f205000g.getRawValue(), this.defaultDataGenerator.mo233510e(analytics, withCampaignId));
    }

    /* renamed from: p */
    public final void m233480p(@NotNull ClientSideImpressionEventAnalytics analytics, boolean withCampaignId) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.tracking.trackEvent(analytics.getEvent(), analytics.getLinkName(), vr0.f205001h.getRawValue(), this.defaultDataGenerator.mo233506a(analytics, withCampaignId));
    }

    /* renamed from: s */
    public final void m233481s(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideAnalytics clientSideAnalyticsM233501a = C74045c.m233501a(emptyState);
        if (clientSideAnalyticsM233501a != null) {
            m233463q(this, clientSideAnalyticsM233501a, false, 2, null);
        }
    }

    /* renamed from: t */
    public final void m233482t(@NotNull EmptyState emptyState) {
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233504d = C74045c.m233504d(emptyState);
        if (clientSideImpressionEventAnalyticsM233504d != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM233504d, false, 2, null);
        }
    }

    /* renamed from: u */
    public final void m233483u(CommunicationCenterMessagesQuery.CommunicationCenterMessagePreviews previews) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM245870D;
        if (previews == null || (clientSideImpressionEventAnalyticsM245870D = C78270g.m245870D(previews)) == null) {
            return;
        }
        m233464r(this, clientSideImpressionEventAnalyticsM245870D, false, 2, null);
    }

    /* renamed from: v */
    public final void m233484v(CommunicationCenterSendMessageMutation.SendCommunicationCenterMessage response) {
        ClientSideAnalytics clientSideAnalyticsM255701a;
        if (response == null || (clientSideAnalyticsM255701a = C80807d.m255701a(response)) == null) {
            return;
        }
        m233463q(this, clientSideAnalyticsM255701a, false, 2, null);
    }

    /* renamed from: w */
    public final void m233485w(@NotNull CommunicationCenterMessageInputFragment messageInput) {
        Intrinsics.checkNotNullParameter(messageInput, "messageInput");
        ClientSideAnalytics clientSideAnalyticsM255696g = C80805b.m255696g(messageInput);
        if (clientSideAnalyticsM255696g != null) {
            m233463q(this, clientSideAnalyticsM255696g, false, 2, null);
        }
    }

    /* renamed from: x */
    public final void m233486x(@NotNull CommunicationCenterConversationMetadataFragment conversationMetadata) {
        Intrinsics.checkNotNullParameter(conversationMetadata, "conversationMetadata");
        ClientSideAnalytics clientSideAnalyticsM255700d = C80806c.m255700d(conversationMetadata);
        if (clientSideAnalyticsM255700d != null) {
            m233463q(this, clientSideAnalyticsM255700d, false, 2, null);
        }
    }

    /* renamed from: y */
    public final void m233487y(@NotNull CommunicationCenterNotifications data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM233503c = C74045c.m233503c(data, 0);
        if (clientSideImpressionEventAnalyticsM233503c != null) {
            m233464r(this, clientSideImpressionEventAnalyticsM233503c, false, 2, null);
        }
    }

    /* renamed from: z */
    public final void m233488z(@NotNull ActionCards actionCards) {
        Intrinsics.checkNotNullParameter(actionCards, "actionCards");
        ClientSideAnalytics clientSideAnalyticsM233505e = C74045c.m233505e(actionCards, 0);
        if (clientSideAnalyticsM233505e != null) {
            m233463q(this, clientSideAnalyticsM233505e, false, 2, null);
        }
    }
}

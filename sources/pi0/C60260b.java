package pi0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mi0.InterfaceC52272d;
import org.jetbrains.annotations.NotNull;
import qi0.RumContext;

/* compiled from: WebViewRumEventConsumer.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0000\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'¨\u0006("}, m122960d2 = {"Lpi0/b;", "Lmi0/d;", "Lcom/google/gson/m;", "Ldf0/e;", "sdkCore", "Lff0/a;", "dataWriter", "Lpi0/a;", "offsetProvider", "Lpi0/d;", "webViewRumEventMapper", "Lpi0/c;", "contextProvider", "<init>", "(Ldf0/e;Lff0/a;Lpi0/a;Lpi0/d;Lpi0/c;)V", "event", "", "e", "(Lcom/google/gson/m;)V", "Lcf0/a;", "datadogContext", "Lqi0/c;", "rumContext", "", "sessionReplayEnabled", "g", "(Lcom/google/gson/m;Lcf0/a;Lqi0/c;Z)Lcom/google/gson/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "b", "Lff0/a;", PhoneLaunchActivity.TAG, "()Lff0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpi0/a;", "getOffsetProvider$dd_sdk_android_webview_release", "()Lpi0/a;", "d", "Lpi0/d;", "Lpi0/c;", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pi0.b */
/* loaded from: classes17.dex */
public final class C60260b implements InterfaceC52272d<C19435m> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final Set<String> f239524g = C41081x.m123634j("view", "action", "resource", "long_task", "error", "rum");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27076a<C19435m> dataWriter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C60259a offsetProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C60262d webViewRumEventMapper;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C60261c contextProvider;

    /* compiled from: WebViewRumEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lpi0/b$a;", "", "<init>", "()V", "", "", "RUM_EVENT_TYPES", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "ACTION_EVENT_TYPE", "Ljava/lang/String;", "ERROR_EVENT_TYPE", "JSON_PARSING_ERROR_MESSAGE", "LONG_TASK_EVENT_TYPE", "RESOURCE_EVENT_TYPE", "RUM_EVENT_TYPE", "VIEW_EVENT_TYPE", "VIEW_ID_KEY_NAME", "VIEW_KEY_NAME", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m188158a() {
            return C60260b.f239524g;
        }

        public Companion() {
        }
    }

    /* compiled from: WebViewRumEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: pi0.b$b */
    public static final class b extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C19435m f239531e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19435m c19435m) {
            super(2);
            this.f239531e = c19435m;
        }

        /* renamed from: a */
        public final void m188159a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            RumContext rumContextM188160a = C60260b.this.contextProvider.m188160a(datadogContext);
            if (rumContextM188160a == null || !Intrinsics.m123810e(rumContextM188160a.getSessionState(), "TRACKED")) {
                return;
            }
            Map<String, Object> map = datadogContext.m33341e().get("session-replay");
            Object obj = map != null ? map.get("session_replay_is_enabled") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            C60260b.this.m188156f().mo64080a(eventBatchWriter, C60260b.this.m188157g(this.f239531e, datadogContext, rumContextM188160a, bool != null ? bool.booleanValue() : false), EnumC27078c.DEFAULT);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m188159a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: WebViewRumEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f239532d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web RUM event could not be deserialized";
        }
    }

    /* compiled from: WebViewRumEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f239533d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web RUM event could not be deserialized";
        }
    }

    /* compiled from: WebViewRumEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.b$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f239534d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web RUM event could not be deserialized";
        }
    }

    /* compiled from: WebViewRumEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.b$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f239535d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web RUM event could not be deserialized";
        }
    }

    public C60260b(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC27076a<C19435m> dataWriter, @NotNull C60259a offsetProvider, @NotNull C60262d webViewRumEventMapper, @NotNull C60261c contextProvider) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(dataWriter, "dataWriter");
        Intrinsics.checkNotNullParameter(offsetProvider, "offsetProvider");
        Intrinsics.checkNotNullParameter(webViewRumEventMapper, "webViewRumEventMapper");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.sdkCore = sdkCore;
        this.dataWriter = dataWriter;
        this.offsetProvider = offsetProvider;
        this.webViewRumEventMapper = webViewRumEventMapper;
        this.contextProvider = contextProvider;
    }

    @Override // mi0.InterfaceC52272d
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo164381a(@NotNull C19435m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC21724d feature = this.sdkCore.getFeature("rum");
        if (feature != null) {
            feature.mo63805a(C41076s.m123584f(TuplesKt.m122991a("type", "web_view_ingested_notification")));
        }
        InterfaceC21724d feature2 = this.sdkCore.getFeature("web-rum");
        if (feature2 != null) {
            InterfaceC21724d.a.m63809a(feature2, false, new b(event), 1, null);
        }
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC27076a<C19435m> m188156f() {
        return this.dataWriter;
    }

    /* renamed from: g */
    public final C19435m m188157g(C19435m event, DatadogContext datadogContext, RumContext rumContext, boolean sessionReplayEnabled) {
        C19435m c19435mM53956k;
        AbstractC19433k abstractC19433kM53965D;
        String strMo53949o;
        try {
            AbstractC19433k abstractC19433kM53965D2 = event.m53965D("view");
            return this.webViewRumEventMapper.m188161a(event, rumContext, (abstractC19433kM53965D2 == null || (c19435mM53956k = abstractC19433kM53965D2.m53956k()) == null || (abstractC19433kM53965D = c19435mM53956k.m53965D("id")) == null || (strMo53949o = abstractC19433kM53965D.mo53949o()) == null) ? 0L : this.offsetProvider.m188150a(strMo53949o, datadogContext), sessionReplayEnabled);
        } catch (ClassCastException e14) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), c.f239532d, e14, false, null, 48, null);
            return event;
        } catch (IllegalStateException e15) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), e.f239534d, e15, false, null, 48, null);
            return event;
        } catch (NumberFormatException e16) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), d.f239533d, e16, false, null, 48, null);
            return event;
        } catch (UnsupportedOperationException e17) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), f.f239535d, e17, false, null, 48, null);
            return event;
        }
    }
}

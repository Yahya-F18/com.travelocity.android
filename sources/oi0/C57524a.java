package oi0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41080w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mi0.InterfaceC52272d;
import org.jetbrains.annotations.NotNull;
import pi0.C60261c;
import qi0.RumContext;

/* compiled from: WebViewReplayEventConsumer.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Loi0/a;", "Lmi0/d;", "Lcom/google/gson/m;", "Ldf0/e;", "sdkCore", "Lff0/a;", "dataWriter", "Lpi0/c;", "contextProvider", "Loi0/b;", "webViewReplayEventMapper", "<init>", "(Ldf0/e;Lff0/a;Lpi0/c;Loi0/b;)V", "event", "Lcf0/a;", "datadogContext", "Lqi0/c;", "rumContext", "g", "(Lcom/google/gson/m;Lcf0/a;Lqi0/c;)Lcom/google/gson/m;", "", "e", "(Lcom/google/gson/m;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "b", "Lff0/a;", PhoneLaunchActivity.TAG, "()Lff0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpi0/c;", "d", "Loi0/b;", "getWebViewReplayEventMapper$dd_sdk_android_webview_release", "()Loi0/b;", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: oi0.a */
/* loaded from: classes17.dex */
public final class C57524a implements InterfaceC52272d<C19435m> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final Set<String> f228611f = C41080w.m123628d("record");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27076a<C19435m> dataWriter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C60261c contextProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C57525b webViewReplayEventMapper;

    /* compiled from: WebViewReplayEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Loi0/a$a;", "", "<init>", "()V", "", "", "REPLAY_EVENT_TYPES", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "JSON_PARSING_ERROR_MESSAGE", "Ljava/lang/String;", "RECORD_KEY", "SESSION_REPLAY_ENABLED_KEY", "SESSION_TRACKED_STATE", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oi0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m179701a() {
            return C57524a.f228611f;
        }

        public Companion() {
        }
    }

    /* compiled from: WebViewReplayEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: oi0.a$b */
    public static final class b extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C19435m f228617e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19435m c19435m) {
            super(2);
            this.f228617e = c19435m;
        }

        /* renamed from: a */
        public final void m179702a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            C19435m c19435mM179698g;
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            RumContext rumContextM188160a = C57524a.this.contextProvider.m188160a(datadogContext);
            Map<String, Object> map = datadogContext.m33341e().get("session-replay");
            Object obj = map != null ? map.get("session_replay_is_enabled") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (rumContextM188160a == null || !Intrinsics.m123810e(rumContextM188160a.getSessionState(), "TRACKED") || !zBooleanValue || (c19435mM179698g = C57524a.this.m179698g(this.f228617e, datadogContext, rumContextM188160a)) == null) {
                return;
            }
            C57524a.this.m179700f().mo64080a(eventBatchWriter, c19435mM179698g, EnumC27078c.DEFAULT);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m179702a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: WebViewReplayEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oi0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f228618d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web Replay event could not be deserialized";
        }
    }

    /* compiled from: WebViewReplayEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oi0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f228619d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web Replay event could not be deserialized";
        }
    }

    /* compiled from: WebViewReplayEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oi0.a$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f228620d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web Replay event could not be deserialized";
        }
    }

    /* compiled from: WebViewReplayEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oi0.a$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f228621d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web Replay event could not be deserialized";
        }
    }

    public C57524a(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC27076a<C19435m> dataWriter, @NotNull C60261c contextProvider, @NotNull C57525b webViewReplayEventMapper) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(dataWriter, "dataWriter");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(webViewReplayEventMapper, "webViewReplayEventMapper");
        this.sdkCore = sdkCore;
        this.dataWriter = dataWriter;
        this.contextProvider = contextProvider;
        this.webViewReplayEventMapper = webViewReplayEventMapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final C19435m m179698g(C19435m event, DatadogContext datadogContext, RumContext rumContext) {
        try {
            return this.webViewReplayEventMapper.m179704b(event, rumContext, datadogContext);
        } catch (ClassCastException e14) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), c.f228618d, e14, false, null, 48, null);
            return null;
        } catch (IllegalStateException e15) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), e.f228620d, e15, false, null, 48, null);
            return null;
        } catch (NumberFormatException e16) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), d.f228619d, e16, false, null, 48, null);
            return null;
        } catch (UnsupportedOperationException e17) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), f.f228621d, e17, false, null, 48, null);
            return null;
        }
    }

    @Override // mi0.InterfaceC52272d
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo164381a(@NotNull C19435m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC21724d feature = this.sdkCore.getFeature("web-replay");
        if (feature != null) {
            InterfaceC21724d.a.m63809a(feature, false, new b(event), 1, null);
        }
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC27076a<C19435m> m179700f() {
        return this.dataWriter;
    }
}

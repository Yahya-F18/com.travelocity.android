package ni0;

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
import java.util.Set;
import kg0.C40418b;
import kg0.InterfaceC40419c;
import kotlin.Metadata;
import kotlin.Pair;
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

/* compiled from: WebViewLogEventConsumer.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001b2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001:\u0001\u001cB-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lni0/a;", "Lmi0/d;", "Lkotlin/Pair;", "Lcom/google/gson/m;", "", "Ldf0/e;", "sdkCore", "Lff0/a;", "userLogsWriter", "Lpi0/c;", "rumContextProvider", "", "sampleRate", "<init>", "(Ldf0/e;Lff0/a;Lpi0/c;F)V", "event", "", PhoneLaunchActivity.TAG, "(Lkotlin/Pair;)V", "Lcf0/a;", "datadogContext", "Lqi0/c;", "rumContext", "i", "(Lcom/google/gson/m;Lcf0/a;Lqi0/c;)Lcom/google/gson/m;", "g", "(Lcom/google/gson/m;Lcf0/a;)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "b", "Lff0/a;", "h", "()Lff0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpi0/c;", "Lkg0/c;", "d", "Lkg0/c;", "getSampler", "()Lkg0/c;", "sampler", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ni0.a */
/* loaded from: classes17.dex */
public final class C55163a implements InterfaceC52272d<Pair<? extends C19435m, ? extends String>> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final Set<String> f218362f = C41080w.m123628d("log");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27076a<C19435m> userLogsWriter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C60261c rumContextProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC40419c<Unit> sampler;

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lni0/a$a;", "", "<init>", "()V", "", "", "LOG_EVENT_TYPES", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "DATE_KEY_NAME", "Ljava/lang/String;", "DDTAGS_KEY_NAME", "DDTAGS_SEPARATOR", "", "DEFAULT_SAMPLE_RATE", "F", "INTERNAL_LOG_EVENT_TYPE", "JSON_PARSING_ERROR_MESSAGE", "USER_LOG_EVENT_TYPE", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m171692a() {
            return C55163a.f218362f;
        }

        public Companion() {
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f218367d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f218368d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f218369d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: ni0.a$e */
    public static final class e extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Pair<C19435m, String> f218371e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Pair<C19435m, String> pair) {
            super(2);
            this.f218371e = pair;
        }

        /* renamed from: a */
        public final void m171693a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            C55163a.this.m171690h().mo64080a(eventBatchWriter, C55163a.this.m171691i(this.f218371e.m122970e(), datadogContext, C55163a.this.rumContextProvider.m188160a(datadogContext)), EnumC27078c.DEFAULT);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m171693a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f218372d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final g f218373d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final h f218374d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    /* compiled from: WebViewLogEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ni0.a$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f218375d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "The bundled web log event could not be deserialized";
        }
    }

    public C55163a(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC27076a<C19435m> userLogsWriter, @NotNull C60261c rumContextProvider, float f14) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(userLogsWriter, "userLogsWriter");
        Intrinsics.checkNotNullParameter(rumContextProvider, "rumContextProvider");
        this.sdkCore = sdkCore;
        this.userLogsWriter = userLogsWriter;
        this.rumContextProvider = rumContextProvider;
        this.sampler = new C40418b(f14);
    }

    /* renamed from: e */
    public final void m171687e(C19435m event, DatadogContext datadogContext) {
        String str = "version:" + datadogContext.getVersion() + ",env:" + datadogContext.getEnv();
        String strMo53949o = null;
        try {
            AbstractC19433k abstractC19433kM53965D = event.m53965D("ddtags");
            if (abstractC19433kM53965D != null) {
                strMo53949o = abstractC19433kM53965D.mo53949o();
            }
        } catch (ClassCastException e14) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), b.f218367d, e14, false, null, 48, null);
        } catch (IllegalStateException e15) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), c.f218368d, e15, false, null, 48, null);
        } catch (UnsupportedOperationException e16) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), d.f218369d, e16, false, null, 48, null);
        }
        if (strMo53949o == null || strMo53949o.length() == 0) {
            event.m53962A("ddtags", str);
            return;
        }
        event.m53962A("ddtags", str + "," + strMo53949o);
    }

    @Override // mi0.InterfaceC52272d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo164381a(@NotNull Pair<C19435m, String> event) {
        InterfaceC21724d feature;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(event.m122971f(), "log") && this.sampler.mo121399b(Unit.f159932a) && (feature = this.sdkCore.getFeature("web-logs")) != null) {
            InterfaceC21724d.a.m63809a(feature, false, new e(event), 1, null);
        }
    }

    /* renamed from: g */
    public final void m171689g(C19435m event, DatadogContext datadogContext) {
        try {
            AbstractC19433k abstractC19433kM53965D = event.m53965D("date");
            if (abstractC19433kM53965D != null) {
                event.m53975y("date", Long.valueOf(abstractC19433kM53965D.mo53947m() + datadogContext.getTime().getServerTimeOffsetMs()));
            }
        } catch (ClassCastException e14) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), f.f218372d, e14, false, null, 48, null);
        } catch (IllegalStateException e15) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), g.f218373d, e15, false, null, 48, null);
        } catch (NumberFormatException e16) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), h.f218374d, e16, false, null, 48, null);
        } catch (UnsupportedOperationException e17) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), i.f218375d, e17, false, null, 48, null);
        }
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC27076a<C19435m> m171690h() {
        return this.userLogsWriter;
    }

    /* renamed from: i */
    public final C19435m m171691i(C19435m event, DatadogContext datadogContext, RumContext rumContext) {
        m171687e(event, datadogContext);
        m171689g(event, datadogContext);
        if (rumContext != null) {
            event.m53962A("application_id", rumContext.getApplicationId());
            event.m53962A("session_id", rumContext.getSessionId());
        }
        return event;
    }
}

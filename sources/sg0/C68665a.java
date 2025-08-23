package sg0;

import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import eh0.ResourceTiming;
import hf0.C32016b;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import nh0.InterfaceC55127a;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import ug0.C75603b;
import wh0.C79469a;
import zg0.C87222a;
import zg0.InterfaceC87227f;

/* compiled from: DatadogEventListener.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001:\u00018B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\fJ!\u0010#\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\fJ\u001f\u0010(\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\fJ\u001f\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\fJ\u001f\u00102\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u00105J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010\u000b\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010@R\u0016\u0010\u000f\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010@R\u0016\u0010\u0014\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010D\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010@R\u0016\u0010F\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010@R\u0016\u0010H\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010@R\u0016\u0010J\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010@R\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010@R\u0016\u0010N\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010@R\u0016\u0010P\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010@R\u0016\u0010R\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010@¨\u0006S"}, m122960d2 = {"Lsg0/a;", "Lokhttp3/EventListener;", "Lbf0/b;", "sdkCore", "Lwh0/a;", Element.JSON_PROPERTY_KEY, "<init>", "(Lbf0/b;Lwh0/a;)V", "Lokhttp3/Call;", "call", "", "callStart", "(Lokhttp3/Call;)V", "", "domainName", "dnsStart", "(Lokhttp3/Call;Ljava/lang/String;)V", "", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Lokhttp3/Call;Ljava/lang/String;Ljava/util/List;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "Ljava/net/Proxy;", "proxy", "connectStart", "(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "Lokhttp3/Protocol;", "protocol", "connectEnd", "(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;)V", "secureConnectStart", "Lokhttp3/Handshake;", "handshake", "secureConnectEnd", "(Lokhttp3/Call;Lokhttp3/Handshake;)V", "responseHeadersStart", "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "responseHeadersEnd", "(Lokhttp3/Call;Lokhttp3/Response;)V", "responseBodyStart", "", "byteCount", "responseBodyEnd", "(Lokhttp3/Call;J)V", "callEnd", "Ljava/io/IOException;", "ioe", "callFailed", "(Lokhttp3/Call;Ljava/io/IOException;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "b", "Leh0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Leh0/a;", "Lbf0/b;", "getSdkCore$dd_sdk_android_okhttp_release", "()Lbf0/b;", "Lwh0/a;", "getKey$dd_sdk_android_okhttp_release", "()Lwh0/a;", "J", "d", "e", PhoneLaunchActivity.TAG, "connStart", "g", "connEnd", "h", "sslStart", "i", "sslEnd", "j", "headersStart", "k", "headersEnd", "l", "bodyStart", "m", "bodyEnd", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sg0.a */
/* loaded from: classes17.dex */
public final class C68665a extends EventListener {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6449b sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C79469a key;

    /* renamed from: c, reason: from kotlin metadata */
    public long callStart;

    /* renamed from: d, reason: from kotlin metadata */
    public long dnsStart;

    /* renamed from: e, reason: from kotlin metadata */
    public long dnsEnd;

    /* renamed from: f, reason: from kotlin metadata */
    public long connStart;

    /* renamed from: g, reason: from kotlin metadata */
    public long connEnd;

    /* renamed from: h, reason: from kotlin metadata */
    public long sslStart;

    /* renamed from: i, reason: from kotlin metadata */
    public long sslEnd;

    /* renamed from: j, reason: from kotlin metadata */
    public long headersStart;

    /* renamed from: k, reason: from kotlin metadata */
    public long headersEnd;

    /* renamed from: l, reason: from kotlin metadata */
    public long bodyStart;

    /* renamed from: m, reason: from kotlin metadata */
    public long bodyEnd;

    /* compiled from: DatadogEventListener.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lsg0/a$a;", "Lokhttp3/EventListener$Factory;", "", "sdkInstanceName", "<init>", "(Ljava/lang/String;)V", "Lokhttp3/Call;", "call", "Lokhttp3/EventListener;", "create", "(Lokhttp3/Call;)Lokhttp3/EventListener;", "Lhf0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhf0/b;", "sdkCoreReference", "b", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sg0.a$a */
    public static final class a implements EventListener.Factory {

        /* renamed from: c */
        @NotNull
        public static final EventListener f275154c = new C90126a();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C32016b sdkCoreReference;

        /* compiled from: DatadogEventListener.kt */
        @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"sg0/a$a$a", "Lokhttp3/EventListener;", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: sg0.a$a$a, reason: collision with other inner class name */
        public static final class C90126a extends EventListener {
        }

        /* compiled from: DatadogEventListener.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: sg0.a$a$c */
        public static final class c extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ Call f275156d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Call call) {
                super(0);
                this.f275156d = call;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "No SDK instance is available, skipping tracking timing information of request with url " + this.f275156d.request().url() + TypeaheadConstants.DOT_VALUE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // okhttp3.EventListener.Factory
        @NotNull
        public EventListener create(@NotNull Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            C79469a c79469aM236886a = C75603b.m236886a(call.request(), true);
            InterfaceC6449b interfaceC6449bM94801a = this.sdkCoreReference.m94801a();
            if (interfaceC6449bM94801a != null) {
                return new C68665a(interfaceC6449bM94801a, c79469aM236886a);
            }
            InterfaceC6448a.b.m28025a(InterfaceC6448a.INSTANCE.m28024a(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new c(call), null, false, null, 56, null);
            return f275154c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str) {
            this.sdkCoreReference = new C32016b(str, null, 2, 0 == true ? 1 : 0);
        }

        public /* synthetic */ a(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str);
        }
    }

    public C68665a(@NotNull InterfaceC6449b sdkCore, @NotNull C79469a key) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(key, "key");
        this.sdkCore = sdkCore;
        this.key = key;
    }

    /* renamed from: a */
    public final ResourceTiming m214650a() {
        long j14;
        Pair pairM122991a;
        long j15 = this.dnsStart;
        Pair pairM122991a2 = j15 == 0 ? TuplesKt.m122991a(0L, 0L) : TuplesKt.m122991a(Long.valueOf(j15 - this.callStart), Long.valueOf(this.dnsEnd - this.dnsStart));
        long jLongValue = ((Number) pairM122991a2.m122967a()).longValue();
        long jLongValue2 = ((Number) pairM122991a2.m122968b()).longValue();
        long j16 = this.connStart;
        Pair pairM122991a3 = j16 == 0 ? TuplesKt.m122991a(0L, 0L) : TuplesKt.m122991a(Long.valueOf(j16 - this.callStart), Long.valueOf(this.connEnd - this.connStart));
        long jLongValue3 = ((Number) pairM122991a3.m122967a()).longValue();
        long jLongValue4 = ((Number) pairM122991a3.m122968b()).longValue();
        long j17 = this.sslStart;
        if (j17 == 0) {
            pairM122991a = TuplesKt.m122991a(0L, 0L);
            j14 = 0;
        } else {
            j14 = 0;
            pairM122991a = TuplesKt.m122991a(Long.valueOf(j17 - this.callStart), Long.valueOf(this.sslEnd - this.sslStart));
        }
        long jLongValue5 = ((Number) pairM122991a.m122967a()).longValue();
        long jLongValue6 = ((Number) pairM122991a.m122968b()).longValue();
        long j18 = this.headersStart;
        Pair pairM122991a4 = j18 == j14 ? TuplesKt.m122991a(0L, 0L) : TuplesKt.m122991a(Long.valueOf(j18 - this.callStart), Long.valueOf(this.headersEnd - this.headersStart));
        long jLongValue7 = ((Number) pairM122991a4.m122967a()).longValue();
        long jLongValue8 = ((Number) pairM122991a4.m122968b()).longValue();
        long j19 = this.bodyStart;
        Pair pairM122991a5 = j19 == j14 ? TuplesKt.m122991a(0L, 0L) : TuplesKt.m122991a(Long.valueOf(j19 - this.callStart), Long.valueOf(this.bodyEnd - this.bodyStart));
        return new ResourceTiming(jLongValue, jLongValue2, jLongValue3, jLongValue4, jLongValue5, jLongValue6, jLongValue7, jLongValue8, ((Number) pairM122991a5.m122967a()).longValue(), ((Number) pairM122991a5.m122968b()).longValue());
    }

    /* renamed from: b */
    public final void m214651b() {
        ResourceTiming resourceTimingM214650a = m214650a();
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55127a interfaceC55127a = interfaceC87227fM274015a instanceof InterfaceC55127a ? (InterfaceC55127a) interfaceC87227fM274015a : null;
        if (interfaceC55127a != null) {
            interfaceC55127a.mo171529A(this.key, resourceTimingM214650a);
        }
    }

    /* renamed from: c */
    public final void m214652c() {
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55127a interfaceC55127a = interfaceC87227fM274015a instanceof InterfaceC55127a ? (InterfaceC55127a) interfaceC87227fM274015a : null;
        if (interfaceC55127a != null) {
            interfaceC55127a.mo171534t(this.key);
        }
    }

    @Override // okhttp3.EventListener
    public void callEnd(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.callEnd(call);
        m214651b();
    }

    @Override // okhttp3.EventListener
    public void callFailed(@NotNull Call call, @NotNull IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        super.callFailed(call, ioe);
        m214651b();
    }

    @Override // okhttp3.EventListener
    public void callStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.callStart(call);
        m214652c();
        this.callStart = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, Protocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        this.connEnd = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectStart(call, inetSocketAddress, proxy);
        m214652c();
        this.connStart = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(@NotNull Call call, @NotNull String domainName, @NotNull List<? extends InetAddress> inetAddressList) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
        super.dnsEnd(call, domainName, inetAddressList);
        this.dnsEnd = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void dnsStart(@NotNull Call call, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        super.dnsStart(call, domainName);
        m214652c();
        this.dnsStart = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.responseBodyEnd(call, byteCount);
        this.bodyEnd = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.responseBodyStart(call);
        m214652c();
        this.bodyStart = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        super.responseHeadersEnd(call, response);
        this.headersEnd = this.sdkCore.mo28031i().getDeviceTimeNs();
        if (response.code() >= 400) {
            m214651b();
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.responseHeadersStart(call);
        m214652c();
        this.headersStart = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(@NotNull Call call, Handshake handshake) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.secureConnectEnd(call, handshake);
        this.sslEnd = this.sdkCore.mo28031i().getDeviceTimeNs();
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.secureConnectStart(call);
        m214652c();
        this.sslStart = this.sdkCore.mo28031i().getDeviceTimeNs();
    }
}

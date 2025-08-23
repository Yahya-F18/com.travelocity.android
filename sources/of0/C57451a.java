package of0;

import android.net.TrafficStats;
import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import cg0.InterfaceC8152a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import ef0.InterfaceC24677c;
import ef0.Request;
import ef0.RequestExecutionContext;
import ff0.RawBatchEvent;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import of0.AbstractC57461k;
import og0.InterfaceC57475f;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import qg0.C62322c;
import uf0.BatchId;

/* compiled from: DataOkHttpUploader.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b \b\u0000\u0018\u0000 /2\u00020\u0001:\u0001\u001aB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u0002012\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010I\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010P\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010O\u001a\u0004\bL\u0010A¨\u0006Q"}, m122960d2 = {"Lof0/a;", "Lof0/d;", "Lef0/c;", "requestFactory", "Lbf0/a;", "internalLogger", "Lokhttp3/Call$Factory;", "callFactory", "", "sdkVersion", "Lcg0/a;", "androidInfoProvider", "Log0/f;", "executionTimer", "<init>", "(Lef0/c;Lbf0/a;Lokhttp3/Call$Factory;Ljava/lang/String;Lcg0/a;Log0/f;)V", "Lcf0/a;", "context", "", "Lff0/f;", "batch", "", "batchMeta", "Luf0/e;", "batchId", "Lof0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Ljava/util/List;[BLuf0/e;)Lof0/k;", "batchID", "Lef0/b;", "l", "(Luf0/e;)Lef0/b;", "Lef0/a;", ReqResponseLog.KEY_REQUEST, "e", "(Lef0/a;)Lof0/k;", "Lokhttp3/Request;", "d", "(Lef0/a;)Lokhttp3/Request;", "value", "n", "(Ljava/lang/String;)Ljava/lang/String;", "", "j", "(Ljava/lang/String;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "(C)Z", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "m", "(ILef0/a;)Lof0/k;", "Lef0/c;", "getRequestFactory", "()Lef0/c;", "b", "Lbf0/a;", "g", "()Lbf0/a;", "Lokhttp3/Call$Factory;", "getCallFactory", "()Lokhttp3/Call$Factory;", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Lcg0/a;", PhoneLaunchActivity.TAG, "()Lcg0/a;", "Log0/f;", "getExecutionTimer", "()Log0/f;", "I", "attempts", "Lof0/k;", "previousUploadStatus", "i", "Luf0/e;", "previousUploadedBatchId", "Lkotlin/Lazy;", "userAgent", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: of0.a */
/* loaded from: classes17.dex */
public final class C57451a implements InterfaceC57454d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24677c requestFactory;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Call.Factory callFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String sdkVersion;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8152a androidInfoProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC57475f executionTimer;

    /* renamed from: g, reason: from kotlin metadata */
    public volatile int attempts;

    /* renamed from: h, reason: from kotlin metadata */
    public volatile AbstractC57461k previousUploadStatus;

    /* renamed from: i, reason: from kotlin metadata */
    public volatile BatchId previousUploadedBatchId;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy userAgent;

    /* compiled from: DataOkHttpUploader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f228299d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Ignoring provided User-Agent header, because it is reserved.";
        }
    }

    /* compiled from: DataOkHttpUploader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ int f228300d;

        /* renamed from: e */
        public final /* synthetic */ Request f228301e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, Request request) {
            super(0);
            this.f228300d = i14;
            this.f228301e = request;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unexpected status code " + this.f228300d + " on upload request: " + this.f228301e.getDescription();
        }
    }

    /* compiled from: DataOkHttpUploader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f228302d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to create the request, probably due to bad data format. The batch will be dropped.";
        }
    }

    /* compiled from: DataOkHttpUploader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lof0/k;", "g", "()Lof0/k;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: of0.a$e */
    public static final class e extends Lambda implements Function0<AbstractC57461k> {

        /* renamed from: e */
        public final /* synthetic */ Request f228304e;

        /* renamed from: f */
        public final /* synthetic */ DatadogContext f228305f;

        /* compiled from: DataOkHttpUploader.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: of0.a$e$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ DatadogContext f228306d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatadogContext datadogContext) {
                super(0);
                this.f228306d = datadogContext;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Unable to find host for site " + this.f228306d.getSite() + "; we will retry later.";
            }
        }

        /* compiled from: DataOkHttpUploader.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: of0.a$e$b */
        public static final class b extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final b f228307d = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Unable to execute the request; we will retry later.";
            }
        }

        /* compiled from: DataOkHttpUploader.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: of0.a$e$c */
        public static final class c extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final c f228308d = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Unable to execute the request; we will retry later.";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Request request, DatadogContext datadogContext) {
            super(0);
            this.f228304e = request;
            this.f228305f = datadogContext;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC57461k invoke() {
            try {
                return C57451a.this.m179466e(this.f228304e);
            } catch (UnknownHostException e14) {
                InterfaceC6448a.b.m28025a(C57451a.this.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new a(this.f228305f), e14, false, null, 48, null);
                return new AbstractC57461k.b(e14);
            } catch (IOException e15) {
                InterfaceC6448a.b.m28025a(C57451a.this.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, b.f228307d, e15, false, null, 48, null);
                return new AbstractC57461k.g(e15);
            } catch (Throwable th4) {
                InterfaceC6448a.b.m28025a(C57451a.this.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, c.f228308d, th4, false, null, 48, null);
                return new AbstractC57461k.j(th4);
            }
        }
    }

    /* compiled from: DataOkHttpUploader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.a$f */
    public static final class f extends Lambda implements Function0<String> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() throws IOException {
            String strM179475n = C57451a.this.m179475n(System.getProperty(TypeAheadRepository.OS_AGENT_KEY));
            C57451a c57451a = C57451a.this;
            if (!StringsKt.m130339n0(strM179475n)) {
                return strM179475n;
            }
            return "Datadog/" + c57451a.getSdkVersion() + " (Linux; U; Android " + c57451a.getAndroidInfoProvider().getOsVersion() + "; " + c57451a.getAndroidInfoProvider().getDeviceModel() + " Build/" + c57451a.getAndroidInfoProvider().getDeviceBuildId() + ")";
        }
    }

    public C57451a(@NotNull InterfaceC24677c requestFactory, @NotNull InterfaceC6448a internalLogger, @NotNull Call.Factory callFactory, @NotNull String sdkVersion, @NotNull InterfaceC8152a androidInfoProvider, @NotNull InterfaceC57475f executionTimer) {
        Intrinsics.checkNotNullParameter(requestFactory, "requestFactory");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(androidInfoProvider, "androidInfoProvider");
        Intrinsics.checkNotNullParameter(executionTimer, "executionTimer");
        this.requestFactory = requestFactory;
        this.internalLogger = internalLogger;
        this.callFactory = callFactory;
        this.sdkVersion = sdkVersion;
        this.androidInfoProvider = androidInfoProvider;
        this.executionTimer = executionTimer;
        this.attempts = 1;
        this.userAgent = LazyKt__LazyJVMKt.m122956b(new f());
    }

    @Override // of0.InterfaceC57454d
    @NotNull
    /* renamed from: a */
    public AbstractC57461k mo179464a(@NotNull DatadogContext context, @NotNull List<RawBatchEvent> batch, byte[] batchMeta, BatchId batchId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(batch, "batch");
        RequestExecutionContext requestExecutionContextM179473l = m179473l(batchId);
        try {
            Request requestMo72982a = this.requestFactory.mo72982a(context, requestExecutionContextM179473l, batch, batchMeta);
            if (requestMo72982a == null) {
                return new AbstractC57461k.h(null);
            }
            AbstractC57461k abstractC57461k = (AbstractC57461k) this.executionTimer.mo179542a(new e(requestMo72982a, context));
            abstractC57461k.m179496f(requestMo72982a.getDescription(), requestMo72982a.getBody().length, this.internalLogger, requestExecutionContextM179473l.getAttemptNumber(), requestMo72982a.getId());
            this.previousUploadStatus = abstractC57461k;
            return abstractC57461k;
        } catch (Exception e14) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), d.f228302d, e14, false, null, 48, null);
            return new AbstractC57461k.h(e14);
        }
    }

    /* renamed from: d */
    public final okhttp3.Request m179465d(Request request) {
        Request.Builder builderPost = new Request.Builder().url(request.getUrl()).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, request.getBody(), request.getContentType() == null ? null : MediaType.INSTANCE.parse(request.getContentType()), 0, 0, 6, (Object) null));
        for (Map.Entry<String, String> entry : request.m72977d().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = key.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, "user-agent")) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, b.f228299d, null, false, null, 56, null);
            } else {
                builderPost.addHeader(key, value);
            }
        }
        builderPost.addHeader("User-Agent", m179470i());
        return builderPost.build();
    }

    /* renamed from: e */
    public final AbstractC57461k m179466e(ef0.Request request) throws IOException {
        Object next;
        Iterator<T> it = request.m72977d().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A((String) ((Map.Entry) next).getKey(), "DD-API-KEY", true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        String str = entry != null ? (String) entry.getValue() : null;
        if (str != null && (str.length() == 0 || !m179471j(str))) {
            return new AbstractC57461k.f(0);
        }
        okhttp3.Request requestM179465d = m179465d(request);
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "currentThread()");
        TrafficStats.setThreadStatsTag((int) C62322c.m194185a(threadCurrentThread));
        Response responseExecute = FirebasePerfOkHttpClient.execute(this.callFactory.newCall(requestM179465d));
        responseExecute.close();
        return m179474m(responseExecute.code(), request);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC8152a getAndroidInfoProvider() {
        return this.androidInfoProvider;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC6448a getInternalLogger() {
        return this.internalLogger;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* renamed from: i */
    public final String m179470i() {
        return (String) this.userAgent.getValue();
    }

    /* renamed from: j */
    public final boolean m179471j(String value) {
        for (int i14 = 0; i14 < value.length(); i14++) {
            if (!m179472k(value.charAt(i14))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public final boolean m179472k(char c14) {
        if (c14 != '\t') {
            return ' ' <= c14 && c14 < 127;
        }
        return true;
    }

    /* renamed from: l */
    public final RequestExecutionContext m179473l(BatchId batchID) {
        Integer numValueOf = null;
        if (batchID == null || this.previousUploadedBatchId == null || !Intrinsics.m123810e(this.previousUploadedBatchId, batchID)) {
            this.attempts = 1;
        } else {
            this.attempts++;
            AbstractC57461k abstractC57461k = this.previousUploadStatus;
            if (abstractC57461k != null) {
                numValueOf = Integer.valueOf(abstractC57461k.getCom.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String());
            }
        }
        this.previousUploadedBatchId = batchID;
        return new RequestExecutionContext(this.attempts, numValueOf);
    }

    /* renamed from: m */
    public final AbstractC57461k m179474m(int code, ef0.Request request) {
        if (code == 202) {
            return new AbstractC57461k.i(code);
        }
        if (code != 403) {
            if (code != 408) {
                if (code != 413) {
                    if (code != 429) {
                        if (code != 500 && code != 507) {
                            if (code != 400) {
                                if (code != 401) {
                                    switch (code) {
                                        case 502:
                                        case 503:
                                        case 504:
                                            break;
                                        default:
                                            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new c(code, request), null, false, null, 56, null);
                                            return new AbstractC57461k.k(code);
                                    }
                                }
                            }
                        }
                        return new AbstractC57461k.e(code);
                    }
                }
                return new AbstractC57461k.c(code);
            }
            return new AbstractC57461k.d(code);
        }
        return new AbstractC57461k.f(code);
    }

    /* renamed from: n */
    public final String m179475n(String value) throws IOException {
        String string;
        if (value != null) {
            StringBuilder sb4 = new StringBuilder();
            int length = value.length();
            for (int i14 = 0; i14 < length; i14++) {
                char cCharAt = value.charAt(i14);
                if (m179472k(cCharAt)) {
                    sb4.append(cCharAt);
                }
            }
            string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }
}

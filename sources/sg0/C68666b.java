package sg0;

import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import bi0.EnumC6596d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import fs3.InterfaceC27987b;
import fs3.InterfaceC27988c;
import fs3.InterfaceC27989d;
import hf0.InterfaceC32015a;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kg0.InterfaceC40419c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import nh0.InterfaceC55127a;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import ug0.C75602a;
import ug0.C75603b;
import wg0.C79443b;
import wh0.C79469a;
import xg0.C82817g;
import xg0.InterfaceC82813c;
import zg0.C87222a;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;
import zg0.InterfaceC87227f;
import zg0.InterfaceC87229h;

/* compiled from: DatadogInterceptor.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 C2\u00020\u0001:\u0002DEB{\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u001e\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010&\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u0004\u0018\u00010**\u000201H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u001d2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J=\u00108\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0011H\u0010¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020<H\u0010¢\u0006\u0004\b=\u0010>R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006F"}, m122960d2 = {"Lsg0/b;", "Lxg0/g;", "", "sdkInstanceName", "", "", "Lbi0/d;", "tracedHosts", "Lxg0/c;", "tracedRequestListener", "Lzg0/h;", "rumResourceAttributesProvider", "Lkg0/c;", "Lfs3/b;", "traceSampler", "Lsg0/d;", "traceContextInjection", "", "redacted404ResourceName", "Lkotlin/Function2;", "Lbf0/b;", "Lfs3/d;", "localTracerFactory", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lxg0/c;Lzg0/h;Lkg0/c;Lsg0/d;ZLkotlin/jvm/functions/Function2;)V", "Ldf0/e;", "sdkCore", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "span", "isSampled", "", "u", "(Ldf0/e;Lokhttp3/Request;Lokhttp3/Response;Lfs3/b;Z)V", "", "throwable", "N", "(Lbf0/b;Lokhttp3/Request;Ljava/lang/Throwable;)V", "Lbf0/a;", "internalLogger", "", "M", "(Lokhttp3/Response;Lbf0/a;)Ljava/lang/Long;", "method", "Lzg0/j;", "O", "(Ljava/lang/String;Lbf0/a;)Lzg0/j;", "Lokhttp3/ResponseBody;", "L", "(Lokhttp3/ResponseBody;)Ljava/lang/Long;", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "A", "(Ldf0/e;Lokhttp3/Request;Lfs3/b;Lokhttp3/Response;Ljava/lang/Throwable;)V", PhoneLaunchActivity.TAG, "()Z", "Lhf0/a;", "B", "(Lhf0/a;)V", "o", "Lzg0/h;", "getRumResourceAttributesProvider$dd_sdk_android_okhttp_release", "()Lzg0/h;", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sg0.b */
/* loaded from: classes17.dex */
public class C68666b extends C82817g {

    /* renamed from: q */
    @NotNull
    public static final Set<String> f275158q = C41081x.m123634j("text/event-stream", "application/grpc", "application/grpc+proto", "application/grpc+json");

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC87229h rumResourceAttributesProvider;

    /* compiled from: DatadogInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sg0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f275161d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to peek response body.";
        }
    }

    /* compiled from: DatadogInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sg0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f275162d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to peek response body.";
        }
    }

    /* compiled from: DatadogInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sg0.b$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f275163d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to peek response body.";
        }
    }

    /* compiled from: DatadogInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sg0.b$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f275164d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f275164d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You set up a DatadogInterceptor for %s, but RUM features are disabled. Make sure you initialized the Datadog SDK with a valid Application Id, and that RUM features are enabled.", Arrays.copyOf(new Object[]{this.f275164d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: DatadogInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sg0.b$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f275165d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f275165d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unsupported HTTP method %s reported by OkHttp instrumentation, using GET instead", Arrays.copyOf(new Object[]{this.f275165d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C68666b(String str, @NotNull Map<String, ? extends Set<? extends EnumC6596d>> tracedHosts, @NotNull InterfaceC82813c tracedRequestListener, @NotNull InterfaceC87229h rumResourceAttributesProvider, @NotNull InterfaceC40419c<InterfaceC27987b> traceSampler, @NotNull EnumC68668d traceContextInjection, boolean z14, @NotNull Function2<? super InterfaceC6449b, ? super Set<? extends EnumC6596d>, ? extends InterfaceC27989d> localTracerFactory) {
        super(str, tracedHosts, tracedRequestListener, "rum", traceSampler, traceContextInjection, z14, localTracerFactory);
        Intrinsics.checkNotNullParameter(tracedHosts, "tracedHosts");
        Intrinsics.checkNotNullParameter(tracedRequestListener, "tracedRequestListener");
        Intrinsics.checkNotNullParameter(rumResourceAttributesProvider, "rumResourceAttributesProvider");
        Intrinsics.checkNotNullParameter(traceSampler, "traceSampler");
        Intrinsics.checkNotNullParameter(traceContextInjection, "traceContextInjection");
        Intrinsics.checkNotNullParameter(localTracerFactory, "localTracerFactory");
        this.rumResourceAttributesProvider = rumResourceAttributesProvider;
    }

    @Override // xg0.C82817g
    /* renamed from: A */
    public void mo214653A(@NotNull InterfaceC21725e sdkCore, @NotNull Request request, InterfaceC27987b span, Response response, Throwable throwable) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(request, "request");
        super.mo214653A(sdkCore, request, span, response, throwable);
        if (sdkCore.getFeature("rum") != null) {
            if (response != null) {
                m214660u(sdkCore, request, response, span, span != null);
                return;
            }
            if (throwable == null) {
                throwable = new IllegalStateException("The request ended with no response nor any exception.");
            }
            m214657N(sdkCore, request, throwable);
        }
    }

    @Override // xg0.C82817g
    /* renamed from: B */
    public void mo214654B(@NotNull InterfaceC32015a sdkCore) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        super.mo214654B(sdkCore);
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(sdkCore);
        InterfaceC55127a interfaceC55127a = interfaceC87227fM274015a instanceof InterfaceC55127a ? (InterfaceC55127a) interfaceC87227fM274015a : null;
        if (interfaceC55127a != null) {
            interfaceC55127a.mo171532h();
        }
    }

    /* renamed from: L */
    public final Long m214655L(ResponseBody responseBody) {
        long contentLength = responseBody.getContentLength();
        if (contentLength <= 0) {
            return null;
        }
        return Long.valueOf(contentLength);
    }

    /* renamed from: M */
    public final Long m214656M(Response response, InterfaceC6448a internalLogger) {
        String str;
        MediaType mediaType;
        try {
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null || (mediaType = responseBodyBody.get$contentType()) == null) {
                str = null;
            } else {
                str = mediaType.type() + AgentHeaderCreator.AGENT_DIVIDER + mediaType.subtype();
            }
            boolean zK0 = CollectionsKt.m123339k0(f275158q, str);
            String strHeader = response.header("Sec-WebSocket-Accept", null);
            boolean z14 = strHeader == null || StringsKt.m130339n0(strHeader);
            if (responseBodyBody != null && !zK0 && z14) {
                Long lM214655L = m214655L(responseBodyBody);
                return lM214655L == null ? m214655L(response.peekBody(33554432L)) : lM214655L;
            }
            return null;
        } catch (IOException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, c.f275161d, e14, false, null, 48, null);
            return null;
        } catch (IllegalArgumentException e15) {
            InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), e.f275163d, e15, false, null, 48, null);
            return null;
        } catch (IllegalStateException e16) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, d.f275162d, e16, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: N */
    public final void m214657N(InterfaceC6449b sdkCore, Request request, Throwable throwable) {
        C79469a c79469aM236886a = C75603b.m236886a(request, false);
        String strMethod = request.method();
        String url = request.url().getUrl();
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(sdkCore);
        InterfaceC55127a interfaceC55127a = interfaceC87227fM274015a instanceof InterfaceC55127a ? (InterfaceC55127a) interfaceC87227fM274015a : null;
        if (interfaceC55127a != null) {
            String str = String.format(Locale.US, "OkHttp request error %s %s", Arrays.copyOf(new Object[]{strMethod, url}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            interfaceC55127a.mo171533o(c79469aM236886a, null, str, EnumC87226e.NETWORK, throwable, this.rumResourceAttributesProvider.onProvideAttributes(request, null, throwable));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: O */
    public final EnumC87231j m214658O(String method, InterfaceC6448a internalLogger) {
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String upperCase = method.toUpperCase(US);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -531492226:
                if (upperCase.equals("OPTIONS")) {
                    return EnumC87231j.OPTIONS;
                }
                break;
            case 70454:
                if (upperCase.equals("GET")) {
                    return EnumC87231j.GET;
                }
                break;
            case 79599:
                if (upperCase.equals("PUT")) {
                    return EnumC87231j.PUT;
                }
                break;
            case 2213344:
                if (upperCase.equals("HEAD")) {
                    return EnumC87231j.HEAD;
                }
                break;
            case 2461856:
                if (upperCase.equals("POST")) {
                    return EnumC87231j.POST;
                }
                break;
            case 75900968:
                if (upperCase.equals("PATCH")) {
                    return EnumC87231j.PATCH;
                }
                break;
            case 80083237:
                if (upperCase.equals("TRACE")) {
                    return EnumC87231j.TRACE;
                }
                break;
            case 1669334218:
                if (upperCase.equals("CONNECT")) {
                    return EnumC87231j.CONNECT;
                }
                break;
            case 2012838315:
                if (upperCase.equals(HttpConstants.Methods.DELETE)) {
                    return EnumC87231j.DELETE;
                }
                break;
        }
        InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new g(method), null, false, null, 56, null);
        return EnumC87231j.GET;
    }

    @Override // xg0.C82817g
    /* renamed from: f */
    public boolean mo214659f() {
        InterfaceC6449b interfaceC6449bM94801a = getSdkCoreReference().m94801a();
        InterfaceC21725e interfaceC21725e = interfaceC6449bM94801a instanceof InterfaceC21725e ? (InterfaceC21725e) interfaceC6449bM94801a : null;
        return (interfaceC21725e != null ? interfaceC21725e.getFeature("rum") : null) == null;
    }

    @Override // xg0.C82817g, okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        String str;
        InterfaceC6448a interfaceC6448aM28024a;
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC6449b interfaceC6449bM94801a = getSdkCoreReference().m94801a();
        InterfaceC21725e interfaceC21725e = interfaceC6449bM94801a instanceof InterfaceC21725e ? (InterfaceC21725e) interfaceC6449bM94801a : null;
        if ((interfaceC21725e != null ? interfaceC21725e.getFeature("rum") : null) != null) {
            Request request = chain.request();
            String url = request.url().getUrl();
            EnumC87231j enumC87231jM214658O = m214658O(request.method(), interfaceC21725e.getInternalLogger());
            C79469a c79469aM236886a = C75603b.m236886a(request, true);
            InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(interfaceC21725e);
            InterfaceC55127a interfaceC55127a = interfaceC87227fM274015a instanceof InterfaceC55127a ? (InterfaceC55127a) interfaceC87227fM274015a : null;
            if (interfaceC55127a != null) {
                InterfaceC55127a.a.m171535a(interfaceC55127a, c79469aM236886a, enumC87231jM214658O, url, null, 8, null);
            }
        } else {
            if (getSdkInstanceName() == null) {
                str = "Default SDK instance";
            } else {
                str = "SDK instance with name=" + getSdkInstanceName();
            }
            if (interfaceC21725e == null || (interfaceC6448aM28024a = interfaceC21725e.getInternalLogger()) == null) {
                interfaceC6448aM28024a = InterfaceC6448a.INSTANCE.m28024a();
            }
            InterfaceC6448a.b.m28025a(interfaceC6448aM28024a, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new f(str), null, false, null, 56, null);
        }
        return super.intercept(chain);
    }

    /* renamed from: u */
    public final void m214660u(InterfaceC21725e sdkCore, Request request, Response response, InterfaceC27987b span, boolean isSampled) {
        Map mapM123590j;
        C79469a c79469aM236886a = C75603b.m236886a(request, false);
        int iCode = response.code();
        String strHeader$default = Response.header$default(response, HttpConstants.Headers.CONTENT_TYPE, null, 2, null);
        EnumC87230i enumC87230iM274039a = strHeader$default == null ? EnumC87230i.NATIVE : EnumC87230i.INSTANCE.m274039a(strHeader$default);
        if (!isSampled || span == null) {
            mapM123590j = C41077t.m123590j();
        } else {
            InterfaceC27988c interfaceC27988cMo83370e = span.mo83370e();
            Intrinsics.checkNotNullExpressionValue(interfaceC27988cMo83370e, "span.context()");
            Pair pairM122991a = TuplesKt.m122991a("_dd.trace_id", C79443b.m250558a(interfaceC27988cMo83370e));
            Pair pairM122991a2 = TuplesKt.m122991a("_dd.span_id", span.mo83370e().mo33973b());
            Float fMo121398a = m261423o().mo121398a();
            mapM123590j = C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("_dd.rule_psr", Float.valueOf((fMo121398a != null ? fMo121398a.floatValue() : 0.0f) / 100.0f)));
        }
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(sdkCore);
        InterfaceC55127a interfaceC55127a = interfaceC87227fM274015a instanceof InterfaceC55127a ? (InterfaceC55127a) interfaceC87227fM274015a : null;
        if (interfaceC55127a != null) {
            interfaceC55127a.mo171530c(c79469aM236886a, Integer.valueOf(iCode), m214656M(response, sdkCore.getInternalLogger()), enumC87230iM274039a, C41077t.m123597q(mapM123590j, this.rumResourceAttributesProvider.onProvideAttributes(request, response, null)));
        }
    }

    /* compiled from: DatadogInterceptor.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\b\u0010\tB\u0017\b\u0016\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lsg0/b$a;", "Lxg0/g$b;", "Lsg0/b;", "", "", "", "Lbi0/d;", "tracedHostsWithHeaderType", "<init>", "(Ljava/util/Map;)V", "", "tracedHosts", "(Ljava/util/List;)V", "h", "()Lsg0/b;", "Lzg0/h;", "rumResourceAttributesProvider", "i", "(Lzg0/h;)Lsg0/b$a;", "Lzg0/h;", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sg0.b$a */
    public static final class a extends C82817g.b<C68666b, a> {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public InterfaceC87229h rumResourceAttributesProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Map<String, ? extends Set<? extends EnumC6596d>> tracedHostsWithHeaderType) {
            super(tracedHostsWithHeaderType);
            Intrinsics.checkNotNullParameter(tracedHostsWithHeaderType, "tracedHostsWithHeaderType");
            this.rumResourceAttributesProvider = new C75602a();
        }

        @NotNull
        /* renamed from: h */
        public C68666b m214661h() {
            return new C68666b(getSdkInstanceName(), m261439f(), getTracedRequestListener(), this.rumResourceAttributesProvider, m261438e(), getTraceContextInjection(), getRedacted404ResourceName(), m261434a());
        }

        @NotNull
        /* renamed from: i */
        public final a m214662i(@NotNull InterfaceC87229h rumResourceAttributesProvider) {
            Intrinsics.checkNotNullParameter(rumResourceAttributesProvider, "rumResourceAttributesProvider");
            this.rumResourceAttributesProvider = rumResourceAttributesProvider;
            return this;
        }

        public a(@NotNull List<String> tracedHosts) {
            Intrinsics.checkNotNullParameter(tracedHosts, "tracedHosts");
            List<String> list = tracedHosts;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(obj, C41081x.m123634j(EnumC6596d.DATADOG, EnumC6596d.TRACECONTEXT));
            }
            this(linkedHashMap);
        }
    }
}

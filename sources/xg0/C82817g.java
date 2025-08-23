package xg0;

import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import bi0.C6593a;
import bi0.EnumC6596d;
import cj0.C8281e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import fs3.InterfaceC27987b;
import fs3.InterfaceC27988c;
import fs3.InterfaceC27989d;
import hf0.C32016b;
import hf0.InterfaceC32015a;
import hs3.C32970c;
import hs3.InterfaceC32968a;
import hs3.InterfaceC32969b;
import hs3.InterfaceC32971d;
import if0.C34191f;
import io.ably.lib.transport.Defaults;
import io.opentracing.util.GlobalTracer;
import is3.C35540g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kg0.InterfaceC40419c;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import pg0.TracingHeaderTypesSet;
import qg0.C62323d;
import sf0.C68648a;
import sg0.EnumC68668d;
import sg0.TraceContext;
import tg0.C72528a;
import ui0.InterfaceC75701a;
import vg0.C77763a;
import wg0.C79443b;
import zi0.C87432b;
import zi0.C87435e;
import zi0.C87436f;

/* compiled from: TracingInterceptor.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002`hB}\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u001e\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J/\u0010)\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020#H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020#H\u0002¢\u0006\u0004\b/\u0010.J\u001f\u00100\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b0\u00101J!\u00102\u001a\u0004\u0018\u00010\u00102\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u00105J!\u00107\u001a\u0004\u0018\u0001062\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108J5\u0010<\u001a\u00020 2\u0006\u0010:\u001a\u0002092\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010=J'\u0010>\u001a\u00020 2\u0006\u0010:\u001a\u0002092\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020 2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020 2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bB\u0010AJ\u001f\u0010C\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020 2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bE\u0010AJ\u0017\u0010F\u001a\u00020 2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bF\u0010AJ\u0017\u0010G\u001a\u00020 2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bG\u0010AJ7\u0010H\u001a\u0002092\u0006\u0010\u0019\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bH\u0010IJ7\u0010L\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020J2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bL\u0010MJ\u001b\u0010N\u001a\u00020 *\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u0004\u0018\u00010 *\u00020\fH\u0002¢\u0006\u0004\bP\u0010QJ#\u0010R\u001a\u00020\u0010*\u00020\f2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\bT\u0010UJ=\u0010V\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010K\u001a\u0004\u0018\u00010JH\u0014¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0010H\u0010¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020#H\u0010¢\u0006\u0004\bZ\u0010[R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010]\u001a\u0004\bi\u0010_R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010p\u001a\u0004\bq\u0010YR2\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00140\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010r\u001a\u0004\bs\u0010tR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00140u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010vR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010}R\u001e\u0010\u0083\u0001\u001a\u00020\u007f8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bN\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, m122960d2 = {"Lxg0/g;", "Lokhttp3/Interceptor;", "", "sdkInstanceName", "", "", "Lbi0/d;", "tracedHosts", "Lxg0/c;", "tracedRequestListener", "traceOrigin", "Lkg0/c;", "Lfs3/b;", "traceSampler", "Lsg0/d;", "traceContextInjection", "", "redacted404ResourceName", "Lkotlin/Function2;", "Lbf0/b;", "Lfs3/d;", "localTracerFactory", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lxg0/c;Ljava/lang/String;Lkg0/c;Lsg0/d;ZLkotlin/jvm/functions/Function2;)V", "Ldf0/e;", "sdkCore", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "span", "isSampled", "", "u", "(Ldf0/e;Lokhttp3/Request;Lokhttp3/Response;Lfs3/b;Z)V", "Lhf0/a;", "z", "(Lhf0/a;Lokhttp3/Request;)Z", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "tracer", "y", "(Lhf0/a;Lokhttp3/Interceptor$Chain;Lokhttp3/Request;Lfs3/d;)Lokhttp3/Response;", "x", "(Ldf0/e;Lokhttp3/Interceptor$Chain;Lokhttp3/Request;)Lokhttp3/Response;", "G", "(Lhf0/a;)Lfs3/d;", "F", "e", "(Lfs3/d;Lokhttp3/Request;)Lfs3/b;", "i", "(Lfs3/d;Lokhttp3/Request;)Ljava/lang/Boolean;", "k", "(Lokhttp3/Request;)Ljava/lang/Boolean;", "Lfs3/c;", "h", "(Lfs3/d;Lokhttp3/Request;)Lfs3/c;", "Lokhttp3/Request$Builder;", "requestBuilder", "tracingHeaderTypes", "I", "(Lokhttp3/Request$Builder;Ljava/util/Set;Lfs3/b;Lfs3/d;)V", "s", "(Lokhttp3/Request$Builder;Lfs3/b;Lfs3/d;)V", "r", "(Lokhttp3/Request$Builder;)V", "q", "w", "(Lfs3/b;Lokhttp3/Request$Builder;)V", "E", "C", "D", "J", "(Lhf0/a;Lokhttp3/Request;Lfs3/d;Lfs3/b;Z)Lokhttp3/Request$Builder;", "", "throwable", Defaults.ABLY_VERSION_PARAM, "(Ldf0/e;Lokhttp3/Request;Ljava/lang/Throwable;Lfs3/b;Z)V", "l", "(Lfs3/b;Z)V", "g", "(Lfs3/b;)Lkotlin/Unit;", "H", "(Lfs3/b;Lfs3/d;Lokhttp3/Request;)Z", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "A", "(Ldf0/e;Lokhttp3/Request;Lfs3/b;Lokhttp3/Response;Ljava/lang/Throwable;)V", PhoneLaunchActivity.TAG, "()Z", "B", "(Lhf0/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "n", "()Ljava/lang/String;", "b", "Ljava/util/Map;", "p", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxg0/c;", "getTracedRequestListener$dd_sdk_android_okhttp_release", "()Lxg0/c;", "d", "getTraceOrigin$dd_sdk_android_okhttp_release", "Lkg0/c;", "o", "()Lkg0/c;", "Lsg0/d;", "getTraceContextInjection$dd_sdk_android_okhttp_release", "()Lsg0/d;", "Z", "getRedacted404ResourceName$dd_sdk_android_okhttp_release", "Lkotlin/jvm/functions/Function2;", "getLocalTracerFactory$dd_sdk_android_okhttp_release", "()Lkotlin/jvm/functions/Function2;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "localTracerReference", "", "j", "Ljava/util/List;", "sanitizedHosts", "Lsf0/a;", "Lsf0/a;", "localFirstPartyHostHeaderTypeResolver", "Lhf0/b;", "Lhf0/b;", "m", "()Lhf0/b;", "sdkCoreReference", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg0.g */
/* loaded from: classes17.dex */
public class C82817g implements Interceptor {

    /* renamed from: n */
    @NotNull
    public static final Function2<InterfaceC6449b, Set<? extends EnumC6596d>, InterfaceC27989d> f341587n = c.f341608d;

    /* renamed from: a, reason: from kotlin metadata */
    public final String sdkInstanceName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Set<EnumC6596d>> tracedHosts;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82813c tracedRequestListener;

    /* renamed from: d, reason: from kotlin metadata */
    public final String traceOrigin;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC40419c<InterfaceC27987b> traceSampler;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC68668d traceContextInjection;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean redacted404ResourceName;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC6449b, Set<? extends EnumC6596d>, InterfaceC27989d> localTracerFactory;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<InterfaceC27989d> localTracerReference;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<String> sanitizedHosts;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C68648a localFirstPartyHostHeaderTypeResolver;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C32016b sdkCoreReference;

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: xg0.g$a */
    public static final class a extends Lambda implements Function1<Map<String, Object>, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m261433a(@NotNull Map<String, Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.put("okhttp_interceptor_sample_rate", C82817g.this.m261423o().mo121398a());
            List listM123538A = C41064g.m123538A(C82817g.this.m261424p().values());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123538A, 10));
            Iterator it4 = listM123538A.iterator();
            while (it4.hasNext()) {
                arrayList.add(C77763a.m243892a((EnumC6596d) it4.next()));
            }
            it.put("okhttp_interceptor_header_types", new TracingHeaderTypesSet(CollectionsKt.m123362v1(arrayList)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
            m261433a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\u0016\b\u0001\u0010\u0003 \u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0004B!\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bR,\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R:\u0010.\u001a\u001a\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020)0'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010*\u001a\u0004\b\f\u0010+\"\u0004\b,\u0010-R\"\u00104\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u00100\u001a\u0004\b \u00101\"\u0004\b2\u00103R\"\u0010:\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u00106\u001a\u0004\b\u0010\u00107\"\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Lxg0/g$b;", "Lxg0/g;", "T", "R", "", "", "", "", "Lbi0/d;", "tracedHostsWithHeaderType", "<init>", "(Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", PhoneLaunchActivity.TAG, "()Ljava/util/Map;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "setSdkInstanceName$dd_sdk_android_okhttp_release", "(Ljava/lang/String;)V", "sdkInstanceName", "Lxg0/c;", "Lxg0/c;", "g", "()Lxg0/c;", "setTracedRequestListener$dd_sdk_android_okhttp_release", "(Lxg0/c;)V", "tracedRequestListener", "Lkg0/c;", "Lfs3/b;", "d", "Lkg0/c;", "e", "()Lkg0/c;", "setTraceSampler$dd_sdk_android_okhttp_release", "(Lkg0/c;)V", "traceSampler", "Lkotlin/Function2;", "Lbf0/b;", "Lfs3/d;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "setLocalTracerFactory$dd_sdk_android_okhttp_release", "(Lkotlin/jvm/functions/Function2;)V", "localTracerFactory", "Lsg0/d;", "Lsg0/d;", "()Lsg0/d;", "setTraceContextInjection$dd_sdk_android_okhttp_release", "(Lsg0/d;)V", "traceContextInjection", "", "Z", "()Z", "setRedacted404ResourceName$dd_sdk_android_okhttp_release", "(Z)V", "redacted404ResourceName", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$b */
    public static abstract class b<T extends C82817g, R extends b<? extends T, ? extends R>> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Set<EnumC6596d>> tracedHostsWithHeaderType;

        /* renamed from: b, reason: from kotlin metadata */
        public String sdkInstanceName;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public InterfaceC82813c tracedRequestListener;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public InterfaceC40419c<InterfaceC27987b> traceSampler;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public Function2<? super InterfaceC6449b, ? super Set<? extends EnumC6596d>, ? extends InterfaceC27989d> localTracerFactory;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public EnumC68668d traceContextInjection;

        /* renamed from: g, reason: from kotlin metadata */
        public boolean redacted404ResourceName;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull Map<String, ? extends Set<? extends EnumC6596d>> tracedHostsWithHeaderType) {
            Intrinsics.checkNotNullParameter(tracedHostsWithHeaderType, "tracedHostsWithHeaderType");
            this.tracedHostsWithHeaderType = tracedHostsWithHeaderType;
            this.tracedRequestListener = new C82812b();
            this.traceSampler = new C82811a(20.0f);
            this.localTracerFactory = C82817g.f341587n;
            this.traceContextInjection = EnumC68668d.All;
            this.redacted404ResourceName = true;
        }

        @NotNull
        /* renamed from: a */
        public final Function2<InterfaceC6449b, Set<? extends EnumC6596d>, InterfaceC27989d> m261434a() {
            return this.localTracerFactory;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getRedacted404ResourceName() {
            return this.redacted404ResourceName;
        }

        /* renamed from: c, reason: from getter */
        public final String getSdkInstanceName() {
            return this.sdkInstanceName;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC68668d getTraceContextInjection() {
            return this.traceContextInjection;
        }

        @NotNull
        /* renamed from: e */
        public final InterfaceC40419c<InterfaceC27987b> m261438e() {
            return this.traceSampler;
        }

        @NotNull
        /* renamed from: f */
        public final Map<String, Set<EnumC6596d>> m261439f() {
            return this.tracedHostsWithHeaderType;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final InterfaceC82813c getTracedRequestListener() {
            return this.tracedRequestListener;
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lbf0/b;", "sdkCore", "", "Lbi0/d;", "tracingHeaderTypes", "Lbi0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/b;Ljava/util/Set;)Lbi0/a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xg0.g$c */
    public static final class c extends Lambda implements Function2<InterfaceC6449b, Set<? extends EnumC6596d>, C6593a> {

        /* renamed from: d */
        public static final c f341608d = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6593a invoke(@NotNull InterfaceC6449b sdkCore, @NotNull Set<? extends EnumC6596d> tracingHeaderTypes) {
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            Intrinsics.checkNotNullParameter(tracingHeaderTypes, "tracingHeaderTypes");
            return new C6593a.b(sdkCore).m28650f(100.0d).m28651g(tracingHeaderTypes).m28645a();
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f341609a;

        static {
            int[] iArr = new int[EnumC6596d.values().length];
            try {
                iArr[EnumC6596d.DATADOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6596d.B3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6596d.B3MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6596d.TRACECONTEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f341609a = iArr;
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f341610d;

        /* renamed from: e */
        public final /* synthetic */ Interceptor.Chain f341611e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Interceptor.Chain chain) {
            super(0);
            this.f341610d = str;
            this.f341611e = chain;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return this.f341610d + " for OkHttp instrumentation is not found, skipping tracking of request with url=" + this.f341611e.request().url();
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final g f341612d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to update intercepted OkHttp request";
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final h f341613d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "You added a TracingInterceptor to your OkHttpClient, but you did not specify any first party hosts. Your requests won't be traced.\nTo set a list of known hosts, you can use the Configuration.Builder::setFirstPartyHosts() method.";
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f341614d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "You added a TracingInterceptor to your OkHttpClient, but you didn't register any Tracer. We automatically created a local tracer for you.";
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.g$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final j f341615d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "You added a TracingInterceptor to your OkHttpClient, but you did not enable the TracingFeature. Your requests won't be traced.";
        }
    }

    /* compiled from: TracingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lbf0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xg0.g$k */
    public static final class k extends Lambda implements Function1<InterfaceC6449b, Unit> {
        public k() {
            super(1);
        }

        /* renamed from: a */
        public final void m261442a(@NotNull InterfaceC6449b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C82817g.this.mo214654B((InterfaceC32015a) it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6449b interfaceC6449b) {
            m261442a(interfaceC6449b);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C82817g(String str, @NotNull Map<String, ? extends Set<? extends EnumC6596d>> tracedHosts, @NotNull InterfaceC82813c tracedRequestListener, String str2, @NotNull InterfaceC40419c<InterfaceC27987b> traceSampler, @NotNull EnumC68668d traceContextInjection, boolean z14, @NotNull Function2<? super InterfaceC6449b, ? super Set<? extends EnumC6596d>, ? extends InterfaceC27989d> localTracerFactory) {
        Intrinsics.checkNotNullParameter(tracedHosts, "tracedHosts");
        Intrinsics.checkNotNullParameter(tracedRequestListener, "tracedRequestListener");
        Intrinsics.checkNotNullParameter(traceSampler, "traceSampler");
        Intrinsics.checkNotNullParameter(traceContextInjection, "traceContextInjection");
        Intrinsics.checkNotNullParameter(localTracerFactory, "localTracerFactory");
        this.sdkInstanceName = str;
        this.tracedHosts = tracedHosts;
        this.tracedRequestListener = tracedRequestListener;
        this.traceOrigin = str2;
        this.traceSampler = traceSampler;
        this.traceContextInjection = traceContextInjection;
        this.redacted404ResourceName = z14;
        this.localTracerFactory = localTracerFactory;
        this.localTracerReference = new AtomicReference<>();
        this.sanitizedHosts = new C34191f().m101895a(CollectionsKt.m123352q1(tracedHosts.keySet()), "Network Requests");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : tracedHosts.entrySet()) {
            if (this.sanitizedHosts.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.localFirstPartyHostHeaderTypeResolver = new C68648a(linkedHashMap);
        C32016b c32016b = new C32016b(this.sdkInstanceName, new k());
        this.sdkCoreReference = c32016b;
        InterfaceC6449b interfaceC6449bM94801a = c32016b.m94801a();
        InterfaceC21725e interfaceC21725e = interfaceC6449bM94801a instanceof InterfaceC21725e ? (InterfaceC21725e) interfaceC6449bM94801a : null;
        if (interfaceC21725e != null) {
            interfaceC21725e.mo63819r("tracing", new a());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r4.equals("x-datadog-tags") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r4.equals("traceparent") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r4.equals("tracestate") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r3.contains(bi0.EnumC6596d.TRACECONTEXT) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "value");
        r2.addHeader(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r4.equals("x-datadog-sampling-priority") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (r4.equals("x-datadog-parent-id") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
    
        if (r4.equals("X-B3-SpanId") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r4.equals("X-B3-TraceId") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
    
        if (r3.contains(bi0.EnumC6596d.B3MULTI) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "value");
        r2.addHeader(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b6, code lost:
    
        if (r4.equals("x-datadog-origin") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c5, code lost:
    
        if (r3.contains(bi0.EnumC6596d.DATADOG) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c7, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "value");
        r2.addHeader(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r4.equals("X-B3-Sampled") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r4.equals("x-datadog-trace-id") == false) goto L49;
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m261399K(okhttp3.Request.Builder r2, java.util.Set r3, java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "$tracedRequestBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "$tracingHeaderTypes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r2.removeHeader(r4)
            int r0 = r4.hashCode()
            java.lang.String r1 = "value"
            switch(r0) {
                case -1682961930: goto Laf;
                case -1140603879: goto L97;
                case -344354804: goto L8e;
                case 3089: goto L76;
                case 304080974: goto L6c;
                case 762897402: goto L62;
                case 1006622316: goto L49;
                case 1037578799: goto L3e;
                case 1316815593: goto L33;
                case 1767467379: goto L28;
                case 1791641299: goto L1e;
                default: goto L1c;
            }
        L1c:
            goto Lb8
        L1e:
            java.lang.String r0 = "X-B3-Sampled"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto La0
            goto Lb8
        L28:
            java.lang.String r0 = "x-datadog-trace-id"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lbf
            goto Lb8
        L33:
            java.lang.String r0 = "x-datadog-tags"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lbf
            goto Lb8
        L3e:
            java.lang.String r0 = "traceparent"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L53
            goto Lb8
        L49:
            java.lang.String r0 = "tracestate"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L53
            goto Lb8
        L53:
            bi0.d r0 = bi0.EnumC6596d.TRACECONTEXT
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto Lcd
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            r2.addHeader(r4, r5)
            return
        L62:
            java.lang.String r0 = "x-datadog-sampling-priority"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lbf
            goto Lb8
        L6c:
            java.lang.String r0 = "x-datadog-parent-id"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lbf
            goto Lb8
        L76:
            java.lang.String r0 = "b3"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L7f
            goto Lb8
        L7f:
            bi0.d r0 = bi0.EnumC6596d.B3
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto Lcd
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            r2.addHeader(r4, r5)
            return
        L8e:
            java.lang.String r0 = "X-B3-SpanId"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto La0
            goto Lb8
        L97:
            java.lang.String r0 = "X-B3-TraceId"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto La0
            goto Lb8
        La0:
            bi0.d r0 = bi0.EnumC6596d.B3MULTI
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto Lcd
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            r2.addHeader(r4, r5)
            return
        Laf:
            java.lang.String r0 = "x-datadog-origin"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Lbf
        Lb8:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            r2.addHeader(r4, r5)
            return
        Lbf:
            bi0.d r0 = bi0.EnumC6596d.DATADOG
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto Lcd
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            r2.addHeader(r4, r5)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xg0.C82817g.m261399K(okhttp3.Request$Builder, java.util.Set, java.lang.String, java.lang.String):void");
    }

    /* renamed from: t */
    public static final void m261405t(Request.Builder requestBuilder, String key, String value) {
        Intrinsics.checkNotNullParameter(requestBuilder, "$requestBuilder");
        Intrinsics.checkNotNullExpressionValue(key, "key");
        requestBuilder.removeHeader(key);
        switch (key.hashCode()) {
            case -1682961930:
                if (!key.equals("x-datadog-origin")) {
                    return;
                }
                break;
            case 304080974:
                if (!key.equals("x-datadog-parent-id")) {
                    return;
                }
                break;
            case 1316815593:
                if (!key.equals("x-datadog-tags")) {
                    return;
                }
                break;
            case 1767467379:
                if (!key.equals("x-datadog-trace-id")) {
                    return;
                }
                break;
            default:
                return;
        }
        Intrinsics.checkNotNullExpressionValue(value, "value");
        requestBuilder.addHeader(key, value);
    }

    /* renamed from: u */
    private final void m261406u(InterfaceC21725e sdkCore, Request request, Response response, InterfaceC27987b span, boolean isSampled) {
        if (isSampled) {
            int iCode = response.code();
            span.mo83367a(C35540g.f135756b.getKey(), Integer.valueOf(iCode));
            if (400 <= iCode && iCode < 500) {
                InterfaceC75701a interfaceC75701a = span instanceof InterfaceC75701a ? (InterfaceC75701a) span : null;
                if (interfaceC75701a != null) {
                    interfaceC75701a.mo237189f(true);
                }
            }
            if (iCode == 404 && this.redacted404ResourceName) {
                InterfaceC75701a interfaceC75701a2 = span instanceof InterfaceC75701a ? (InterfaceC75701a) span : null;
                if (interfaceC75701a2 != null) {
                    interfaceC75701a2.mo237190g("404");
                }
            }
            mo214653A(sdkCore, request, span, response, null);
        } else {
            mo214653A(sdkCore, request, null, response, null);
        }
        m261420l(span, isSampled);
    }

    /* renamed from: A */
    public void mo214653A(@NotNull InterfaceC21725e sdkCore, @NotNull Request request, InterfaceC27987b span, Response response, Throwable throwable) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(request, "request");
        if (span != null) {
            this.tracedRequestListener.mo261398a(request, span, response, throwable);
        }
    }

    /* renamed from: B */
    public void mo214654B(@NotNull InterfaceC32015a sdkCore) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        if (this.localFirstPartyHostHeaderTypeResolver.isEmpty() && sdkCore.mo94793h().isEmpty()) {
            InterfaceC6448a.b.m28025a(sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, h.f341613d, null, true, null, 40, null);
        }
    }

    /* renamed from: C */
    public final void m261407C(Request.Builder requestBuilder) {
        Iterator it = C41063f.m123530q("X-B3-TraceId", "X-B3-SpanId", "X-B3-Sampled").iterator();
        while (it.hasNext()) {
            requestBuilder.removeHeader((String) it.next());
        }
    }

    /* renamed from: D */
    public final void m261408D(Request.Builder requestBuilder) {
        Iterator it = C41063f.m123530q("x-datadog-sampling-priority", "x-datadog-trace-id", "x-datadog-tags", "x-datadog-parent-id", "x-datadog-origin").iterator();
        while (it.hasNext()) {
            requestBuilder.removeHeader((String) it.next());
        }
    }

    /* renamed from: E */
    public final void m261409E(Request.Builder requestBuilder) {
        requestBuilder.removeHeader("traceparent");
        requestBuilder.removeHeader("tracestate");
    }

    /* renamed from: F */
    public final InterfaceC27989d m261410F(InterfaceC32015a sdkCore) {
        if (this.localTracerReference.get() == null) {
            C76896e1.m240924a(this.localTracerReference, null, this.localTracerFactory.invoke(sdkCore, C41082y.m123637m(this.localFirstPartyHostHeaderTypeResolver.mo214614b(), sdkCore.mo94793h().mo214614b())));
            InterfaceC6448a.b.m28025a(sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, i.f341614d, null, false, null, 56, null);
        }
        InterfaceC27989d interfaceC27989d = this.localTracerReference.get();
        Intrinsics.checkNotNullExpressionValue(interfaceC27989d, "localTracerReference.get()");
        return interfaceC27989d;
    }

    /* renamed from: G */
    public final synchronized InterfaceC27989d m261411G(InterfaceC32015a sdkCore) {
        InterfaceC27989d interfaceC27989dM261410F;
        try {
            interfaceC27989dM261410F = null;
            if (sdkCore.getFeature("tracing") == null) {
                InterfaceC6448a.b.m28025a(sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, j.f341615d, null, true, null, 40, null);
            } else if (GlobalTracer.isRegistered()) {
                this.localTracerReference.set(null);
                interfaceC27989dM261410F = GlobalTracer.m105270a();
            } else {
                interfaceC27989dM261410F = m261410F(sdkCore);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return interfaceC27989dM261410F;
    }

    /* renamed from: H */
    public final boolean m261412H(InterfaceC27987b interfaceC27987b, InterfaceC27989d interfaceC27989d, Request request) {
        if (interfaceC27987b instanceof C87432b) {
            C87432b c87432b = (C87432b) interfaceC27987b;
            if (c87432b.m274662t() != null) {
                Integer samplingPriority = c87432b.m274662t();
                Intrinsics.checkNotNullExpressionValue(samplingPriority, "samplingPriority");
                return samplingPriority.intValue() > 0;
            }
        }
        Boolean boolM261418i = m261418i(interfaceC27989d, request);
        return boolM261418i != null ? boolM261418i.booleanValue() : this.traceSampler.mo121399b(interfaceC27987b);
    }

    /* renamed from: I */
    public final void m261413I(Request.Builder requestBuilder, Set<? extends EnumC6596d> tracingHeaderTypes, InterfaceC27987b span, InterfaceC27989d tracer) {
        Iterator<? extends EnumC6596d> it = tracingHeaderTypes.iterator();
        while (it.hasNext()) {
            int i14 = e.f341609a[it.next().ordinal()];
            if (i14 == 1) {
                m261408D(requestBuilder);
                m261427s(requestBuilder, span, tracer);
            } else if (i14 == 2) {
                requestBuilder.removeHeader("b3");
                m261426r(requestBuilder);
            } else if (i14 == 3) {
                m261407C(requestBuilder);
                m261425q(requestBuilder);
            } else if (i14 == 4) {
                m261409E(requestBuilder);
                m261429w(span, requestBuilder);
            }
        }
    }

    /* renamed from: J */
    public final Request.Builder m261414J(InterfaceC32015a sdkCore, Request request, InterfaceC27989d tracer, InterfaceC27987b span, boolean isSampled) {
        final Request.Builder builderNewBuilder = request.newBuilder();
        Set<EnumC6596d> setMo214613a = this.localFirstPartyHostHeaderTypeResolver.mo214613a(request.url());
        if (setMo214613a.isEmpty()) {
            setMo214613a = sdkCore.mo94793h().mo214613a(request.url());
        }
        final Set<EnumC6596d> set = setMo214613a;
        if (isSampled) {
            tracer.mo83374O0(span.mo83370e(), InterfaceC32968a.a.f124291c, new InterfaceC32971d() { // from class: xg0.d
                @Override // hs3.InterfaceC32971d
                public final void put(String str, String str2) {
                    C82817g.m261399K(builderNewBuilder, set, str, str2);
                }
            });
            return builderNewBuilder;
        }
        m261413I(builderNewBuilder, set, span, tracer);
        return builderNewBuilder;
    }

    /* renamed from: e */
    public final InterfaceC27987b m261415e(InterfaceC27989d tracer, Request request) {
        InterfaceC27988c interfaceC27988cM261417h = m261417h(tracer, request);
        String url = request.url().getUrl();
        InterfaceC27989d.a aVarMo28643k = tracer.mo28643k("okhttp.request");
        C87436f.b bVar = aVarMo28643k instanceof C87436f.b ? (C87436f.b) aVarMo28643k : null;
        if (bVar != null) {
            bVar.m274718l(this.traceOrigin);
        }
        InterfaceC27987b span = aVarMo28643k.mo83375a(interfaceC27988cM261417h).start();
        InterfaceC75701a interfaceC75701a = span instanceof InterfaceC75701a ? (InterfaceC75701a) span : null;
        if (interfaceC75701a != null) {
            interfaceC75701a.mo237190g(StringsKt.m130336l1(url, '?', null, 2, null));
        }
        span.mo83369d(C35540g.f135755a.getKey(), url);
        span.mo83369d(C35540g.f135757c.getKey(), request.method());
        span.mo83368c(C35540g.f135764j, "client");
        Intrinsics.checkNotNullExpressionValue(span, "span");
        return span;
    }

    /* renamed from: f */
    public boolean mo214659f() {
        throw null;
    }

    /* renamed from: g */
    public final Unit m261416g(InterfaceC27987b interfaceC27987b) {
        InterfaceC75701a interfaceC75701a = interfaceC27987b instanceof InterfaceC75701a ? (InterfaceC75701a) interfaceC27987b : null;
        if (interfaceC75701a == null) {
            return null;
        }
        interfaceC75701a.mo237188b();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public final InterfaceC27988c m261417h(InterfaceC27989d tracer, Request request) {
        InterfaceC27988c interfaceC27988cM228561b;
        InterfaceC27987b interfaceC27987b = (InterfaceC27987b) request.tag(InterfaceC27987b.class);
        if (interfaceC27987b == null || (interfaceC27988cM228561b = interfaceC27987b.mo83370e()) == null) {
            TraceContext traceContext = (TraceContext) request.tag(TraceContext.class);
            interfaceC27988cM228561b = traceContext != null ? C72528a.m228561b(traceContext) : null;
        }
        Object objTag = (InterfaceC27987b) request.tag(InterfaceC27987b.class);
        if (objTag == null) {
            objTag = request.tag(TraceContext.class);
        }
        boolean z14 = objTag != null;
        InterfaceC32968a<InterfaceC32969b> interfaceC32968a = InterfaceC32968a.a.f124292d;
        Map<String, List<String>> multimap = request.headers().toMultimap();
        ArrayList arrayList = new ArrayList(multimap.size());
        for (Map.Entry<String, List<String>> entry : multimap.entrySet()) {
            arrayList.add(TuplesKt.m122991a(entry.getKey(), CollectionsKt.m123302E0(entry.getValue(), ";", null, null, 0, null, null, 62, null)));
        }
        InterfaceC27988c interfaceC27988cMo83373N = tracer.mo83373N(interfaceC32968a, new C32970c(C41077t.m123602v(arrayList)));
        if (interfaceC27988cMo83373N instanceof C8281e) {
            return interfaceC27988cMo83373N;
        }
        if (z14) {
            return interfaceC27988cM228561b;
        }
        return null;
    }

    /* renamed from: i */
    public final Boolean m261418i(InterfaceC27989d tracer, Request request) {
        Boolean boolM261419k = m261419k(request);
        if (boolM261419k != null) {
            return boolM261419k;
        }
        InterfaceC27987b interfaceC27987b = (InterfaceC27987b) request.tag(InterfaceC27987b.class);
        if (interfaceC27987b == null || !(interfaceC27987b.mo83370e() instanceof C87435e)) {
            TraceContext traceContext = (TraceContext) request.tag(TraceContext.class);
            if (traceContext == null || traceContext.getSamplingPriority() == Integer.MIN_VALUE) {
                return null;
            }
            return Boolean.valueOf(traceContext.getSamplingPriority() > 0);
        }
        tracer.mo83374O0(interfaceC27987b.mo83370e(), InterfaceC32968a.a.f124291c, new InterfaceC32971d() { // from class: xg0.e
            @Override // hs3.InterfaceC32971d
            public final void put(String str, String str2) {
                C82817g.m261404j(str, str2);
            }
        });
        InterfaceC27988c interfaceC27988cMo83370e = interfaceC27987b.mo83370e();
        C87435e c87435e = interfaceC27988cMo83370e instanceof C87435e ? (C87435e) interfaceC27988cMo83370e : null;
        if (c87435e == null || c87435e.m274679m() == Integer.MIN_VALUE) {
            return null;
        }
        return Boolean.valueOf(c87435e.m274679m() > 0);
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        String str;
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC6449b interfaceC6449bM94801a = this.sdkCoreReference.m94801a();
        if (interfaceC6449bM94801a != null) {
            InterfaceC32015a interfaceC32015a = (InterfaceC32015a) interfaceC6449bM94801a;
            InterfaceC27989d interfaceC27989dM261411G = m261411G(interfaceC32015a);
            Request request = chain.request();
            return (interfaceC27989dM261411G == null || !m261432z(interfaceC32015a, request)) ? m261430x(interfaceC32015a, chain, request) : m261431y(interfaceC32015a, chain, request, interfaceC27989dM261411G);
        }
        String str2 = this.sdkInstanceName;
        if (str2 == null) {
            str = "Default SDK instance";
        } else {
            str = "SDK instance with name=" + str2;
        }
        InterfaceC6448a.b.m28025a(InterfaceC6448a.INSTANCE.m28024a(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new f(str, chain), null, false, null, 56, null);
        return chain.proceed(chain.request());
    }

    /* renamed from: k */
    public final Boolean m261419k(Request request) {
        String strHeader = request.header("x-datadog-sampling-priority");
        Integer intOrNull = strHeader != null ? StringsKt.toIntOrNull(strHeader) : null;
        boolean z14 = true;
        if (intOrNull != null) {
            if (intOrNull.intValue() == Integer.MIN_VALUE) {
                return null;
            }
            if (intOrNull.intValue() != 2 && intOrNull.intValue() != 1) {
                z14 = false;
            }
            return Boolean.valueOf(z14);
        }
        String strHeader2 = request.header("X-B3-Sampled");
        if (strHeader2 != null) {
            if (Intrinsics.m123810e(strHeader2, "1")) {
                return Boolean.TRUE;
            }
            if (Intrinsics.m123810e(strHeader2, "0")) {
                return Boolean.FALSE;
            }
            return null;
        }
        String strHeader3 = request.header("b3");
        if (strHeader3 != null) {
            if (Intrinsics.m123810e(strHeader3, "0")) {
                return Boolean.FALSE;
            }
            List listSplit$default = StringsKt.split$default(strHeader3, new String[]{FlightsConstants.MINUS_OPERATOR}, false, 0, 6, null);
            if (listSplit$default.size() >= 3) {
                String str = (String) listSplit$default.get(2);
                int iHashCode = str.hashCode();
                if (iHashCode != 48) {
                    return iHashCode != 49 ? Boolean.TRUE : Boolean.TRUE;
                }
                if (str.equals("0")) {
                    return Boolean.FALSE;
                }
                return null;
            }
        }
        String strHeader4 = request.header("traceparent");
        if (strHeader4 != null) {
            List listSplit$default2 = StringsKt.split$default(strHeader4, new String[]{FlightsConstants.MINUS_OPERATOR}, false, 0, 6, null);
            if (listSplit$default2.size() >= 4) {
                Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default2.get(3));
                if (intOrNull2 != null && intOrNull2.intValue() == 1) {
                    return Boolean.TRUE;
                }
                if (intOrNull2 != null && intOrNull2.intValue() == 0) {
                    return Boolean.FALSE;
                }
            }
        }
        return null;
    }

    /* renamed from: l */
    public final void m261420l(InterfaceC27987b interfaceC27987b, boolean z14) {
        if (!mo214659f()) {
            m261416g(interfaceC27987b);
        } else if (z14) {
            interfaceC27987b.mo83371h();
        } else {
            m261416g(interfaceC27987b);
        }
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final C32016b getSdkCoreReference() {
        return this.sdkCoreReference;
    }

    /* renamed from: n, reason: from getter */
    public final String getSdkInstanceName() {
        return this.sdkInstanceName;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC40419c<InterfaceC27987b> m261423o() {
        return this.traceSampler;
    }

    @NotNull
    /* renamed from: p */
    public final Map<String, Set<EnumC6596d>> m261424p() {
        return this.tracedHosts;
    }

    /* renamed from: q */
    public final void m261425q(Request.Builder requestBuilder) {
        if (this.traceContextInjection == EnumC68668d.All) {
            requestBuilder.addHeader("X-B3-Sampled", "0");
        }
    }

    /* renamed from: r */
    public final void m261426r(Request.Builder requestBuilder) {
        if (this.traceContextInjection == EnumC68668d.All) {
            requestBuilder.addHeader("b3", "0");
        }
    }

    /* renamed from: s */
    public final void m261427s(final Request.Builder requestBuilder, InterfaceC27987b span, InterfaceC27989d tracer) {
        if (this.traceContextInjection == EnumC68668d.All) {
            tracer.mo83374O0(span.mo83370e(), InterfaceC32968a.a.f124291c, new InterfaceC32971d() { // from class: xg0.f
                @Override // hs3.InterfaceC32971d
                public final void put(String str, String str2) {
                    C82817g.m261405t(requestBuilder, str, str2);
                }
            });
            requestBuilder.addHeader("x-datadog-sampling-priority", "0");
        }
    }

    /* renamed from: v */
    public final void m261428v(InterfaceC21725e sdkCore, Request request, Throwable throwable, InterfaceC27987b span, boolean isSampled) {
        if (isSampled) {
            InterfaceC75701a interfaceC75701a = span instanceof InterfaceC75701a ? (InterfaceC75701a) span : null;
            if (interfaceC75701a != null) {
                interfaceC75701a.mo237189f(true);
            }
            span.mo83369d("error.msg", throwable.getMessage());
            span.mo83369d("error.type", throwable.getClass().getName());
            span.mo83369d("error.stack", C62323d.m194186a(throwable));
            mo214653A(sdkCore, request, span, null, throwable);
        } else {
            mo214653A(sdkCore, request, null, null, throwable);
        }
        m261420l(span, isSampled);
    }

    /* renamed from: w */
    public final void m261429w(InterfaceC27987b span, Request.Builder requestBuilder) {
        if (this.traceContextInjection == EnumC68668d.All) {
            InterfaceC27988c interfaceC27988cMo83370e = span.mo83370e();
            Intrinsics.checkNotNullExpressionValue(interfaceC27988cMo83370e, "span.context()");
            String strM250558a = C79443b.m250558a(interfaceC27988cMo83370e);
            String spanId = span.mo83370e().mo33973b();
            String strX0 = StringsKt.m130359x0(strM250558a, 32, '0');
            Intrinsics.checkNotNullExpressionValue(spanId, "spanId");
            String str = String.format("00-%s-%s-00", Arrays.copyOf(new Object[]{strX0, StringsKt.m130359x0(spanId, 16, '0')}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            requestBuilder.addHeader("traceparent", str);
            String str2 = String.format("dd=p:%s;s:0", Arrays.copyOf(new Object[]{StringsKt.m130359x0(spanId, 16, '0')}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String str3 = this.traceOrigin;
            if (str3 != null) {
                str2 = str2 + ";o:" + str3;
            }
            requestBuilder.addHeader("tracestate", str2);
        }
    }

    /* renamed from: x */
    public final Response m261430x(InterfaceC21725e sdkCore, Interceptor.Chain chain, Request request) throws Throwable {
        C82817g c82817g;
        InterfaceC21725e interfaceC21725e;
        Request request2;
        Response responseProceed;
        try {
            responseProceed = chain.proceed(request);
            c82817g = this;
            interfaceC21725e = sdkCore;
            request2 = request;
        } catch (Throwable th4) {
            th = th4;
            c82817g = this;
            interfaceC21725e = sdkCore;
            request2 = request;
        }
        try {
            c82817g.mo214653A(interfaceC21725e, request2, null, responseProceed, null);
            return responseProceed;
        } catch (Throwable th5) {
            th = th5;
            Throwable th6 = th;
            c82817g.mo214653A(interfaceC21725e, request2, null, null, th6);
            throw th6;
        }
    }

    /* renamed from: y */
    public final Response m261431y(InterfaceC32015a sdkCore, Interceptor.Chain chain, Request request, InterfaceC27989d tracer) {
        Request requestBuild;
        InterfaceC27987b interfaceC27987bM261415e = m261415e(tracer, request);
        boolean zM261412H = m261412H(interfaceC27987bM261415e, tracer, request);
        if (interfaceC27987bM261415e instanceof C87432b) {
            C87432b c87432b = (C87432b) interfaceC27987bM261415e;
            if (c87432b.m274647B()) {
                C87435e c87435eMo83370e = c87432b.mo83370e();
                if (c87435eMo83370e.m274690x(zM261412H ? 1 : 0)) {
                    c87435eMo83370e.m274688v("_dd.agent_psr", Double.valueOf((this.traceSampler.mo121398a() != null ? r2.floatValue() : 0.0f) / 100.0d));
                }
            }
        }
        try {
            requestBuild = m261414J(sdkCore, request, tracer, interfaceC27987bM261415e, zM261412H).build();
        } catch (IllegalStateException e14) {
            InterfaceC6448a.b.m28026b(sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), g.f341612d, e14, false, null, 48, null);
            requestBuild = request;
        }
        try {
            Response responseProceed = chain.proceed(requestBuild);
            m261406u(sdkCore, request, responseProceed, interfaceC27987bM261415e, zM261412H);
            return responseProceed;
        } catch (Throwable th4) {
            m261428v(sdkCore, request, th4, interfaceC27987bM261415e, zM261412H);
            throw th4;
        }
    }

    /* renamed from: z */
    public final boolean m261432z(InterfaceC32015a sdkCore, Request request) {
        HttpUrl httpUrlUrl = request.url();
        return sdkCore.mo94793h().mo214616d(httpUrlUrl) || this.localFirstPartyHostHeaderTypeResolver.mo214616d(httpUrlUrl);
    }

    /* renamed from: j */
    public static final void m261404j(String str, String str2) {
    }
}

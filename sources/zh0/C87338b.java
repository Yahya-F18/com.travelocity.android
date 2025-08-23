package zh0;

import ai0.TelemetryDebugEvent;
import ai0.TelemetryErrorEvent;
import ai0.TelemetryUsageEvent;
import bf0.InterfaceC6448a;
import bh0.C6540m;
import cf0.DatadogContext;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import df0.InterfaceC21724d;
import dh0.RumContext;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import fh0.AbstractC27265e;
import hf0.InterfaceC32015a;
import io.ably.lib.transport.Defaults;
import io.opentracing.util.GlobalTracer;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import jh0.InterfaceC36629d;
import kg0.C40418b;
import kg0.InterfaceC40419c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mf0.EnumC52158b;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import rh0.C65437b;
import zg0.InterfaceC87232k;

/* compiled from: TelemetryEventHandler.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 m2\u00020\u0001:\u0002PUB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0011JG\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J[\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b$\u0010%J/\u0010(\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b(\u0010)J/\u0010,\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\u00020\u000f2\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002¢\u0006\u0004\b1\u00102J'\u00104\u001a\u0004\u0018\u0001032\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002¢\u0006\u0004\b4\u00105J1\u00107\u001a\u0004\u0018\u00010\u00172\b\u00106\u001a\u0004\u0018\u0001032\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002¢\u0006\u0004\b7\u00108J\u0013\u0010:\u001a\u000209*\u00020\u0013H\u0002¢\u0006\u0004\b:\u0010;J5\u0010>\u001a\u00020\u001c2\u0018\b\u0002\u0010<\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00192\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b>\u0010?J+\u0010B\u001a\u0004\u0018\u00010\u001c*\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ/\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0D*\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002¢\u0006\u0004\bE\u0010FJ%\u0010L\u001a\u00020K2\u0006\u0010H\u001a\u00020G2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0IH\u0007¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\u00020K2\u0006\u0010N\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\u000fH\u0016¢\u0006\u0004\bP\u0010QR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010R\u001a\u0004\bS\u0010TR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020c0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010^R\u0016\u0010l\u001a\u0004\u0018\u00010i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006n"}, m122960d2 = {"Lzh0/b;", "Lzg0/k;", "Lhf0/a;", "sdkCore", "Lkg0/c;", "Lpg0/a;", "eventSampler", "configurationExtraSampler", "Ljh0/d;", "sessionEndedMetricDispatcher", "", "maxEventCountPerSession", "<init>", "(Lhf0/a;Lkg0/c;Lkg0/c;Ljh0/d;I)V", "event", "", "j", "(Lpg0/a;)Z", Defaults.ABLY_VERSION_PARAM, "Lcf0/a;", "datadogContext", "", "timestamp", "", GrowthMobileProviderImpl.MESSAGE, "", "", "additionalProperties", "", "effectiveSampleRate", "Lai0/b;", "p", "(Lcf0/a;JLjava/lang/String;Ljava/util/Map;F)Lai0/b;", "stack", "kind", "Lai0/c;", "q", "(Lcf0/a;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/util/Map;)Lai0/c;", "Lpg0/a$b;", "Lai0/a;", "o", "(Lcf0/a;JLpg0/a$b;F)Lai0/a;", "Lpg0/a$a;", "Lai0/d;", "n", "(Lcf0/a;JLpg0/a$a;F)Lai0/d;", "u", "()Z", "traceContext", "w", "(Ljava/util/Map;)Z", "Lzh0/b$b;", "y", "(Ljava/util/Map;)Lzh0/b$b;", "tracerApi", "x", "(Lzh0/b$b;Ljava/util/Map;)Ljava/lang/String;", "Ldh0/b;", "z", "(Lcf0/a;)Ldh0/b;", "properties", "eventSpecificSamplingRate", "l", "(Ljava/util/Map;Ljava/lang/Float;)F", "Lmf0/b;", Element.JSON_PROPERTY_KEY, "r", "(Ljava/util/Map;Lmf0/b;)Ljava/lang/Float;", "", "k", "(Ljava/util/Map;)Ljava/util/Map;", "Lfh0/e$f0;", "wrappedEvent", "Lff0/a;", "writer", "", "t", "(Lfh0/e$f0;Lff0/a;)V", "sessionId", "isDiscarded", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Z)V", "Lhf0/a;", "getSdkCore$dd_sdk_android_rum_release", "()Lhf0/a;", "b", "Lkg0/c;", "getEventSampler$dd_sdk_android_rum_release", "()Lkg0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getConfigurationExtraSampler$dd_sdk_android_rum_release", "d", "Ljh0/d;", "e", "I", PhoneLaunchActivity.TAG, "Z", "trackNetworkRequests", "", "Lzh0/c;", "g", "Ljava/util/Set;", "eventIDsSeenInCurrentSession", "h", "totalEventsSeenInCurrentSession", "Lbh0/m$c;", "s", "()Lbh0/m$c;", "rumConfig", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zh0.b */
/* loaded from: classes17.dex */
public final class C87338b implements InterfaceC87232k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC40419c<AbstractC60023a> eventSampler;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC40419c<AbstractC60023a> configurationExtraSampler;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36629d sessionEndedMetricDispatcher;

    /* renamed from: e, reason: from kotlin metadata */
    public final int maxEventCountPerSession;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean trackNetworkRequests;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<TelemetryEventId> eventIDsSeenInCurrentSession;

    /* renamed from: h, reason: from kotlin metadata */
    public int totalEventsSeenInCurrentSession;

    /* compiled from: TelemetryEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lzh0/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.b$b */
    public enum b {
        OpenTelemetry,
        OpenTracing
    }

    /* compiled from: TelemetryEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ TelemetryEventId f361558d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TelemetryEventId telemetryEventId) {
            super(0);
            this.f361558d = telemetryEventId;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Already seen telemetry event with identity=%s, rejecting.", Arrays.copyOf(new Object[]{this.f361558d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: TelemetryEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f361559d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Max number of telemetry events per session reached, rejecting.";
        }
    }

    /* compiled from: TelemetryEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: zh0.b$e */
    public static final class e extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC27265e.TelemetryEventWrapper f361560d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC60023a f361561e;

        /* renamed from: f */
        public final /* synthetic */ C87338b f361562f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC27076a<Object> f361563g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC27265e.TelemetryEventWrapper telemetryEventWrapper, AbstractC60023a abstractC60023a, C87338b c87338b, InterfaceC27076a<Object> interfaceC27076a) {
            super(2);
            this.f361560d = telemetryEventWrapper;
            this.f361561e = abstractC60023a;
            this.f361562f = c87338b;
            this.f361563g = interfaceC27076a;
        }

        /* renamed from: a */
        public final void m274339a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            long timestamp = this.f361560d.getEventTime().getTimestamp() + datadogContext.getTime().getServerTimeOffsetMs();
            AbstractC60023a abstractC60023a = this.f361561e;
            Object objM274325n = null;
            if (abstractC60023a instanceof AbstractC60023a.d.a) {
                objM274325n = this.f361562f.m274327p(datadogContext, timestamp, ((AbstractC60023a.d.a) abstractC60023a).getMessage(), ((AbstractC60023a.d.a) this.f361561e).m187478a(), C87338b.m274321m(this.f361562f, ((AbstractC60023a.d.a) this.f361561e).m187478a(), null, 2, null));
            } else if (abstractC60023a instanceof AbstractC60023a.Metric) {
                objM274325n = this.f361562f.m274327p(datadogContext, timestamp, ((AbstractC60023a.Metric) abstractC60023a).getMessage(), ((AbstractC60023a.Metric) this.f361561e).m187483a(), C87338b.m274321m(this.f361562f, ((AbstractC60023a.Metric) this.f361561e).m187483a(), null, 2, null));
            } else if (abstractC60023a instanceof AbstractC60023a.d.b) {
                this.f361562f.sessionEndedMetricDispatcher.mo109454d(this.f361562f.m274337z(datadogContext).getSessionId(), ((AbstractC60023a.d.b) this.f361561e).getKind());
                objM274325n = this.f361562f.m274328q(datadogContext, timestamp, ((AbstractC60023a.d.b) this.f361561e).getMessage(), ((AbstractC60023a.d.b) this.f361561e).m187482e(), ((AbstractC60023a.d.b) this.f361561e).m187481d(), C87338b.m274321m(this.f361562f, ((AbstractC60023a.d.b) this.f361561e).m187478a(), null, 2, null), ((AbstractC60023a.d.b) this.f361561e).m187478a());
            } else if (abstractC60023a instanceof AbstractC60023a.Configuration) {
                C87338b c87338b = this.f361562f;
                AbstractC60023a.Configuration configuration = (AbstractC60023a.Configuration) abstractC60023a;
                C6540m.Configuration configurationM274330s = c87338b.m274330s();
                objM274325n = c87338b.m274326o(datadogContext, timestamp, configuration, C87338b.m274321m(c87338b, null, configurationM274330s != null ? Float.valueOf(configurationM274330s.getTelemetryConfigurationSampleRate()) : null, 1, null));
            } else if (abstractC60023a instanceof AbstractC60023a.a) {
                C87338b c87338b2 = this.f361562f;
                objM274325n = c87338b2.m274325n(datadogContext, timestamp, (AbstractC60023a.a) abstractC60023a, C87338b.m274321m(c87338b2, ((AbstractC60023a.a) abstractC60023a).m187468a(), null, 2, null));
            } else {
                if (!(abstractC60023a instanceof AbstractC60023a.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f361562f.trackNetworkRequests = true;
            }
            if (objM274325n != null) {
                this.f361563g.mo64080a(eventBatchWriter, objM274325n, EnumC27078c.TELEMETRY);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m274339a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: TelemetryEventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.b$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f361564d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "GlobalTracer class exists in the runtime classpath, but there is an error invoking isRegistered method";
        }
    }

    public C87338b(@NotNull InterfaceC32015a sdkCore, @NotNull InterfaceC40419c<AbstractC60023a> eventSampler, @NotNull InterfaceC40419c<AbstractC60023a> configurationExtraSampler, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, int i14) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(eventSampler, "eventSampler");
        Intrinsics.checkNotNullParameter(configurationExtraSampler, "configurationExtraSampler");
        Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
        this.sdkCore = sdkCore;
        this.eventSampler = eventSampler;
        this.configurationExtraSampler = configurationExtraSampler;
        this.sessionEndedMetricDispatcher = sessionEndedMetricDispatcher;
        this.maxEventCountPerSession = i14;
        this.eventIDsSeenInCurrentSession = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static /* synthetic */ float m274321m(C87338b c87338b, Map map, Float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = null;
        }
        if ((i14 & 2) != 0) {
            f14 = null;
        }
        return c87338b.m274324l(map, f14);
    }

    @Override // zg0.InterfaceC87232k
    /* renamed from: a */
    public void mo28431a(@NotNull String sessionId, boolean isDiscarded) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.eventIDsSeenInCurrentSession.clear();
        this.totalEventsSeenInCurrentSession = 0;
    }

    /* renamed from: j */
    public final boolean m274322j(AbstractC60023a event) {
        if (!this.eventSampler.mo121399b(event)) {
            return false;
        }
        if ((event instanceof AbstractC60023a.Configuration) && !this.configurationExtraSampler.mo121399b(event)) {
            return false;
        }
        TelemetryEventId telemetryEventIdM274340a = C87340d.m274340a(event);
        if (m274333v(event) && this.eventIDsSeenInCurrentSession.contains(telemetryEventIdM274340a)) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, new c(telemetryEventIdM274340a), null, false, null, 56, null);
            return false;
        }
        if (this.totalEventsSeenInCurrentSession < this.maxEventCountPerSession) {
            return true;
        }
        InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, d.f361559d, null, false, null, 56, null);
        return false;
    }

    /* renamed from: k */
    public final Map<String, Object> m274323k(Map<String, ? extends Object> map) {
        Map<String, Object> mapM123589B = C41077t.m123589B(map);
        for (EnumC52158b enumC52158b : EnumC52158b.values()) {
            mapM123589B.remove(enumC52158b.getString());
        }
        return mapM123589B;
    }

    /* renamed from: l */
    public final float m274324l(Map<String, ? extends Object> properties, Float eventSpecificSamplingRate) {
        Float fM274329r;
        Float fM274329r2;
        C6540m.Configuration configurationM274330s = m274330s();
        if (configurationM274330s == null) {
            return 0.0f;
        }
        double dM204704a = C65437b.m204704a(configurationM274330s.getTelemetrySampleRate());
        double dM204704a2 = (properties == null || (fM274329r2 = m274329r(properties, EnumC52158b.CREATION_SAMPLING_RATE)) == null) ? 1.0d : C65437b.m204704a(fM274329r2.floatValue());
        return (float) (dM204704a * dM204704a2 * ((properties == null || (fM274329r = m274329r(properties, EnumC52158b.REPORTING_SAMPLING_RATE)) == null) ? 1.0d : C65437b.m204704a(fM274329r.floatValue())) * (eventSpecificSamplingRate != null ? C65437b.m204704a(eventSpecificSamplingRate.floatValue()) : 1.0d) * 100.0d);
    }

    /* renamed from: n */
    public final TelemetryUsageEvent m274325n(DatadogContext datadogContext, long timestamp, AbstractC60023a.a event, float effectiveSampleRate) {
        RumContext rumContextM274337z = m274337z(datadogContext);
        if (!(event instanceof AbstractC60023a.a.C90042a)) {
            throw new NoWhenBranchMatchedException();
        }
        Map<String, Object> mapM274323k = m274323k(event.m187468a());
        TelemetryUsageEvent.d dVar = new TelemetryUsageEvent.d();
        TelemetryUsageEvent.h hVarM274312d = C87337a.m274312d(TelemetryUsageEvent.h.INSTANCE, datadogContext.getSource(), this.sdkCore.getInternalLogger());
        if (hVarM274312d == null) {
            hVarM274312d = TelemetryUsageEvent.h.ANDROID;
        }
        TelemetryUsageEvent.h hVar = hVarM274312d;
        String sdkVersion = datadogContext.getSdkVersion();
        TelemetryUsageEvent.Application application = new TelemetryUsageEvent.Application(rumContextM274337z.getApplicationId());
        TelemetryUsageEvent.Session session = new TelemetryUsageEvent.Session(rumContextM274337z.getSessionId());
        String viewId = rumContextM274337z.getViewId();
        TelemetryUsageEvent.View view = viewId != null ? new TelemetryUsageEvent.View(viewId) : null;
        String actionId = rumContextM274337z.getActionId();
        AbstractC60023a.a.C90042a c90042a = (AbstractC60023a.a.C90042a) event;
        return new TelemetryUsageEvent(dVar, timestamp, "dd-sdk-android", hVar, sdkVersion, application, session, view, actionId != null ? new TelemetryUsageEvent.Action(actionId) : null, Float.valueOf(effectiveSampleRate), null, new TelemetryUsageEvent.Telemetry(new TelemetryUsageEvent.Device(datadogContext.getDeviceInfo().getArchitecture(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getDeviceModel()), new TelemetryUsageEvent.Os(datadogContext.getDeviceInfo().getDeviceBuildId(), datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion()), new TelemetryUsageEvent.j.AddViewLoadingTime(c90042a.getNoView(), c90042a.getNoActiveView(), c90042a.getOverwrite()), mapM274323k), 1024, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d5  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ai0.TelemetryConfigurationEvent m274326o(cf0.DatadogContext r96, long r97, pg0.AbstractC60023a.Configuration r99, float r100) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh0.C87338b.m274326o(cf0.a, long, pg0.a$b, float):ai0.a");
    }

    /* renamed from: p */
    public final TelemetryDebugEvent m274327p(DatadogContext datadogContext, long timestamp, String message, Map<String, ? extends Object> additionalProperties, float effectiveSampleRate) {
        RumContext rumContextM274337z = m274337z(datadogContext);
        Map<String, Object> mapM274323k = m274323k(C41077t.m123589B(additionalProperties == null ? C41077t.m123590j() : additionalProperties));
        TelemetryDebugEvent.d dVar = new TelemetryDebugEvent.d();
        TelemetryDebugEvent.h hVarM274310b = C87337a.m274310b(TelemetryDebugEvent.h.INSTANCE, datadogContext.getSource(), this.sdkCore.getInternalLogger());
        if (hVarM274310b == null) {
            hVarM274310b = TelemetryDebugEvent.h.ANDROID;
        }
        TelemetryDebugEvent.h hVar = hVarM274310b;
        String sdkVersion = datadogContext.getSdkVersion();
        TelemetryDebugEvent.Application application = new TelemetryDebugEvent.Application(rumContextM274337z.getApplicationId());
        TelemetryDebugEvent.Session session = new TelemetryDebugEvent.Session(rumContextM274337z.getSessionId());
        String viewId = rumContextM274337z.getViewId();
        TelemetryDebugEvent.View view = viewId != null ? new TelemetryDebugEvent.View(viewId) : null;
        String actionId = rumContextM274337z.getActionId();
        return new TelemetryDebugEvent(dVar, timestamp, "dd-sdk-android", hVar, sdkVersion, application, session, view, actionId != null ? new TelemetryDebugEvent.Action(actionId) : null, Float.valueOf(effectiveSampleRate), null, new TelemetryDebugEvent.Telemetry(new TelemetryDebugEvent.Device(datadogContext.getDeviceInfo().getArchitecture(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getDeviceModel()), new TelemetryDebugEvent.Os(datadogContext.getDeviceInfo().getDeviceBuildId(), datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion()), message, mapM274323k), 1024, null);
    }

    /* renamed from: q */
    public final TelemetryErrorEvent m274328q(DatadogContext datadogContext, long timestamp, String message, String stack, String kind, float effectiveSampleRate, Map<String, ? extends Object> additionalProperties) {
        RumContext rumContextM274337z = m274337z(datadogContext);
        Map<String, Object> mapM274323k = m274323k(C41077t.m123589B(additionalProperties == null ? C41077t.m123590j() : additionalProperties));
        TelemetryErrorEvent.d dVar = new TelemetryErrorEvent.d();
        TelemetryErrorEvent.i iVarM274311c = C87337a.m274311c(TelemetryErrorEvent.i.INSTANCE, datadogContext.getSource(), this.sdkCore.getInternalLogger());
        if (iVarM274311c == null) {
            iVarM274311c = TelemetryErrorEvent.i.ANDROID;
        }
        TelemetryErrorEvent.i iVar = iVarM274311c;
        String sdkVersion = datadogContext.getSdkVersion();
        TelemetryErrorEvent.Application application = new TelemetryErrorEvent.Application(rumContextM274337z.getApplicationId());
        TelemetryErrorEvent.Session session = new TelemetryErrorEvent.Session(rumContextM274337z.getSessionId());
        String viewId = rumContextM274337z.getViewId();
        TelemetryErrorEvent.View view = viewId != null ? new TelemetryErrorEvent.View(viewId) : null;
        String actionId = rumContextM274337z.getActionId();
        return new TelemetryErrorEvent(dVar, timestamp, "dd-sdk-android", iVar, sdkVersion, application, session, view, actionId != null ? new TelemetryErrorEvent.Action(actionId) : null, Float.valueOf(effectiveSampleRate), null, new TelemetryErrorEvent.Telemetry(new TelemetryErrorEvent.Device(datadogContext.getDeviceInfo().getArchitecture(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getDeviceModel()), new TelemetryErrorEvent.Os(datadogContext.getDeviceInfo().getDeviceBuildId(), datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion()), message, (stack == null && kind == null) ? null : new TelemetryErrorEvent.Error(stack, kind), mapM274323k), 1024, null);
    }

    /* renamed from: r */
    public final Float m274329r(Map<String, ? extends Object> map, EnumC52158b enumC52158b) {
        Object obj = map.get(enumC52158b.getString());
        if (obj instanceof Float) {
            return (Float) obj;
        }
        return null;
    }

    /* renamed from: s */
    public final C6540m.Configuration m274330s() {
        C6540m c6540m;
        InterfaceC21724d feature = this.sdkCore.getFeature("rum");
        if (feature == null || (c6540m = (C6540m) feature.mo63806b()) == null) {
            return null;
        }
        return c6540m.getConfiguration();
    }

    /* renamed from: t */
    public final void m274331t(@NotNull AbstractC27265e.TelemetryEventWrapper wrappedEvent, @NotNull InterfaceC27076a<Object> writer) {
        Intrinsics.checkNotNullParameter(wrappedEvent, "wrappedEvent");
        Intrinsics.checkNotNullParameter(writer, "writer");
        AbstractC60023a event = wrappedEvent.getEvent();
        if (m274322j(event)) {
            this.eventIDsSeenInCurrentSession.add(C87340d.m274340a(event));
            this.totalEventsSeenInCurrentSession++;
            InterfaceC21724d feature = this.sdkCore.getFeature("rum");
            if (feature != null) {
                InterfaceC21724d.a.m63809a(feature, false, new e(wrappedEvent, event, this, writer), 1, null);
            }
        }
    }

    /* renamed from: u */
    public final boolean m274332u() {
        try {
            GlobalTracer globalTracer = GlobalTracer.f134171d;
            try {
                Object objInvoke = GlobalTracer.class.getMethod("isRegistered", null).invoke(null, null);
                Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                return ((Boolean) objInvoke).booleanValue();
            } catch (Throwable th4) {
                InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, f.f361564d, th4, false, null, 48, null);
                return false;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: v */
    public final boolean m274333v(AbstractC60023a event) {
        return event instanceof AbstractC60023a.d;
    }

    /* renamed from: w */
    public final boolean m274334w(Map<String, ? extends Object> traceContext) {
        Object obj = traceContext.get("is_opentelemetry_enabled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: x */
    public final String m274335x(b tracerApi, Map<String, ? extends Object> traceContext) {
        if (tracerApi == b.OpenTelemetry) {
            Object obj = traceContext.get("opentelemetry_api_version");
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    /* renamed from: y */
    public final b m274336y(Map<String, ? extends Object> traceContext) {
        if (m274334w(traceContext)) {
            return b.OpenTelemetry;
        }
        if (m274332u()) {
            return b.OpenTracing;
        }
        return null;
    }

    /* renamed from: z */
    public final RumContext m274337z(DatadogContext datadogContext) {
        Map<String, ? extends Object> mapM123590j = datadogContext.m33341e().get("rum");
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        return RumContext.INSTANCE.m64078a(mapM123590j);
    }

    public /* synthetic */ C87338b(InterfaceC32015a interfaceC32015a, InterfaceC40419c interfaceC40419c, InterfaceC40419c interfaceC40419c2, InterfaceC36629d interfaceC36629d, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC32015a, interfaceC40419c, (i15 & 4) != 0 ? new C40418b(20.0f) : interfaceC40419c2, interfaceC36629d, (i15 & 16) != 0 ? 100 : i14);
    }
}

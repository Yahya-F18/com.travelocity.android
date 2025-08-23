package fh0;

import bf0.InterfaceC6448a;
import com.datadog.android.rum.DdRumContentProvider;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dh0.RumContext;
import dh0.Time;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import hf0.InterfaceC32015a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jh0.InterfaceC36629d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mh0.InterfaceC52252a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import sf0.InterfaceC68649b;
import sh0.InterfaceC68724m;
import th0.InterfaceC72564a;
import uh0.InterfaceC75626a;
import zg0.InterfaceC87232k;

/* compiled from: RumApplicationScope.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\b\u000e\b\u0000\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001%B}\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0017¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0003¢\u0006\u0004\b/\u00100J%\u00101\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0003¢\u0006\u0004\b1\u00100J%\u00104\u001a\u00020,2\u0006\u00103\u001a\u0002022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0003¢\u0006\u0004\b4\u00105R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u00107\u001a\u0004\b8\u00109R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010:\u001a\u0004\b;\u0010&R\u001a\u0010\u000b\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010:\u001a\u0004\b<\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010?R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010?R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010\u0017\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR \u0010V\u001a\b\u0012\u0004\u0012\u00020\u00010Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010:R\u0013\u0010]\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b>\u0010\\¨\u0006_"}, m122960d2 = {"Lfh0/c;", "Lfh0/g;", "Lfh0/j;", "", "applicationId", "Lhf0/a;", "sdkCore", "", "sampleRate", "", "backgroundTrackingEnabled", "trackFrustrations", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lsh0/m;", "cpuVitalMonitor", "memoryVitalMonitor", "frameRateVitalMonitor", "Ljh0/d;", "sessionEndedMetricDispatcher", "Lzg0/k;", "sessionListener", "Luh0/a;", "initialResourceIdentifier", "Lth0/a;", "lastInteractionIdentifier", "Lmh0/a;", "slowFramesListener", "<init>", "(Ljava/lang/String;Lhf0/a;FZZLsf0/b;Lsh0/m;Lsh0/m;Lsh0/m;Ljh0/d;Lzg0/k;Luh0/a;Lth0/a;Lmh0/a;)V", "Lfh0/e;", "event", "Lff0/a;", "", "writer", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/e;Lff0/a;)Lfh0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "Ldh0/b;", "d", "()Ldh0/b;", "Lfh0/k;", "viewInfo", "", "b", "(Lfh0/k;)V", "e", "(Lfh0/e;Lff0/a;)V", "h", "Ldh0/d;", "eventTime", "g", "(Ldh0/d;Lff0/a;)V", "Lhf0/a;", "F", "getSampleRate$dd_sdk_android_rum_release", "()F", "Z", "getBackgroundTrackingEnabled$dd_sdk_android_rum_release", "getTrackFrustrations$dd_sdk_android_rum_release", "Lsf0/b;", PhoneLaunchActivity.TAG, "Lsh0/m;", "i", "Ljh0/d;", "j", "Lzg0/k;", "k", "Luh0/a;", "getInitialResourceIdentifier$dd_sdk_android_rum_release", "()Luh0/a;", "l", "Lth0/a;", "getLastInteractionIdentifier$dd_sdk_android_rum_release", "()Lth0/a;", "m", "Lmh0/a;", "n", "Ldh0/b;", "rumContext", "", "o", "Ljava/util/List;", "getChildScopes$dd_sdk_android_rum_release", "()Ljava/util/List;", "childScopes", "p", "Lfh0/k;", "lastActiveViewInfo", "q", "isAppStartedEventSent", "()Lfh0/g;", "activeSession", "r", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh0.c */
/* loaded from: classes17.dex */
public final class C27263c implements InterfaceC27267g, InterfaceC27270j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean backgroundTrackingEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean trackFrustrations;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68649b firstPartyHostHeaderTypeResolver;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m cpuVitalMonitor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m memoryVitalMonitor;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m frameRateVitalMonitor;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36629d sessionEndedMetricDispatcher;

    /* renamed from: j, reason: from kotlin metadata */
    public final InterfaceC87232k sessionListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75626a initialResourceIdentifier;

    /* renamed from: l, reason: from kotlin metadata */
    public final InterfaceC72564a lastInteractionIdentifier;

    /* renamed from: m, reason: from kotlin metadata */
    public final InterfaceC52252a slowFramesListener;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public RumContext rumContext;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC27267g> childScopes;

    /* renamed from: p, reason: from kotlin metadata */
    public RumViewInfo lastActiveViewInfo;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isAppStartedEventSent;

    /* compiled from: RumApplicationScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.c$b */
    public static final class b extends Lambda implements Function1<Map<String, Object>, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m80830a(@NotNull Map<String, Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.putAll(C27263c.this.getRumContext().m64077p());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
            m80830a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumApplicationScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.c$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f99858d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Application has multiple active sessions when starting a new session";
        }
    }

    public C27263c(@NotNull String applicationId, @NotNull InterfaceC32015a sdkCore, float f14, boolean z14, boolean z15, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull InterfaceC68724m cpuVitalMonitor, @NotNull InterfaceC68724m memoryVitalMonitor, @NotNull InterfaceC68724m frameRateVitalMonitor, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, InterfaceC87232k interfaceC87232k, @NotNull InterfaceC75626a initialResourceIdentifier, InterfaceC72564a interfaceC72564a, InterfaceC52252a interfaceC52252a) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
        Intrinsics.checkNotNullParameter(cpuVitalMonitor, "cpuVitalMonitor");
        Intrinsics.checkNotNullParameter(memoryVitalMonitor, "memoryVitalMonitor");
        Intrinsics.checkNotNullParameter(frameRateVitalMonitor, "frameRateVitalMonitor");
        Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
        Intrinsics.checkNotNullParameter(initialResourceIdentifier, "initialResourceIdentifier");
        this.sdkCore = sdkCore;
        this.sampleRate = f14;
        this.backgroundTrackingEnabled = z14;
        this.trackFrustrations = z15;
        this.firstPartyHostHeaderTypeResolver = firstPartyHostHeaderTypeResolver;
        this.cpuVitalMonitor = cpuVitalMonitor;
        this.memoryVitalMonitor = memoryVitalMonitor;
        this.frameRateVitalMonitor = frameRateVitalMonitor;
        this.sessionEndedMetricDispatcher = sessionEndedMetricDispatcher;
        this.sessionListener = interfaceC87232k;
        this.initialResourceIdentifier = initialResourceIdentifier;
        this.lastInteractionIdentifier = interfaceC72564a;
        this.slowFramesListener = interfaceC52252a;
        this.rumContext = new RumContext(applicationId, null, false, null, null, null, null, null, null, null, null, null, 0L, 0L, false, 32766, null);
        this.childScopes = C41063f.m123533t(new C27269i(this, sdkCore, sessionEndedMetricDispatcher, f14, z14, z15, this, firstPartyHostHeaderTypeResolver, cpuVitalMonitor, memoryVitalMonitor, frameRateVitalMonitor, interfaceC87232k, false, initialResourceIdentifier, interfaceC72564a, interfaceC52252a, 0L, 0L, 196608, null));
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: a */
    public boolean getIsActive() {
        return true;
    }

    @Override // fh0.InterfaceC27270j
    /* renamed from: b */
    public void mo80825b(@NotNull RumViewInfo viewInfo) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        if (viewInfo.getIsActive()) {
            this.lastActiveViewInfo = viewInfo;
        }
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: c */
    public InterfaceC27267g mo80805c(@NotNull AbstractC27265e event, @NotNull InterfaceC27076a<Object> writer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (event instanceof AbstractC27265e.SetSyntheticsTestAttribute) {
            RumContext rumContext = this.rumContext;
            AbstractC27265e.SetSyntheticsTestAttribute setSyntheticsTestAttribute = (AbstractC27265e.SetSyntheticsTestAttribute) event;
            this.rumContext = rumContext.m64064b((32377 & 1) != 0 ? rumContext.applicationId : null, (32377 & 2) != 0 ? rumContext.sessionId : null, (32377 & 4) != 0 ? rumContext.isSessionActive : false, (32377 & 8) != 0 ? rumContext.viewId : null, (32377 & 16) != 0 ? rumContext.viewName : null, (32377 & 32) != 0 ? rumContext.viewUrl : null, (32377 & 64) != 0 ? rumContext.actionId : null, (32377 & 128) != 0 ? rumContext.sessionState : null, (32377 & 256) != 0 ? rumContext.sessionStartReason : null, (32377 & 512) != 0 ? rumContext.viewType : null, (32377 & 1024) != 0 ? rumContext.syntheticsTestId : setSyntheticsTestAttribute.getTestId(), (32377 & 2048) != 0 ? rumContext.syntheticsResultId : setSyntheticsTestAttribute.getResultId(), (32377 & 4096) != 0 ? rumContext.viewTimestamp : 0L, (32377 & Segment.SIZE) != 0 ? rumContext.viewTimestampOffset : 0L, (32377 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? rumContext.hasReplay : false);
        }
        boolean z14 = (event instanceof AbstractC27265e.StartView) || (event instanceof AbstractC27265e.StartAction);
        if (m80827f() == null && z14) {
            m80829h(event, writer);
        } else if (event instanceof AbstractC27265e.StopSession) {
            this.sdkCore.mo63819r("rum", new b());
        }
        if (!(event instanceof AbstractC27265e.SdkInit) && !this.isAppStartedEventSent) {
            m80828g(event.getEventTime(), writer);
        }
        m80826e(event, writer);
        return this;
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: d, reason: from getter */
    public RumContext getRumContext() {
        return this.rumContext;
    }

    /* renamed from: e */
    public final void m80826e(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        Iterator<InterfaceC27267g> it = this.childScopes.iterator();
        while (it.hasNext()) {
            if (it.next().mo80805c(event, writer) == null) {
                it.remove();
            }
        }
    }

    /* renamed from: f */
    public final InterfaceC27267g m80827f() {
        Object next;
        Iterator<T> it = this.childScopes.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC27267g) next).getIsActive()) {
                break;
            }
        }
        return (InterfaceC27267g) next;
    }

    /* renamed from: g */
    public final void m80828g(Time eventTime, InterfaceC27076a<Object> writer) {
        if (DdRumContentProvider.INSTANCE.m35487b() == 100) {
            long jMo94790b = this.sdkCore.mo94790b();
            m80826e(new AbstractC27265e.ApplicationStarted(new Time(TimeUnit.NANOSECONDS.toMillis((TimeUnit.MILLISECONDS.toNanos(eventTime.getTimestamp()) - eventTime.getNanoTime()) + jMo94790b), jMo94790b), eventTime.getNanoTime() - jMo94790b), writer);
            this.isAppStartedEventSent = true;
        }
    }

    /* renamed from: h */
    public final void m80829h(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        RumViewInfo rumViewInfo;
        C27269i c27269i = new C27269i(this, this.sdkCore, this.sessionEndedMetricDispatcher, this.sampleRate, this.backgroundTrackingEnabled, this.trackFrustrations, this, this.firstPartyHostHeaderTypeResolver, this.cpuVitalMonitor, this.memoryVitalMonitor, this.frameRateVitalMonitor, this.sessionListener, true, this.initialResourceIdentifier, this.lastInteractionIdentifier, this.slowFramesListener, 0L, 0L, 196608, null);
        this.childScopes.add(c27269i);
        if (!(event instanceof AbstractC27265e.StartView) && (rumViewInfo = this.lastActiveViewInfo) != null) {
            c27269i.mo80805c(new AbstractC27265e.StartView(rumViewInfo.getKey(), rumViewInfo.m80999a(), null, 4, null), writer);
        }
        List<InterfaceC27267g> list = this.childScopes;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC27267g) obj).getIsActive()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, c.f99858d, null, false, null, 56, null);
        }
    }
}

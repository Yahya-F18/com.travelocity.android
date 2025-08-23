package fh0;

import bh0.C6534g;
import cf0.DatadogContext;
import cf0.NetworkInfo;
import cf0.UserInfo;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dh0.RumContext;
import dh0.Time;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import hf0.InterfaceC32015a;
import io.ably.lib.transport.Defaults;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh0.AbstractC55134h;
import nh0.InterfaceC55128b;
import org.jetbrains.annotations.NotNull;
import rh0.C65438c;
import rh0.C65439d;
import rh0.C65441f;
import vh0.ActionEvent;
import zg0.C87222a;
import zg0.EnumC87224c;

/* compiled from: RumActionScope.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u0000 \u0086\u00012\u00020\u0001:\u0001=B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0003¢\u0006\u0004\b!\u0010 J%\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0003¢\u0006\u0004\b\"\u0010 J\u001f\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010,J-\u0010.\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0003¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b3\u00104J%\u00106\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002¢\u0006\u0004\b6\u0010 J'\u00108\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u0002072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0017¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b=\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b8\u0010D\u001a\u0004\bE\u0010>R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010FR\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010DR\u001a\u0010\u0018\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010MR\u001a\u0010R\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010M\u001a\u0004\bO\u0010QR\u001a\u0010U\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010S\u001a\u0004\bL\u0010TR\"\u0010[\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010_\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010S\u001a\u0004\b\\\u0010T\"\u0004\b]\u0010^R\u001a\u0010a\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010M\u001a\u0004\b`\u0010QR\u0016\u0010b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010MR\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010MR\u0014\u0010f\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010eR(\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010h\u001a\u0004\bi\u0010jR \u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0m0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010nR\"\u0010r\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010M\u001a\u0004\bp\u0010Q\"\u0004\bq\u00104R\"\u0010v\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010M\u001a\u0004\bt\u0010Q\"\u0004\bu\u00104R\"\u0010z\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010M\u001a\u0004\bx\u0010Q\"\u0004\by\u00104R\"\u0010~\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b{\u0010M\u001a\u0004\b|\u0010Q\"\u0004\b}\u00104R\u0017\u0010\u0080\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010DR'\u0010\u0085\u0001\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0081\u0001\u0010D\u001a\u0005\b\u0082\u0001\u0010>\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0087\u0001"}, m122960d2 = {"Lfh0/b;", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "", "waitForStop", "Ldh0/d;", "eventTime", "Lzg0/c;", "initialType", "", "initialName", "", "", "initialAttributes", "", "serverTimeOffsetInMs", "inactivityThresholdMs", "maxDurationMs", "Lbh0/g;", "featuresContextResolver", "trackFrustrations", "", "sampleRate", "<init>", "(Lfh0/g;Lhf0/a;ZLdh0/d;Lzg0/c;Ljava/lang/String;Ljava/util/Map;JJJLbh0/g;ZF)V", "now", "Lff0/a;", "writer", "", "n", "(JLff0/a;)V", "r", "q", "Lfh0/e$z;", "event", "o", "(Lfh0/e$z;J)V", "Lfh0/e$x;", "m", "(Lfh0/e$x;J)V", "Lfh0/e$a0;", "p", "(Lfh0/e$a0;J)V", "Lfh0/e$d;", "j", "(Lfh0/e$d;JLff0/a;)V", "eventKey", "l", "(Ljava/lang/Object;J)V", "k", "(J)V", "endNanos", "s", "Lfh0/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/e;Lff0/a;)Lfh0/g;", "Ldh0/b;", "d", "()Ldh0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "Lfh0/g;", "getParentScope", "()Lfh0/g;", "b", "Lhf0/a;", "Z", "getWaitForStop", "Lbh0/g;", "e", PhoneLaunchActivity.TAG, "F", "i", "()F", "g", "J", "inactivityThresholdNs", "h", "maxDurationNs", "()J", "eventTimestamp", "Ljava/lang/String;", "()Ljava/lang/String;", "actionId", "Lzg0/c;", "getType$dd_sdk_android_rum_release", "()Lzg0/c;", "setType$dd_sdk_android_rum_release", "(Lzg0/c;)V", "type", "getName$dd_sdk_android_rum_release", "setName$dd_sdk_android_rum_release", "(Ljava/lang/String;)V", "name", "getStartedNanos$dd_sdk_android_rum_release", "startedNanos", "stoppedNanos", "lastInteractionNanos", "Lcf0/d;", "Lcf0/d;", "networkInfo", "", "Ljava/util/Map;", "getAttributes$dd_sdk_android_rum_release", "()Ljava/util/Map;", C20314k.a.f69536h, "", "Ljava/lang/ref/WeakReference;", "Ljava/util/List;", "ongoingResourceKeys", "getResourceCount$dd_sdk_android_rum_release", "setResourceCount$dd_sdk_android_rum_release", "resourceCount", "t", "getErrorCount$dd_sdk_android_rum_release", "setErrorCount$dd_sdk_android_rum_release", "errorCount", "u", "getCrashCount$dd_sdk_android_rum_release", "setCrashCount$dd_sdk_android_rum_release", "crashCount", Defaults.ABLY_VERSION_PARAM, "getLongTaskCount$dd_sdk_android_rum_release", "setLongTaskCount$dd_sdk_android_rum_release", "longTaskCount", "w", "sent", "x", "getStopped$dd_sdk_android_rum_release", "setStopped$dd_sdk_android_rum_release", "(Z)V", "stopped", "y", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh0.b */
/* loaded from: classes17.dex */
public final class C27262b implements InterfaceC27267g {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27267g parentScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean waitForStop;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C6534g featuresContextResolver;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean trackFrustrations;

    /* renamed from: f, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: g, reason: from kotlin metadata */
    public final long inactivityThresholdNs;

    /* renamed from: h, reason: from kotlin metadata */
    public final long maxDurationNs;

    /* renamed from: i, reason: from kotlin metadata */
    public final long eventTimestamp;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String actionId;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public EnumC87224c type;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String name;

    /* renamed from: m, reason: from kotlin metadata */
    public final long startedNanos;

    /* renamed from: n, reason: from kotlin metadata */
    public long stoppedNanos;

    /* renamed from: o, reason: from kotlin metadata */
    public long lastInteractionNanos;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final NetworkInfo networkInfo;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> attributes;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<WeakReference<Object>> ongoingResourceKeys;

    /* renamed from: s, reason: from kotlin metadata */
    public long resourceCount;

    /* renamed from: t, reason: from kotlin metadata */
    public long errorCount;

    /* renamed from: u, reason: from kotlin metadata */
    public long crashCount;

    /* renamed from: v, reason: from kotlin metadata */
    public long longTaskCount;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean sent;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean stopped;

    /* compiled from: RumActionScope.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfh0/b$a;", "", "<init>", "()V", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "Lfh0/e$w;", "event", "", "timestampOffset", "Lbh0/g;", "featuresContextResolver", "", "trackFrustrations", "", "sampleRate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfh0/g;Lhf0/a;Lfh0/e$w;JLbh0/g;ZF)Lfh0/g;", "ACTION_INACTIVITY_MS", "J", "ACTION_MAX_DURATION_MS", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC27267g m80820a(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, @NotNull AbstractC27265e.StartAction event, long timestampOffset, @NotNull C6534g featuresContextResolver, boolean trackFrustrations, float sampleRate) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(featuresContextResolver, "featuresContextResolver");
            return new C27262b(parentScope, sdkCore, event.getWaitForStop(), event.getEventTime(), event.getType(), event.getName(), event.m80933b(), timestampOffset, 0L, 0L, featuresContextResolver, trackFrustrations, sampleRate, 768, null);
        }

        public Companion() {
        }
    }

    /* compiled from: RumActionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ljava/lang/ref/WeakReference;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.b$b */
    public static final class b extends Lambda implements Function1<WeakReference<Object>, Boolean> {

        /* renamed from: d */
        public static final b f99821d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull WeakReference<Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* compiled from: RumActionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.b$c */
    public static final class c extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: e */
        public final /* synthetic */ RumContext f99823e;

        /* renamed from: f */
        public final /* synthetic */ EnumC87224c f99824f;

        /* renamed from: g */
        public final /* synthetic */ String f99825g;

        /* renamed from: h */
        public final /* synthetic */ long f99826h;

        /* renamed from: i */
        public final /* synthetic */ long f99827i;

        /* renamed from: j */
        public final /* synthetic */ long f99828j;

        /* renamed from: k */
        public final /* synthetic */ long f99829k;

        /* renamed from: l */
        public final /* synthetic */ List<ActionEvent.m0> f99830l;

        /* renamed from: m */
        public final /* synthetic */ long f99831m;

        /* renamed from: n */
        public final /* synthetic */ ActionEvent.f f99832n;

        /* renamed from: o */
        public final /* synthetic */ Map<String, Object> f99833o;

        /* renamed from: p */
        public final /* synthetic */ ActionEvent.Synthetics f99834p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RumContext rumContext, EnumC87224c enumC87224c, String str, long j14, long j15, long j16, long j17, List<ActionEvent.m0> list, long j18, ActionEvent.f fVar, Map<String, Object> map, ActionEvent.Synthetics synthetics) {
            super(1);
            this.f99823e = rumContext;
            this.f99824f = enumC87224c;
            this.f99825g = str;
            this.f99826h = j14;
            this.f99827i = j15;
            this.f99828j = j16;
            this.f99829k = j17;
            this.f99830l = list;
            this.f99831m = j18;
            this.f99832n = fVar;
            this.f99833o = map;
            this.f99834p = synthetics;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            UserInfo userInfo = datadogContext.getUserInfo();
            C6534g c6534g = C27262b.this.featuresContextResolver;
            String viewId = this.f99823e.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            boolean zM28453a = c6534g.m28453a(datadogContext, viewId);
            long eventTimestamp = C27262b.this.getEventTimestamp();
            ActionEvent.ActionEventAction actionEventAction = new ActionEvent.ActionEventAction(C27264d.m80861x(this.f99824f), C27262b.this.getActionId(), Long.valueOf(this.f99831m), new ActionEvent.ActionEventActionTarget(this.f99825g), !this.f99830l.isEmpty() ? new ActionEvent.Frustration(this.f99830l) : null, new ActionEvent.Error(this.f99826h), new ActionEvent.Crash(this.f99827i), new ActionEvent.LongTask(this.f99828j), new ActionEvent.Resource(this.f99829k));
            String viewId2 = this.f99823e.getViewId();
            String str = viewId2 == null ? "" : viewId2;
            String viewName = this.f99823e.getViewName();
            String viewUrl = this.f99823e.getViewUrl();
            ActionEvent.ActionEventView actionEventView = new ActionEvent.ActionEventView(str, null, viewUrl == null ? "" : viewUrl, viewName, null, 18, null);
            ActionEvent.Application application = new ActionEvent.Application(this.f99823e.getApplicationId());
            ActionEvent.ActionEventSession actionEventSession = new ActionEvent.ActionEventSession(this.f99823e.getSessionId(), this.f99832n, Boolean.valueOf(zM28453a));
            ActionEvent.g gVarM80833C = C27264d.m80833C(ActionEvent.g.INSTANCE, datadogContext.getSource(), C27262b.this.sdkCore.getInternalLogger());
            ActionEvent.Usr usr = C65438c.m204705a(userInfo) ? new ActionEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null;
            ActionEvent.Os os4 = new ActionEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null);
            ActionEvent.Device device = new ActionEvent.Device(C27264d.m80845h(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture());
            ActionEvent.Context context = new ActionEvent.Context(this.f99833o);
            return new ActionEvent(eventTimestamp, application, datadogContext.getService(), datadogContext.getVersion(), null, null, actionEventSession, gVarM80833C, actionEventView, usr, null, C27264d.m80844g(C27262b.this.networkInfo), null, this.f99834p, null, os4, device, new ActionEvent.Dd(new ActionEvent.DdSession(null, C27264d.m80846i(this.f99823e.getSessionStartReason()), 1, null), new ActionEvent.Configuration(Float.valueOf(C27262b.this.getSampleRate()), null, 2, null), null, null, 12, null), context, null, actionEventAction, 545840, null);
        }
    }

    /* compiled from: RumActionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.b$d */
    public static final class d extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f99835d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55134h.Action f99836e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RumContext rumContext, AbstractC55134h.Action action) {
            super(1);
            this.f99835d = rumContext;
            this.f99836e = action;
        }

        /* renamed from: a */
        public final void m80823a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f99835d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171541u(viewId, this.f99836e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m80823a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumActionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.b$e */
    public static final class e extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f99837d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55134h.Action f99838e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RumContext rumContext, AbstractC55134h.Action action) {
            super(1);
            this.f99837d = rumContext;
            this.f99838e = action;
        }

        /* renamed from: a */
        public final void m80824a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f99837d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171540l(viewId, this.f99838e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m80824a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    public C27262b(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, boolean z14, @NotNull Time eventTime, @NotNull EnumC87224c initialType, @NotNull String initialName, @NotNull Map<String, ? extends Object> initialAttributes, long j14, long j15, long j16, @NotNull C6534g featuresContextResolver, boolean z15, float f14) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(initialType, "initialType");
        Intrinsics.checkNotNullParameter(initialName, "initialName");
        Intrinsics.checkNotNullParameter(initialAttributes, "initialAttributes");
        Intrinsics.checkNotNullParameter(featuresContextResolver, "featuresContextResolver");
        this.parentScope = parentScope;
        this.sdkCore = sdkCore;
        this.waitForStop = z14;
        this.featuresContextResolver = featuresContextResolver;
        this.trackFrustrations = z15;
        this.sampleRate = f14;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.inactivityThresholdNs = timeUnit.toNanos(j15);
        this.maxDurationNs = timeUnit.toNanos(j16);
        this.eventTimestamp = eventTime.getTimestamp() + j14;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.actionId = string;
        this.type = initialType;
        this.name = initialName;
        long nanoTime = eventTime.getNanoTime();
        this.startedNanos = nanoTime;
        this.stoppedNanos = nanoTime;
        this.lastInteractionNanos = nanoTime;
        this.networkInfo = sdkCore.mo94795t();
        Map<String, Object> mapM123589B = C41077t.m123589B(initialAttributes);
        mapM123589B.putAll(C87222a.m274015a(sdkCore).getAttributes());
        this.attributes = mapM123589B;
        this.ongoingResourceKeys = new ArrayList();
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: a */
    public boolean getIsActive() {
        return !this.stopped;
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: c */
    public InterfaceC27267g mo80805c(@NotNull AbstractC27265e event, @NotNull InterfaceC27076a<Object> writer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(writer, "writer");
        long nanoTime = event.getEventTime().getNanoTime();
        boolean z14 = false;
        boolean z15 = nanoTime - this.lastInteractionNanos > this.inactivityThresholdNs;
        boolean z16 = nanoTime - this.startedNanos > this.maxDurationNs;
        C41068k.m123551L(this.ongoingResourceKeys, b.f99821d);
        if (this.waitForStop && !this.stopped) {
            z14 = true;
        }
        if (z15 && this.ongoingResourceKeys.isEmpty() && !z14) {
            m80819s(this.lastInteractionNanos, writer);
        } else if (z16) {
            m80819s(nanoTime, writer);
        } else if (event instanceof AbstractC27265e.SendCustomActionNow) {
            m80819s(this.lastInteractionNanos, writer);
        } else if (event instanceof AbstractC27265e.StartView) {
            m80814n(nanoTime, writer);
        } else if (event instanceof AbstractC27265e.StopView) {
            m80818r(nanoTime, writer);
        } else if (event instanceof AbstractC27265e.StopSession) {
            m80817q(nanoTime, writer);
        } else if (event instanceof AbstractC27265e.StopAction) {
            m80815o((AbstractC27265e.StopAction) event, nanoTime);
        } else if (event instanceof AbstractC27265e.StartResource) {
            m80813m((AbstractC27265e.StartResource) event, nanoTime);
        } else if (event instanceof AbstractC27265e.StopResource) {
            m80816p((AbstractC27265e.StopResource) event, nanoTime);
        } else if (event instanceof AbstractC27265e.AddError) {
            m80810j((AbstractC27265e.AddError) event, nanoTime, writer);
        } else if (event instanceof AbstractC27265e.StopResourceWithError) {
            m80812l(((AbstractC27265e.StopResourceWithError) event).getKey(), nanoTime);
        } else if (event instanceof AbstractC27265e.StopResourceWithStackTrace) {
            m80812l(((AbstractC27265e.StopResourceWithStackTrace) event).getKey(), nanoTime);
        } else if (event instanceof AbstractC27265e.AddLongTask) {
            m80811k(nanoTime);
        }
        if (this.sent) {
            return null;
        }
        return this;
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: d */
    public RumContext getRumContext() {
        return this.parentScope.getRumContext();
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    /* renamed from: h, reason: from getter */
    public final long getEventTimestamp() {
        return this.eventTimestamp;
    }

    /* renamed from: i, reason: from getter */
    public final float getSampleRate() {
        return this.sampleRate;
    }

    /* renamed from: j */
    public final void m80810j(AbstractC27265e.AddError event, long now, InterfaceC27076a<Object> writer) {
        this.lastInteractionNanos = now;
        this.errorCount++;
        if (event.getIsFatal()) {
            this.crashCount++;
            m80819s(now, writer);
        }
    }

    /* renamed from: k */
    public final void m80811k(long now) {
        this.lastInteractionNanos = now;
        this.longTaskCount++;
    }

    /* renamed from: l */
    public final void m80812l(Object eventKey, long now) {
        Object next;
        Iterator<T> it = this.ongoingResourceKeys.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((WeakReference) next).get(), eventKey)) {
                    break;
                }
            }
        }
        WeakReference weakReference = (WeakReference) next;
        if (weakReference != null) {
            this.ongoingResourceKeys.remove(weakReference);
            this.lastInteractionNanos = now;
            this.resourceCount--;
            this.errorCount++;
        }
    }

    /* renamed from: m */
    public final void m80813m(AbstractC27265e.StartResource event, long now) {
        this.lastInteractionNanos = now;
        this.resourceCount++;
        this.ongoingResourceKeys.add(new WeakReference<>(event.getKey()));
    }

    /* renamed from: n */
    public final void m80814n(long now, InterfaceC27076a<Object> writer) {
        this.ongoingResourceKeys.clear();
        m80819s(now, writer);
    }

    /* renamed from: o */
    public final void m80815o(AbstractC27265e.StopAction event, long now) {
        EnumC87224c type = event.getType();
        if (type != null) {
            this.type = type;
        }
        String name = event.getName();
        if (name != null) {
            this.name = name;
        }
        this.attributes.putAll(event.m80945b());
        this.stopped = true;
        this.stoppedNanos = now;
        this.lastInteractionNanos = now;
    }

    /* renamed from: p */
    public final void m80816p(AbstractC27265e.StopResource event, long now) {
        Object next;
        Iterator<T> it = this.ongoingResourceKeys.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((WeakReference) next).get(), event.getKey())) {
                    break;
                }
            }
        }
        WeakReference weakReference = (WeakReference) next;
        if (weakReference != null) {
            this.ongoingResourceKeys.remove(weakReference);
            this.lastInteractionNanos = now;
        }
    }

    /* renamed from: q */
    public final void m80817q(long now, InterfaceC27076a<Object> writer) {
        this.ongoingResourceKeys.clear();
        m80819s(now, writer);
    }

    /* renamed from: r */
    public final void m80818r(long now, InterfaceC27076a<Object> writer) {
        this.ongoingResourceKeys.clear();
        m80819s(now, writer);
    }

    /* renamed from: s */
    public final void m80819s(long endNanos, InterfaceC27076a<Object> writer) {
        String syntheticsResultId;
        if (this.sent) {
            return;
        }
        EnumC87224c enumC87224c = this.type;
        this.attributes.putAll(C87222a.m274015a(this.sdkCore).getAttributes());
        Map mapM123589B = C41077t.m123589B(this.attributes);
        RumContext rumContext = getRumContext();
        String str = this.name;
        long j14 = this.errorCount;
        long j15 = this.crashCount;
        long j16 = this.longTaskCount;
        long j17 = this.resourceCount;
        long jMax = Math.max(endNanos - this.startedNanos, 1L);
        String syntheticsTestId = rumContext.getSyntheticsTestId();
        ActionEvent.Synthetics synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = rumContext.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? null : new ActionEvent.Synthetics(rumContext.getSyntheticsTestId(), rumContext.getSyntheticsResultId(), null, 4, null);
        ActionEvent.f fVar = synthetics == null ? ActionEvent.f.USER : ActionEvent.f.SYNTHETICS;
        ArrayList arrayList = new ArrayList();
        if (this.trackFrustrations && j14 > 0 && enumC87224c == EnumC87224c.TAP) {
            arrayList.add(ActionEvent.m0.ERROR_TAP);
        }
        C65441f c65441fM204707b = C65439d.m204707b(this.sdkCore, writer, null, new c(rumContext, enumC87224c, str, j14, j15, j16, j17, arrayList, jMax, fVar, mapM123589B, synthetics), 2, null);
        AbstractC55134h.Action action = new AbstractC55134h.Action(arrayList.size(), C27264d.m80861x(enumC87224c), this.stoppedNanos);
        c65441fM204707b.m204720k(new d(rumContext, action));
        c65441fM204707b.m204721l(new e(rumContext, action));
        c65441fM204707b.m204722m();
        this.sent = true;
    }

    public /* synthetic */ C27262b(InterfaceC27267g interfaceC27267g, InterfaceC32015a interfaceC32015a, boolean z14, Time time, EnumC87224c enumC87224c, String str, Map map, long j14, long j15, long j16, C6534g c6534g, boolean z15, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC27267g, interfaceC32015a, z14, time, enumC87224c, str, map, j14, (i14 & 256) != 0 ? 100L : j15, (i14 & 512) != 0 ? 5000L : j16, (i14 & 1024) != 0 ? new C6534g() : c6534g, z15, f14);
    }
}

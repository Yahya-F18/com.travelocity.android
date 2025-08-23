package fh0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21724d;
import dh0.RumContext;
import ff0.C27080e;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import hf0.InterfaceC32015a;
import java.security.SecureRandom;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import jh0.InterfaceC36629d;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mh0.InterfaceC52252a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import rh0.C65437b;
import sf0.InterfaceC68649b;
import sh0.InterfaceC68724m;
import th0.InterfaceC72564a;
import uh0.InterfaceC75626a;
import zg0.InterfaceC87232k;

/* compiled from: RumSessionScope.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 y2\u00020\u0001:\u00031'*B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J'\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0017¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010-J\u0017\u00102\u001a\u00020.2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020.2\u0006\u00104\u001a\u00020\u001d2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010=\u001a\u00020.2\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010?R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010AR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010E\u001a\u0004\bF\u0010-R\u001a\u0010\u000b\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010E\u001a\u0004\bG\u0010-R\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010H\u001a\u0004\bI\u0010JR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010KR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\"\u0010<\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010[\u001a\u0002098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010^\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010c\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010E\u001a\u0004\b`\u0010-\"\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020%0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR*\u0010x\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\br\u0010?\u0012\u0004\bw\u00100\u001a\u0004\bs\u0010t\"\u0004\bu\u0010v¨\u0006z"}, m122960d2 = {"Lfh0/i;", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "Ljh0/d;", "sessionEndedMetricDispatcher", "", "sampleRate", "", "backgroundTrackingEnabled", "trackFrustrations", "Lfh0/j;", "viewChangedListener", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lsh0/m;", "cpuVitalMonitor", "memoryVitalMonitor", "frameRateVitalMonitor", "Lzg0/k;", "sessionListener", "applicationDisplayed", "Luh0/a;", "networkSettledResourceIdentifier", "Lth0/a;", "lastInteractionIdentifier", "Lmh0/a;", "slowFramesListener", "", "sessionInactivityNanos", "sessionMaxDurationNanos", "<init>", "(Lfh0/g;Lhf0/a;Ljh0/d;FZZLfh0/j;Lsf0/b;Lsh0/m;Lsh0/m;Lsh0/m;Lzg0/k;ZLuh0/a;Lth0/a;Lmh0/a;JJ)V", "Lfh0/e;", "event", "Lff0/a;", "", "writer", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/e;Lff0/a;)Lfh0/g;", "Ldh0/b;", "d", "()Ldh0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "", PhoneLaunchActivity.TAG, "()V", "b", "g", "(Lfh0/e;)V", "nanoTime", "Lfh0/i$c;", "reason", "e", "(JLfh0/i$c;)V", "Lfh0/i$d;", "state", "", "sessionId", "h", "(Lfh0/i$d;Ljava/lang/String;)V", "Lfh0/g;", "Lhf0/a;", "Ljh0/d;", "F", "getSampleRate$dd_sdk_android_rum_release", "()F", "Z", "getBackgroundTrackingEnabled$dd_sdk_android_rum_release", "getTrackFrustrations$dd_sdk_android_rum_release", "Lsf0/b;", "getFirstPartyHostHeaderTypeResolver$dd_sdk_android_rum_release", "()Lsf0/b;", "Lzg0/k;", "i", "J", "j", "k", "Ljava/lang/String;", "getSessionId$dd_sdk_android_rum_release", "()Ljava/lang/String;", "setSessionId$dd_sdk_android_rum_release", "(Ljava/lang/String;)V", "l", "Lfh0/i$d;", "getSessionState$dd_sdk_android_rum_release", "()Lfh0/i$d;", "setSessionState$dd_sdk_android_rum_release", "(Lfh0/i$d;)V", "sessionState", "m", "Lfh0/i$c;", "startReason", "n", "isActive$dd_sdk_android_rum_release", "setActive$dd_sdk_android_rum_release", "(Z)V", "isActive", "Ljava/util/concurrent/atomic/AtomicLong;", "o", "Ljava/util/concurrent/atomic/AtomicLong;", "sessionStartNs", "p", "lastUserInteractionNs", "Ljava/security/SecureRandom;", "q", "Ljava/security/SecureRandom;", "random", "Lff0/e;", "r", "Lff0/e;", "noOpWriter", "s", "getChildScope$dd_sdk_android_rum_release", "()Lfh0/g;", "setChildScope$dd_sdk_android_rum_release", "(Lfh0/g;)V", "getChildScope$dd_sdk_android_rum_release$annotations", "childScope", "t", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fh0.i */
/* loaded from: classes17.dex */
public final class C27269i implements InterfaceC27267g {

    /* renamed from: u */
    public static final long f100056u = TimeUnit.MINUTES.toNanos(15);

    /* renamed from: v */
    public static final long f100057v = TimeUnit.HOURS.toNanos(4);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27267g parentScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36629d sessionEndedMetricDispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean backgroundTrackingEnabled;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean trackFrustrations;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68649b firstPartyHostHeaderTypeResolver;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC87232k sessionListener;

    /* renamed from: i, reason: from kotlin metadata */
    public final long sessionInactivityNanos;

    /* renamed from: j, reason: from kotlin metadata */
    public final long sessionMaxDurationNanos;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String sessionId;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public d sessionState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public c startReason;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isActive;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong sessionStartNs;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong lastUserInteractionNs;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final SecureRandom random;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C27080e<Object> noOpWriter;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC27267g childScope;

    /* compiled from: RumSessionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.i$a */
    public static final class a extends Lambda implements Function1<Map<String, Object>, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m80992a(@NotNull Map<String, Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.putAll(C27269i.this.mo80806d().m64077p());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
            m80992a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumSessionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lfh0/i$c;", "", "", "asString", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.i$c */
    public enum c {
        USER_APP_LAUNCH("user_app_launch"),
        INACTIVITY_TIMEOUT("inactivity_timeout"),
        MAX_DURATION("max_duration"),
        BACKGROUND_LAUNCH("background_launch"),
        PREWARM("prewarm"),
        FROM_NON_INTERACTIVE_SESSION("from_non_interactive_session"),
        EXPLICIT_STOP("explicit_stop");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String asString;

        /* compiled from: RumSessionScope.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lfh0/i$c$a;", "", "<init>", "()V", "", "string", "Lfh0/i$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lfh0/i$c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fh0.i$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final c m80995a(String string) {
                for (c cVar : c.values()) {
                    if (Intrinsics.m123810e(cVar.getAsString(), string)) {
                        return cVar;
                    }
                }
                return null;
            }

            public Companion() {
            }
        }

        c(String str) {
            this.asString = str;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAsString() {
            return this.asString;
        }
    }

    /* compiled from: RumSessionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lfh0/i$d;", "", "", "asString", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.i$d */
    public enum d {
        NOT_TRACKED("NOT_TRACKED"),
        TRACKED("TRACKED"),
        EXPIRED("EXPIRED");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String asString;

        /* compiled from: RumSessionScope.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lfh0/i$d$a;", "", "<init>", "()V", "", "string", "Lfh0/i$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lfh0/i$d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fh0.i$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final d m80998a(String string) {
                for (d dVar : d.values()) {
                    if (Intrinsics.m123810e(dVar.getAsString(), string)) {
                        return dVar;
                    }
                }
                return null;
            }

            public Companion() {
            }
        }

        d(String str) {
            this.asString = str;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAsString() {
            return this.asString;
        }
    }

    public C27269i(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, float f14, boolean z14, boolean z15, InterfaceC27270j interfaceC27270j, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull InterfaceC68724m cpuVitalMonitor, @NotNull InterfaceC68724m memoryVitalMonitor, @NotNull InterfaceC68724m frameRateVitalMonitor, InterfaceC87232k interfaceC87232k, boolean z16, @NotNull InterfaceC75626a networkSettledResourceIdentifier, InterfaceC72564a interfaceC72564a, InterfaceC52252a interfaceC52252a, long j14, long j15) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
        Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
        Intrinsics.checkNotNullParameter(cpuVitalMonitor, "cpuVitalMonitor");
        Intrinsics.checkNotNullParameter(memoryVitalMonitor, "memoryVitalMonitor");
        Intrinsics.checkNotNullParameter(frameRateVitalMonitor, "frameRateVitalMonitor");
        Intrinsics.checkNotNullParameter(networkSettledResourceIdentifier, "networkSettledResourceIdentifier");
        this.parentScope = parentScope;
        this.sdkCore = sdkCore;
        this.sessionEndedMetricDispatcher = sessionEndedMetricDispatcher;
        this.sampleRate = f14;
        this.backgroundTrackingEnabled = z14;
        this.trackFrustrations = z15;
        this.firstPartyHostHeaderTypeResolver = firstPartyHostHeaderTypeResolver;
        this.sessionListener = interfaceC87232k;
        this.sessionInactivityNanos = j14;
        this.sessionMaxDurationNanos = j15;
        this.sessionId = RumContext.INSTANCE.m64079b();
        this.sessionState = d.NOT_TRACKED;
        this.startReason = c.USER_APP_LAUNCH;
        this.isActive = true;
        this.sessionStartNs = new AtomicLong(System.nanoTime());
        this.lastUserInteractionNs = new AtomicLong(0L);
        this.random = new SecureRandom();
        this.noOpWriter = new C27080e<>();
        this.childScope = new C27272l(this, sdkCore, sessionEndedMetricDispatcher, z14, z15, interfaceC27270j, firstPartyHostHeaderTypeResolver, cpuVitalMonitor, memoryVitalMonitor, frameRateVitalMonitor, z16, f14, networkSettledResourceIdentifier, interfaceC52252a, interfaceC72564a);
        sdkCore.mo63819r("rum", new a());
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: a, reason: from getter */
    public boolean getIsActive() {
        return this.isActive;
    }

    /* renamed from: b */
    public final boolean m80987b() {
        return !this.isActive && this.childScope == null;
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: c */
    public InterfaceC27267g mo80805c(@NotNull AbstractC27265e event, @NotNull InterfaceC27076a<Object> writer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (event instanceof AbstractC27265e.ResetSession) {
            m80988e(System.nanoTime(), c.EXPLICIT_STOP);
        } else if (event instanceof AbstractC27265e.StopSession) {
            m80989f();
        }
        m80990g(event);
        if (this.sessionState != d.TRACKED) {
            writer = this.noOpWriter;
        }
        if (!(event instanceof AbstractC27265e.SdkInit)) {
            InterfaceC27267g interfaceC27267g = this.childScope;
            this.childScope = interfaceC27267g != null ? interfaceC27267g.mo80805c(event, writer) : null;
        }
        if (m80987b()) {
            return null;
        }
        return this;
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: d */
    public RumContext mo80806d() {
        RumContext rumContextMo80806d = this.parentScope.mo80806d();
        return rumContextMo80806d.m64064b((32377 & 1) != 0 ? rumContextMo80806d.applicationId : null, (32377 & 2) != 0 ? rumContextMo80806d.sessionId : this.sessionId, (32377 & 4) != 0 ? rumContextMo80806d.isSessionActive : this.isActive, (32377 & 8) != 0 ? rumContextMo80806d.viewId : null, (32377 & 16) != 0 ? rumContextMo80806d.viewName : null, (32377 & 32) != 0 ? rumContextMo80806d.viewUrl : null, (32377 & 64) != 0 ? rumContextMo80806d.actionId : null, (32377 & 128) != 0 ? rumContextMo80806d.sessionState : this.sessionState, (32377 & 256) != 0 ? rumContextMo80806d.sessionStartReason : this.startReason, (32377 & 512) != 0 ? rumContextMo80806d.viewType : null, (32377 & 1024) != 0 ? rumContextMo80806d.syntheticsTestId : null, (32377 & 2048) != 0 ? rumContextMo80806d.syntheticsResultId : null, (32377 & 4096) != 0 ? rumContextMo80806d.viewTimestamp : 0L, (32377 & Segment.SIZE) != 0 ? rumContextMo80806d.viewTimestampOffset : 0L, (32377 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? rumContextMo80806d.hasReplay : false);
    }

    /* renamed from: e */
    public final void m80988e(long nanoTime, c reason) {
        boolean z14 = ((double) this.random.nextFloat()) < C65437b.m204704a(this.sampleRate);
        this.startReason = reason;
        this.sessionState = z14 ? d.TRACKED : d.NOT_TRACKED;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.sessionId = string;
        this.sessionStartNs.set(nanoTime);
        if (z14) {
            this.sessionEndedMetricDispatcher.mo109456f(this.sessionId, reason, this.sdkCore.mo28031i().getServerTimeOffsetMs(), this.backgroundTrackingEnabled);
        }
        InterfaceC87232k interfaceC87232k = this.sessionListener;
        if (interfaceC87232k != null) {
            interfaceC87232k.mo28431a(this.sessionId, !z14);
        }
    }

    /* renamed from: f */
    public final void m80989f() {
        this.isActive = false;
        this.sessionEndedMetricDispatcher.mo109452b(this.sessionId);
    }

    /* renamed from: g */
    public final void m80990g(AbstractC27265e event) {
        long jNanoTime = System.nanoTime();
        boolean zM123810e = Intrinsics.m123810e(this.sessionId, RumContext.INSTANCE.m64079b());
        boolean z14 = false;
        boolean z15 = jNanoTime - this.lastUserInteractionNs.get() >= this.sessionInactivityNanos;
        boolean z16 = jNanoTime - this.sessionStartNs.get() >= this.sessionMaxDurationNanos;
        boolean z17 = (event instanceof AbstractC27265e.StartView) || (event instanceof AbstractC27265e.StartAction);
        boolean zM123221O = ArraysKt___ArraysKt.m123221O(C27272l.INSTANCE.m81011a(), event.getClass());
        boolean z18 = event instanceof AbstractC27265e.SdkInit;
        boolean z19 = z18 && ((AbstractC27265e.SdkInit) event).getIsAppInForeground();
        if (z18 && !((AbstractC27265e.SdkInit) event).getIsAppInForeground()) {
            z14 = true;
        }
        if (z15 || z16 || !this.isActive) {
            this.sessionEndedMetricDispatcher.mo109457g(this.sessionId, this.sdkCore.mo28031i().getServerTimeOffsetMs());
        }
        if (z17 || z19) {
            if (zM123810e || z15 || z16) {
                m80988e(jNanoTime, zM123810e ? c.USER_APP_LAUNCH : z15 ? c.INACTIVITY_TIMEOUT : c.MAX_DURATION);
            }
            this.lastUserInteractionNs.set(jNanoTime);
        } else if (z15) {
            if (this.backgroundTrackingEnabled && (zM123221O || z14)) {
                m80988e(jNanoTime, c.BACKGROUND_LAUNCH);
                this.lastUserInteractionNs.set(jNanoTime);
            } else {
                this.sessionState = d.EXPIRED;
            }
        } else if (z16) {
            m80988e(jNanoTime, c.MAX_DURATION);
        }
        m80991h(this.sessionState, this.sessionId);
    }

    /* renamed from: h */
    public final void m80991h(d state, String sessionId) {
        boolean z14 = state == d.TRACKED;
        InterfaceC21724d feature = this.sdkCore.getFeature("session-replay");
        if (feature != null) {
            feature.mo63805a(C41077t.m123594n(TuplesKt.m122991a("type", "rum_session_renewed"), TuplesKt.m122991a("keepSession", Boolean.valueOf(z14)), TuplesKt.m122991a("sessionId", sessionId)));
        }
    }

    public /* synthetic */ C27269i(InterfaceC27267g interfaceC27267g, InterfaceC32015a interfaceC32015a, InterfaceC36629d interfaceC36629d, float f14, boolean z14, boolean z15, InterfaceC27270j interfaceC27270j, InterfaceC68649b interfaceC68649b, InterfaceC68724m interfaceC68724m, InterfaceC68724m interfaceC68724m2, InterfaceC68724m interfaceC68724m3, InterfaceC87232k interfaceC87232k, boolean z16, InterfaceC75626a interfaceC75626a, InterfaceC72564a interfaceC72564a, InterfaceC52252a interfaceC52252a, long j14, long j15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC27267g, interfaceC32015a, interfaceC36629d, f14, z14, z15, interfaceC27270j, interfaceC68649b, interfaceC68724m, interfaceC68724m2, interfaceC68724m3, interfaceC87232k, z16, interfaceC75626a, interfaceC72564a, interfaceC52252a, (i14 & 65536) != 0 ? f100056u : j14, (i14 & 131072) != 0 ? f100057v : j15);
    }
}

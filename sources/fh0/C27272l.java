package fh0;

import bf0.InterfaceC6448a;
import com.datadog.android.rum.DdRumContentProvider;
import com.datadog.android.rum.internal.anr.ANRException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dh0.RumContext;
import dh0.Time;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import hf0.InterfaceC32015a;
import hg0.EnumC32068a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jh0.C36627b;
import jh0.C36630e;
import jh0.InterfaceC36629d;
import kh0.C40471c;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lh0.C43982b;
import mh0.InterfaceC52252a;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import sf0.InterfaceC68649b;
import sh0.C68721j;
import sh0.InterfaceC68724m;
import th0.InterfaceC72564a;
import uh0.InterfaceC75626a;

/* compiled from: RumViewManagerScope.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000e\b\u0000\u0018\u0000 c2\u00020\u0001:\u0001*B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0017¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010+J%\u0010.\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020-2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b.\u0010/J%\u00100\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b0\u0010$J%\u00102\u001a\u00020\"2\u0006\u0010\u001e\u001a\u0002012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b2\u00103J%\u00104\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0003¢\u0006\u0004\b4\u0010$J\u0017\u00106\u001a\u0002052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010@R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010@R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010AR\u001a\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010ER\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010ER\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010ER\"\u0010\u0012\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010@\u001a\u0004\bF\u0010+\"\u0004\bG\u0010HR\u001a\u0010\u0014\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\u0016\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR \u0010[\u001a\b\u0012\u0004\u0012\u00020\u00010V8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\"\u0010_\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010@\u001a\u0004\b]\u0010+\"\u0004\b^\u0010HR\u0018\u0010b\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006d"}, m122960d2 = {"Lfh0/l;", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "Ljh0/d;", "sessionEndedMetricDispatcher", "", "backgroundTrackingEnabled", "trackFrustrations", "Lfh0/j;", "viewChangedListener", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lsh0/m;", "cpuVitalMonitor", "memoryVitalMonitor", "frameRateVitalMonitor", "applicationDisplayed", "", "sampleRate", "Luh0/a;", "initialResourceIdentifier", "Lmh0/a;", "slowFramesListener", "Lth0/a;", "lastInteractionIdentifier", "<init>", "(Lfh0/g;Lhf0/a;Ljh0/d;ZZLfh0/j;Lsf0/b;Lsh0/m;Lsh0/m;Lsh0/m;ZFLuh0/a;Lmh0/a;Lth0/a;)V", "Lfh0/e;", "event", "Lff0/a;", "", "writer", "", "g", "(Lfh0/e;Lff0/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/e;Lff0/a;)Lfh0/g;", "Ldh0/b;", "d", "()Ldh0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "j", "Lfh0/e$j;", "k", "(Lfh0/e$j;Lff0/a;)V", "i", "Lfh0/e$y;", "l", "(Lfh0/e$y;Lff0/a;)V", "h", "Lfh0/m;", PhoneLaunchActivity.TAG, "(Lfh0/e;)Lfh0/m;", "Ldh0/d;", "time", "e", "(Ldh0/d;)Lfh0/m;", "Lfh0/g;", "b", "Lhf0/a;", "Ljh0/d;", "Z", "Lfh0/j;", "Lsf0/b;", "getFirstPartyHostHeaderTypeResolver$dd_sdk_android_rum_release", "()Lsf0/b;", "Lsh0/m;", "getApplicationDisplayed$dd_sdk_android_rum_release", "setApplicationDisplayed$dd_sdk_android_rum_release", "(Z)V", "F", "getSampleRate$dd_sdk_android_rum_release", "()F", "m", "Luh0/a;", "getInitialResourceIdentifier$dd_sdk_android_rum_release", "()Luh0/a;", "n", "Lmh0/a;", "Lkh0/c;", "o", "Lkh0/c;", "interactionToNextViewMetricResolver", "", "p", "Ljava/util/List;", "getChildrenScopes$dd_sdk_android_rum_release", "()Ljava/util/List;", "childrenScopes", "q", "getStopped$dd_sdk_android_rum_release", "setStopped$dd_sdk_android_rum_release", "stopped", "r", "Ldh0/d;", "lastStoppedViewTime", "s", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh0.l */
/* loaded from: classes17.dex */
public final class C27272l implements InterfaceC27267g {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t */
    @NotNull
    public static final Class<?>[] f100098t = {AbstractC27265e.AddError.class, AbstractC27265e.StartAction.class, AbstractC27265e.StartResource.class};

    /* renamed from: u */
    @NotNull
    public static final Class<?>[] f100099u = {AbstractC27265e.ApplicationStarted.class, AbstractC27265e.KeepAlive.class, AbstractC27265e.ResetSession.class, AbstractC27265e.StopView.class, AbstractC27265e.ActionDropped.class, AbstractC27265e.ActionSent.class, AbstractC27265e.ErrorDropped.class, AbstractC27265e.ErrorSent.class, AbstractC27265e.LongTaskDropped.class, AbstractC27265e.LongTaskSent.class, AbstractC27265e.ResourceDropped.class, AbstractC27265e.ResourceSent.class, AbstractC27265e.UpdatePerformanceMetric.class};

    /* renamed from: v */
    public static final long f100100v = TimeUnit.SECONDS.toNanos(3);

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
    public final boolean backgroundTrackingEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean trackFrustrations;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC27270j viewChangedListener;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68649b firstPartyHostHeaderTypeResolver;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m cpuVitalMonitor;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m memoryVitalMonitor;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m frameRateVitalMonitor;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean applicationDisplayed;

    /* renamed from: l, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75626a initialResourceIdentifier;

    /* renamed from: n, reason: from kotlin metadata */
    public final InterfaceC52252a slowFramesListener;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C40471c interactionToNextViewMetricResolver;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC27267g> childrenScopes;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean stopped;

    /* renamed from: r, reason: from kotlin metadata */
    public Time lastStoppedViewTime;

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u0014\u0010\u0017\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lfh0/l$a;", "", "<init>", "()V", "", "Ljava/lang/Class;", "validBackgroundEventTypes", "[Ljava/lang/Class;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()[Ljava/lang/Class;", "", "ATTR_GAP_BETWEEN_VIEWS", "Ljava/lang/String;", "MESSAGE_GAP_BETWEEN_VIEWS", "MESSAGE_MISSING_VIEW", "MESSAGE_NEG_GAP_BETWEEN_VIEWS", "MESSAGE_UNKNOWN_MISSED_TYPE", "NO_ACTIVE_VIEW_FOR_LOADING_TIME_WARNING_MESSAGE", "RUM_APP_LAUNCH_VIEW_ID", "RUM_APP_LAUNCH_VIEW_NAME", "RUM_APP_LAUNCH_VIEW_URL", "RUM_BACKGROUND_VIEW_ID", "RUM_BACKGROUND_VIEW_NAME", "RUM_BACKGROUND_VIEW_URL", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Class<?>[] m81011a() {
            return C27272l.f100098t;
        }

        public Companion() {
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f100119d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "No active view found to add the loading time.";
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lpg0/a$a;", "g", "()Lpg0/a$a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.l$c */
    public static final class c extends Lambda implements Function0<AbstractC60023a.a> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC27265e f100120d;

        /* renamed from: e */
        public final /* synthetic */ boolean f100121e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC27265e abstractC27265e, boolean z14) {
            super(0);
            this.f100120d = abstractC27265e;
            this.f100121e = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC60023a.a invoke() {
            boolean overwrite = ((AbstractC27265e.AddViewLoadingTime) this.f100120d).getOverwrite();
            boolean z14 = this.f100121e;
            return new AbstractC60023a.a.C90042a(overwrite, z14, !z14, null, 8, null);
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f100122d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "A RUM event was detected, but no view is active. To track views automatically, try calling the RumConfiguration.Builder.useViewTrackingStrategy() method.\nYou can also track views manually using the RumMonitor.startView() and RumMonitor.stopView() methods.";
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ long f100123d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j14) {
            super(0);
            this.f100123d = j14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "[Mobile Metric] Gap between views", Arrays.copyOf(new Object[]{Long.valueOf(this.f100123d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ long f100124d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j14) {
            super(0);
            this.f100124d = j14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "[Mobile Metric] Negative gap between views", Arrays.copyOf(new Object[]{Long.valueOf(this.f100124d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final g f100125d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "A RUM event was detected, but no view is active. To track views automatically, try calling the RumConfiguration.Builder.useViewTrackingStrategy() method.\nYou can also track views manually using the RumMonitor.startView() and RumMonitor.stopView() methods.";
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final h f100126d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "A RUM event was detected, but no view is active. To track views automatically, try calling the RumConfiguration.Builder.useViewTrackingStrategy() method.\nYou can also track views manually using the RumMonitor.startView() and RumMonitor.stopView() methods.";
        }
    }

    /* compiled from: RumViewManagerScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.l$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f100127d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "An RUM event was detected, but no view is active, its missed type is unknown";
        }
    }

    public C27272l(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, boolean z14, boolean z15, InterfaceC27270j interfaceC27270j, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull InterfaceC68724m cpuVitalMonitor, @NotNull InterfaceC68724m memoryVitalMonitor, @NotNull InterfaceC68724m frameRateVitalMonitor, boolean z16, float f14, @NotNull InterfaceC75626a initialResourceIdentifier, InterfaceC52252a interfaceC52252a, InterfaceC72564a interfaceC72564a) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
        Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
        Intrinsics.checkNotNullParameter(cpuVitalMonitor, "cpuVitalMonitor");
        Intrinsics.checkNotNullParameter(memoryVitalMonitor, "memoryVitalMonitor");
        Intrinsics.checkNotNullParameter(frameRateVitalMonitor, "frameRateVitalMonitor");
        Intrinsics.checkNotNullParameter(initialResourceIdentifier, "initialResourceIdentifier");
        this.parentScope = parentScope;
        this.sdkCore = sdkCore;
        this.sessionEndedMetricDispatcher = sessionEndedMetricDispatcher;
        this.backgroundTrackingEnabled = z14;
        this.trackFrustrations = z15;
        this.viewChangedListener = interfaceC27270j;
        this.firstPartyHostHeaderTypeResolver = firstPartyHostHeaderTypeResolver;
        this.cpuVitalMonitor = cpuVitalMonitor;
        this.memoryVitalMonitor = memoryVitalMonitor;
        this.frameRateVitalMonitor = frameRateVitalMonitor;
        this.applicationDisplayed = z16;
        this.sampleRate = f14;
        this.initialResourceIdentifier = initialResourceIdentifier;
        this.slowFramesListener = interfaceC52252a;
        this.interactionToNextViewMetricResolver = new C40471c(sdkCore.getInternalLogger(), null, interfaceC72564a, 2, null);
        this.childrenScopes = new ArrayList();
    }

    /* renamed from: g */
    private final void m81003g(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        RumScopeKey rumScopeKeyM81064t;
        boolean zIsEmpty = this.childrenScopes.isEmpty();
        Iterator<InterfaceC27267g> it = this.childrenScopes.iterator();
        boolean isActive = false;
        while (true) {
            String id4 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC27267g next = it.next();
            isActive |= next.getIsActive();
            if ((event instanceof AbstractC27265e.StopView) && next.getIsActive()) {
                C27273m c27273m = next instanceof C27273m ? (C27273m) next : null;
                if (c27273m != null && (rumScopeKeyM81064t = c27273m.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String()) != null) {
                    id4 = rumScopeKeyM81064t.getId();
                }
                if (Intrinsics.m123810e(id4, ((AbstractC27265e.StopView) event).getKey().getId())) {
                    this.lastStoppedViewTime = event.getEventTime();
                }
            }
            if (next.mo80805c(event, writer) == null) {
                it.remove();
            }
        }
        if (!(event instanceof AbstractC27265e.AddViewLoadingTime) || isActive) {
            return;
        }
        InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, b.f100119d, null, false, null, 56, null);
        InterfaceC6448a.b.m28027c(this.sdkCore.getInternalLogger(), 0.0f, new c(event, zIsEmpty), 1, null);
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
        if ((event instanceof AbstractC27265e.ApplicationStarted) && !this.applicationDisplayed && !this.stopped) {
            m81009k((AbstractC27265e.ApplicationStarted) event, writer);
            return this;
        }
        m81003g(event, writer);
        if ((event instanceof AbstractC27265e.StartView) && !this.stopped) {
            m81010l((AbstractC27265e.StartView) event, writer);
            Time time = this.lastStoppedViewTime;
            if (time != null) {
                long nanoTime = event.getEventTime().getNanoTime() - time.getNanoTime();
                if (1 <= nanoTime && nanoTime < f100100v) {
                    InterfaceC6448a.b.m28028d(this.sdkCore.getInternalLogger(), new e(nanoTime), C41076s.m123584f(TuplesKt.m122991a("view_gap", Long.valueOf(nanoTime))), EnumC32068a.MEDIUM.getRate(), null, 8, null);
                } else if (nanoTime < 0) {
                    InterfaceC6448a.b.m28028d(this.sdkCore.getInternalLogger(), new f(nanoTime), C41076s.m123584f(TuplesKt.m122991a("view_gap", Long.valueOf(nanoTime))), EnumC32068a.MEDIUM.getRate(), null, 8, null);
                }
            }
            this.lastStoppedViewTime = null;
        } else if (event instanceof AbstractC27265e.StopSession) {
            this.stopped = true;
        } else {
            List<InterfaceC27267g> list = this.childrenScopes;
            int i14 = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC27267g) it.next()).getIsActive() && (i14 = i14 + 1) < 0) {
                        C41063f.m123536w();
                    }
                }
            }
            if (i14 == 0) {
                m81007i(event, writer);
            }
        }
        if (m81008j()) {
            return null;
        }
        return this;
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: d */
    public RumContext getInitialContext() {
        return this.parentScope.getInitialContext();
    }

    /* renamed from: e */
    public final C27273m m81004e(Time time) {
        EnumC27274n enumC27274n = EnumC27274n.APPLICATION_LAUNCH;
        return new C27273m(this, this.sdkCore, this.sessionEndedMetricDispatcher, new RumScopeKey("com.datadog.application-launch.view", "com/datadog/application-launch/view", "ApplicationLaunch"), time, C41077t.m123590j(), this.viewChangedListener, this.firstPartyHostHeaderTypeResolver, new C68721j(), new C68721j(), new C68721j(), null, enumC27274n, this.trackFrustrations, this.sampleRate, this.interactionToNextViewMetricResolver, new C43982b(this.initialResourceIdentifier, this.sdkCore.getInternalLogger()), this.slowFramesListener, new C36630e(enumC27274n, this.sdkCore.getInternalLogger(), null, 0.0f, 12, null), 2048, null);
    }

    /* renamed from: f */
    public final C27273m m81005f(AbstractC27265e event) {
        EnumC27274n enumC27274n = EnumC27274n.BACKGROUND;
        return new C27273m(this, this.sdkCore, this.sessionEndedMetricDispatcher, new RumScopeKey("com.datadog.background.view", "com/datadog/background/view", "Background"), event.getEventTime(), C41077t.m123590j(), this.viewChangedListener, this.firstPartyHostHeaderTypeResolver, new C68721j(), new C68721j(), new C68721j(), null, enumC27274n, this.trackFrustrations, this.sampleRate, this.interactionToNextViewMetricResolver, new C43982b(this.initialResourceIdentifier, this.sdkCore.getInternalLogger()), this.slowFramesListener, new C36630e(enumC27274n, this.sdkCore.getInternalLogger(), null, 0.0f, 12, null), 2048, null);
    }

    /* renamed from: h */
    public final void m81006h(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        if ((event instanceof AbstractC27265e.AddError) && (((AbstractC27265e.AddError) event).getThrowable() instanceof ANRException)) {
            return;
        }
        boolean zM123221O = ArraysKt___ArraysKt.m123221O(f100098t, event.getClass());
        boolean zM123221O2 = ArraysKt___ArraysKt.m123221O(f100099u, event.getClass());
        if (!zM123221O || !this.backgroundTrackingEnabled) {
            if (zM123221O2) {
                return;
            }
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, d.f100122d, null, false, null, 56, null);
        } else {
            C27273m c27273mM81005f = m81005f(event);
            c27273mM81005f.mo80805c(event, writer);
            this.childrenScopes.add(c27273mM81005f);
            this.lastStoppedViewTime = null;
        }
    }

    /* renamed from: i */
    public final void m81007i(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        Unit unit;
        boolean z14 = DdRumContentProvider.INSTANCE.m35487b() == 100;
        if (event instanceof AbstractC27265e.AddViewLoadingTime) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, g.f100125d, null, false, null, 56, null);
            return;
        }
        if (this.applicationDisplayed || !z14) {
            m81006h(event, writer);
        } else if (!ArraysKt___ArraysKt.m123221O(f100099u, event.getClass())) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, h.f100126d, null, false, null, 56, null);
        }
        C36627b.b bVarM109444a = C36627b.b.INSTANCE.m109444a(event);
        if (bVarM109444a != null) {
            this.sessionEndedMetricDispatcher.mo109455e(this.parentScope.getInitialContext().getSessionId(), bVarM109444a);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, i.f100127d, null, false, null, 56, null);
        }
    }

    /* renamed from: j */
    public final boolean m81008j() {
        return this.stopped && this.childrenScopes.isEmpty();
    }

    /* renamed from: k */
    public final void m81009k(AbstractC27265e.ApplicationStarted event, InterfaceC27076a<Object> writer) {
        C27273m c27273mM81004e = m81004e(event.getEventTime());
        this.applicationDisplayed = true;
        c27273mM81004e.mo80805c(event, writer);
        this.childrenScopes.add(c27273mM81004e);
    }

    /* renamed from: l */
    public final void m81010l(AbstractC27265e.StartView event, InterfaceC27076a<Object> writer) {
        C27273m c27273mM81074c = C27273m.INSTANCE.m81074c(this, this.sessionEndedMetricDispatcher, this.sdkCore, event, this.viewChangedListener, this.firstPartyHostHeaderTypeResolver, this.cpuVitalMonitor, this.memoryVitalMonitor, this.frameRateVitalMonitor, this.trackFrustrations, this.sampleRate, this.interactionToNextViewMetricResolver, this.initialResourceIdentifier, this.slowFramesListener);
        this.applicationDisplayed = true;
        this.childrenScopes.add(c27273mM81074c);
        c27273mM81074c.mo80805c(new AbstractC27265e.KeepAlive(null, 1, null), writer);
        InterfaceC27270j interfaceC27270j = this.viewChangedListener;
        if (interfaceC27270j != null) {
            interfaceC27270j.mo80825b(new RumViewInfo(event.getKey(), event.m80943b(), true));
        }
    }
}

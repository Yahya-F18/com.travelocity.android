package lh0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import jh0.EnumC36631f;
import jh0.InterfaceC36626a;
import jh0.ViewInitializationMetricsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import uh0.C75629d;
import uh0.InterfaceC75626a;
import uh0.NetworkSettledResourceContext;

/* compiled from: NetworkSettledMetricResolver.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001\u001dB\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001d\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00120 j\b\u0012\u0004\u0012\u00020\u0012`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010,¨\u0006/"}, m122960d2 = {"Llh0/b;", "", "Luh0/a;", "initialResourceIdentifier", "Lbf0/a;", "internalLogger", "<init>", "(Luh0/a;Lbf0/a;)V", "", "eventTimestampInNanos", "", "g", "(J)V", "Llh0/a;", "context", "e", "(Llh0/a;)V", PhoneLaunchActivity.TAG, "", "resourceId", "d", "(Ljava/lang/String;)V", "h", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Long;", "Ljh0/g;", "b", "()Ljh0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luh0/a;", "Lbf0/a;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "resourceStartedTimestamps", "Ljava/lang/Long;", "networkSettleMaxValue", "viewCreatedTimestamp", "lastComputedMetric", "", "Z", "viewWasStopped", "Llh0/b$a$a;", "Llh0/b$a$a;", "currentViewDiagnostic", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: lh0.b */
/* loaded from: classes17.dex */
public final class C43982b {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75626a initialResourceIdentifier;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HashSet<String> resourceStartedTimestamps;

    /* renamed from: d, reason: from kotlin metadata */
    public volatile Long networkSettleMaxValue;

    /* renamed from: e, reason: from kotlin metadata */
    public volatile Long viewCreatedTimestamp;

    /* renamed from: f, reason: from kotlin metadata */
    public volatile Long lastComputedMetric;

    /* renamed from: g, reason: from kotlin metadata */
    public volatile boolean viewWasStopped;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public volatile Companion.C89936a currentViewDiagnostic;

    /* compiled from: NetworkSettledMetricResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Llh0/b$a;", "", "<init>", "()V", "Luh0/a;", "Ljh0/f;", "b", "(Luh0/a;)Ljh0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lh0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final EnumC36631f m138325b(InterfaceC75626a interfaceC75626a) {
            return !(interfaceC75626a instanceof C75629d) ? EnumC36631f.CUSTOM : ((C75629d) interfaceC75626a).m236968b() ? EnumC36631f.TIME_BASED_DEFAULT : EnumC36631f.TIME_BASED_CUSTOM;
        }

        public Companion() {
        }

        /* compiled from: NetworkSettledMetricResolver.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Llh0/b$a$a;", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "started", "initial", "stopped", "dropped", "<init>", "(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;)V", "Ljh0/a$b;", "e", "()Ljh0/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicInteger;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/concurrent/atomic/AtomicInteger;", "b", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: lh0.b$a$a, reason: collision with other inner class name */
        public static final class C89936a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final AtomicInteger started;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final AtomicInteger initial;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final AtomicInteger stopped;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final AtomicInteger dropped;

            public C89936a(@NotNull AtomicInteger started, @NotNull AtomicInteger initial, @NotNull AtomicInteger stopped, @NotNull AtomicInteger dropped) {
                Intrinsics.checkNotNullParameter(started, "started");
                Intrinsics.checkNotNullParameter(initial, "initial");
                Intrinsics.checkNotNullParameter(stopped, "stopped");
                Intrinsics.checkNotNullParameter(dropped, "dropped");
                this.started = started;
                this.initial = initial;
                this.stopped = stopped;
                this.dropped = dropped;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final AtomicInteger getDropped() {
                return this.dropped;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final AtomicInteger getInitial() {
                return this.initial;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final AtomicInteger getStarted() {
                return this.started;
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final AtomicInteger getStopped() {
                return this.stopped;
            }

            @NotNull
            /* renamed from: e */
            public final InterfaceC36626a.b m138330e() {
                int i14 = this.started.get();
                int i15 = this.initial.get();
                return i14 == 0 ? InterfaceC36626a.b.NO_RESOURCES : i15 == 0 ? InterfaceC36626a.b.NO_INITIAL_RESOURCES : i15 > this.dropped.get() + this.stopped.get() ? InterfaceC36626a.b.NOT_SETTLED_YET : InterfaceC36626a.b.UNKNOWN;
            }

            public /* synthetic */ C89936a(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicInteger atomicInteger4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
                this((i14 & 1) != 0 ? new AtomicInteger(0) : atomicInteger, (i14 & 2) != 0 ? new AtomicInteger(0) : atomicInteger2, (i14 & 4) != 0 ? new AtomicInteger(0) : atomicInteger3, (i14 & 8) != 0 ? new AtomicInteger(0) : atomicInteger4);
            }
        }
    }

    /* compiled from: NetworkSettledMetricResolver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lh0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f176485d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[ViewNetworkSettledMetric] There was no view created yet for this resource";
        }
    }

    /* compiled from: NetworkSettledMetricResolver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lh0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f176486d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[ViewNetworkSettledMetric] Not all the initial resources were stopped for this view";
        }
    }

    public C43982b(@NotNull InterfaceC75626a initialResourceIdentifier, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(initialResourceIdentifier, "initialResourceIdentifier");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.initialResourceIdentifier = initialResourceIdentifier;
        this.internalLogger = internalLogger;
        this.resourceStartedTimestamps = new HashSet<>();
        this.currentViewDiagnostic = new Companion.C89936a(null, null, null, null, 15, null);
    }

    /* renamed from: a */
    public final Long m138316a() {
        if (this.viewCreatedTimestamp == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.MAINTAINER, b.f176485d, null, false, null, 56, null);
            return null;
        }
        if (this.resourceStartedTimestamps.size() <= 0) {
            return this.networkSettleMaxValue;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.MAINTAINER, c.f176486d, null, false, null, 56, null);
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final ViewInitializationMetricsState m138317b() {
        Long lM138318c = m138318c();
        return new ViewInitializationMetricsState(lM138318c, INSTANCE.m138325b(this.initialResourceIdentifier), lM138318c == null ? this.currentViewDiagnostic.m138330e() : null);
    }

    /* renamed from: c */
    public final Long m138318c() {
        if (this.viewWasStopped) {
            return this.lastComputedMetric;
        }
        this.lastComputedMetric = m138316a();
        return this.lastComputedMetric;
    }

    /* renamed from: d */
    public final void m138319d(@NotNull String resourceId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        if (this.viewWasStopped) {
            return;
        }
        this.currentViewDiagnostic.getDropped().incrementAndGet();
        this.resourceStartedTimestamps.remove(resourceId);
    }

    /* renamed from: e */
    public final void m138320e(@NotNull InternalResourceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.viewWasStopped) {
            return;
        }
        this.currentViewDiagnostic.getStarted().incrementAndGet();
        if (this.initialResourceIdentifier.mo236965a(new NetworkSettledResourceContext(context.getResourceId(), context.getEventCreatedAtNanos(), this.viewCreatedTimestamp))) {
            this.currentViewDiagnostic.getInitial().incrementAndGet();
            this.resourceStartedTimestamps.add(context.getResourceId());
        }
    }

    /* renamed from: f */
    public final void m138321f(@NotNull InternalResourceContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.viewWasStopped) {
            return;
        }
        Long l14 = this.viewCreatedTimestamp;
        Long l15 = this.networkSettleMaxValue;
        long jLongValue = l15 != null ? l15.longValue() : 0L;
        boolean zRemove = this.resourceStartedTimestamps.remove(context.getResourceId());
        if (l14 == null || !zRemove) {
            return;
        }
        this.currentViewDiagnostic.getStopped().incrementAndGet();
        long eventCreatedAtNanos = context.getEventCreatedAtNanos() - l14.longValue();
        if (eventCreatedAtNanos > jLongValue) {
            this.networkSettleMaxValue = Long.valueOf(eventCreatedAtNanos);
        }
    }

    /* renamed from: g */
    public final void m138322g(long eventTimestampInNanos) {
        this.viewCreatedTimestamp = Long.valueOf(eventTimestampInNanos);
        this.currentViewDiagnostic = new Companion.C89936a(null, null, null, null, 15, null);
    }

    /* renamed from: h */
    public final void m138323h() {
        this.viewWasStopped = true;
        this.resourceStartedTimestamps.clear();
    }
}

package iw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.AbstractC20909z;
import cw3.C20870a;
import cw3.C20871a0;
import du3.C23268a;
import hw3.InterfaceC33249j;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.C84106p;
import xv3.C84114r;
import xv3.InterfaceC84067f3;
import xv3.InterfaceC84098n;
import zv3.C88753l;

/* compiled from: Semaphore.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR,\u0010$\u001a\u001a\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00070\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010&\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010\u000bR\u0011\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00018\u0002X\u0082\u0004R\u000b\u0010)\u001a\u00020\u00018\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00018\u0002X\u0082\u0004R\u000b\u0010+\u001a\u00020\u00018\u0002X\u0082\u0004R\u000b\u0010,\u001a\u00020\u00018\u0002X\u0082\u0004¨\u0006-"}, m122960d2 = {"Liw3/j;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()I", "k", "()V", "Lxv3/f3;", "waiter", "", "j", "(Lxv3/f3;)Z", Defaults.ABLY_VERSION_PARAM, "()Z", "u", "(Ljava/lang/Object;)Z", "t", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/n;", "h", "(Lxv3/n;)V", "release", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "Lkotlin/Function3;", "", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/jvm/functions/Function3;", "onCancellationRelease", "m", "availablePermits", "Liw3/m;", "head", "deqIdx", "tail", "enqIdx", "_availablePermits", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iw3.j */
/* loaded from: classes11.dex */
public class C35708j {

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f136692c = AtomicReferenceFieldUpdater.newUpdater(C35708j.class, Object.class, "head$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f136693d = AtomicLongFieldUpdater.newUpdater(C35708j.class, "deqIdx$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f136694e = AtomicReferenceFieldUpdater.newUpdater(C35708j.class, Object.class, "tail$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f136695f = AtomicLongFieldUpdater.newUpdater(C35708j.class, "enqIdx$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f136696g = AtomicIntegerFieldUpdater.newUpdater(C35708j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: from kotlin metadata */
    public final int permits;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function3<Throwable, Unit, CoroutineContext, Unit> onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* compiled from: Semaphore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iw3.j$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Long, C35711m, C35711m> {

        /* renamed from: d */
        public static final a f136699d = new a();

        public a() {
            super(2, C35710l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C35711m invoke(Long l14, C35711m c35711m) {
            return m106838r(l14.longValue(), c35711m);
        }

        /* renamed from: r */
        public final C35711m m106838r(long j14, C35711m c35711m) {
            return C35710l.m106849j(j14, c35711m);
        }
    }

    /* compiled from: Semaphore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iw3.j$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Long, C35711m, C35711m> {

        /* renamed from: d */
        public static final b f136700d = new b();

        public b() {
            super(2, C35710l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C35711m invoke(Long l14, C35711m c35711m) {
            return m106839r(l14.longValue(), c35711m);
        }

        /* renamed from: r */
        public final C35711m m106839r(long j14, C35711m c35711m) {
            return C35710l.m106849j(j14, c35711m);
        }
    }

    public C35708j(int i14, int i15) {
        this.permits = i14;
        if (i14 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i14).toString());
        }
        if (i15 < 0 || i15 > i14) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i14).toString());
        }
        C35711m c35711m = new C35711m(0L, null, 2);
        this.head$volatile = c35711m;
        this.tail$volatile = c35711m;
        this._availablePermits$volatile = i14 - i15;
        this.onCancellationRelease = new Function3() { // from class: iw3.i
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C35708j.m106827s(this.f136691d, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* renamed from: s */
    public static final Unit m106827s(C35708j c35708j, Throwable th4, Unit unit, CoroutineContext coroutineContext) {
        c35708j.release();
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final Object m106828c(@NotNull Continuation<? super Unit> continuation) {
        if (m106833l() > 0) {
            return Unit.f159932a;
        }
        Object objM106830i = m106830i(continuation);
        return objM106830i == C23268a.m68194g() ? objM106830i : Unit.f159932a;
    }

    /* renamed from: h */
    public final void m106829h(@NotNull InterfaceC84098n<? super Unit> waiter) {
        while (m106833l() <= 0) {
            Intrinsics.m123813h(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m106831j((InterfaceC84067f3) waiter)) {
                return;
            }
        }
        waiter.mo106805L(Unit.f159932a, this.onCancellationRelease);
    }

    /* renamed from: i */
    public final Object m106830i(Continuation<? super Unit> continuation) {
        C84106p c84106pM264727b = C84114r.m264727b(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation));
        try {
            if (!m106831j(c84106pM264727b)) {
                m106829h(c84106pM264727b);
            }
            Object objM264711u = c84106pM264727b.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        } catch (Throwable th4) {
            c84106pM264727b.m264696K();
            throw th4;
        }
    }

    /* renamed from: j */
    public final boolean m106831j(InterfaceC84067f3 waiter) {
        Object objM61025c;
        C35711m c35711m = (C35711m) f136694e.get(this);
        long andIncrement = f136695f.getAndIncrement(this);
        a aVar = a.f136699d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136694e;
        long j14 = andIncrement / C35710l.f136706f;
        loop0: while (true) {
            objM61025c = C20870a.m61025c(c35711m, j14, aVar);
            if (!C20871a0.m61028c(objM61025c)) {
                AbstractC20909z abstractC20909zM61027b = C20871a0.m61027b(objM61025c);
                while (true) {
                    AbstractC20909z abstractC20909z = (AbstractC20909z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC20909z.id >= abstractC20909zM61027b.id) {
                        break loop0;
                    }
                    if (!abstractC20909zM61027b.m61182u()) {
                        break;
                    }
                    if (C56828b.m177246a(atomicReferenceFieldUpdater, this, abstractC20909z, abstractC20909zM61027b)) {
                        if (abstractC20909z.m61178p()) {
                            abstractC20909z.m61041n();
                        }
                    } else if (abstractC20909zM61027b.m61178p()) {
                        abstractC20909zM61027b.m61041n();
                    }
                }
            } else {
                break;
            }
        }
        C35711m c35711m2 = (C35711m) C20871a0.m61027b(objM61025c);
        int i14 = (int) (andIncrement % C35710l.f136706f);
        if (C88753l.m278941a(c35711m2.getF136707h(), i14, null, waiter)) {
            waiter.mo98478d(c35711m2, i14);
            return true;
        }
        if (!C88753l.m278941a(c35711m2.getF136707h(), i14, C35710l.f136702b, C35710l.f136703c)) {
            return false;
        }
        if (waiter instanceof InterfaceC84098n) {
            Intrinsics.m123813h(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC84098n) waiter).mo106805L(Unit.f159932a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof InterfaceC33249j)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((InterfaceC33249j) waiter).mo98479e(Unit.f159932a);
        }
        return true;
    }

    /* renamed from: k */
    public final void m106832k() {
        int i14;
        do {
            i14 = f136696g.get(this);
            if (i14 <= this.permits) {
                return;
            }
        } while (!f136696g.compareAndSet(this, i14, this.permits));
    }

    /* renamed from: l */
    public final int m106833l() {
        int andDecrement;
        do {
            andDecrement = f136696g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* renamed from: m */
    public final int m106834m() {
        return Math.max(f136696g.get(this), 0);
    }

    public final void release() {
        do {
            int andIncrement = f136696g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                m106832k();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m106837v());
    }

    /* renamed from: t */
    public final boolean m106835t() {
        while (true) {
            int i14 = f136696g.get(this);
            if (i14 > this.permits) {
                m106832k();
            } else {
                if (i14 <= 0) {
                    return false;
                }
                if (f136696g.compareAndSet(this, i14, i14 - 1)) {
                    return true;
                }
            }
        }
    }

    /* renamed from: u */
    public final boolean m106836u(Object obj) {
        if (!(obj instanceof InterfaceC84098n)) {
            if (obj instanceof InterfaceC33249j) {
                return ((InterfaceC33249j) obj).mo98480f(this, Unit.f159932a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC84098n interfaceC84098n = (InterfaceC84098n) obj;
        Object objMo106813i0 = interfaceC84098n.mo106813i0(Unit.f159932a, null, this.onCancellationRelease);
        if (objMo106813i0 == null) {
            return false;
        }
        interfaceC84098n.mo106806M(objMo106813i0);
        return true;
    }

    /* renamed from: v */
    public final boolean m106837v() {
        Object objM61025c;
        C35711m c35711m = (C35711m) f136692c.get(this);
        long andIncrement = f136693d.getAndIncrement(this);
        long j14 = andIncrement / C35710l.f136706f;
        b bVar = b.f136700d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f136692c;
        loop0: while (true) {
            objM61025c = C20870a.m61025c(c35711m, j14, bVar);
            if (C20871a0.m61028c(objM61025c)) {
                break;
            }
            AbstractC20909z abstractC20909zM61027b = C20871a0.m61027b(objM61025c);
            while (true) {
                AbstractC20909z abstractC20909z = (AbstractC20909z) atomicReferenceFieldUpdater.get(this);
                if (abstractC20909z.id >= abstractC20909zM61027b.id) {
                    break loop0;
                }
                if (!abstractC20909zM61027b.m61182u()) {
                    break;
                }
                if (C56828b.m177246a(atomicReferenceFieldUpdater, this, abstractC20909z, abstractC20909zM61027b)) {
                    if (abstractC20909z.m61178p()) {
                        abstractC20909z.m61041n();
                    }
                } else if (abstractC20909zM61027b.m61178p()) {
                    abstractC20909zM61027b.m61041n();
                }
            }
        }
        C35711m c35711m2 = (C35711m) C20871a0.m61027b(objM61025c);
        c35711m2.m61032c();
        if (c35711m2.id > j14) {
            return false;
        }
        int i14 = (int) (andIncrement % C35710l.f136706f);
        Object andSet = c35711m2.getF136707h().getAndSet(i14, C35710l.f136702b);
        if (andSet != null) {
            if (andSet == C35710l.f136705e) {
                return false;
            }
            return m106836u(andSet);
        }
        int i15 = C35710l.f136701a;
        for (int i16 = 0; i16 < i15; i16++) {
            if (c35711m2.getF136707h().get(i14) == C35710l.f136703c) {
                return true;
            }
        }
        return !C88753l.m278941a(c35711m2.getF136707h(), i14, C35710l.f136702b, C35710l.f136704d);
    }
}

package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.C20893l0;
import cw3.C20899p;
import cw3.InterfaceC20895m0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.InterfaceC84139x0;

/* compiled from: EventLoop.common.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004>?@AB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000109098\u0002X\u0082\u0004R\u0013\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;098\u0002X\u0082\u0004R\u000b\u0010=\u001a\u0002098\u0002X\u0082\u0004¨\u0006B"}, m122960d2 = {"Lxv3/l1;", "Lxv3/m1;", "Lxv3/x0;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "n1", "(Ljava/lang/Runnable;)Z", "k1", "()Ljava/lang/Runnable;", "", "m1", "j1", "Lxv3/l1$c;", "y1", "(Lxv3/l1$c;)Z", "", "now", "delayedTask", "", "v1", "(JLxv3/l1$c;)I", "s1", "shutdown", "timeMillis", "Lxv3/n;", "continuation", "e", "(JLxv3/n;)V", "block", "Lxv3/g1;", "w1", "(JLjava/lang/Runnable;)Lxv3/g1;", "c1", "()J", "Lkotlin/coroutines/CoroutineContext;", "context", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "l1", "(Ljava/lang/Runnable;)V", "u1", "(JLxv3/l1$c;)V", "t1", "value", "r", "()Z", "x1", "(Z)V", "isCompleted", "r1", "isEmpty", "N0", "nextTime", "", "_queue", "Lxv3/l1$d;", "_delayed", "_isCompleted", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.l1 */
/* loaded from: classes11.dex */
public abstract class AbstractC84092l1 extends AbstractC84096m1 implements InterfaceC84139x0 {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f346780h = AtomicReferenceFieldUpdater.newUpdater(AbstractC84092l1.class, Object.class, "_queue$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f346781i = AtomicReferenceFieldUpdater.newUpdater(AbstractC84092l1.class, Object.class, "_delayed$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346782j = AtomicIntegerFieldUpdater.newUpdater(AbstractC84092l1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* compiled from: EventLoop.common.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lxv3/l1$a;", "Lxv3/l1$c;", "", "nanoTime", "Lxv3/n;", "", "cont", "<init>", "(Lxv3/l1;JLxv3/n;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lxv3/n;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.l1$a */
    public final class a extends c {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84098n<Unit> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j14, @NotNull InterfaceC84098n<? super Unit> interfaceC84098n) {
            super(j14);
            this.cont = interfaceC84098n;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.mo106815v(AbstractC84092l1.this, Unit.f159932a);
        }

        @Override // xv3.AbstractC84092l1.c
        @NotNull
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lxv3/l1$b;", "Lxv3/l1$c;", "", "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", "", "run", "()V", "", "toString", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.l1$b */
    public static final class b extends c {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final Runnable block;

        public b(long j14, @NotNull Runnable runnable) {
            super(j14);
            this.block = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // xv3.AbstractC84092l1.c
        @NotNull
        public String toString() {
            return super.toString() + this.block;
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lxv3/l1$c;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lxv3/g1;", "Lcw3/m0;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", "k", "(Lxv3/l1$c;)I", "now", "", "m", "(J)Z", "Lxv3/l1$d;", "delayed", "Lxv3/l1;", "eventLoop", "l", "(JLxv3/l1$d;Lxv3/l1;)I", "", "dispose", "()V", "", "toString", "()Ljava/lang/String;", "d", "J", "_heap", "Ljava/lang/Object;", "e", "I", "getIndex", "()I", "setIndex", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcw3/l0;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcw3/l0;", "i", "(Lcw3/l0;)V", "heap", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.l1$c */
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC84070g1, InterfaceC20895m0 {
        private volatile Object _heap;

        /* renamed from: d, reason: from kotlin metadata */
        @JvmField
        public long nanoTime;

        /* renamed from: e, reason: from kotlin metadata */
        public int index = -1;

        public c(long j14) {
            this.nanoTime = j14;
        }

        @Override // cw3.InterfaceC20895m0
        /* renamed from: a */
        public C20893l0<?> mo61118a() {
            Object obj = this._heap;
            if (obj instanceof C20893l0) {
                return (C20893l0) obj;
            }
            return null;
        }

        @Override // xv3.InterfaceC84070g1
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C84104o1.f346795a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m61110h(this);
                    }
                    this._heap = C84104o1.f346795a;
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // cw3.InterfaceC20895m0
        public int getIndex() {
            return this.index;
        }

        @Override // cw3.InterfaceC20895m0
        /* renamed from: i */
        public void mo61119i(C20893l0<?> c20893l0) {
            if (this._heap == C84104o1.f346795a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = c20893l0;
        }

        @Override // java.lang.Comparable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull c other) {
            long j14 = this.nanoTime - other.nanoTime;
            if (j14 > 0) {
                return 1;
            }
            return j14 < 0 ? -1 : 0;
        }

        /* renamed from: l */
        public final int m264668l(long now, @NotNull d delayed, @NotNull AbstractC84092l1 eventLoop) {
            synchronized (this) {
                if (this._heap == C84104o1.f346795a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        c cVarM61105b = delayed.m61105b();
                        if (eventLoop.m264653r()) {
                            return 1;
                        }
                        if (cVarM61105b == null) {
                            delayed.timeNow = now;
                        } else {
                            long j14 = cVarM61105b.nanoTime;
                            if (j14 - now < 0) {
                                now = j14;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j15 = this.nanoTime;
                        long j16 = delayed.timeNow;
                        if (j15 - j16 < 0) {
                            this.nanoTime = j16;
                        }
                        delayed.m61104a(this);
                        return 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }

        /* renamed from: m */
        public final boolean m264669m(long now) {
            return now - this.nanoTime >= 0;
        }

        @Override // cw3.InterfaceC20895m0
        public void setIndex(int i14) {
            this.index = i14;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lxv3/l1$d;", "Lcw3/l0;", "Lxv3/l1$c;", "", "timeNow", "<init>", "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.l1$d */
    public static final class d extends C20893l0<c> {

        /* renamed from: c, reason: from kotlin metadata */
        @JvmField
        public long timeNow;

        public d(long j14) {
            this.timeNow = j14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final boolean m264653r() {
        return f346782j.get(this) != 0;
    }

    @Override // xv3.AbstractC84088k1
    /* renamed from: N0 */
    public long mo264636N0() {
        c cVarM61108f;
        if (super.mo264636N0() == 0) {
            return 0L;
        }
        Object obj = f346780h.get(this);
        if (obj != null) {
            if (!(obj instanceof C20899p)) {
                return obj == C84104o1.f346796b ? Long.MAX_VALUE : 0L;
            }
            if (!((C20899p) obj).m61152j()) {
                return 0L;
            }
        }
        d dVar = (d) f346781i.get(this);
        if (dVar == null || (cVarM61108f = dVar.m61108f()) == null) {
            return Long.MAX_VALUE;
        }
        long j14 = cVarM61108f.nanoTime;
        C84048c.m264449a();
        return C41123b.m123970h(j14 - System.nanoTime(), 0L);
    }

    @Override // xv3.AbstractC84088k1
    /* renamed from: c1 */
    public long mo264640c1() {
        if (m264641d1()) {
            return 0L;
        }
        m264657m1();
        Runnable runnableM264655k1 = m264655k1();
        if (runnableM264655k1 == null) {
            return mo264636N0();
        }
        runnableM264655k1.run();
        return 0L;
    }

    @Override // xv3.InterfaceC84139x0
    /* renamed from: e */
    public void mo61087e(long timeMillis, @NotNull InterfaceC84098n<? super Unit> continuation) {
        long jM264680c = C84104o1.m264680c(timeMillis);
        if (jM264680c < 4611686018427387903L) {
            C84048c.m264449a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jM264680c + jNanoTime, continuation);
            m264662u1(jNanoTime, aVar);
            C84114r.m264726a(continuation, aVar);
        }
    }

    @Override // xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long j14, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return InterfaceC84139x0.a.m264756a(this, j14, runnable, coroutineContext);
    }

    /* renamed from: j1 */
    public final void m264654j1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346780h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (C56828b.m177246a(f346780h, this, null, C84104o1.f346796b)) {
                    return;
                }
            } else if (obj instanceof C20899p) {
                ((C20899p) obj).m61148d();
                return;
            } else {
                if (obj == C84104o1.f346796b) {
                    return;
                }
                C20899p c20899p = new C20899p(8, true);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c20899p.m61145a((Runnable) obj);
                if (C56828b.m177246a(f346780h, this, obj, c20899p)) {
                    return;
                }
            }
        }
    }

    /* renamed from: k1 */
    public final Runnable m264655k1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346780h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C20899p) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C20899p c20899p = (C20899p) obj;
                Object objM61155m = c20899p.m61155m();
                if (objM61155m != C20899p.f71982h) {
                    return (Runnable) objM61155m;
                }
                C56828b.m177246a(f346780h, this, obj, c20899p.m61154l());
            } else {
                if (obj == C84104o1.f346796b) {
                    return null;
                }
                if (C56828b.m177246a(f346780h, this, obj, null)) {
                    Intrinsics.m123813h(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* renamed from: l1 */
    public void mo264656l1(@NotNull Runnable task) {
        m264657m1();
        if (m264658n1(task)) {
            m264673h1();
        } else {
            RunnableC84123t0.f346818k.mo264656l1(task);
        }
    }

    /* renamed from: m1 */
    public final void m264657m1() {
        c cVarM61111i;
        d dVar = (d) f346781i.get(this);
        if (dVar == null || dVar.m61107e()) {
            return;
        }
        C84048c.m264449a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarM61105b = dVar.m61105b();
                    if (cVarM61105b != null) {
                        c cVar = cVarM61105b;
                        cVarM61111i = cVar.m264669m(jNanoTime) ? m264658n1(cVar) : false ? dVar.m61111i(0) : null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        } while (cVarM61111i != null);
    }

    /* renamed from: n1 */
    public final boolean m264658n1(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346780h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m264653r()) {
                return false;
            }
            if (obj == null) {
                if (C56828b.m177246a(f346780h, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof C20899p) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C20899p c20899p = (C20899p) obj;
                int iM61145a = c20899p.m61145a(task);
                if (iM61145a == 0) {
                    return true;
                }
                if (iM61145a == 1) {
                    C56828b.m177246a(f346780h, this, obj, c20899p.m61154l());
                } else if (iM61145a == 2) {
                    return false;
                }
            } else {
                if (obj == C84104o1.f346796b) {
                    return false;
                }
                C20899p c20899p2 = new C20899p(8, true);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c20899p2.m61145a((Runnable) obj);
                c20899p2.m61145a(task);
                if (C56828b.m177246a(f346780h, this, obj, c20899p2)) {
                    return true;
                }
            }
        }
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public final void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        mo264656l1(block);
    }

    /* renamed from: r1 */
    public boolean m264659r1() {
        if (!m264639b1()) {
            return false;
        }
        d dVar = (d) f346781i.get(this);
        if (dVar != null && !dVar.m61107e()) {
            return false;
        }
        Object obj = f346780h.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof C20899p ? ((C20899p) obj).m61152j() : obj == C84104o1.f346796b;
    }

    /* renamed from: s1 */
    public final void m264660s1() {
        c cVarM61112j;
        C84048c.m264449a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f346781i.get(this);
            if (dVar == null || (cVarM61112j = dVar.m61112j()) == null) {
                return;
            } else {
                mo264672g1(jNanoTime, cVarM61112j);
            }
        }
    }

    @Override // xv3.AbstractC84088k1
    public void shutdown() {
        C84145y2.f346831a.m264770c();
        m264665x1(true);
        m264654j1();
        while (mo264640c1() <= 0) {
        }
        m264660s1();
    }

    /* renamed from: t1 */
    public final void m264661t1() {
        f346780h.set(this, null);
        f346781i.set(this, null);
    }

    /* renamed from: u1 */
    public final void m264662u1(long now, @NotNull c delayedTask) {
        int iM264663v1 = m264663v1(now, delayedTask);
        if (iM264663v1 == 0) {
            if (m264666y1(delayedTask)) {
                m264673h1();
            }
        } else if (iM264663v1 == 1) {
            mo264672g1(now, delayedTask);
        } else if (iM264663v1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    /* renamed from: v1 */
    public final int m264663v1(long now, c delayedTask) {
        if (m264653r()) {
            return 1;
        }
        d dVar = (d) f346781i.get(this);
        if (dVar == null) {
            C56828b.m177246a(f346781i, this, null, new d(now));
            Object obj = f346781i.get(this);
            Intrinsics.m123812g(obj);
            dVar = (d) obj;
        }
        return delayedTask.m264668l(now, dVar, this);
    }

    @NotNull
    /* renamed from: w1 */
    public final InterfaceC84070g1 m264664w1(long timeMillis, @NotNull Runnable block) {
        long jM264680c = C84104o1.m264680c(timeMillis);
        if (jM264680c >= 4611686018427387903L) {
            return C84101n2.f346793d;
        }
        C84048c.m264449a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jM264680c + jNanoTime, block);
        m264662u1(jNanoTime, bVar);
        return bVar;
    }

    /* renamed from: x1 */
    public final void m264665x1(boolean z14) {
        f346782j.set(this, z14 ? 1 : 0);
    }

    /* renamed from: y1 */
    public final boolean m264666y1(c task) {
        d dVar = (d) f346781i.get(this);
        return (dVar != null ? dVar.m61108f() : null) == task;
    }
}

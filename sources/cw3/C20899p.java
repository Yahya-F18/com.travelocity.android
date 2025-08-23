package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;

/* compiled from: LockFreeTaskQueue.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\b\u0000\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002 \fB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00132\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00132\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u00132\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u00132\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010#\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\nR\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0019\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00000\u00018\u0002X\u0082\u0004R\u000b\u0010*\u001a\u00020\u00018\u0002X\u0082\u0004R\u0013\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00018\u0002X\u0082\u0004¨\u0006,"}, m122960d2 = {"Lcw3/p;", "", "E", "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", "d", "()Z", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)I", "m", "()Ljava/lang/Object;", "l", "()Lcw3/p;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlinx/coroutines/internal/Core;", "e", "(ILjava/lang/Object;)Lcw3/p;", "oldHead", "newHead", "n", "(II)Lcw3/p;", "", "k", "()J", "state", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Lcw3/p;", "b", "I", "Z", "mask", "j", "isEmpty", "g", "()I", "size", "_next", "_state", "array", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.p */
/* loaded from: classes11.dex */
public final class C20899p<E> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71980f = AtomicReferenceFieldUpdater.newUpdater(C20899p.class, Object.class, "_next$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f71981g = AtomicLongFieldUpdater.newUpdater(C20899p.class, "_state$volatile");

    /* renamed from: h */
    @JvmField
    @NotNull
    public static final C20875c0 f71982h = new C20875c0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: from kotlin metadata */
    public final int capacity;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean singleConsumer;

    /* renamed from: c, reason: from kotlin metadata */
    public final int mask;

    /* renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f71986d;

    /* compiled from: LockFreeTaskQueue.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u0014\u0010\"\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0011¨\u0006$"}, m122960d2 = {"Lcw3/p$a;", "", "<init>", "()V", "", "other", "d", "(JJ)J", "", "newHead", "b", "(JI)J", "newTail", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)I", "INITIAL_CAPACITY", "I", "CAPACITY_BITS", "MAX_CAPACITY_MASK", "HEAD_SHIFT", "HEAD_MASK", "J", "TAIL_SHIFT", "TAIL_MASK", "FROZEN_SHIFT", "FROZEN_MASK", "CLOSED_SHIFT", "CLOSED_MASK", "MIN_ADD_SPIN_CAPACITY", "Lcw3/c0;", "REMOVE_FROZEN", "Lcw3/c0;", "ADD_SUCCESS", "ADD_FROZEN", "ADD_CLOSED", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw3.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m61157a(long j14) {
            return (j14 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* renamed from: b */
        public final long m61158b(long j14, int i14) {
            return m61160d(j14, 1073741823L) | i14;
        }

        /* renamed from: c */
        public final long m61159c(long j14, int i14) {
            return m61160d(j14, 1152921503533105152L) | (i14 << 30);
        }

        /* renamed from: d */
        public final long m61160d(long j14, long j15) {
            return j14 & (~j15);
        }

        public Companion() {
        }
    }

    /* compiled from: LockFreeTaskQueue.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcw3/p$b;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw3.p$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @JvmField
        public final int index;

        public b(int i14) {
            this.index = i14;
        }
    }

    public C20899p(int i14, boolean z14) {
        this.capacity = i14;
        this.singleConsumer = z14;
        int i15 = i14 - 1;
        this.mask = i15;
        this.f71986d = new AtomicReferenceArray(i14);
        if (i15 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i14 & i15) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        return 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m61145a(@org.jetbrains.annotations.NotNull E r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = m61144i()
        L4:
            long r3 = r0.get(r12)
            r1 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r1 = r1 & r3
            r7 = 0
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L18
            cw3.p$a r12 = cw3.C20899p.INSTANCE
            int r12 = r12.m61157a(r3)
            return r12
        L18:
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            int r1 = (int) r1
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r3
            r2 = 30
            long r5 = r5 >> r2
            int r9 = (int) r5
            int r10 = r12.mask
            int r2 = r9 + 2
            r2 = r2 & r10
            r5 = r1 & r10
            r6 = 1
            if (r2 != r5) goto L32
            return r6
        L32:
            boolean r2 = r12.singleConsumer
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r2 != 0) goto L53
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r12.getF71986d()
            r11 = r9 & r10
            java.lang.Object r2 = r2.get(r11)
            if (r2 == 0) goto L53
            int r2 = r12.capacity
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L52
            int r9 = r9 - r1
            r1 = r9 & r5
            int r2 = r2 >> 1
            if (r1 <= r2) goto L4
        L52:
            return r6
        L53:
            int r1 = r9 + 1
            r1 = r1 & r5
            r2 = r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = m61144i()
            cw3.p$a r5 = cw3.C20899p.INSTANCE
            long r5 = r5.m61159c(r3, r2)
            r2 = r12
            boolean r12 = r1.compareAndSet(r2, r3, r5)
            if (r12 == 0) goto L8d
            java.util.concurrent.atomic.AtomicReferenceArray r12 = r2.getF71986d()
            r0 = r9 & r10
            r12.set(r0, r13)
            r12 = r2
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = m61144i()
            long r0 = r0.get(r12)
            r2 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r0 = r0 & r2
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 == 0) goto L8b
            cw3.p r12 = r12.m61154l()
            cw3.p r12 = r12.m61149e(r9, r13)
            if (r12 != 0) goto L72
        L8b:
            r12 = 0
            return r12
        L8d:
            r12 = r2
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: cw3.C20899p.m61145a(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C20899p<E> m61146b(long state) {
        C20899p<E> c20899p = new C20899p<>(this.capacity * 2, this.singleConsumer);
        int i14 = (int) (1073741823 & state);
        int i15 = (int) ((1152921503533105152L & state) >> 30);
        while (true) {
            int i16 = this.mask;
            if ((i14 & i16) == (i16 & i15)) {
                f71981g.set(c20899p, INSTANCE.m61160d(state, 1152921504606846976L));
                return c20899p;
            }
            Object bVar = getF71986d().get(this.mask & i14);
            if (bVar == null) {
                bVar = new b(i14);
            }
            c20899p.getF71986d().set(c20899p.mask & i14, bVar);
            i14++;
        }
    }

    /* renamed from: c */
    public final C20899p<E> m61147c(long state) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71980f;
        while (true) {
            C20899p<E> c20899p = (C20899p) atomicReferenceFieldUpdater.get(this);
            if (c20899p != null) {
                return c20899p;
            }
            C56828b.m177246a(f71980f, this, null, m61146b(state));
        }
    }

    /* renamed from: d */
    public final boolean m61148d() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f71981g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if ((j14 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j14) != 0) {
                return false;
            }
            C20899p<E> c20899p = this;
            if (atomicLongFieldUpdater.compareAndSet(c20899p, j14, 2305843009213693952L | j14)) {
                return true;
            }
            this = c20899p;
        }
    }

    /* renamed from: e */
    public final C20899p<E> m61149e(int index, E element) {
        Object obj = getF71986d().get(this.mask & index);
        if (!(obj instanceof b) || ((b) obj).index != index) {
            return null;
        }
        getF71986d().set(index & this.mask, element);
        return this;
    }

    /* renamed from: f, reason: from getter */
    public final /* synthetic */ AtomicReferenceArray getF71986d() {
        return this.f71986d;
    }

    /* renamed from: g */
    public final int m61151g() {
        long j14 = f71981g.get(this);
        return 1073741823 & (((int) ((j14 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j14)));
    }

    /* renamed from: j */
    public final boolean m61152j() {
        long j14 = f71981g.get(this);
        return ((int) (1073741823 & j14)) == ((int) ((j14 & 1152921503533105152L) >> 30));
    }

    /* renamed from: k */
    public final long m61153k() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f71981g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if ((j14 & 1152921504606846976L) != 0) {
                return j14;
            }
            long j15 = 1152921504606846976L | j14;
            C20899p<E> c20899p = this;
            if (atomicLongFieldUpdater.compareAndSet(c20899p, j14, j15)) {
                return j15;
            }
            this = c20899p;
        }
    }

    @NotNull
    /* renamed from: l */
    public final C20899p<E> m61154l() {
        return m61147c(m61153k());
    }

    /* renamed from: m */
    public final Object m61155m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f71981g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j14) != 0) {
                return f71982h;
            }
            int i14 = (int) (1073741823 & j14);
            int i15 = this.mask;
            if ((((int) ((1152921503533105152L & j14) >> 30)) & i15) == (i15 & i14)) {
                return null;
            }
            Object obj = this.getF71986d().get(this.mask & i14);
            if (obj == null) {
                if (this.singleConsumer) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i16 = (i14 + 1) & 1073741823;
                C20899p<E> c20899p = this;
                if (f71981g.compareAndSet(c20899p, j14, INSTANCE.m61158b(j14, i16))) {
                    c20899p.getF71986d().set(c20899p.mask & i14, null);
                    return obj;
                }
                if (c20899p.singleConsumer) {
                    C20899p<E> c20899pM61156n = c20899p;
                    do {
                        c20899pM61156n = c20899pM61156n.m61156n(i14, i16);
                    } while (c20899pM61156n != null);
                    return obj;
                }
                this = c20899p;
            }
        }
    }

    /* renamed from: n */
    public final C20899p<E> m61156n(int oldHead, int newHead) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f71981g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            int i14 = (int) (1073741823 & j14);
            if ((1152921504606846976L & j14) != 0) {
                return this.m61154l();
            }
            C20899p<E> c20899p = this;
            if (f71981g.compareAndSet(c20899p, j14, INSTANCE.m61158b(j14, newHead))) {
                c20899p.getF71986d().set(c20899p.mask & i14, null);
                return null;
            }
            this = c20899p;
        }
    }
}

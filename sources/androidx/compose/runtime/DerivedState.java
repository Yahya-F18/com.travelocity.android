package androidx.compose.runtime;

import androidx.collection.AbstractC1774q0;
import androidx.collection.C1762k0;
import androidx.collection.C1776r0;
import androidx.compose.runtime.InterfaceC3052e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53412b;
import kotlin.C53493s2;
import kotlin.C53497t2;
import kotlin.InterfaceC53408a0;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p658v0.IntRef;
import p760y0.AbstractC84449h0;
import p760y0.AbstractC84451i0;
import p760y0.AbstractC84454k;
import p760y0.C84461p;
import p760y0.InterfaceC84447g0;

/* compiled from: DerivedState.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001/B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010\u000f\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Landroidx/compose/runtime/d;", "T", "Ly0/h0;", "Landroidx/compose/runtime/e;", "Lkotlin/Function0;", "calculation", "Ln0/r2;", "policy", "<init>", "(Lkotlin/jvm/functions/Function0;Ln0/r2;)V", "Ly0/k;", "snapshot", "Ly0/i0;", "s", "(Ly0/k;)Ly0/i0;", "value", "", "prependStateRecord", "(Ly0/i0;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/d$a;", "readable", "", "forceDependencyReads", "B", "(Landroidx/compose/runtime/d$a;Ly0/k;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d$a;", "C", "d", "Lkotlin/jvm/functions/Function0;", "e", "Ln0/r2;", "getPolicy", "()Ln0/r2;", PhoneLaunchActivity.TAG, "Landroidx/compose/runtime/d$a;", "first", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", "getValue", "()Ljava/lang/Object;", "Landroidx/compose/runtime/e$a;", "z", "()Landroidx/compose/runtime/e$a;", "currentRecord", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.d, reason: from toString */
/* loaded from: classes.dex */
public final class DerivedState<T> extends AbstractC84449h0 implements InterfaceC3052e<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<T> calculation;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC53489r2<T> policy;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public a<T> first = new a<>();

    /* compiled from: DerivedState.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0007\u0018\u0000 6*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u00014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00132\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR(\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00103\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0016\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u0014\u00105\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010,¨\u00067"}, m122960d2 = {"Landroidx/compose/runtime/d$a;", "T", "Ly0/i0;", "Landroidx/compose/runtime/e$a;", "<init>", "()V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "Landroidx/compose/runtime/e;", "derivedState", "Ly0/k;", "snapshot", "", "k", "(Landroidx/compose/runtime/e;Ly0/k;)Z", "", "l", "(Landroidx/compose/runtime/e;Ly0/k;)I", "I", "getValidSnapshotId", "()I", "p", "(I)V", "validSnapshotId", "getValidSnapshotWriteCount", "q", "validSnapshotWriteCount", "Landroidx/collection/q0;", "Ly0/g0;", "e", "Landroidx/collection/q0;", "b", "()Landroidx/collection/q0;", "m", "(Landroidx/collection/q0;)V", "dependencies", "", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "n", "(Ljava/lang/Object;)V", "result", "g", "getResultHash", "o", "resultHash", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "currentValue", "h", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.d$a */
    public static final class a<T> extends AbstractC84451i0 implements InterfaceC3052e.a<T> {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: i */
        public static final int f17757i = 8;

        /* renamed from: j */
        @NotNull
        public static final Object f17758j = new Object();

        /* renamed from: c, reason: from kotlin metadata */
        public int validSnapshotId;

        /* renamed from: d, reason: from kotlin metadata */
        public int validSnapshotWriteCount;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public AbstractC1774q0<InterfaceC84447g0> dependencies = C1776r0.m6230a();

        /* renamed from: f, reason: from kotlin metadata */
        public Object result = f17758j;

        /* renamed from: g, reason: from kotlin metadata */
        public int resultHash;

        /* compiled from: DerivedState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/runtime/d$a$a;", "", "<init>", "()V", "Unset", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.runtime.d$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final Object m12514a() {
                return a.f17758j;
            }

            public Companion() {
            }
        }

        @Override // androidx.compose.runtime.InterfaceC3052e.a
        /* renamed from: a */
        public T mo12504a() {
            return (T) this.result;
        }

        @Override // androidx.compose.runtime.InterfaceC3052e.a
        @NotNull
        /* renamed from: b */
        public AbstractC1774q0<InterfaceC84447g0> mo12505b() {
            return this.dependencies;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) value;
            m12509m(aVar.mo12505b());
            this.result = aVar.result;
            this.resultHash = aVar.resultHash;
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new a();
        }

        /* renamed from: j, reason: from getter */
        public final Object getResult() {
            return this.result;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean m12507k(@org.jetbrains.annotations.NotNull androidx.compose.runtime.InterfaceC3052e<?> r6, @org.jetbrains.annotations.NotNull p760y0.AbstractC84454k r7) {
            /*
                r5 = this;
                java.lang.Object r0 = p760y0.C84461p.m265821I()
                monitor-enter(r0)
                int r1 = r5.validSnapshotId     // Catch: java.lang.Throwable -> L1a
                int r2 = r7.getId()     // Catch: java.lang.Throwable -> L1a
                r3 = 1
                r4 = 0
                if (r1 != r2) goto L1c
                int r1 = r5.validSnapshotWriteCount     // Catch: java.lang.Throwable -> L1a
                int r2 = r7.getWriteCount()     // Catch: java.lang.Throwable -> L1a
                if (r1 == r2) goto L18
                goto L1c
            L18:
                r1 = r4
                goto L1d
            L1a:
                r5 = move-exception
                goto L4d
            L1c:
                r1 = r3
            L1d:
                monitor-exit(r0)
                java.lang.Object r0 = r5.result
                java.lang.Object r2 = androidx.compose.runtime.DerivedState.a.f17758j
                if (r0 == r2) goto L2f
                if (r1 == 0) goto L30
                int r0 = r5.resultHash
                int r6 = r5.m12508l(r6, r7)
                if (r0 != r6) goto L2f
                goto L30
            L2f:
                r3 = r4
            L30:
                if (r3 == 0) goto L4c
                if (r1 == 0) goto L4c
                java.lang.Object r6 = p760y0.C84461p.m265821I()
                monitor-enter(r6)
                int r0 = r7.getId()     // Catch: java.lang.Throwable -> L49
                r5.validSnapshotId = r0     // Catch: java.lang.Throwable -> L49
                int r7 = r7.getWriteCount()     // Catch: java.lang.Throwable -> L49
                r5.validSnapshotWriteCount = r7     // Catch: java.lang.Throwable -> L49
                kotlin.Unit r5 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L49
                monitor-exit(r6)
                return r3
            L49:
                r5 = move-exception
                monitor-exit(r6)
                throw r5
            L4c:
                return r3
            L4d:
                monitor-exit(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedState.a.m12507k(androidx.compose.runtime.e, y0.k):boolean");
        }

        /* renamed from: l */
        public final int m12508l(@NotNull InterfaceC3052e<?> derivedState, @NotNull AbstractC84454k snapshot) {
            AbstractC1774q0<InterfaceC84447g0> abstractC1774q0Mo12505b;
            int iM167370c;
            int i14;
            int i15;
            synchronized (C84461p.m265821I()) {
                abstractC1774q0Mo12505b = mo12505b();
            }
            int i16 = 7;
            if (!abstractC1774q0Mo12505b.m6227h()) {
                return 7;
            }
            C59138b<InterfaceC53408a0> c59138bM167616c = C53493s2.m167616c();
            int size = c59138bM167616c.getSize();
            if (size > 0) {
                InterfaceC53408a0[] interfaceC53408a0ArrM185078p = c59138bM167616c.m185078p();
                int i17 = 0;
                do {
                    interfaceC53408a0ArrM185078p[i17].mo12316b(derivedState);
                    i17++;
                } while (i17 < size);
            }
            try {
                Object[] objArr = abstractC1774q0Mo12505b.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
                int[] iArr = abstractC1774q0Mo12505b.values;
                long[] jArr = abstractC1774q0Mo12505b.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iM167370c = 7;
                    int i18 = 0;
                    while (true) {
                        long j14 = jArr[i18];
                        if ((((~j14) << i16) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8;
                            int i24 = 8 - ((~(i18 - length)) >>> 31);
                            i14 = i16;
                            int i25 = 0;
                            while (i25 < i24) {
                                if ((j14 & 255) < 128) {
                                    int i26 = (i18 << 3) + i25;
                                    Object obj = objArr[i26];
                                    int i27 = iArr[i26];
                                    i15 = i19;
                                    InterfaceC84447g0 interfaceC84447g0 = (InterfaceC84447g0) obj;
                                    if (i27 == 1) {
                                        AbstractC84451i0 abstractC84451i0M12501s = interfaceC84447g0 instanceof DerivedState ? ((DerivedState) interfaceC84447g0).m12501s(snapshot) : C84461p.m265819G(interfaceC84447g0.getFirstStateRecord(), snapshot);
                                        iM167370c = (((iM167370c * 31) + C53412b.m167370c(abstractC84451i0M12501s)) * 31) + abstractC84451i0M12501s.getSnapshotId();
                                    }
                                } else {
                                    i15 = i19;
                                }
                                j14 >>= i15;
                                i25++;
                                i19 = i15;
                            }
                            if (i24 != i19) {
                                break;
                            }
                        } else {
                            i14 = i16;
                        }
                        if (i18 == length) {
                            i16 = iM167370c;
                            break;
                        }
                        i18++;
                        i16 = i14;
                    }
                }
                iM167370c = i16;
                Unit unit = Unit.f159932a;
                int size2 = c59138bM167616c.getSize();
                if (size2 > 0) {
                    InterfaceC53408a0[] interfaceC53408a0ArrM185078p2 = c59138bM167616c.m185078p();
                    int i28 = 0;
                    do {
                        interfaceC53408a0ArrM185078p2[i28].mo12315a(derivedState);
                        i28++;
                    } while (i28 < size2);
                }
                return iM167370c;
            } catch (Throwable th4) {
                int size3 = c59138bM167616c.getSize();
                if (size3 > 0) {
                    InterfaceC53408a0[] interfaceC53408a0ArrM185078p3 = c59138bM167616c.m185078p();
                    int i29 = 0;
                    do {
                        interfaceC53408a0ArrM185078p3[i29].mo12315a(derivedState);
                        i29++;
                    } while (i29 < size3);
                }
                throw th4;
            }
        }

        /* renamed from: m */
        public void m12509m(@NotNull AbstractC1774q0<InterfaceC84447g0> abstractC1774q0) {
            this.dependencies = abstractC1774q0;
        }

        /* renamed from: n */
        public final void m12510n(Object obj) {
            this.result = obj;
        }

        /* renamed from: o */
        public final void m12511o(int i14) {
            this.resultHash = i14;
        }

        /* renamed from: p */
        public final void m12512p(int i14) {
            this.validSnapshotId = i14;
        }

        /* renamed from: q */
        public final void m12513q(int i14) {
            this.validSnapshotWriteCount = i14;
        }
    }

    /* compiled from: DerivedState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.d$b */
    public static final class b extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DerivedState<T> f17764d;

        /* renamed from: e */
        public final /* synthetic */ IntRef f17765e;

        /* renamed from: f */
        public final /* synthetic */ C1762k0<InterfaceC84447g0> f17766f;

        /* renamed from: g */
        public final /* synthetic */ int f17767g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DerivedState<T> derivedState, IntRef intRef, C1762k0<InterfaceC84447g0> c1762k0, int i14) {
            super(1);
            this.f17764d = derivedState;
            this.f17765e = intRef;
            this.f17766f = c1762k0;
            this.f17767g = i14;
        }

        /* renamed from: a */
        public final void m12515a(@NotNull Object obj) {
            if (obj == this.f17764d) {
                throw new IllegalStateException("A derived state calculation cannot read itself");
            }
            if (obj instanceof InterfaceC84447g0) {
                int element = this.f17765e.getElement();
                C1762k0<InterfaceC84447g0> c1762k0 = this.f17766f;
                c1762k0.m6134s(obj, Math.min(element - this.f17767g, c1762k0.m6224e(obj, Integer.MAX_VALUE)));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m12515a(obj);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DerivedState(@NotNull Function0<? extends T> function0, InterfaceC53489r2<T> interfaceC53489r2) {
        this.calculation = function0;
        this.policy = interfaceC53489r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final a<T> m12499B(a<T> readable, AbstractC84454k snapshot, boolean forceDependencyReads, Function0<? extends T> calculation) throws Throwable {
        AbstractC84454k.Companion companion;
        InterfaceC53489r2<T> policy;
        boolean z14;
        int i14;
        a<T> aVar = readable;
        boolean z15 = true;
        if (!aVar.m12507k(this, snapshot)) {
            int i15 = 0;
            C1762k0 c1762k0 = new C1762k0(0, 1, null);
            IntRef intRef = (IntRef) C53497t2.f214242a.m167692a();
            if (intRef == null) {
                intRef = new IntRef(0);
                C53497t2.f214242a.m167693b(intRef);
            }
            int element = intRef.getElement();
            C59138b<InterfaceC53408a0> c59138bM167616c = C53493s2.m167616c();
            int size = c59138bM167616c.getSize();
            if (size > 0) {
                InterfaceC53408a0[] interfaceC53408a0ArrM185078p = c59138bM167616c.m185078p();
                int i16 = 0;
                do {
                    interfaceC53408a0ArrM185078p[i16].mo12316b(this);
                    i16++;
                } while (i16 < size);
            }
            try {
                intRef.m241312b(element + 1);
                Object objM265772h = AbstractC84454k.INSTANCE.m265772h(new b(this, intRef, c1762k0, element), null, calculation);
                intRef.m241312b(element);
                int size2 = c59138bM167616c.getSize();
                if (size2 > 0) {
                    InterfaceC53408a0[] interfaceC53408a0ArrM185078p2 = c59138bM167616c.m185078p();
                    do {
                        interfaceC53408a0ArrM185078p2[i15].mo12315a(this);
                        i15++;
                    } while (i15 < size2);
                }
                synchronized (C84461p.m265821I()) {
                    try {
                        companion = AbstractC84454k.INSTANCE;
                        AbstractC84454k abstractC84454kM265767c = companion.m265767c();
                        if (aVar.getResult() == a.INSTANCE.m12514a() || (policy = getPolicy()) == 0 || !policy.mo9509a(objM265772h, aVar.getResult())) {
                            aVar = (a) C84461p.m265827O(this.first, this, abstractC84454kM265767c);
                            aVar.m12509m(c1762k0);
                            aVar.m12511o(aVar.m12508l(this, abstractC84454kM265767c));
                            aVar.m12510n(objM265772h);
                        } else {
                            aVar.m12509m(c1762k0);
                            aVar.m12511o(aVar.m12508l(this, abstractC84454kM265767c));
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                IntRef intRef2 = (IntRef) C53497t2.f214242a.m167692a();
                if (intRef2 == null || intRef2.getElement() != 0) {
                    return aVar;
                }
                companion.m265771g();
                synchronized (C84461p.m265821I()) {
                    AbstractC84454k abstractC84454kM265767c2 = companion.m265767c();
                    aVar.m12512p(abstractC84454kM265767c2.getId());
                    aVar.m12513q(abstractC84454kM265767c2.getWriteCount());
                    Unit unit = Unit.f159932a;
                }
                return aVar;
            } catch (Throwable th5) {
                int size3 = c59138bM167616c.getSize();
                if (size3 > 0) {
                    InterfaceC53408a0[] interfaceC53408a0ArrM185078p3 = c59138bM167616c.m185078p();
                    int i17 = 0;
                    do {
                        interfaceC53408a0ArrM185078p3[i17].mo12315a(this);
                        i17++;
                    } while (i17 < size3);
                }
                throw th5;
            }
        }
        if (forceDependencyReads) {
            C59138b<InterfaceC53408a0> c59138bM167616c2 = C53493s2.m167616c();
            int size4 = c59138bM167616c2.getSize();
            if (size4 > 0) {
                InterfaceC53408a0[] interfaceC53408a0ArrM185078p4 = c59138bM167616c2.m185078p();
                int i18 = 0;
                do {
                    interfaceC53408a0ArrM185078p4[i18].mo12316b(this);
                    i18++;
                } while (i18 < size4);
            }
            try {
                AbstractC1774q0<InterfaceC84447g0> abstractC1774q0Mo12505b = aVar.mo12505b();
                IntRef intRef3 = (IntRef) C53497t2.f214242a.m167692a();
                if (intRef3 == null) {
                    intRef3 = new IntRef(0);
                    C53497t2.f214242a.m167693b(intRef3);
                }
                int element2 = intRef3.getElement();
                Object[] objArr = abstractC1774q0Mo12505b.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
                int[] iArr = abstractC1774q0Mo12505b.values;
                long[] jArr = abstractC1774q0Mo12505b.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i19 = 0;
                    while (true) {
                        long j14 = jArr[i19];
                        boolean z16 = z15;
                        if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i24 = 8;
                            int i25 = 8 - ((~(i19 - length)) >>> 31);
                            z14 = z16;
                            int i26 = 0;
                            while (i26 < i25) {
                                if ((j14 & 255) < 128) {
                                    int i27 = (i19 << 3) + i26;
                                    try {
                                        i14 = i24;
                                        InterfaceC84447g0 interfaceC84447g0 = (InterfaceC84447g0) objArr[i27];
                                        intRef3.m241312b(element2 + iArr[i27]);
                                        Function1<Object, Unit> function1Mo265717h = snapshot.mo265717h();
                                        if (function1Mo265717h != null) {
                                            function1Mo265717h.invoke(interfaceC84447g0);
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        int size5 = c59138bM167616c2.getSize();
                                        if (size5 > 0) {
                                            InterfaceC53408a0[] interfaceC53408a0ArrM185078p5 = c59138bM167616c2.m185078p();
                                            int i28 = 0;
                                            do {
                                                interfaceC53408a0ArrM185078p5[i28].mo12315a(this);
                                                i28++;
                                            } while (i28 < size5);
                                        }
                                        throw th;
                                    }
                                } else {
                                    i14 = i24;
                                }
                                j14 >>= i14;
                                i26++;
                                i24 = i14;
                            }
                            if (i25 != i24) {
                                break;
                            }
                        } else {
                            z14 = z16;
                        }
                        if (i19 == length) {
                            break;
                        }
                        i19++;
                        z15 = z14;
                    }
                }
                intRef3.m241312b(element2);
                Unit unit2 = Unit.f159932a;
                int size6 = c59138bM167616c2.getSize();
                if (size6 > 0) {
                    InterfaceC53408a0[] interfaceC53408a0ArrM185078p6 = c59138bM167616c2.m185078p();
                    int i29 = 0;
                    do {
                        interfaceC53408a0ArrM185078p6[i29].mo12315a(this);
                        i29++;
                    } while (i29 < size6);
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return aVar;
    }

    /* renamed from: C */
    public final String m12500C() {
        a aVar = (a) C84461p.m265818F(this.first);
        return aVar.m12507k(this, AbstractC84454k.INSTANCE.m265767c()) ? String.valueOf(aVar.getResult()) : "<Not calculated>";
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.InterfaceC3052e
    public InterfaceC53489r2<T> getPolicy() {
        return this.policy;
    }

    @Override // kotlin.InterfaceC53426d3
    public T getValue() {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        Function1<Object, Unit> function1Mo265717h = companion.m265767c().mo265717h();
        if (function1Mo265717h != null) {
            function1Mo265717h.invoke(this);
        }
        AbstractC84454k abstractC84454kM265767c = companion.m265767c();
        return (T) m12499B((a) C84461p.m265819G(this.first, abstractC84454kM265767c), abstractC84454kM265767c, true, this.calculation).getResult();
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.first = (a) value;
    }

    @NotNull
    /* renamed from: s */
    public final AbstractC84451i0 m12501s(@NotNull AbstractC84454k snapshot) {
        return m12499B((a) C84461p.m265819G(this.first, snapshot), snapshot, false, this.calculation);
    }

    @NotNull
    public String toString() {
        return "DerivedState(value=" + m12500C() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.InterfaceC3052e
    @NotNull
    /* renamed from: z */
    public InterfaceC3052e.a<T> mo12502z() {
        AbstractC84454k abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
        return m12499B((a) C84461p.m265819G(this.first, abstractC84454kM265767c), abstractC84454kM265767c, false, this.calculation);
    }
}

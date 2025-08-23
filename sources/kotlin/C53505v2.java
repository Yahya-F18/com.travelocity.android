package kotlin;

import androidx.collection.AbstractC1790y0;
import androidx.collection.C1770o0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59140d;
import p760y0.AbstractC84449h0;
import p760y0.AbstractC84454k;
import p760y0.C84446g;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88748g;

/* compiled from: SnapshotFlow.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"T", "Law3/s0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/s0;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/a;II)Ln0/d3;", "R", "Law3/i;", "initial", "b", "(Law3/i;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/a;II)Ln0/d3;", "Lkotlin/Function0;", "block", "e", "(Lkotlin/jvm/functions/Function0;)Law3/i;", "Landroidx/collection/o0;", "", "", "set", "", "d", "(Landroidx/collection/o0;Ljava/util/Set;)Z", "runtime_release"}, m122961k = 5, m122962mv = {1, 8, 0}, m122964xi = 48, m122965xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension
/* renamed from: n0.v2 */
/* loaded from: classes.dex */
public final /* synthetic */ class C53505v2 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SnapshotFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "Ln0/s1;", "", "<anonymous>", "(Ln0/s1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", m123675f = "SnapshotFlow.kt", m123676l = {68, 69}, m123677m = "invokeSuspend")
    /* renamed from: n0.v2$a */
    public static final class a<R> extends SuspendLambda implements Function2<InterfaceC53492s1<R>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f214270d;

        /* renamed from: e */
        public /* synthetic */ Object f214271e;

        /* renamed from: f */
        public final /* synthetic */ CoroutineContext f214272f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5604i<T> f214273g;

        /* compiled from: SnapshotFlow.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u0002H\u0003\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"<anonymous>", "", "T", "R", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: n0.v2$a$a, reason: collision with other inner class name */
        public static final class C89990a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53492s1<R> f214274d;

            public C89990a(InterfaceC53492s1<R> interfaceC53492s1) {
                this.f214274d = interfaceC53492s1;
            }

            @Override // aw3.InterfaceC5606j
            public final Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
                this.f214274d.setValue(t14);
                return Unit.f159932a;
            }
        }

        /* compiled from: SnapshotFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", m123675f = "SnapshotFlow.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
        /* renamed from: n0.v2$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f214275d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5604i<T> f214276e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53492s1<R> f214277f;

            /* compiled from: SnapshotFlow.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u0002H\u0003\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"<anonymous>", "", "T", "R", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: n0.v2$a$b$a, reason: collision with other inner class name */
            public static final class C89991a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53492s1<R> f214278d;

                public C89991a(InterfaceC53492s1<R> interfaceC53492s1) {
                    this.f214278d = interfaceC53492s1;
                }

                @Override // aw3.InterfaceC5606j
                public final Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
                    this.f214278d.setValue(t14);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC5604i<? extends T> interfaceC5604i, InterfaceC53492s1<R> interfaceC53492s1, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f214276e = interfaceC5604i;
                this.f214277f = interfaceC53492s1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f214276e, this.f214277f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f214275d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i<T> interfaceC5604i = this.f214276e;
                    C89991a c89991a = new C89991a(this.f214277f);
                    this.f214275d = 1;
                    if (interfaceC5604i.collect(c89991a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(CoroutineContext coroutineContext, InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f214272f = coroutineContext;
            this.f214273g = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f214272f, this.f214273g, continuation);
            aVar.f214271e = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        
            if (r1.collect(r2, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (xv3.C84078i.m264606g(r1, r3, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f214270d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.m122984b(r7)
                goto L4f
            L1b:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f214271e
                n0.s1 r7 = (kotlin.InterfaceC53492s1) r7
                kotlin.coroutines.CoroutineContext r1 = r6.f214272f
                kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.f160155d
                boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r4)
                if (r1 == 0) goto L3c
                aw3.i<T> r1 = r6.f214273g
                n0.v2$a$a r2 = new n0.v2$a$a
                r2.<init>(r7)
                r6.f214270d = r3
                java.lang.Object r6 = r1.collect(r2, r6)
                if (r6 != r0) goto L4f
                goto L4e
            L3c:
                kotlin.coroutines.CoroutineContext r1 = r6.f214272f
                n0.v2$a$b r3 = new n0.v2$a$b
                aw3.i<T> r4 = r6.f214273g
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.f214270d = r2
                java.lang.Object r6 = xv3.C84078i.m264606g(r1, r3, r6)
                if (r6 != r0) goto L4f
            L4e:
                return r0
            L4f:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C53505v2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC53492s1<R> interfaceC53492s1, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC53492s1, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SnapshotFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", m123675f = "SnapshotFlow.kt", m123676l = {148, 152, 174}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: n0.v2$b */
    public static final class b<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f214279d;

        /* renamed from: e */
        public Object f214280e;

        /* renamed from: f */
        public Object f214281f;

        /* renamed from: g */
        public Object f214282g;

        /* renamed from: h */
        public Object f214283h;

        /* renamed from: i */
        public int f214284i;

        /* renamed from: j */
        public int f214285j;

        /* renamed from: k */
        public /* synthetic */ Object f214286k;

        /* renamed from: l */
        public final /* synthetic */ Function0<T> f214287l;

        /* compiled from: SnapshotFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: n0.v2$b$a */
        public static final class a extends Lambda implements Function1<Object, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C1770o0<Object> f214288d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1770o0<Object> c1770o0) {
                super(1);
                this.f214288d = c1770o0;
            }

            /* renamed from: a */
            public final void m167667a(@NotNull Object obj) {
                if (obj instanceof AbstractC84449h0) {
                    ((AbstractC84449h0) obj).m280463recordReadInh_f27i8$runtime_release(C84446g.m265738a(4));
                }
                this.f214288d.m6185h(obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m167667a(obj);
                return Unit.f159932a;
            }
        }

        /* compiled from: SnapshotFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"T", "", "", "changed", "Ly0/k;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Set;Ly0/k;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: n0.v2$b$b, reason: collision with other inner class name */
        public static final class C89992b extends Lambda implements Function2<Set<? extends Object>, AbstractC84454k, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC88748g<Set<Object>> f214289d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89992b(InterfaceC88748g<Set<Object>> interfaceC88748g) {
                super(2);
                this.f214289d = interfaceC88748g;
            }

            /* renamed from: a */
            public final void m167668a(@NotNull Set<? extends Object> set, @NotNull AbstractC84454k abstractC84454k) {
                if (!(set instanceof C59140d)) {
                    Set<? extends Object> set2 = set;
                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                        return;
                    }
                    for (T t14 : set2) {
                        if (!(t14 instanceof AbstractC84449h0) || ((AbstractC84449h0) t14).m280462isReadInh_f27i8$runtime_release(C84446g.m265738a(4))) {
                        }
                    }
                    return;
                }
                AbstractC1790y0<T> abstractC1790y0M185097b = ((C59140d) set).m185097b();
                Object[] objArr = abstractC1790y0M185097b.elements;
                long[] jArr = abstractC1790y0M185097b.metadata;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i14 = 0;
                loop0: while (true) {
                    long j14 = jArr[i14];
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((255 & j14) < 128) {
                                Object obj = objArr[(i14 << 3) + i16];
                                if (!(obj instanceof AbstractC84449h0) || ((AbstractC84449h0) obj).m280462isReadInh_f27i8$runtime_release(C84446g.m265738a(4))) {
                                    break loop0;
                                }
                            }
                            j14 >>= 8;
                        }
                        if (i15 != 8) {
                            return;
                        }
                    }
                    if (i14 == length) {
                        return;
                    } else {
                        i14++;
                    }
                }
                this.f214289d.mo136338j(set);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Object> set, AbstractC84454k abstractC84454k) {
                m167668a(set, abstractC84454k);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<? extends T> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f214287l = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f214287l, continuation);
            bVar.f214286k = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:34:0x00e2, B:38:0x00eb], limit reached: 75 */
        /* JADX WARN: Path cross not found for [B:42:0x00fa, B:58:0x0139], limit reached: 75 */
        /* JADX WARN: Path cross not found for [B:58:0x0139, B:42:0x00fa], limit reached: 75 */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00fa A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Type inference failed for: r10v1, types: [aw3.j, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v1, types: [aw3.j, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v5 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 335
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C53505v2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T extends R, R> InterfaceC53426d3<R> m167663b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, R r14, CoroutineContext coroutineContext, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-606625098, i14, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)");
        }
        boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineContext2) | interfaceC3048a.mo12203Q(interfaceC5604i);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(coroutineContext2, interfaceC5604i, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53426d3<R> interfaceC53426d3M167627n = C53493s2.m167627n(r14, interfaceC5604i, coroutineContext2, (Function2) objMo12199O, interfaceC3048a, ((i14 >> 3) & 14) | ((i14 << 3) & 112) | (i14 & 896));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M167627n;
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC53426d3<T> m167664c(@NotNull InterfaceC5625s0<? extends T> interfaceC5625s0, CoroutineContext coroutineContext, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1439883919, i14, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:49)");
        }
        InterfaceC53426d3<T> interfaceC53426d3M167614a = C53493s2.m167614a(interfaceC5625s0, interfaceC5625s0.getValue(), coroutineContext2, interfaceC3048a, (i14 & 14) | ((i14 << 3) & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M167614a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m167665d(androidx.collection.C1770o0<java.lang.Object> r13, java.util.Set<? extends java.lang.Object> r14) {
        /*
            java.lang.Object[] r0 = r13.elements
            long[] r13 = r13.metadata
            int r1 = r13.length
            int r1 = r1 + (-2)
            r2 = 0
            if (r1 < 0) goto L48
            r3 = r2
        Lb:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L43
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L25:
            if (r8 >= r6) goto L41
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.32E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            boolean r9 = r14.contains(r9)
            if (r9 == 0) goto L3d
            r13 = 1
            return r13
        L3d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L25
        L41:
            if (r6 != r7) goto L48
        L43:
            if (r3 == r1) goto L48
            int r3 = r3 + 1
            goto Lb
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C53505v2.m167665d(androidx.collection.o0, java.util.Set):boolean");
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m167666e(@NotNull Function0<? extends T> function0) {
        return C5608k.m25659J(new b(function0, null));
    }
}

package kotlin;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88748g;
import zv3.InterfaceC88764w;

/* compiled from: Combine.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008f\u0001\u0010\u000e\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u00030\u000629\u0010\r\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0081@¢\u0006\u0004\b\u000e\u0010\u000f*\u001c\b\u0002\u0010\u0011\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00102\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0010¨\u0006\u0012"}, m122960d2 = {"R", "T", "Law3/j;", "", "Law3/i;", "flows", "Lkotlin/Function0;", "arrayFactory", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/j;[Law3/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/collections/IndexedValue;", "Update", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.j */
/* loaded from: classes11.dex */
public final class C7166j {

    /* compiled from: Combine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m123675f = "Combine.kt", m123676l = {51, 73, 76}, m123677m = "invokeSuspend")
    /* renamed from: bw3.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f37338d;

        /* renamed from: e */
        public Object f37339e;

        /* renamed from: f */
        public int f37340f;

        /* renamed from: g */
        public int f37341g;

        /* renamed from: h */
        public int f37342h;

        /* renamed from: i */
        public /* synthetic */ Object f37343i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC5604i<T>[] f37344j;

        /* renamed from: k */
        public final /* synthetic */ Function0<T[]> f37345k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC5606j<? super R>, T[], Continuation<? super Unit>, Object> f37346l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC5606j<R> f37347m;

        /* compiled from: Combine.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m123675f = "Combine.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeSuspend")
        /* renamed from: bw3.j$a$a, reason: collision with other inner class name */
        public static final class C89333a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f37348d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5604i<T>[] f37349e;

            /* renamed from: f */
            public final /* synthetic */ int f37350f;

            /* renamed from: g */
            public final /* synthetic */ AtomicInteger f37351g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC88748g<IndexedValue<Object>> f37352h;

            /* compiled from: Combine.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: bw3.j$a$a$a, reason: collision with other inner class name */
            public static final class C89334a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC88748g<IndexedValue<Object>> f37353d;

                /* renamed from: e */
                public final /* synthetic */ int f37354e;

                /* compiled from: Combine.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m123675f = "Combine.kt", m123676l = {29, 30}, m123677m = "emit")
                /* renamed from: bw3.j$a$a$a$a, reason: collision with other inner class name */
                public static final class C89335a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f37355d;

                    /* renamed from: e */
                    public final /* synthetic */ C89334a<T> f37356e;

                    /* renamed from: f */
                    public int f37357f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89335a(C89334a<? super T> c89334a, Continuation<? super C89335a> continuation) {
                        super(continuation);
                        this.f37356e = c89334a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f37355d = obj;
                        this.f37357f |= Integer.MIN_VALUE;
                        return this.f37356e.emit(null, this);
                    }
                }

                public C89334a(InterfaceC88748g<IndexedValue<Object>> interfaceC88748g, int i14) {
                    this.f37353d = interfaceC88748g;
                    this.f37354e = i14;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
                
                    if (xv3.C84077h3.m264599a(r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof kotlin.C7166j.a.C89333a.C89334a.C89335a
                        if (r0 == 0) goto L13
                        r0 = r7
                        bw3.j$a$a$a$a r0 = (kotlin.C7166j.a.C89333a.C89334a.C89335a) r0
                        int r1 = r0.f37357f
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f37357f = r1
                        goto L18
                    L13:
                        bw3.j$a$a$a$a r0 = new bw3.j$a$a$a$a
                        r0.<init>(r5, r7)
                    L18:
                        java.lang.Object r7 = r0.f37355d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f37357f
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        kotlin.ResultKt.m122984b(r7)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L34:
                        kotlin.ResultKt.m122984b(r7)
                        goto L4d
                    L38:
                        kotlin.ResultKt.m122984b(r7)
                        zv3.g<kotlin.collections.IndexedValue<java.lang.Object>> r7 = r5.f37353d
                        kotlin.collections.IndexedValue r2 = new kotlin.collections.IndexedValue
                        int r5 = r5.f37354e
                        r2.<init>(r5, r6)
                        r0.f37357f = r4
                        java.lang.Object r5 = r7.mo136340t(r2, r0)
                        if (r5 != r1) goto L4d
                        goto L55
                    L4d:
                        r0.f37357f = r3
                        java.lang.Object r5 = xv3.C84077h3.m264599a(r0)
                        if (r5 != r1) goto L56
                    L55:
                        return r1
                    L56:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.C7166j.a.C89333a.C89334a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89333a(InterfaceC5604i<? extends T>[] interfaceC5604iArr, int i14, AtomicInteger atomicInteger, InterfaceC88748g<IndexedValue<Object>> interfaceC88748g, Continuation<? super C89333a> continuation) {
                super(2, continuation);
                this.f37349e = interfaceC5604iArr;
                this.f37350f = i14;
                this.f37351g = atomicInteger;
                this.f37352h = interfaceC88748g;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89333a(this.f37349e, this.f37350f, this.f37351g, this.f37352h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AtomicInteger atomicInteger;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f37348d;
                try {
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5604i[] interfaceC5604iArr = this.f37349e;
                        int i15 = this.f37350f;
                        InterfaceC5604i interfaceC5604i = interfaceC5604iArr[i15];
                        C89334a c89334a = new C89334a(this.f37352h, i15);
                        this.f37348d = 1;
                        if (interfaceC5604i.collect(c89334a, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        InterfaceC88764w.a.m278969a(this.f37352h, null, 1, null);
                    }
                    return Unit.f159932a;
                } finally {
                    if (this.f37351g.decrementAndGet() == 0) {
                        InterfaceC88764w.a.m278969a(this.f37352h, null, 1, null);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89333a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends T>[] interfaceC5604iArr, Function0<T[]> function0, Function3<? super InterfaceC5606j<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3, InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37344j = interfaceC5604iArr;
            this.f37345k = function0;
            this.f37346l = function3;
            this.f37347m = interfaceC5606j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f37344j, this.f37345k, this.f37346l, this.f37347m, continuation);
            aVar.f37343i = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0106, code lost:
        
            if (r10.invoke(r11, r9, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0126, code lost:
        
            if (r11.invoke(r12, r10, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0129, code lost:
        
            if (r6 != 0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c1 A[LOOP:0: B:28:0x00c1->B:47:?, LOOP_START, PHI: r6 r10
  0x00c1: PHI (r6v4 int) = (r6v3 int), (r6v5 int) binds: [B:25:0x00bc, B:47:?] A[DONT_GENERATE, DONT_INLINE]
  0x00c1: PHI (r10v5 kotlin.collections.IndexedValue) = (r10v4 kotlin.collections.IndexedValue), (r10v12 kotlin.collections.IndexedValue) binds: [B:25:0x00bc, B:47:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0126 -> B:44:0x0129). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instructions count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C7166j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @PublishedApi
    /* renamed from: a */
    public static final <R, T> Object m30397a(@NotNull InterfaceC5606j<? super R> interfaceC5606j, @NotNull InterfaceC5604i<? extends T>[] interfaceC5604iArr, @NotNull Function0<T[]> function0, @NotNull Function3<? super InterfaceC5606j<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        Object objM30399a = C7169m.m30399a(new a(interfaceC5604iArr, function0, function3, interfaceC5606j, null), continuation);
        return objM30399a == C23268a.m68194g() ? objM30399a : Unit.f159932a;
    }
}

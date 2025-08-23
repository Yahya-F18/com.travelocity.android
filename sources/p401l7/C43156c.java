package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: CachedPagingData.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", "T", "Law3/i;", "Ll7/l0;", "Lxv3/o0;", "scope", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Lxv3/o0;)Law3/i;", "Ll7/a;", "tracker", "b", "(Law3/i;Lxv3/o0;Ll7/a;)Law3/i;", "paging-common"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.c */
/* loaded from: classes12.dex */
public final class C43156c {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.c$a */
    public static final class a<T> implements InterfaceC5604i<C43175l0<T>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f172179d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: l7.c$a$a, reason: collision with other inner class name */
        public static final class C89905a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f172180d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2", m123675f = "CachedPagingData.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: l7.c$a$a$a, reason: collision with other inner class name */
            public static final class C89906a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f172181d;

                /* renamed from: e */
                public int f172182e;

                public C89906a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172181d = obj;
                    this.f172182e |= Integer.MIN_VALUE;
                    return C89905a.this.emit(null, this);
                }
            }

            public C89905a(InterfaceC5606j interfaceC5606j) {
                this.f172180d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof p401l7.C43156c.a.C89905a.C89906a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l7.c$a$a$a r0 = (p401l7.C43156c.a.C89905a.C89906a) r0
                    int r1 = r0.f172182e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172182e = r1
                    goto L18
                L13:
                    l7.c$a$a$a r0 = new l7.c$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f172181d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172182e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f172180d
                    l7.z r5 = (p401l7.C43202z) r5
                    l7.l0 r5 = r5.m136369b()
                    r0.f172182e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43156c.a.C89905a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f172179d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f172179d.collect(new C89905a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, m122960d2 = {"T", "R", "Law3/j;", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1", m123675f = "CachedPagingData.kt", m123676l = {106}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.c$b */
    public static final class b<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super C43202z<T>>, C43175l0<T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172184d;

        /* renamed from: e */
        public /* synthetic */ Object f172185e;

        /* renamed from: f */
        public /* synthetic */ Object f172186f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f172187g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, InterfaceC84103o0 interfaceC84103o0, InterfaceC43151a interfaceC43151a) {
            super(3, continuation);
            this.f172187g = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(@NotNull InterfaceC5606j<? super C43202z<T>> interfaceC5606j, C43175l0<T> c43175l0, Continuation<? super Unit> continuation) {
            b bVar = new b(continuation, this.f172187g, null);
            bVar.f172185e = interfaceC5606j;
            bVar.f172186f = c43175l0;
            return bVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172184d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f172185e;
                C43202z c43202z = new C43202z(this.f172187g, (C43175l0) this.f172186f, null);
                this.f172184d = 1;
                if (interfaceC5606j.emit(c43202z, this) == objM68194g) {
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
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CachedPagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Ll7/z;", "prev", "next", "<anonymous>", "(Ll7/z;Ll7/z;)Ll7/z;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPagingDataKt$cachedIn$2", m123675f = "CachedPagingData.kt", m123676l = {104}, m123677m = "invokeSuspend")
    /* renamed from: l7.c$c */
    public static final class c<T> extends SuspendLambda implements Function3<C43202z<T>, C43202z<T>, Continuation<? super C43202z<T>>, Object> {

        /* renamed from: d */
        public int f172188d;

        /* renamed from: e */
        public /* synthetic */ Object f172189e;

        /* renamed from: f */
        public /* synthetic */ Object f172190f;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172188d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C43202z c43202z = (C43202z) this.f172189e;
                ResultKt.m122984b(obj);
                return c43202z;
            }
            ResultKt.m122984b(obj);
            C43202z c43202z2 = (C43202z) this.f172189e;
            C43202z c43202z3 = (C43202z) this.f172190f;
            this.f172189e = c43202z3;
            this.f172188d = 1;
            return c43202z2.m136370c(this) == objM68194g ? objM68194g : c43202z3;
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull C43202z<T> c43202z, @NotNull C43202z<T> c43202z2, Continuation<? super C43202z<T>> continuation) {
            c cVar = new c(continuation);
            cVar.f172189e = c43202z;
            cVar.f172190f = c43202z2;
            return cVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CachedPagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Law3/j;", "Ll7/l0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPagingDataKt$cachedIn$4", m123675f = "CachedPagingData.kt", m123676l = {109}, m123677m = "invokeSuspend")
    /* renamed from: l7.c$d */
    public static final class d<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super C43175l0<T>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172191d;

        public d(InterfaceC43151a interfaceC43151a, Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(null, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super C43175l0<T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            int i14 = this.f172191d;
            if (i14 != 0 && i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CachedPagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "T", "Law3/j;", "Ll7/l0;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPagingDataKt$cachedIn$5", m123675f = "CachedPagingData.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
    /* renamed from: l7.c$e */
    public static final class e<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super C43175l0<T>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172192d;

        public e(InterfaceC43151a interfaceC43151a, Continuation<? super e> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(@NotNull InterfaceC5606j<? super C43175l0<T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return new e(null, continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            int i14 = this.f172192d;
            if (i14 != 0 && i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<C43175l0<T>> m136081a(@NotNull InterfaceC5604i<C43175l0<T>> interfaceC5604i, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return m136082b(interfaceC5604i, scope, null);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<C43175l0<T>> m136082b(@NotNull InterfaceC5604i<C43175l0<T>> interfaceC5604i, @NotNull InterfaceC84103o0 scope, InterfaceC43151a interfaceC43151a) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return C5608k.m25677a0(C5608k.m25668S(C5608k.m25671V(new a(C43176m.m136255b(C43176m.m136257d(interfaceC5604i, new b(null, scope, interfaceC43151a)), new c(null))), new d(interfaceC43151a, null)), new e(interfaceC43151a, null)), scope, InterfaceC5617o0.INSTANCE.m25749d(), 1);
    }
}

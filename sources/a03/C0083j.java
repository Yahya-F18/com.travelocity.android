package a03;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.InterfaceC5606j;
import bk0.ViewMetadata;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jd\u0010\u0014\u001a\u00020\u0012\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0012\b\u0002\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015Jl\u0010\u0018\u001a\u00020\u0012\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0012\b\u0002\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"La03/j;", "Landroidx/lifecycle/d1;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lma/q0$a;", "D", "Lma/q0;", "mutation", "", "Lma/y0;", "refetchQueries", "Lkotlin/Function1;", "Luz2/d;", "Lkotlin/ParameterName;", "name", "value", "", "emission", "q3", "(Lma/q0;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lbk0/d;", "viewMetadata", "p3", "(Lma/q0;Ljava/util/List;Lbk0/d;Lkotlin/jvm/functions/Function1;)V", "d", "Luz2/n;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.j */
/* loaded from: classes2.dex */
public final class C0083j extends AbstractC4086d1 {

    /* renamed from: e */
    public static final int f360e = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIMutationsViewModel$putData$1", m123675f = "SharedUIViewModel.kt", m123676l = {242, 242}, m123677m = "invokeSuspend")
    /* renamed from: a03.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f362d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46494q0<D> f364f;

        /* renamed from: g */
        public final /* synthetic */ List<InterfaceC46510y0<?>> f365g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC76863d<? extends D>, Unit> f366h;

        /* compiled from: SharedUIViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a03.j$a$a, reason: collision with other inner class name */
        public static final class C89033a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<AbstractC76863d<? extends D>, Unit> f367d;

            /* JADX WARN: Multi-variable type inference failed */
            public C89033a(Function1<? super AbstractC76863d<? extends D>, Unit> function1) {
                this.f367d = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends D> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f367d.invoke(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC46494q0<D> interfaceC46494q0, List<? extends InterfaceC46510y0<?>> list, Function1<? super AbstractC76863d<? extends D>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f364f = interfaceC46494q0;
            this.f365g = list;
            this.f366h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0083j.this.new a(this.f364f, this.f365g, this.f366h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (((aw3.InterfaceC5604i) r6).collect(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f362d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L46
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L34
            L1e:
                kotlin.ResultKt.m122984b(r6)
                a03.j r6 = a03.C0083j.this
                uz2.n r6 = a03.C0083j.m231o3(r6)
                ma.q0<D> r1 = r5.f364f
                java.util.List<ma.y0<?>> r4 = r5.f365g
                r5.f362d = r3
                java.lang.Object r6 = r6.mo240796b(r1, r4, r5)
                if (r6 != r0) goto L34
                goto L45
            L34:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                a03.j$a$a r1 = new a03.j$a$a
                kotlin.jvm.functions.Function1<uz2.d<? extends D>, kotlin.Unit> r3 = r5.f366h
                r1.<init>(r3)
                r5.f362d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0083j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIMutationsViewModel$putData$2", m123675f = "SharedUIViewModel.kt", m123676l = {262, 262}, m123677m = "invokeSuspend")
    /* renamed from: a03.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f368d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46494q0<D> f370f;

        /* renamed from: g */
        public final /* synthetic */ List<InterfaceC46510y0<?>> f371g;

        /* renamed from: h */
        public final /* synthetic */ ViewMetadata f372h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC76863d<? extends D>, Unit> f373i;

        /* compiled from: SharedUIViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a03.j$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<AbstractC76863d<? extends D>, Unit> f374d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super AbstractC76863d<? extends D>, Unit> function1) {
                this.f374d = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends D> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f374d.invoke(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC46494q0<D> interfaceC46494q0, List<? extends InterfaceC46510y0<?>> list, ViewMetadata c6673d, Function1<? super AbstractC76863d<? extends D>, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f370f = interfaceC46494q0;
            this.f371g = list;
            this.f372h = c6673d;
            this.f373i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0083j.this.new b(this.f370f, this.f371g, this.f372h, this.f373i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f368d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L36
            L1e:
                kotlin.ResultKt.m122984b(r7)
                a03.j r7 = a03.C0083j.this
                uz2.n r7 = a03.C0083j.m231o3(r7)
                ma.q0<D> r1 = r6.f370f
                java.util.List<ma.y0<?>> r4 = r6.f371g
                bk0.d r5 = r6.f372h
                r6.f368d = r3
                java.lang.Object r7 = r7.mo240797c(r1, r4, r5, r6)
                if (r7 != r0) goto L36
                goto L47
            L36:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                a03.j$b$a r1 = new a03.j$b$a
                kotlin.jvm.functions.Function1<uz2.d<? extends D>, kotlin.Unit> r3 = r6.f373i
                r1.<init>(r3)
                r6.f368d = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0083j.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C0083j(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r3 */
    public static /* synthetic */ void m232r3(C0083j c0083j, InterfaceC46494q0 interfaceC46494q0, List list, ViewMetadata c6673d, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        c0083j.m234p3(interfaceC46494q0, list, c6673d, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s3 */
    public static /* synthetic */ void m233s3(C0083j c0083j, InterfaceC46494q0 interfaceC46494q0, List list, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        c0083j.m235q3(interfaceC46494q0, list, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p3 */
    public final <D extends InterfaceC46494q0.a> void m234p3(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<? extends InterfaceC46510y0<?>> refetchQueries, ViewMetadata viewMetadata, @NotNull Function1<? super AbstractC76863d<? extends D>, Unit> emission) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(refetchQueries, "refetchQueries");
        Intrinsics.checkNotNullParameter(emission, "emission");
        emission.invoke(new AbstractC76863d.Loading(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(mutation, refetchQueries, viewMetadata, emission, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: q3 */
    public final <D extends InterfaceC46494q0.a> void m235q3(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<? extends InterfaceC46510y0<?>> refetchQueries, @NotNull Function1<? super AbstractC76863d<? extends D>, Unit> emission) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(refetchQueries, "refetchQueries");
        Intrinsics.checkNotNullParameter(emission, "emission");
        emission.invoke(new AbstractC76863d.Loading(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(mutation, refetchQueries, emission, null), 3, null);
    }
}

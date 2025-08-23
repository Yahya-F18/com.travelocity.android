package a03;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import bk0.ViewMetadata;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46494q0;
import ma.InterfaceC46494q0.a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0013\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00180\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"La03/i;", "Lma/q0$a;", "D", "La03/e;", "Landroidx/lifecycle/d1;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lma/q0;", "mutation", "", "Lma/y0;", "refetchQueries", "", "r", "(Lma/q0;Ljava/util/List;)V", "Lbk0/d;", "viewMetadata", "a2", "(Lma/q0;Ljava/util/List;Lbk0/d;)V", "d", "Luz2/n;", "Law3/e0;", "Luz2/d;", "e", "Law3/e0;", "p3", "()Law3/e0;", "state", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.i */
/* loaded from: classes2.dex */
public final class C0082i<D extends InterfaceC46494q0.a> extends AbstractC4086d1 implements InterfaceC0078e<D> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<D>> state;

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIMutationViewModelImpl$putData$1", m123675f = "SharedUIViewModel.kt", m123676l = {197, 197}, m123677m = "invokeSuspend")
    /* renamed from: a03.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f350d;

        /* renamed from: e */
        public final /* synthetic */ C0082i<D> f351e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46494q0<D> f352f;

        /* renamed from: g */
        public final /* synthetic */ List<InterfaceC46510y0<?>> f353g;

        /* compiled from: SharedUIViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a03.i$a$a, reason: collision with other inner class name */
        public static final class C89032a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C0082i<D> f354d;

            public C89032a(C0082i<D> c0082i) {
                this.f354d = c0082i;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends D> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f354d.getState().emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C0082i<D> c0082i, InterfaceC46494q0<D> interfaceC46494q0, List<? extends InterfaceC46510y0<?>> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f351e = c0082i;
            this.f352f = interfaceC46494q0;
            this.f353g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f351e, this.f352f, this.f353g, continuation);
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
                int r1 = r5.f350d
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
                a03.i<D extends ma.q0$a> r6 = r5.f351e
                uz2.n r6 = a03.C0082i.m227o3(r6)
                ma.q0<D extends ma.q0$a> r1 = r5.f352f
                java.util.List<ma.y0<?>> r4 = r5.f353g
                r5.f350d = r3
                java.lang.Object r6 = r6.mo240796b(r1, r4, r5)
                if (r6 != r0) goto L34
                goto L45
            L34:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                a03.i$a$a r1 = new a03.i$a$a
                a03.i<D extends ma.q0$a> r3 = r5.f351e
                r1.<init>(r3)
                r5.f350d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0082i.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIMutationViewModelImpl$putData$2", m123675f = "SharedUIViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
    /* renamed from: a03.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355d;

        /* renamed from: e */
        public final /* synthetic */ C0082i<D> f356e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46494q0<D> f357f;

        /* renamed from: g */
        public final /* synthetic */ List<InterfaceC46510y0<?>> f358g;

        /* compiled from: SharedUIViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a03.i$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C0082i<D> f359d;

            public a(C0082i<D> c0082i) {
                this.f359d = c0082i;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends D> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f359d.getState().emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C0082i<D> c0082i, InterfaceC46494q0<D> interfaceC46494q0, List<? extends InterfaceC46510y0<?>> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f356e = c0082i;
            this.f357f = interfaceC46494q0;
            this.f358g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f356e, this.f357f, this.f358g, continuation);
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
                int r1 = r5.f355d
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
                a03.i<D extends ma.q0$a> r6 = r5.f356e
                uz2.n r6 = a03.C0082i.m227o3(r6)
                ma.q0<D extends ma.q0$a> r1 = r5.f357f
                java.util.List<ma.y0<?>> r4 = r5.f358g
                r5.f355d = r3
                java.lang.Object r6 = r6.mo240796b(r1, r4, r5)
                if (r6 != r0) goto L34
                goto L45
            L34:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                a03.i$b$a r1 = new a03.i$b$a
                a03.i<D extends ma.q0$a> r3 = r5.f356e
                r1.<init>(r3)
                r5.f355d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0082i.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C0082i(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
        this.state = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    @Override // a03.InterfaceC0078e
    /* renamed from: a2 */
    public void mo220a2(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<? extends InterfaceC46510y0<?>> refetchQueries, ViewMetadata viewMetadata) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(refetchQueries, "refetchQueries");
        getState().setValue(new AbstractC76863d.Loading(null, null, 2, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(this, mutation, refetchQueries, null), 3, null);
    }

    @Override // a03.InterfaceC0078e
    @NotNull
    /* renamed from: p3, reason: merged with bridge method [inline-methods] */
    public InterfaceC5597e0<AbstractC76863d<D>> getState() {
        return this.state;
    }

    @Override // a03.InterfaceC0078e
    @Deprecated
    /* renamed from: r */
    public void mo221r(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<? extends InterfaceC46510y0<?>> refetchQueries) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(refetchQueries, "refetchQueries");
        getState().setValue(new AbstractC76863d.Loading(null, null, 2, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(this, mutation, refetchQueries, null), 3, null);
    }
}

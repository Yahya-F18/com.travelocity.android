package kotlin;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.quantummetric.instrument.BuildConfig;
import du3.C23268a;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.TriviaAnswerSubmitInput;
import md0.TriviaStartRequestInput;
import md0.TriviaSubmitRequestInput;
import md0.xy4;
import n12.SweepstakesDashboardData;
import org.jetbrains.annotations.NotNull;
import p353jl.SweepstakesDashboardQuery;
import p353jl.SweepstakesUpdateMutation;
import p353jl.TriviaStartMutation;
import p353jl.TriviaSubmitMutation;
import uz2.AbstractC76863d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: SweepstakesViewModel.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00106\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R&\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R&\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0+078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R&\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0+078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, m122960d2 = {"Ls12/r;", "Ls12/p;", "Landroidx/lifecycle/d1;", "La03/n;", "Ljl/d$b;", "sweepstakesDashboardViewModel", "La03/e;", "Ljl/e$b;", "sweepstakesUpdateViewModel", "Ljl/i$g;", "triviaStartMutationViewModel", "Ljl/j$d;", "triviaSubmitMutationViewModel", "Lmd0/u40;", "contextInput", "<init>", "(La03/n;La03/e;La03/e;La03/e;Lmd0/u40;)V", "", "Lmd0/aq4;", "answers", "", "T", "(Ljava/util/List;)V", "Lmd0/fq4;", "N1", "()Lmd0/fq4;", "j3", "()V", "Lmd0/xy4;", "updateAction", "U0", "(Lmd0/xy4;)V", "z1", "A2", "d", "La03/n;", "e", "La03/e;", PhoneLaunchActivity.TAG, "g", "h", "Lmd0/u40;", "Law3/e0;", "Luz2/d;", "Ln12/h;", "i", "Law3/e0;", "_dashboardData", "j", "_triviaStartData", "k", "_triviaSubmitData", "l", "Lmd0/fq4;", "triviaStartRequestInput", "Law3/s0;", "m", "Law3/s0;", "getState", "()Law3/s0;", "state", "n", "B1", "triviaStartState", "o", "g3", "triviaSubmitState", "p", "Ljava/util/List;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s12.r */
/* loaded from: classes19.dex */
public final class C67040r extends AbstractC4086d1 implements InterfaceC67038p {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<SweepstakesDashboardQuery.Data> sweepstakesDashboardViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<SweepstakesUpdateMutation.Data> sweepstakesUpdateViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<TriviaStartMutation.Data> triviaStartMutationViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<TriviaSubmitMutation.Data> triviaSubmitMutationViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<SweepstakesDashboardData>> _dashboardData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<TriviaStartMutation.Data>> _triviaStartData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<TriviaSubmitMutation.Data>> _triviaSubmitData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public TriviaStartRequestInput triviaStartRequestInput;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<SweepstakesDashboardData>> state;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<TriviaStartMutation.Data>> triviaStartState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<TriviaSubmitMutation.Data>> triviaSubmitState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public List<TriviaAnswerSubmitInput> answers;

    /* compiled from: SweepstakesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$loadDashboard$1", m123675f = "SweepstakesViewModel.kt", m123676l = {67, 68}, m123677m = "invokeSuspend")
    /* renamed from: s12.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268360d;

        /* compiled from: SweepstakesViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.r$a$a, reason: collision with other inner class name */
        public static final class C90109a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C67040r f268362d;

            /* compiled from: SweepstakesViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$loadDashboard$1$1", m123675f = "SweepstakesViewModel.kt", m123676l = {69}, m123677m = "emit")
            /* renamed from: s12.r$a$a$a, reason: collision with other inner class name */
            public static final class C90110a extends ContinuationImpl {

                /* renamed from: d */
                public Object f268363d;

                /* renamed from: e */
                public Object f268364e;

                /* renamed from: f */
                public /* synthetic */ Object f268365f;

                /* renamed from: g */
                public final /* synthetic */ C90109a<T> f268366g;

                /* renamed from: h */
                public int f268367h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90110a(C90109a<? super T> c90109a, Continuation<? super C90110a> continuation) {
                    super(continuation);
                    this.f268366g = c90109a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f268365f = obj;
                    this.f268367h |= Integer.MIN_VALUE;
                    return this.f268366g.emit(null, this);
                }
            }

            public C90109a(C67040r c67040r) {
                this.f268362d = c67040r;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<p353jl.SweepstakesDashboardQuery.Data> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlin.C67040r.a.C90109a.C90110a
                    if (r0 == 0) goto L13
                    r0 = r6
                    s12.r$a$a$a r0 = (kotlin.C67040r.a.C90109a.C90110a) r0
                    int r1 = r0.f268367h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f268367h = r1
                    goto L18
                L13:
                    s12.r$a$a$a r0 = new s12.r$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f268365f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f268367h
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r4 = r0.f268364e
                    r5 = r4
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    java.lang.Object r4 = r0.f268363d
                    s12.r$a$a r4 = (kotlin.C67040r.a.C90109a) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L54
                L32:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L3a:
                    kotlin.ResultKt.m122984b(r6)
                    s12.r r6 = r4.f268362d
                    aw3.e0 r6 = kotlin.C67040r.m210183s3(r6)
                    uz2.d r2 = p12.C59320a.m185518j(r5)
                    r0.f268363d = r4
                    r0.f268364e = r5
                    r0.f268367h = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L54
                    return r1
                L54:
                    java.lang.Object r5 = r5.mo240752a()
                    jl.d$b r5 = (p353jl.SweepstakesDashboardQuery.Data) r5
                    if (r5 == 0) goto L67
                    md0.fq4 r5 = p12.C59320a.m185505H(r5)
                    if (r5 == 0) goto L67
                    s12.r r4 = r4.f268362d
                    kotlin.C67040r.m210186v3(r4, r5)
                L67:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C67040r.a.C90109a.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67040r.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L15;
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
                int r1 = r5.f268360d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 == r3) goto L16
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                kotlin.ResultKt.m122984b(r6)
                goto L50
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L36
            L1e:
                kotlin.ResultKt.m122984b(r6)
                s12.r r6 = kotlin.C67040r.this
                aw3.e0 r6 = kotlin.C67040r.m210183s3(r6)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r5.f268360d = r2
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L36
                goto L4f
            L36:
                s12.r r6 = kotlin.C67040r.this
                a03.n r6 = kotlin.C67040r.m210179o3(r6)
                aw3.s0 r6 = r6.getState()
                s12.r$a$a r1 = new s12.r$a$a
                s12.r r2 = kotlin.C67040r.this
                r1.<init>(r2)
                r5.f268360d = r3
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C67040r.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SweepstakesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$startTrivia$1", m123675f = "SweepstakesViewModel.kt", m123676l = {98}, m123677m = "invokeSuspend")
    /* renamed from: s12.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268368d;

        /* compiled from: SweepstakesViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.r$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C67040r f268370d;

            /* compiled from: SweepstakesViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$startTrivia$1$1", m123675f = "SweepstakesViewModel.kt", m123676l = {102, 103, 106, 109}, m123677m = "emit")
            /* renamed from: s12.r$b$a$a, reason: collision with other inner class name */
            public static final class C90111a extends ContinuationImpl {

                /* renamed from: d */
                public Object f268371d;

                /* renamed from: e */
                public /* synthetic */ Object f268372e;

                /* renamed from: f */
                public final /* synthetic */ a<T> f268373f;

                /* renamed from: g */
                public int f268374g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90111a(a<? super T> aVar, Continuation<? super C90111a> continuation) {
                    super(continuation);
                    this.f268373f = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f268372e = obj;
                    this.f268374g |= Integer.MIN_VALUE;
                    return this.f268373f.emit(null, this);
                }
            }

            public a(C67040r c67040r) {
                this.f268370d = c67040r;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
            
                if (r1.emit(r10, r3) == r4) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
            
                if (r0.emit(r10, r3) == r4) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00bf, code lost:
            
                if (r0.emit(r1, r3) == r4) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
            
                if (r0.emit(r7, r3) == r4) goto L45;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<p353jl.TriviaStartMutation.Data> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
                /*
                    Method dump skipped, instructions count: 242
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C67040r.b.a.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67040r.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268368d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C67040r.this.triviaStartMutationViewModel.getState();
                a aVar = new a(C67040r.this);
                this.f268368d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SweepstakesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$submitTrivia$1", m123675f = "SweepstakesViewModel.kt", m123676l = {124}, m123677m = "invokeSuspend")
    /* renamed from: s12.r$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268375d;

        /* compiled from: SweepstakesViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.r$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C67040r f268377d;

            /* compiled from: SweepstakesViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$submitTrivia$1$1", m123675f = "SweepstakesViewModel.kt", m123676l = {128, 129, 132, BuildConfig.VERSION_CODE}, m123677m = "emit")
            /* renamed from: s12.r$c$a$a, reason: collision with other inner class name */
            public static final class C90112a extends ContinuationImpl {

                /* renamed from: d */
                public Object f268378d;

                /* renamed from: e */
                public /* synthetic */ Object f268379e;

                /* renamed from: f */
                public final /* synthetic */ a<T> f268380f;

                /* renamed from: g */
                public int f268381g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90112a(a<? super T> aVar, Continuation<? super C90112a> continuation) {
                    super(continuation);
                    this.f268380f = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f268379e = obj;
                    this.f268381g |= Integer.MIN_VALUE;
                    return this.f268380f.emit(null, this);
                }
            }

            public a(C67040r c67040r) {
                this.f268377d = c67040r;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
            
                if (r1.emit(r10, r3) == r4) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
            
                if (r0.emit(r10, r3) == r4) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00bf, code lost:
            
                if (r0.emit(r1, r3) == r4) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
            
                if (r0.emit(r7, r3) == r4) goto L45;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<p353jl.TriviaSubmitMutation.Data> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
                /*
                    Method dump skipped, instructions count: 242
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C67040r.c.a.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67040r.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f268375d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C67040r.this.triviaSubmitMutationViewModel.getState();
                a aVar = new a(C67040r.this);
                this.f268375d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SweepstakesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$updateDashboard$1", m123675f = "SweepstakesViewModel.kt", m123676l = {80, 81}, m123677m = "invokeSuspend")
    /* renamed from: s12.r$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268382d;

        /* compiled from: SweepstakesViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.r$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C67040r f268384d;

            /* compiled from: SweepstakesViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesViewModelImpl$updateDashboard$1$1", m123675f = "SweepstakesViewModel.kt", m123676l = {82}, m123677m = "emit")
            /* renamed from: s12.r$d$a$a, reason: collision with other inner class name */
            public static final class C90113a extends ContinuationImpl {

                /* renamed from: d */
                public Object f268385d;

                /* renamed from: e */
                public Object f268386e;

                /* renamed from: f */
                public /* synthetic */ Object f268387f;

                /* renamed from: g */
                public final /* synthetic */ a<T> f268388g;

                /* renamed from: h */
                public int f268389h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90113a(a<? super T> aVar, Continuation<? super C90113a> continuation) {
                    super(continuation);
                    this.f268388g = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f268387f = obj;
                    this.f268389h |= Integer.MIN_VALUE;
                    return this.f268388g.emit(null, this);
                }
            }

            public a(C67040r c67040r) {
                this.f268384d = c67040r;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<p353jl.SweepstakesUpdateMutation.Data> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlin.C67040r.d.a.C90113a
                    if (r0 == 0) goto L13
                    r0 = r6
                    s12.r$d$a$a r0 = (kotlin.C67040r.d.a.C90113a) r0
                    int r1 = r0.f268389h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f268389h = r1
                    goto L18
                L13:
                    s12.r$d$a$a r0 = new s12.r$d$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f268387f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f268389h
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r4 = r0.f268386e
                    r5 = r4
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    java.lang.Object r4 = r0.f268385d
                    s12.r$d$a r4 = (kotlin.C67040r.d.a) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L54
                L32:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L3a:
                    kotlin.ResultKt.m122984b(r6)
                    s12.r r6 = r4.f268384d
                    aw3.e0 r6 = kotlin.C67040r.m210183s3(r6)
                    uz2.d r2 = p12.C59320a.m185517i(r5)
                    r0.f268385d = r4
                    r0.f268386e = r5
                    r0.f268389h = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L54
                    return r1
                L54:
                    java.lang.Object r5 = r5.mo240752a()
                    jl.e$b r5 = (p353jl.SweepstakesUpdateMutation.Data) r5
                    if (r5 == 0) goto L67
                    md0.fq4 r5 = p12.C59320a.m185506I(r5)
                    if (r5 == 0) goto L67
                    s12.r r4 = r4.f268384d
                    kotlin.C67040r.m210186v3(r4, r5)
                L67:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C67040r.d.a.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C67040r.this.new d(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L15;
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
                int r1 = r5.f268382d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 == r3) goto L16
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                kotlin.ResultKt.m122984b(r6)
                goto L50
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L36
            L1e:
                kotlin.ResultKt.m122984b(r6)
                s12.r r6 = kotlin.C67040r.this
                aw3.e0 r6 = kotlin.C67040r.m210183s3(r6)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r5.f268382d = r2
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L36
                goto L4f
            L36:
                s12.r r6 = kotlin.C67040r.this
                a03.e r6 = kotlin.C67040r.m210180p3(r6)
                aw3.s0 r6 = r6.getState()
                s12.r$d$a r1 = new s12.r$d$a
                s12.r r2 = kotlin.C67040r.this
                r1.<init>(r2)
                r5.f268382d = r3
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C67040r.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C67040r(@NotNull InterfaceC0087n<SweepstakesDashboardQuery.Data> sweepstakesDashboardViewModel, @NotNull InterfaceC0078e<SweepstakesUpdateMutation.Data> sweepstakesUpdateViewModel, @NotNull InterfaceC0078e<TriviaStartMutation.Data> triviaStartMutationViewModel, @NotNull InterfaceC0078e<TriviaSubmitMutation.Data> triviaSubmitMutationViewModel, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(sweepstakesDashboardViewModel, "sweepstakesDashboardViewModel");
        Intrinsics.checkNotNullParameter(sweepstakesUpdateViewModel, "sweepstakesUpdateViewModel");
        Intrinsics.checkNotNullParameter(triviaStartMutationViewModel, "triviaStartMutationViewModel");
        Intrinsics.checkNotNullParameter(triviaSubmitMutationViewModel, "triviaSubmitMutationViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.sweepstakesDashboardViewModel = sweepstakesDashboardViewModel;
        this.sweepstakesUpdateViewModel = sweepstakesUpdateViewModel;
        this.triviaStartMutationViewModel = triviaStartMutationViewModel;
        this.triviaSubmitMutationViewModel = triviaSubmitMutationViewModel;
        this.contextInput = contextInput;
        InterfaceC5597e0<AbstractC76863d<SweepstakesDashboardData>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._dashboardData = interfaceC5597e0M25784a;
        InterfaceC5597e0<AbstractC76863d<TriviaStartMutation.Data>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._triviaStartData = interfaceC5597e0M25784a2;
        InterfaceC5597e0<AbstractC76863d<TriviaSubmitMutation.Data>> interfaceC5597e0M25784a3 = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._triviaSubmitData = interfaceC5597e0M25784a3;
        this.triviaStartRequestInput = new TriviaStartRequestInput("", "");
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
        this.triviaStartState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.triviaSubmitState = C5608k.m25678b(interfaceC5597e0M25784a3);
        this.answers = C41063f.m123527n();
    }

    @Override // kotlin.InterfaceC67038p
    /* renamed from: A2 */
    public void mo210171A2() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new c(null), 3, null);
        InterfaceC0078e.a.m222a(this.triviaSubmitMutationViewModel, new TriviaSubmitMutation(this.contextInput, new TriviaSubmitRequestInput(this.triviaStartRequestInput.getCampaignId(), this.answers, this.triviaStartRequestInput.getTriviaId())), null, 2, null);
    }

    @Override // kotlin.InterfaceC67038p
    @NotNull
    /* renamed from: B1 */
    public InterfaceC5625s0<AbstractC76863d<TriviaStartMutation.Data>> mo210172B1() {
        return this.triviaStartState;
    }

    @Override // kotlin.InterfaceC67038p
    @NotNull
    /* renamed from: N1, reason: from getter */
    public TriviaStartRequestInput getTriviaStartRequestInput() {
        return this.triviaStartRequestInput;
    }

    @Override // kotlin.InterfaceC67038p
    /* renamed from: T */
    public void mo210174T(@NotNull List<TriviaAnswerSubmitInput> answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.answers = answers;
    }

    @Override // kotlin.InterfaceC67038p
    /* renamed from: U0 */
    public void mo210175U0(@NotNull xy4 updateAction) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new d(null), 3, null);
        InterfaceC0078e.a.m222a(this.sweepstakesUpdateViewModel, new SweepstakesUpdateMutation(this.contextInput, updateAction), null, 2, null);
    }

    @Override // kotlin.InterfaceC67038p
    @NotNull
    /* renamed from: g3 */
    public InterfaceC5625s0<AbstractC76863d<TriviaSubmitMutation.Data>> mo210176g3() {
        return this.triviaSubmitState;
    }

    @Override // kotlin.InterfaceC67038p
    @NotNull
    public InterfaceC5625s0<AbstractC76863d<SweepstakesDashboardData>> getState() {
        return this.state;
    }

    @Override // kotlin.InterfaceC67038p
    /* renamed from: j3 */
    public void mo210177j3() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new a(null), 3, null);
        InterfaceC0087n.a.m243a(this.sweepstakesDashboardViewModel, new SweepstakesDashboardQuery(this.contextInput), null, null, false, 14, null);
    }

    @Override // kotlin.InterfaceC67038p
    /* renamed from: z1 */
    public void mo210178z1() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new b(null), 3, null);
        InterfaceC0078e.a.m222a(this.triviaStartMutationViewModel, new TriviaStartMutation(this.contextInput, this.triviaStartRequestInput), null, 2, null);
    }
}

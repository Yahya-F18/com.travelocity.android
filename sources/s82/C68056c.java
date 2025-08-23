package s82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SecondBasedCoroutineCountDownTimer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ls82/c;", "", "", "totalSeconds", "Lxv3/o0;", "coroutineScope", "Lxv3/k0;", "dispatcher", "<init>", "(ILxv3/o0;Lxv3/k0;)V", "", "d", "()V", "secondsUntilFinished", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "Lxv3/o0;", "Lxv3/k0;", "Lxv3/b2;", "Lxv3/b2;", "job", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s82.c */
/* loaded from: classes19.dex */
public class C68056c {

    /* renamed from: a, reason: from kotlin metadata */
    public final int totalSeconds;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* compiled from: SecondBasedCoroutineCountDownTimer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.SecondBasedCoroutineCountDownTimer$start$1", m123675f = "SecondBasedCoroutineCountDownTimer.kt", m123676l = {ConnectionResult.API_DISABLED, PinConfig.BITMAP_WIDTH_DP, 30}, m123677m = "invokeSuspend")
    /* renamed from: s82.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f272151d;

        /* renamed from: e */
        public int f272152e;

        /* compiled from: SecondBasedCoroutineCountDownTimer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.SecondBasedCoroutineCountDownTimer$start$1$1", m123675f = "SecondBasedCoroutineCountDownTimer.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: s82.c$a$a, reason: collision with other inner class name */
        public static final class C90114a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f272154d;

            /* renamed from: e */
            public final /* synthetic */ C68056c f272155e;

            /* renamed from: f */
            public final /* synthetic */ Ref.IntRef f272156f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90114a(C68056c c68056c, Ref.IntRef intRef, Continuation<? super C90114a> continuation) {
                super(2, continuation);
                this.f272155e = c68056c;
                this.f272156f = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90114a(this.f272155e, this.f272156f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f272154d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f272155e.mo100808c(this.f272156f.f160326d);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90114a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: SecondBasedCoroutineCountDownTimer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.SecondBasedCoroutineCountDownTimer$start$1$2", m123675f = "SecondBasedCoroutineCountDownTimer.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: s82.c$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f272157d;

            /* renamed from: e */
            public final /* synthetic */ C68056c f272158e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C68056c c68056c, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f272158e = c68056c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f272158e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f272157d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f272158e.mo100807b();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C68056c.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
        
            if (xv3.C84143y0.m264760b(1000, r8) != r0) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
        
            if (xv3.C84078i.m264606g(r9, r1, r8) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0065 -> B:11:0x0025). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f272152e
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2f
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r9)
                goto L85
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1e:
                java.lang.Object r1 = r8.f272151d
                kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
                kotlin.ResultKt.m122984b(r9)
            L25:
                r9 = r1
                goto L68
            L27:
                java.lang.Object r1 = r8.f272151d
                kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
                kotlin.ResultKt.m122984b(r9)
                goto L5b
            L2f:
                kotlin.ResultKt.m122984b(r9)
                kotlin.jvm.internal.Ref$IntRef r9 = new kotlin.jvm.internal.Ref$IntRef
                r9.<init>()
                s82.c r1 = s82.C68056c.this
                int r1 = s82.C68056c.m213588a(r1)
                r9.f160326d = r1
            L3f:
                int r1 = r9.f160326d
                r5 = 0
                if (r1 <= 0) goto L6f
                xv3.k2 r1 = xv3.C84060e1.m264496c()
                s82.c$a$a r6 = new s82.c$a$a
                s82.c r7 = s82.C68056c.this
                r6.<init>(r7, r9, r5)
                r8.f272151d = r9
                r8.f272152e = r4
                java.lang.Object r1 = xv3.C84078i.m264606g(r1, r6, r8)
                if (r1 != r0) goto L5a
                goto L84
            L5a:
                r1 = r9
            L5b:
                r8.f272151d = r1
                r8.f272152e = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r9 = xv3.C84143y0.m264760b(r5, r8)
                if (r9 != r0) goto L25
                goto L84
            L68:
                int r1 = r9.f160326d
                int r1 = r1 + (-1)
                r9.f160326d = r1
                goto L3f
            L6f:
                xv3.k2 r9 = xv3.C84060e1.m264496c()
                s82.c$a$b r1 = new s82.c$a$b
                s82.c r3 = s82.C68056c.this
                r1.<init>(r3, r5)
                r8.f272151d = r5
                r8.f272152e = r2
                java.lang.Object r8 = xv3.C84078i.m264606g(r9, r1, r8)
                if (r8 != r0) goto L85
            L84:
                return r0
            L85:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: s82.C68056c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C68056c(int i14, @NotNull InterfaceC84103o0 coroutineScope, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.totalSeconds = i14;
        this.coroutineScope = coroutineScope;
        this.dispatcher = dispatcher;
    }

    /* renamed from: b */
    public void mo100807b() {
        throw null;
    }

    /* renamed from: c */
    public void mo100808c(int secondsUntilFinished) {
        throw null;
    }

    /* renamed from: d */
    public final void m213589d() {
        this.job = C84086k.m264625d(this.coroutineScope, this.dispatcher, null, new a(null), 2, null);
    }
}

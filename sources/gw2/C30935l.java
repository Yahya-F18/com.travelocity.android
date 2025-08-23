package gw2;

import a03.C0083j;
import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import e80.SharedUIAndroid_ConnectExternalMailboxMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import rb0.ConnectExternalMailboxPrimer;
import rb0.LinkEmailCardButton;
import tv2.C74247k0;
import tv2.C74265t0;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ConnectMailboxSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u001a\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b#\u0010*R\u0014\u0010/\u001a\u00020,8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lgw2/l;", "Lxv3/o0;", "scope", "Lmd0/u40;", "contextInput", "Lvj0/d;", "egSignalProvider", "La03/j;", "viewModel", "Lkotlin/Function0;", "Landroid/content/Context;", "contextProvider", "<init>", "(Lxv3/o0;Lmd0/u40;Lvj0/d;La03/j;Lkotlin/jvm/functions/Function0;)V", "Lrb0/s$c;", "primer", "Lrb0/s$b;", "errorToast", "", "d", "(Lrb0/s$c;Lrb0/s$b;)V", "Luz2/d$c;", "Le80/d$c;", "result", "Ltv2/k0;", "toastSignal", "h", "(Luz2/d$c;Ltv2/k0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Ltv2/k0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Ltv2/k0;)V", "Lxv3/o0;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lvj0/d;", "La03/j;", "Lkotlin/jvm/functions/Function0;", "Law3/e0;", "", "Law3/e0;", "()Law3/e0;", "showSpinner", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw2.l */
/* loaded from: classes2.dex */
public final class C30935l implements InterfaceC84103o0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d egSignalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Context> contextProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showSpinner;

    /* compiled from: ConnectMailboxSheetViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ConnectMailboxSheetViewModel$connect$1$1", m123675f = "ConnectMailboxSheetViewModel.kt", m123676l = {44, PendingPointsDialogFragment.CRUISE_DAYS, 46}, m123677m = "invokeSuspend")
    /* renamed from: gw2.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115711d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<SharedUIAndroid_ConnectExternalMailboxMutation.Data> f115712e;

        /* renamed from: f */
        public final /* synthetic */ C30935l f115713f;

        /* renamed from: g */
        public final /* synthetic */ C74247k0 f115714g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC76863d<SharedUIAndroid_ConnectExternalMailboxMutation.Data> abstractC76863d, C30935l c30935l, C74247k0 c74247k0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f115712e = abstractC76863d;
            this.f115713f = c30935l;
            this.f115714g = c74247k0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f115712e, this.f115713f, this.f115714g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
        
            if (r6.m92196g(r1, r5) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        
            if (r5.f115713f.m92197h((uz2.AbstractC76863d.Success) r6, r3, r5) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        
            return r0;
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
                int r1 = r5.f115711d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L5e
            L1e:
                kotlin.ResultKt.m122984b(r6)
                uz2.d<e80.d$c> r6 = r5.f115712e
                boolean r1 = r6 instanceof uz2.AbstractC76863d.Error
                if (r1 == 0) goto L34
                gw2.l r6 = r5.f115713f
                tv2.k0 r1 = r5.f115714g
                r5.f115711d = r4
                java.lang.Object r5 = gw2.C30935l.m92191b(r6, r1, r5)
                if (r5 != r0) goto L5e
                goto L5d
            L34:
                boolean r1 = r6 instanceof uz2.AbstractC76863d.Loading
                if (r1 == 0) goto L4b
                gw2.l r6 = r5.f115713f
                aw3.e0 r6 = r6.m92195f()
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                r5.f115711d = r3
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L5e
                goto L5d
            L4b:
                boolean r1 = r6 instanceof uz2.AbstractC76863d.Success
                if (r1 == 0) goto L61
                gw2.l r1 = r5.f115713f
                uz2.d$c r6 = (uz2.AbstractC76863d.Success) r6
                tv2.k0 r3 = r5.f115714g
                r5.f115711d = r2
                java.lang.Object r5 = gw2.C30935l.m92192c(r1, r6, r3, r5)
                if (r5 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L61:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: gw2.C30935l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConnectMailboxSheetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ConnectMailboxSheetViewModel", m123675f = "ConnectMailboxSheetViewModel.kt", m123676l = {71}, m123677m = "parseMutationError")
    /* renamed from: gw2.l$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f115715d;

        /* renamed from: e */
        public Object f115716e;

        /* renamed from: f */
        public /* synthetic */ Object f115717f;

        /* renamed from: h */
        public int f115719h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f115717f = obj;
            this.f115719h |= Integer.MIN_VALUE;
            return C30935l.this.m92196g(null, this);
        }
    }

    /* compiled from: ConnectMailboxSheetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ConnectMailboxSheetViewModel", m123675f = "ConnectMailboxSheetViewModel.kt", m123676l = {56}, m123677m = "parseMutationSuccess")
    /* renamed from: gw2.l$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f115720d;

        /* renamed from: e */
        public Object f115721e;

        /* renamed from: f */
        public Object f115722f;

        /* renamed from: g */
        public /* synthetic */ Object f115723g;

        /* renamed from: i */
        public int f115725i;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f115723g = obj;
            this.f115725i |= Integer.MIN_VALUE;
            return C30935l.this.m92197h(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C30935l(@NotNull InterfaceC84103o0 scope, @NotNull ContextInput contextInput, @NotNull InterfaceC77835d egSignalProvider, @NotNull C0083j viewModel, @NotNull Function0<? extends Context> contextProvider) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.scope = scope;
        this.contextInput = contextInput;
        this.egSignalProvider = egSignalProvider;
        this.viewModel = viewModel;
        this.contextProvider = contextProvider;
        this.showSpinner = C5629u0.m25784a(Boolean.FALSE);
    }

    /* renamed from: e */
    public static final Unit m92193e(C30935l c30935l, C74247k0 c74247k0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C84086k.m264625d(c30935l.scope, null, null, new a(result, c30935l, c74247k0, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m92194d(@NotNull LinkEmailCardButton.Primer primer, @NotNull LinkEmailCardButton.ErrorToast errorToast) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        ConnectExternalMailboxPrimer connectExternalMailboxPrimer = primer.getConnectExternalMailboxPrimer();
        final C74247k0 c74247k0 = new C74247k0(C74265t0.m234031a(errorToast.getTripsUIToast()));
        C0083j.m233s3(this.viewModel, new SharedUIAndroid_ConnectExternalMailboxMutation(this.contextInput, connectExternalMailboxPrimer.getMailboxType(), connectExternalMailboxPrimer.getRedirectUri().getHttpURI().getValue()), null, new Function1() { // from class: gw2.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30935l.m92193e(this.f115694d, c74247k0, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5597e0<Boolean> m92195f() {
        return this.showSpinner;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m92196g(tv2.C74247k0 r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof gw2.C30935l.b
            if (r0 == 0) goto L13
            r0 = r6
            gw2.l$b r0 = (gw2.C30935l.b) r0
            int r1 = r0.f115719h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f115719h = r1
            goto L18
        L13:
            gw2.l$b r0 = new gw2.l$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f115717f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f115719h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.f115716e
            r5 = r4
            tv2.k0 r5 = (tv2.C74247k0) r5
            java.lang.Object r4 = r0.f115715d
            gw2.l r4 = (gw2.C30935l) r4
            kotlin.ResultKt.m122984b(r6)
            goto L51
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.m122984b(r6)
            aw3.e0<java.lang.Boolean> r6 = r4.showSpinner
            r2 = 0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r2)
            r0.f115715d = r4
            r0.f115716e = r5
            r0.f115719h = r3
            java.lang.Object r6 = r6.emit(r2, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r4.m92198i(r5)
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30935l.m92196g(tv2.k0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.scope.getCoroutineContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m92197h(uz2.AbstractC76863d.Success<e80.SharedUIAndroid_ConnectExternalMailboxMutation.Data> r5, tv2.C74247k0 r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof gw2.C30935l.c
            if (r0 == 0) goto L13
            r0 = r7
            gw2.l$c r0 = (gw2.C30935l.c) r0
            int r1 = r0.f115725i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f115725i = r1
            goto L18
        L13:
            gw2.l$c r0 = new gw2.l$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f115723g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f115725i
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r4 = r0.f115722f
            r6 = r4
            tv2.k0 r6 = (tv2.C74247k0) r6
            java.lang.Object r4 = r0.f115721e
            r5 = r4
            uz2.d$c r5 = (uz2.AbstractC76863d.Success) r5
            java.lang.Object r4 = r0.f115720d
            gw2.l r4 = (gw2.C30935l) r4
            kotlin.ResultKt.m122984b(r7)
            goto L58
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3f:
            kotlin.ResultKt.m122984b(r7)
            aw3.e0<java.lang.Boolean> r7 = r4.showSpinner
            r2 = 0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r2)
            r0.f115720d = r4
            r0.f115721e = r5
            r0.f115722f = r6
            r0.f115725i = r3
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L58
            return r1
        L58:
            java.lang.Object r5 = r5.mo240752a()
            e80.d$c r5 = (e80.SharedUIAndroid_ConnectExternalMailboxMutation.Data) r5
            e80.d$b r5 = r5.getConnectExternalMailbox()
            e80.d$d r5 = r5.getRedirectUri()
            ke.x1 r5 = r5.getHttpURI()
            java.lang.String r5 = r5.getValue()
            android.content.Intent r7 = new android.content.Intent     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            java.lang.String r0 = "android.intent.action.VIEW"
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            r7.<init>(r0, r5)     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            kotlin.jvm.functions.Function0<android.content.Context> r5 = r4.contextProvider     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            java.lang.Object r5 = r5.invoke()     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            android.content.Context r5 = (android.content.Context) r5     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            r5.startActivity(r7)     // Catch: java.lang.NullPointerException -> L85 android.content.ActivityNotFoundException -> L89
            goto L8c
        L85:
            r4.m92198i(r6)
            goto L8c
        L89:
            r4.m92198i(r6)
        L8c:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30935l.m92197h(uz2.d$c, tv2.k0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final void m92198i(C74247k0 toastSignal) {
        this.egSignalProvider.publish(toastSignal);
    }
}

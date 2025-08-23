package xw2;

import a03.C0083j;
import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import bu2.C7025a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import e80.SharedUIAndroid_AcceptRequestToJoinMutation;
import h40.TripsUIAcceptRequestToJoinTripDialog;
import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIButton;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vv2.C78441a;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AcceptRequestToJoinViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\u00172\u0014\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020!0 0\u001fH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u00104\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b.\u00103R\u001d\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0006¢\u0006\f\n\u0004\b\u001d\u00107\u001a\u0004\b0\u00108R\u0017\u0010>\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b*\u0010=R\u0017\u0010@\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b,\u0010=R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, m122960d2 = {"Lxw2/b;", "Lxv3/o0;", "scope", "Lh40/e;", "content", "Ltz2/v;", "tracking", "Lmd0/u40;", "contextInput", "La03/j;", "viewModel", "Lvj0/d;", "egSignalProvider", "", "telemetryComponentName", "Ltz2/u;", "telemetryProvider", "Lxw2/h;", "requestToJoinPayLoad", "Landroid/content/Context;", "appContext", "<init>", "(Lxv3/o0;Lh40/e;Ltz2/v;Lmd0/u40;La03/j;Lvj0/d;Ljava/lang/String;Ltz2/u;Lxw2/h;Landroid/content/Context;)V", "", "g", "()V", "b", "Lke/m4;", "analytics", "m", "(Lke/m4;)V", "", "Ltv2/l0;", "", "signals", "l", "(Ljava/util/List;)V", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Lmd0/u40;", "La03/j;", "h", "Lvj0/d;", "i", "Ltz2/u;", "j", "Lxw2/h;", "k", "Landroid/content/Context;", "Lh40/e;", "()Lh40/e;", "requestToJoinDialog", "Law3/e0;", "", "Law3/e0;", "()Law3/e0;", "showDialog", "Lt50/c1;", "n", "Lt50/c1;", "()Lt50/c1;", "acceptButtonDialog", "o", "declineButtonDialog", "Lt50/r4;", "p", "Lt50/r4;", "getDeclineButtonToast", "()Lt50/r4;", "declineButtonToast", "Ln0/i1;", "", "q", "Ln0/i1;", "startTime", "r", "Ljava/lang/String;", "componentName", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw2.b */
/* loaded from: classes2.dex */
public final class C84276b implements InterfaceC84103o0 {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC84103o0 f347247d;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d egSignalProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final RequestToJoinPayLoad requestToJoinPayLoad;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final TripsUIAcceptRequestToJoinTripDialog requestToJoinDialog;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showDialog;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final TripsUIButton acceptButtonDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final TripsUIButton declineButtonDialog;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final TripsUIToast declineButtonToast;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Long> startTime;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String componentName;

    /* compiled from: AcceptRequestToJoinViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripRequests.AcceptRequestToJoinViewModel$acceptRequestToJoinTrip$1$1", m123675f = "AcceptRequestToJoinViewModel.kt", m123676l = {88, 93, 107}, m123677m = "invokeSuspend")
    /* renamed from: xw2.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347262d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<SharedUIAndroid_AcceptRequestToJoinMutation.Data> f347263e;

        /* renamed from: f */
        public final /* synthetic */ C84276b f347264f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC76863d<SharedUIAndroid_AcceptRequestToJoinMutation.Data> abstractC76863d, C84276b c84276b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f347263e = abstractC76863d;
            this.f347264f = c84276b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f347263e, this.f347264f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
        
            if (r2.emit(r3, r18) == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        
            if (r2.emit(r3, r18) == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
        
            if (r2.emit(r7, r18) == r1) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 277
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: xw2.C84276b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C84276b(@NotNull InterfaceC84103o0 scope, @NotNull TripsUIAcceptRequestToJoinTripDialog content, @NotNull InterfaceC74590v tracking, @NotNull ContextInput contextInput, @NotNull C0083j viewModel, @NotNull InterfaceC77835d egSignalProvider, @NotNull String telemetryComponentName, @NotNull InterfaceC74589u telemetryProvider, @NotNull RequestToJoinPayLoad requestToJoinPayLoad, @NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(requestToJoinPayLoad, "requestToJoinPayLoad");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f347247d = scope;
        this.tracking = tracking;
        this.contextInput = contextInput;
        this.viewModel = viewModel;
        this.egSignalProvider = egSignalProvider;
        this.telemetryProvider = telemetryProvider;
        this.requestToJoinPayLoad = requestToJoinPayLoad;
        this.appContext = appContext;
        this.requestToJoinDialog = content;
        this.showDialog = C5629u0.m25784a(Boolean.TRUE);
        this.acceptButtonDialog = content.getAcceptButton().getTripsUIAcceptRequestToJoinTripButton().getButton().getTripsUIButton();
        this.declineButtonDialog = content.getDeclineButton().getTripsUIDeclineRequestToJoinTripButton().getButton().getTripsUIButton();
        this.declineButtonToast = content.getDeclineButton().getTripsUIDeclineRequestToJoinTripButton().getToast().getTripsUIToast();
        this.startTime = C53513x2.m167685f(null, null, 2, null);
        this.componentName = telemetryComponentName + "_AcceptRequestToJoinTripMutationMutation";
    }

    /* renamed from: c */
    public static final Unit m265208c(C84276b c84276b, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C78441a.m246313a(result, c84276b.startTime.getValue(), c84276b.componentName, c84276b.telemetryProvider);
        C84086k.m264625d(c84276b, null, null, new a(result, c84276b, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final void m265212b() {
        C0083j.m233s3(this.viewModel, new SharedUIAndroid_AcceptRequestToJoinMutation(this.contextInput, this.requestToJoinPayLoad.getRequestToJoinID(), this.requestToJoinPayLoad.getTripID()), null, new Function1() { // from class: xw2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C84276b.m265208c(this.f347246d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: g */
    public final void m265213g() {
        this.showDialog.setValue(Boolean.FALSE);
        m265218l(C41062e.m123518e(new C74247k0(new TripsToastSignalPayload(this.declineButtonToast.getText(), this.declineButtonToast.getActionText(), null, null, null, C7025a.m30038a(this.declineButtonToast), false, null, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, null))));
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f347247d.getCoroutineContext();
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final TripsUIButton getAcceptButtonDialog() {
        return this.acceptButtonDialog;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final TripsUIButton getDeclineButtonDialog() {
        return this.declineButtonDialog;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final TripsUIAcceptRequestToJoinTripDialog getRequestToJoinDialog() {
        return this.requestToJoinDialog;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC5597e0<Boolean> m265217k() {
        return this.showDialog;
    }

    /* renamed from: l */
    public final void m265218l(List<? extends AbstractC74249l0<? extends Object>> signals) {
        InterfaceC77835d interfaceC77835d = this.egSignalProvider;
        Iterator<T> it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
    }

    /* renamed from: m */
    public final void m265219m(UisPrimeClientSideAnalytics analytics) {
        if (analytics != null) {
            C84037a.m264407d(this.tracking, analytics, null, null, 6, null);
        }
    }
}

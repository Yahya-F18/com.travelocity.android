package xw2;

import a03.C0083j;
import a03.InterfaceC0087n;
import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import f40.SharedUIAndroid_acceptRequestToJoinTripQuery;
import h40.TripsUIAcceptRequestToJoinTripDialog;
import h40.TripsUIAcceptRequestToJoinTripFailureResponse;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Arrays;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.ContextInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIButton;
import tv2.C74247k0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import xw2.C84300u;

/* compiled from: TripsUIAcceptRequestToJoinView.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0085\u0001\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aI\u0010!\u001a\u00020\u00062\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001d0\u001c2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00060\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010*\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010)\u001a\u00020%H\u0003¢\u0006\u0004\b*\u0010(\u001a%\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010$\u001a\u00020#2\u0006\u0010)\u001a\u00020%H\u0007¢\u0006\u0004\b-\u0010.¨\u00062²\u0006\u000e\u00100\u001a\u00020/8\n@\nX\u008a\u008e\u0002²\u0006\f\u00101\u001a\u00020,8\nX\u008a\u0084\u0002"}, m122960d2 = {"", MJExtensionShareKt.SHARE_TRIP_TRIPID, "requestToJoinID", "viewModelKey", "Lvz2/e;", "batching", "", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "tripId", "requestToJoinId", "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function0;", "onComplete", "onStart", "onError", "E", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "La03/n;", "Lf40/a$c;", "G", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "Ln0/d3;", "Luz2/d;", "state", "Lkotlin/Function1;", "", Defaults.ABLY_VERSION_PARAM, "(Ln0/d3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lxw2/h;", "payLoad", "Lh40/e;", ReqResponseLog.KEY_RESPONSE, "l", "(Lxw2/h;Lh40/e;Landroidx/compose/runtime/a;I)V", "content", "p", "Ln0/i1;", "Lxw2/b;", "D", "(Lxw2/h;Lh40/e;Landroidx/compose/runtime/a;I)Ln0/i1;", "", "displayShareTripSheet", "viewModel", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw2.u */
/* loaded from: classes2.dex */
public final class C84300u {

    /* compiled from: TripsUIAcceptRequestToJoinView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripRequests.TripsUIAcceptRequestToJoinViewKt$TripsUIAcceptRequestToJoinView$2$1$1", m123675f = "TripsUIAcceptRequestToJoinView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xw2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347351d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f347352e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIAcceptRequestToJoinTripFailureResponse f347353f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f347354g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, TripsUIAcceptRequestToJoinTripFailureResponse tripsUIAcceptRequestToJoinTripFailureResponse, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f347352e = interfaceC77835d;
            this.f347353f = tripsUIAcceptRequestToJoinTripFailureResponse;
            this.f347354g = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final Unit m265296n(InterfaceC53449i1 interfaceC53449i1) {
            C84300u.m265263B(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f347352e, this.f347353f, this.f347354g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f347351d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f347352e;
            String text = this.f347353f.getToast().getTripsUIToast().getText();
            String actionText = this.f347353f.getToast().getTripsUIToast().getActionText();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM30038a = C7025a.m30038a(this.f347353f.getToast().getTripsUIToast());
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f347354g;
            interfaceC77835d.publish(new C74247k0(new TripsToastSignalPayload(text, actionText, null, null, new Function0() { // from class: xw2.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C84300u.a.m265296n(interfaceC53449i1);
                }
            }, clientSideImpressionEventAnalyticsM30038a, false, null, 200, null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIAcceptRequestToJoinView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripRequests.TripsUIAcceptRequestToJoinViewKt$fetchAcceptRequestToJoinData$1$1", m123675f = "TripsUIAcceptRequestToJoinView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xw2.u$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347355d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_acceptRequestToJoinTripQuery.Data> f347356e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_acceptRequestToJoinTripQuery f347357f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f347358g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f347359h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<SharedUIAndroid_acceptRequestToJoinTripQuery.Data> interfaceC0087n, SharedUIAndroid_acceptRequestToJoinTripQuery sharedUIAndroid_acceptRequestToJoinTripQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f347356e = interfaceC0087n;
            this.f347357f = sharedUIAndroid_acceptRequestToJoinTripQuery;
            this.f347358g = enumC81214a;
            this.f347359h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f347356e, this.f347357f, this.f347358g, this.f347359h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f347355d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f347356e.mo241L2(this.f347357f, this.f347358g, this.f347359h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final boolean m265262A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final void m265263B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: D */
    public static final InterfaceC53449i1<C84276b> m265265D(@NotNull RequestToJoinPayLoad payLoad, @NotNull TripsUIAcceptRequestToJoinTripDialog content, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(payLoad, "payLoad");
        Intrinsics.checkNotNullParameter(content, "content");
        interfaceC3048a.mo12271u(651443110);
        if (C3049b.m12463J()) {
            C3049b.m12472S(651443110, i14, -1, "com.eg.shareduicomponents.trips.tripRequests.createViewModel (TripsUIAcceptRequestToJoinView.kt:253)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-232308149);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInputM209675E) | interfaceC3048a.mo12268t(coroutineScope) | interfaceC3048a.mo12268t(tracking) | interfaceC3048a.mo12268t(c0083jM209696u) | interfaceC3048a.mo12268t(interfaceC77835d);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(new C84276b(coroutineScope, content, tracking, contextInputM209675E, c0083jM209696u, interfaceC77835d, "AcceptRequestToJoinView", interfaceC74589u, payLoad, context), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1<C84276b> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265266E(md0.ContextInput r29, @org.jetbrains.annotations.NotNull final java.lang.String r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, java.lang.String r32, java.lang.String r33, wz2.EnumC81214a r34, uz2.EnumC76865f r35, vz2.AbstractC78634e r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xw2.C84300u.m265266E(md0.u40, java.lang.String, java.lang.String, java.lang.String, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m265267F(ContextInput contextInput, String str, String str2, String str3, String str4, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m265266E(contextInput, str, str2, str3, str4, enumC81214a, enumC76865f, abstractC78634e, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: G */
    public static final InterfaceC0087n<SharedUIAndroid_acceptRequestToJoinTripQuery.Data> m265268G(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(-1725851434);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1725851434, i14, -1, "com.eg.shareduicomponents.trips.tripRequests.getAcceptRequestToJoinSharedUIModel (TripsUIAcceptRequestToJoinView.kt:115)");
        }
        InterfaceC0087n<SharedUIAndroid_acceptRequestToJoinTripQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: l */
    public static final void m265280l(final RequestToJoinPayLoad requestToJoinPayLoad, final TripsUIAcceptRequestToJoinTripDialog tripsUIAcceptRequestToJoinTripDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(604192337);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(requestToJoinPayLoad) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIAcceptRequestToJoinTripDialog) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(604192337, i15, -1, "com.eg.shareduicomponents.trips.tripRequests.AcceptRequestToJoinTripView (TripsUIAcceptRequestToJoinView.kt:187)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "TripsUIAcceptRequestToJoinView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C1998d1.m7348k(companion, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            m265284p(requestToJoinPayLoad, tripsUIAcceptRequestToJoinTripDialog, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84300u.m265281m(requestToJoinPayLoad, tripsUIAcceptRequestToJoinTripDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m265281m(RequestToJoinPayLoad requestToJoinPayLoad, TripsUIAcceptRequestToJoinTripDialog tripsUIAcceptRequestToJoinTripDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265280l(requestToJoinPayLoad, tripsUIAcceptRequestToJoinTripDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0110  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265282n(@org.jetbrains.annotations.NotNull final java.lang.String r16, @org.jetbrains.annotations.NotNull final java.lang.String r17, java.lang.String r18, vz2.AbstractC78634e r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xw2.C84300u.m265282n(java.lang.String, java.lang.String, java.lang.String, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m265283o(String str, String str2, String str3, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265282n(str, str2, str3, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m265284p(final RequestToJoinPayLoad requestToJoinPayLoad, final TripsUIAcceptRequestToJoinTripDialog tripsUIAcceptRequestToJoinTripDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-192941255);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(requestToJoinPayLoad) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIAcceptRequestToJoinTripDialog) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-192941255, i15, -1, "com.eg.shareduicomponents.trips.tripRequests.TripsUIAcceptRequestToJoinDialog (TripsUIAcceptRequestToJoinView.kt:203)");
            }
            final InterfaceC53449i1<C84276b> interfaceC53449i1M265265D = m265265D(requestToJoinPayLoad, tripsUIAcceptRequestToJoinTripDialog, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            String primary = m265285q(interfaceC53449i1M265265D).getRequestToJoinDialog().getPrimary();
            String strE0 = CollectionsKt.m123302E0(m265285q(interfaceC53449i1M265265D).getRequestToJoinDialog().m93359e(), " ", null, null, 0, null, null, 62, null);
            final TripsUIButton acceptButtonDialog = m265285q(interfaceC53449i1M265265D).getAcceptButtonDialog();
            final TripsUIButton declineButtonDialog = m265285q(interfaceC53449i1M265265D).getDeclineButtonDialog();
            ArrayList arrayList = new ArrayList();
            String primary2 = declineButtonDialog.getPrimary();
            interfaceC3048aMo12172C.mo12271u(2009091080);
            if (primary2 != null) {
                interfaceC3048aMo12172C.mo12271u(281225565);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(declineButtonDialog) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1M265265D);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xw2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84300u.m265286r(declineButtonDialog, interfaceC53449i1M265265D);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSDialogButtonAttributes(primary2, false, (Function0) objMo12199O));
            }
            interfaceC3048aMo12172C.mo12262r();
            String primary3 = acceptButtonDialog.getPrimary();
            interfaceC3048aMo12172C.mo12271u(2009105780);
            if (primary3 != null) {
                interfaceC3048aMo12172C.mo12271u(281239463);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(acceptButtonDialog) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1M265265D);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: xw2.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84300u.m265287s(acceptButtonDialog, interfaceC53449i1M265265D);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSDialogButtonAttributes(primary3, true, (Function0) objMo12199O2));
            }
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) C77246a.m242495c(m265285q(interfaceC53449i1M265265D).m265217k(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue()) {
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
                interfaceC3048aMo12172C.mo12271u(2009127706);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: xw2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84300u.m265288t();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(primary, strE0, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xw2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84300u.m265289u(requestToJoinPayLoad, tripsUIAcceptRequestToJoinTripDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final C84276b m265285q(InterfaceC53449i1<C84276b> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: r */
    public static final Unit m265286r(TripsUIButton tripsUIButton, InterfaceC53449i1 interfaceC53449i1) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIButton.getClickAnalytics();
        if (clickAnalytics != null) {
            m265285q(interfaceC53449i1).m265219m(clickAnalytics.getUisPrimeClientSideAnalytics());
        }
        m265285q(interfaceC53449i1).m265213g();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m265287s(TripsUIButton tripsUIButton, InterfaceC53449i1 interfaceC53449i1) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIButton.getClickAnalytics();
        if (clickAnalytics != null) {
            m265285q(interfaceC53449i1).m265219m(clickAnalytics.getUisPrimeClientSideAnalytics());
        }
        m265285q(interfaceC53449i1).m265212b();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m265288t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m265289u(RequestToJoinPayLoad requestToJoinPayLoad, TripsUIAcceptRequestToJoinTripDialog tripsUIAcceptRequestToJoinTripDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265284p(requestToJoinPayLoad, tripsUIAcceptRequestToJoinTripDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265290v(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<f40.SharedUIAndroid_acceptRequestToJoinTripQuery.Data>> r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xw2.C84300u.m265290v(n0.d3, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m265291w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m265292x(InterfaceC53449i1 interfaceC53449i1) {
        m265263B(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m265293y(InterfaceC53426d3 interfaceC53426d3, String str, String str2, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265290v(interfaceC53426d3, str, str2, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final InterfaceC53449i1 m265294z() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }
}

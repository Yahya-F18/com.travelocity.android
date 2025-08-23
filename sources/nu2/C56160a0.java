package nu2;

import a03.InterfaceC0087n;
import a70.SharedUIAndroid_InviteLandingQuery;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import c70.TripsUIInviteLandingFailureResponse;
import c70.TripsUIInviteLandingRedirectResponse;
import c70.TripsUIInviteLandingSuccessResponse;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21640c;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import defpackage.T;
import du3.C23268a;
import gb3.C29279h;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p420m0.C45725d;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIToolbar;
import t50.TripsUIToolbarNavigationButton;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.C78237t;
import vv2.C78447g;
import vv2.InterfaceC78449i;
import vz2.AbstractC78634e;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsInviteLandingView.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0083\u0001\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010!\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001f0\u001eH\u0001¢\u0006\u0004\b!\u0010\"\u001a!\u0010$\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b$\u0010%\u001a!\u0010&\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b&\u0010%\u001a\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b'\u0010(\"\u001c\u0010,\u001a\u0004\u0018\u00010)*\u0004\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u001a\u00100\u001a\u0004\u0018\u00010-*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u001a\u00104\u001a\u0004\u0018\u000101*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103\"\u001a\u00108\u001a\u0004\u0018\u000105*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010;\u001a\u00020\u0002*\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u001c\u0010?\u001a\u0004\u0018\u00010<*\u0004\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "viewModelKey", "Lvz2/e;", "batching", "", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "inviteId", "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function0;", "onComplete", "onLoading", "onError", "s", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "La03/n;", "La70/a$b;", "F", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "La70/a;", "E", "(Lmd0/u40;Ljava/lang/String;)La70/a;", "Ln0/d3;", "Luz2/d;", "state", "y", "(Landroidx/compose/ui/Modifier;Ln0/d3;Landroidx/compose/runtime/a;I)V", "data", "l", "(Landroidx/compose/ui/Modifier;La70/a$b;Landroidx/compose/runtime/a;I)V", "p", "n", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "D", "(La70/a$b;)Ljava/lang/Object;", "result", "Lc70/j;", "H", "(La70/a$b;)Lc70/j;", "tripsUIInviteLandingRedirectResponse", "Lc70/c;", "G", "(La70/a$b;)Lc70/c;", "tripsUIInviteLandingFailureResponse", "Lc70/o;", "I", "(La70/a$b;)Lc70/o;", "tripsUIInviteLandingSuccessResponse", "J", "(Lc70/j;)Ljava/lang/String;", "url", "Lt50/z4;", "C", "(La70/a$b;)Lt50/z4;", "navigationButton", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nu2.a0 */
/* loaded from: classes2.dex */
public final class C56160a0 {

    /* compiled from: TripsInviteLandingView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.inviteLanding.TripsInviteLandingViewKt$TripsInviteLandingData$4$1", m123675f = "TripsInviteLandingView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nu2.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f222989d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_InviteLandingQuery.Data> f222990e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_InviteLandingQuery f222991f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f222992g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f222993h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_InviteLandingQuery.Data> interfaceC0087n, SharedUIAndroid_InviteLandingQuery sharedUIAndroid_InviteLandingQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f222990e = interfaceC0087n;
            this.f222991f = sharedUIAndroid_InviteLandingQuery;
            this.f222992g = enumC81214a;
            this.f222993h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f222990e, this.f222991f, this.f222992g, this.f222993h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f222989d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f222990e.mo241L2(this.f222991f, this.f222992g, this.f222993h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final InterfaceC78449i m175290A(SharedUIAndroid_InviteLandingQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return InterfaceC78449i.c.f321365a;
    }

    /* renamed from: B */
    public static final Unit m175291B(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m175324y(modifier, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final TripsUIToolbarNavigationButton m175292C(SharedUIAndroid_InviteLandingQuery.Data data) {
        TripsUIInviteLandingFailureResponse tripsUIInviteLandingFailureResponseM175296G;
        TripsUIInviteLandingFailureResponse.NavToolbar navToolbar;
        TripsUIInviteLandingFailureResponse.Toolbar toolbar;
        TripsUIToolbar tripsUIToolbar;
        TripsUIToolbar.NavigationButton navigationButton;
        TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponseM175298I;
        TripsUIInviteLandingSuccessResponse.NavToolbar navToolbar2;
        TripsUIInviteLandingSuccessResponse.Toolbar toolbar2;
        TripsUIToolbar tripsUIToolbar2;
        TripsUIToolbar.NavigationButton navigationButton2;
        TripsUIToolbarNavigationButton tripsUIToolbarNavigationButton;
        if (data != null && (tripsUIInviteLandingSuccessResponseM175298I = m175298I(data)) != null && (navToolbar2 = tripsUIInviteLandingSuccessResponseM175298I.getNavToolbar()) != null && (toolbar2 = navToolbar2.getToolbar()) != null && (tripsUIToolbar2 = toolbar2.getTripsUIToolbar()) != null && (navigationButton2 = tripsUIToolbar2.getNavigationButton()) != null && (tripsUIToolbarNavigationButton = navigationButton2.getTripsUIToolbarNavigationButton()) != null) {
            return tripsUIToolbarNavigationButton;
        }
        if (data == null || (tripsUIInviteLandingFailureResponseM175296G = m175296G(data)) == null || (navToolbar = tripsUIInviteLandingFailureResponseM175296G.getNavToolbar()) == null || (toolbar = navToolbar.getToolbar()) == null || (tripsUIToolbar = toolbar.getTripsUIToolbar()) == null || (navigationButton = tripsUIToolbar.getNavigationButton()) == null) {
            return null;
        }
        return navigationButton.getTripsUIToolbarNavigationButton();
    }

    /* renamed from: D */
    public static final Object m175293D(SharedUIAndroid_InviteLandingQuery.Data data) {
        if ((data != null ? m175298I(data) : null) != null) {
            return m175298I(data);
        }
        if ((data != null ? m175296G(data) : null) != null) {
            return m175296G(data);
        }
        if ((data != null ? m175297H(data) : null) != null) {
            return m175297H(data);
        }
        return null;
    }

    /* renamed from: E */
    public static final SharedUIAndroid_InviteLandingQuery m175294E(ContextInput contextInput, String str) {
        return new SharedUIAndroid_InviteLandingQuery(contextInput, str);
    }

    /* renamed from: F */
    public static final InterfaceC0087n<SharedUIAndroid_InviteLandingQuery.Data> m175295F(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-957170522);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-957170522, i14, -1, "com.eg.shareduicomponents.trips.inviteLanding.getTripInviteLandingSharedUIModel (TripsInviteLandingView.kt:102)");
        }
        InterfaceC0087n<SharedUIAndroid_InviteLandingQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: G */
    public static final TripsUIInviteLandingFailureResponse m175296G(SharedUIAndroid_InviteLandingQuery.Data data) {
        return data.getInviteLanding().getTripsUIInviteLandingResponse().getTripsUIInviteLandingFailureResponse();
    }

    /* renamed from: H */
    public static final TripsUIInviteLandingRedirectResponse m175297H(SharedUIAndroid_InviteLandingQuery.Data data) {
        return data.getInviteLanding().getTripsUIInviteLandingResponse().getTripsUIInviteLandingRedirectResponse();
    }

    /* renamed from: I */
    public static final TripsUIInviteLandingSuccessResponse m175298I(SharedUIAndroid_InviteLandingQuery.Data data) {
        return data.getInviteLanding().getTripsUIInviteLandingResponse().getTripsUIInviteLandingSuccessResponse();
    }

    /* renamed from: J */
    public static final String m175299J(TripsUIInviteLandingRedirectResponse tripsUIInviteLandingRedirectResponse) {
        return tripsUIInviteLandingRedirectResponse.getLink().getHttpURI().getValue();
    }

    /* renamed from: l */
    public static final void m175311l(final Modifier modifier, final SharedUIAndroid_InviteLandingQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1731493153);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1731493153, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.InviteLandingView (TripsInviteLandingView.kt:129)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "TripsInviteLandingView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = i15 & 14;
            m175315p(modifier, data, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            Object objM175293D = m175293D(data);
            if (objM175293D == null) {
                interfaceC3048aMo12172C.mo12271u(766531947);
                m175313n(modifier, interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            } else if (objM175293D instanceof TripsUIInviteLandingFailureResponse) {
                interfaceC3048aMo12172C.mo12271u(766534555);
                C56163d.m175328c((TripsUIInviteLandingFailureResponse) objM175293D, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (objM175293D instanceof TripsUIInviteLandingSuccessResponse) {
                interfaceC3048aMo12172C.mo12271u(766538683);
                C56174o.m175358x((TripsUIInviteLandingSuccessResponse) objM175293D, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (objM175293D instanceof TripsUIInviteLandingRedirectResponse) {
                interfaceC3048aMo12172C.mo12271u(766544090);
                ((InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f())).navigate(new InterfaceC80868c.e(m175299J((TripsUIInviteLandingRedirectResponse) objM175293D), false, false, false, false, 30, null));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2006796368);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56160a0.m175312m(modifier, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m175312m(Modifier modifier, SharedUIAndroid_InviteLandingQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m175311l(modifier, data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m175313n(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(223606857);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(223606857, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.LoadingSkeleton (TripsInviteLandingView.kt:180)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), "TripsInviteLandingView_LoadingSkeleton");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 7, null);
            AbstractC21644g.b.Primary primary = new AbstractC21644g.b.Primary(new AbstractC21641d.FromTypography(AbstractC52077e.f.f208203b));
            C56159a c56159a = C56159a.f222980a;
            Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3M175282a = c56159a.m175282a();
            int i17 = AbstractC21644g.b.Primary.f74855d;
            C18449p0.m46232b(false, primary, modifierM7352o, 0, false, null, null, null, function3M175282a, interfaceC3048aMo12172C, (i17 << 3) | 100663302, 248);
            C18449p0.m46232b(false, AbstractC21644g.a.f74852b, C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 7, null), 0, false, null, new AbstractC21640c.Rounded(c18518c.m48317a5(interfaceC3048aMo12172C, i16), null), null, c56159a.m175283b(), interfaceC3048aMo12172C, (AbstractC21644g.a.f74853c << 3) | 100663302 | (AbstractC21640c.Rounded.f74835c << 18), 184);
            C18449p0.m46232b(false, new AbstractC21644g.b.Primary(new AbstractC21641d.FromText(new AbstractC52073a.c(null, null, 0, null, 15, null))), null, 0, false, null, null, null, c56159a.m175284c(), interfaceC3048aMo12172C, (i17 << 3) | 100663302, 252);
            C18449p0.m46232b(false, new AbstractC21644g.b.Secondary(new AbstractC21641d.FromText(new AbstractC52073a.c(null, null, 0, null, 15, null))), null, 0, false, null, null, null, c56159a.m175285d(), interfaceC3048aMo12172C, (AbstractC21644g.b.Secondary.f74857d << 3) | 100663302, 252);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56160a0.m175314o(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m175314o(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175313n(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m175315p(@NotNull final Modifier modifier, final SharedUIAndroid_InviteLandingQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1829475465);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1829475465, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.Toolbar (TripsInviteLandingView.kt:155)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            FragmentActivity fragmentActivityM245747a = C78237t.m245747a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            interfaceC3048aMo12172C.mo12271u(-63751252);
            C45725d c45725dM144057m = fragmentActivityM245747a == null ? null : C45725d.m144057m(C78237t.m245750d(fragmentActivityM245747a, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            EnumC54973v enumC54973v = !(c45725dM144057m != null ? C45725d.m144061t(c45725dM144057m.getValue(), C45725d.INSTANCE.m144069d()) : false) ? EnumC54973v.f217489f : EnumC54973v.f217488e;
            final TripsUIToolbarNavigationButton tripsUIToolbarNavigationButtonM175292C = m175292C(data);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "TripsInviteLandingView_NavToolbar");
            AbstractC54976y.a aVar = new AbstractC54976y.a(enumC54973v);
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String accessibility = tripsUIToolbarNavigationButtonM175292C != null ? tripsUIToolbarNavigationButtonM175292C.getAccessibility() : null;
            interfaceC3048aMo12172C.mo12271u(-63733518);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIToolbarNavigationButtonM175292C) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(interfaceC80867b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nu2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56160a0.m175316q(tripsUIToolbarNavigationButtonM175292C, interfaceC74590vM234673a, interfaceC80867b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29279h.m87161b(aVar, enumC54971t, (Function0) objMo12199O, modifierM15206a, null, null, null, false, accessibility, null, null, null, null, interfaceC3048a2, AbstractC54976y.a.f217507d | 48, 0, 7920);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56160a0.m175317r(modifier, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m175316q(TripsUIToolbarNavigationButton tripsUIToolbarNavigationButton, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b) {
        if (tripsUIToolbarNavigationButton != null) {
            C68042r.m213549l(interfaceC74590v, tripsUIToolbarNavigationButton.getAnalytics().getClientSideAnalytics());
        }
        interfaceC80867b.navigate(InterfaceC80868c.a.f334069a);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m175317r(Modifier modifier, SharedUIAndroid_InviteLandingQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175315p(modifier, data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m175318s(md0.ContextInput r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, java.lang.String r25, java.lang.String r26, wz2.EnumC81214a r27, uz2.EnumC76865f r28, vz2.AbstractC78634e r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nu2.C56160a0.m175318s(md0.u40, java.lang.String, java.lang.String, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m175319t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m175320u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m175321v() {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m175322w(ContextInput contextInput, String str, String str2, String str3, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175318s(contextInput, str, str2, str3, enumC81214a, enumC76865f, abstractC78634e, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m175323x(androidx.compose.p019ui.Modifier r12, java.lang.String r13, vz2.AbstractC78634e r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16, final int r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nu2.C56160a0.m175323x(androidx.compose.ui.Modifier, java.lang.String, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final void m175324y(@NotNull final Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_InviteLandingQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(390713366);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(390713366, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.TripsInviteLandingView (TripsInviteLandingView.kt:114)");
            }
            AbstractC76863d abstractC76863dM185057b = T.m185057b(state, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            AbstractC76863d<SharedUIAndroid_InviteLandingQuery.Data> value = state.getValue();
            interfaceC3048aMo12172C.mo12271u(1820281390);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nu2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56160a0.m175290A((SharedUIAndroid_InviteLandingQuery.Data) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78447g.m246319f("SharedUIAndroid_InviteLandingQuery", value, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 24582, 12);
            m175311l(modifier, (SharedUIAndroid_InviteLandingQuery.Data) abstractC76863dM185057b.mo240752a(), interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56160a0.m175291B(modifier, state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m175325z(Modifier modifier, String str, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m175323x(modifier, str, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

package x72;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bw.InitialAuthFormQuery;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9308t0;
import du3.C23268a;
import g82.InterfaceC29132d;
import iz2.InterfaceC35841c;
import java.util.UUID;
import kotlin.C20488n0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityClientContextInput;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66903q;
import t72.C71864i;
import t82.AbstractC71892i;
import t82.C71884a;
import t82.C71886c;
import t82.C71888e;
import t82.C71890g;
import t82.C71897n;
import t82.WebViewResult;
import tz2.InterfaceC74589u;
import u82.C75074a;
import u82.C75076c;
import u82.C75077d;
import uz2.AbstractC76863d;
import v82.C77408a;
import v82.C77409b;
import v82.C77411d;
import v82.C77413f;
import xv3.InterfaceC84103o0;

/* compiled from: InitialAuthScreen.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lbw/q$b;", "state", "Lma/w0;", "Lmd0/rj1;", "identityClientContextInput", "Lg82/d;", "smsOTPNavigationActionHandler", "Lkotlin/Function0;", "", "initialAuthLoadSuccess", "Lt82/o;", "webViewResultState", "Liz2/c;", "forceRefresh", PhoneLaunchActivity.TAG, "(Ln0/d3;Lma/w0;Lg82/d;Lkotlin/jvm/functions/Function0;Ln0/d3;Liz2/c;Landroidx/compose/runtime/a;II)V", "contextInput", "Ltz2/u;", "telemetry", "Lx72/f0;", "k", "(Lma/w0;Ltz2/u;Lg82/d;Landroidx/compose/runtime/a;I)Lx72/f0;", "Lt82/n;", "h", "(Landroidx/compose/runtime/a;I)Lt82/n;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x72.y */
/* loaded from: classes19.dex */
public final class C81789y {

    /* compiled from: InitialAuthScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x72.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<InitialAuthFormQuery.Data>> f338236d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f338237e;

        /* renamed from: f */
        public final /* synthetic */ C81767f0 f338238f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f338239g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<WebViewResult> f338240h;

        /* compiled from: InitialAuthScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthScreenKt$InitialAuthScreen$1$1$1", m123675f = "InitialAuthScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: x72.y$a$a, reason: collision with other inner class name */
        public static final class C90303a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f338241d;

            /* renamed from: e */
            public final /* synthetic */ C81767f0 f338242e;

            /* renamed from: f */
            public final /* synthetic */ Context f338243f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74589u f338244g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90303a(C81767f0 c81767f0, Context context, InterfaceC74589u interfaceC74589u, Continuation<? super C90303a> continuation) {
                super(2, continuation);
                this.f338242e = c81767f0;
                this.f338243f = context;
                this.f338244g = interfaceC74589u;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90303a(this.f338242e, this.f338243f, this.f338244g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f338241d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f338242e.m258932P3(this.f338243f);
                C9286i1.m36446f(this.f338244g, "LoginTelemetry.InitialAuthQuery");
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90303a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<InitialAuthFormQuery.Data>> interfaceC53426d3, Function0<Unit> function0, C81767f0 c81767f0, InterfaceC74589u interfaceC74589u, InterfaceC53426d3<WebViewResult> interfaceC53426d32) {
            this.f338236d = interfaceC53426d3;
            this.f338237e = function0;
            this.f338238f = c81767f0;
            this.f338239g = interfaceC74589u;
            this.f338240h = interfaceC53426d32;
        }

        /* renamed from: a */
        public final void m259076a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(632614975, i14, -1, "com.eg.shareduicomponents.identity.initialauth.InitialAuthScreen.<anonymous> (InitialAuthScreen.kt:83)");
            }
            AbstractC76863d<InitialAuthFormQuery.Data> value = this.f338236d.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(906571372);
                this.f338237e.invoke();
                Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                Unit unit = Unit.f159932a;
                interfaceC3048a.mo12271u(306343069);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f338238f) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.f338239g);
                C81767f0 c81767f0 = this.f338238f;
                InterfaceC74589u interfaceC74589u = this.f338239g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90303a(c81767f0, context, interfaceC74589u, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                C81780p.m258995q((InitialAuthFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), this.f338238f, this.f338240h, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(907002303);
                AbstractC76863d.Error error = (AbstractC76863d.Error) value;
                C9300p0.m36499b0(error.getThrowable() instanceof ApolloException, this.f338238f, "InitialAuthErrorIdentifier", interfaceC3048a, 384, 0);
                C9286i1.m36444d(this.f338239g, "LoginTelemetry.InitialAuthQuery", error);
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Loading)) {
                    interfaceC3048a.mo12271u(306337332);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(907379604);
                C20488n0.m59765b(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048a, 6, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m259076a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259068f(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<bw.InitialAuthFormQuery.Data>> r21, ma.AbstractC46506w0<md0.IdentityClientContextInput> r22, final g82.InterfaceC29132d r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.InterfaceC53426d3<t82.WebViewResult> r25, iz2.InterfaceC35841c r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x72.C81789y.m259068f(n0.d3, ma.w0, g82.d, kotlin.jvm.functions.Function0, n0.d3, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m259069g(InterfaceC53426d3 interfaceC53426d3, AbstractC46506w0 abstractC46506w0, InterfaceC29132d interfaceC29132d, Function0 function0, InterfaceC53426d3 interfaceC53426d32, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259068f(interfaceC53426d3, abstractC46506w0, interfaceC29132d, function0, interfaceC53426d32, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final C71897n m259070h(InterfaceC3048a interfaceC3048a, int i14) {
        String clientId;
        C75074a c75074a;
        String baseEndpointURL;
        interfaceC3048a.mo12271u(1752352515);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1752352515, i14, -1, "com.eg.shareduicomponents.identity.initialauth.getSocialVM (InitialAuthScreen.kt:141)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(1381429640);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function0() { // from class: x72.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C81789y.m259072j();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        AbstractC71892i.GoogleConfig googleConfig = (AbstractC71892i.GoogleConfig) interfaceC3048a.mo12231e(C9308t0.m36561e());
        AbstractC71892i.NaverConfig naverConfig = (AbstractC71892i.NaverConfig) interfaceC3048a.mo12231e(C9308t0.m36562f());
        final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        C71884a c71884aM224353a = C71884a.INSTANCE.m224353a(interfaceC74589u);
        if (googleConfig == null || (clientId = googleConfig.getClientId()) == null) {
            throw new IllegalArgumentException("googleClientId is null");
        }
        final C71888e c71888e = new C71888e(clientId, c71884aM224353a);
        final C71886c c71886c = new C71886c();
        final C71890g c71890g = new C71890g(googleConfig.getClientId(), c71884aM224353a);
        if (naverConfig == null || (baseEndpointURL = naverConfig.getBaseEndpointURL()) == null) {
            c75074a = null;
        } else {
            C75077d c75077d = new C75077d(baseEndpointURL);
            c75074a = new C75074a(new C75076c(baseEndpointURL, c75077d, naverConfig.getNaverClientId(), naverConfig.getNaverIdpId(), interfaceC74589u), new C77411d(new C77413f(), new C77408a()), new C77409b(new C77413f(), new C77408a()), naverConfig.getNaverClientId(), c75077d);
        }
        final C75074a c75074a2 = c75074a;
        interfaceC3048a.mo12271u(1381469183);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c71888e) | interfaceC3048a.mo12203Q(c71886c) | interfaceC3048a.mo12203Q(c71890g) | interfaceC3048a.mo12203Q(c75074a2) | interfaceC3048a.mo12203Q(interfaceC74589u);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            Object obj = new Function0() { // from class: x72.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C81789y.m259071i(c71888e, c71886c, c71890g, c75074a2, interfaceC74589u);
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O2 = obj;
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C71897n.class), interfaceC4101i1M258235a, str, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        Intrinsics.m123813h(abstractC4086d1M258242e, "null cannot be cast to non-null type com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel");
        C71897n c71897n = (C71897n) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c71897n;
    }

    /* renamed from: i */
    public static final AbstractC4086d1 m259071i(C71888e c71888e, C71886c c71886c, C71890g c71890g, C75074a c75074a, InterfaceC74589u interfaceC74589u) {
        return new C71897n(c71888e, c71886c, c71890g, c75074a, interfaceC74589u);
    }

    /* renamed from: j */
    public static final String m259072j() {
        return UUID.randomUUID().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a0 A[PHI: r3
  0x00a0: PHI (r3v12 g82.d) = (r3v9 g82.d), (r3v13 g82.d) binds: [B:15:0x009e, B:11:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0119  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final x72.C81767f0 m259073k(final ma.AbstractC46506w0<md0.IdentityClientContextInput> r19, final tz2.InterfaceC74589u r20, g82.InterfaceC29132d r21, androidx.compose.runtime.InterfaceC3048a r22, int r23) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x72.C81789y.m259073k(ma.w0, tz2.u, g82.d, androidx.compose.runtime.a, int):x72.f0");
    }

    /* renamed from: l */
    public static final String m259074l() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: m */
    public static final AbstractC4086d1 m259075m(C0083j c0083j, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, InterfaceC74589u interfaceC74589u, C71864i c71864i, InterfaceC29132d interfaceC29132d, C71897n c71897n) {
        return new C81767f0(c0083j, contextInput, (IdentityClientContextInput) abstractC46506w0.m146515a(), interfaceC74589u, c71864i, interfaceC29132d, c71897n);
    }
}

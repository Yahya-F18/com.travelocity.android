package l82;

import a03.InterfaceC0087n;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bw.IdentityAuthenticateByPasswordFormQuery;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9302q0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import f82.C26586a;
import f82.C26594i;
import g82.AbstractC29130b;
import g82.C29131c;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import h82.MigrationIdentifiers;
import io.ably.lib.transport.Defaults;
import j82.C36241a;
import java.util.List;
import java.util.UUID;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l82.C43271t;
import m82.C46412f;
import m82.C46413g;
import md0.ContextInput;
import md0.IdentityAuthenticateByPasswordFormRequestInput;
import md0.IdentityClientContextInput;
import md0.hk1;
import md3.AbstractC52073a;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByPasswordFormResponse;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentityOpenSheetAction;
import p191dw.IdentityVerifyPasswordAuthenticationSuccessResponse;
import p251fw.IdentityOtherOptionsButton;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import r82.C63877f;
import rz2.C66892f0;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ConfirmPassword.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ao\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a=\u0010\"\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b$\u0010%\u001a#\u0010&\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b&\u0010'\u001a=\u0010+\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b+\u0010,\u001a9\u0010/\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100\u001a=\u00102\u001a\u0002012\b\u0010\u0016\u001a\u0004\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/rj1;", "identityClientContextInput", "Lmd0/gj1;", ReqResponseLog.KEY_REQUEST, "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lg82/d;", "smsOTPNavigationActionHandler", "Lnd3/t;", "toolbarIcon", "Lt72/l;", "atoProcessor", "", "s", "(Lmd0/u40;Lmd0/rj1;Lmd0/gj1;Lwz2/a;Luz2/f;Lg82/d;Lnd3/t;Lt72/l;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lbw/i$b;", "stateResponse", "", "emailInput", "Lkotlin/Function0;", "retry", Defaults.ABLY_VERSION_PARAM, "(Lmd0/u40;Lmd0/rj1;Ln0/d3;Lg82/d;Ljava/lang/String;Lnd3/t;Lt72/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ldw/d2;", "Lm82/f;", "viewModel", "Ltz2/v;", "tracking", "x", "(Ldw/d2;Lg82/d;Lm82/f;Lnd3/t;Ltz2/v;Landroidx/compose/runtime/a;II)V", "K", "(Ldw/d2;Landroidx/compose/runtime/a;I)V", "H", "(Ldw/d2;Lg82/d;Landroidx/compose/runtime/a;I)V", "Lcq1/j;", "dialogHelper", "confirmPasswordViewModel", "M", "(Ldw/d2;Lcq1/j;Lm82/f;Lg82/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ltz2/u;", "telemetry", "P", "(Lmd0/u40;Lmd0/rj1;Ldw/d2;Lt72/l;Ltz2/u;Landroidx/compose/runtime/a;I)Lm82/f;", "Lcq1/f;", "Q", "(Ldw/d2;Lcq1/j;Lm82/f;Lg82/d;Ltz2/v;)Lcq1/f;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l82.t */
/* loaded from: classes19.dex */
public final class C43271t {

    /* compiled from: ConfirmPassword.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmPassword.ConfirmPasswordKt$ConfirmPassword$1$1", m123675f = "ConfirmPassword.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l82.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172995d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<IdentityAuthenticateByPasswordFormQuery.Data> f172996e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAuthenticateByPasswordFormQuery f172997f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f172998g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f172999h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<IdentityAuthenticateByPasswordFormQuery.Data> interfaceC0087n, IdentityAuthenticateByPasswordFormQuery identityAuthenticateByPasswordFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172996e = interfaceC0087n;
            this.f172997f = identityAuthenticateByPasswordFormQuery;
            this.f172998g = enumC81214a;
            this.f172999h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f172996e, this.f172997f, this.f172998g, this.f172999h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172995d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f172996e.mo241L2(this.f172997f, this.f172998g, this.f172999h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPassword.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l82.t$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityAuthenticateByPasswordFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f173000d;

        /* renamed from: e */
        public final /* synthetic */ IdentityClientContextInput f173001e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityAuthenticateByPasswordFormQuery.Data>> f173002f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC29132d f173003g;

        /* renamed from: h */
        public final /* synthetic */ IdentityAuthenticateByPasswordFormRequestInput f173004h;

        /* renamed from: i */
        public final /* synthetic */ EnumC54971t f173005i;

        /* renamed from: j */
        public final /* synthetic */ C71867l f173006j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC0087n<IdentityAuthenticateByPasswordFormQuery.Data> f173007k;

        /* renamed from: l */
        public final /* synthetic */ IdentityAuthenticateByPasswordFormQuery f173008l;

        /* renamed from: m */
        public final /* synthetic */ EnumC81214a f173009m;

        /* renamed from: n */
        public final /* synthetic */ EnumC76865f f173010n;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ContextInput contextInput, IdentityClientContextInput identityClientContextInput, InterfaceC53426d3<? extends AbstractC76863d<IdentityAuthenticateByPasswordFormQuery.Data>> interfaceC53426d3, InterfaceC29132d interfaceC29132d, IdentityAuthenticateByPasswordFormRequestInput identityAuthenticateByPasswordFormRequestInput, EnumC54971t enumC54971t, C71867l c71867l, InterfaceC0087n<IdentityAuthenticateByPasswordFormQuery.Data> interfaceC0087n, IdentityAuthenticateByPasswordFormQuery identityAuthenticateByPasswordFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f173000d = contextInput;
            this.f173001e = identityClientContextInput;
            this.f173002f = interfaceC53426d3;
            this.f173003g = interfaceC29132d;
            this.f173004h = identityAuthenticateByPasswordFormRequestInput;
            this.f173005i = enumC54971t;
            this.f173006j = c71867l;
            this.f173007k = interfaceC0087n;
            this.f173008l = identityAuthenticateByPasswordFormQuery;
            this.f173009m = enumC81214a;
            this.f173010n = enumC76865f;
        }

        /* renamed from: h */
        public static final Unit m136553h(InterfaceC0087n interfaceC0087n, IdentityAuthenticateByPasswordFormQuery identityAuthenticateByPasswordFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            interfaceC0087n.mo241L2(identityAuthenticateByPasswordFormQuery, enumC81214a, enumC76865f, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m136554g(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<IdentityAuthenticateByPasswordFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1119160745, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmPassword.ConfirmPassword.<anonymous> (ConfirmPassword.kt:112)");
            }
            ContextInput contextInput = this.f173000d;
            IdentityClientContextInput identityClientContextInput = this.f173001e;
            InterfaceC53426d3<AbstractC76863d<IdentityAuthenticateByPasswordFormQuery.Data>> interfaceC53426d3 = this.f173002f;
            InterfaceC29132d interfaceC29132d = this.f173003g;
            String strM146515a = this.f173004h.m150553b().m146515a();
            EnumC54971t enumC54971t = this.f173005i;
            C71867l c71867l = this.f173006j;
            interfaceC3048a.mo12271u(538667646);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f173007k) | interfaceC3048a.mo12203Q(this.f173008l) | interfaceC3048a.mo12268t(this.f173009m) | interfaceC3048a.mo12268t(this.f173010n);
            final InterfaceC0087n<IdentityAuthenticateByPasswordFormQuery.Data> interfaceC0087n = this.f173007k;
            final IdentityAuthenticateByPasswordFormQuery identityAuthenticateByPasswordFormQuery = this.f173008l;
            final EnumC81214a enumC81214a = this.f173009m;
            final EnumC76865f enumC76865f = this.f173010n;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: l82.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43271t.b.m136553h(interfaceC0087n, identityAuthenticateByPasswordFormQuery, enumC81214a, enumC76865f);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C43271t.m136547v(contextInput, identityClientContextInput, interfaceC53426d3, interfaceC29132d, strM146515a, enumC54971t, c71867l, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityAuthenticateByPasswordFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m136554g(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfirmPassword.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmPassword.ConfirmPasswordKt$ConfirmPasswordState$1$1", m123675f = "ConfirmPassword.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l82.t$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f173011d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f173012e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74589u interfaceC74589u, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f173012e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f173012e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f173011d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C9286i1.m36446f(this.f173012e, "LoginTelemetry.ConfirmPasswordQuery");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPassword.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmPassword.ConfirmPasswordKt$ConfirmPasswordUI$2$1", m123675f = "ConfirmPassword.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l82.t$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f173013d;

        /* renamed from: e */
        public final /* synthetic */ C46412f f173014e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAuthenticateByPasswordFormResponse f173015f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f173016g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C46412f c46412f, IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f173014e = c46412f;
            this.f173015f = identityAuthenticateByPasswordFormResponse;
            this.f173016g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f173014e, this.f173015f, this.f173016g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEventM136501h;
            IdentityAuthenticateByPasswordFormResponse.SignInButton signInButton;
            C23268a.m68194g();
            if (this.f173013d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C46412f c46412f = this.f173014e;
            IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse = this.f173015f;
            c46412f.m146215T3((identityAuthenticateByPasswordFormResponse == null || (signInButton = identityAuthenticateByPasswordFormResponse.getSignInButton()) == null) ? null : signInButton.getLoginPrimaryButton());
            IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse2 = this.f173015f;
            if (identityAuthenticateByPasswordFormResponse2 != null && (loginAnalyticsImpressionEventM136501h = C43251a.m136501h(identityAuthenticateByPasswordFormResponse2)) != null) {
                C9318y0.m36583c(loginAnalyticsImpressionEventM136501h, this.f173016g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPassword.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l82.t$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C46412f f173017d;

        /* renamed from: e */
        public final /* synthetic */ IdentityAuthenticateByPasswordFormResponse f173018e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f173019f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f173020g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29132d f173021h;

        public e(C46412f c46412f, IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, C20475j c20475j, InterfaceC29132d interfaceC29132d) {
            this.f173017d = c46412f;
            this.f173018e = identityAuthenticateByPasswordFormResponse;
            this.f173019f = interfaceC74590v;
            this.f173020g = c20475j;
            this.f173021h = interfaceC29132d;
        }

        /* renamed from: C */
        public static final Unit m136555C(InterfaceC29132d interfaceC29132d, String str) {
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86710a(interfaceC29132d, str, EnumC29133e.f108134f, null, null, null, null, null, 112, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m136562r(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, C20475j c20475j) {
            IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton otherOptionsButton;
            IdentityOtherOptionsButton identityOtherOptionsButton;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM86706a;
            if (identityAuthenticateByPasswordFormResponse != null && (otherOptionsButton = identityAuthenticateByPasswordFormResponse.getOtherOptionsButton()) != null && (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) != null && (loginAnalyticsInteractionEventM86706a = C29131c.m86706a(identityOtherOptionsButton)) != null) {
                C9318y0.m36584d(loginAnalyticsInteractionEventM86706a, interfaceC74590v);
            }
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m136563v(final C46412f c46412f, Context context, final InterfaceC29132d interfaceC29132d, final IdentityButtonsSheet.Button buttonData) {
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M146224y3;
            Intrinsics.checkNotNullParameter(buttonData, "buttonData");
            if (c46412f != null && (interfaceC53449i1M146224y3 = c46412f.m146224y3()) != null) {
                interfaceC53449i1M146224y3.setValue(buttonData);
            }
            if (C26586a.m78902a(buttonData) != null) {
                if (c46412f != null) {
                    c46412f.m146218W3(buttonData.getIdentitySecondaryButton());
                }
                if (c46412f != null) {
                    AbstractC29130b.m86703r3(c46412f, c46412f.m146203A3(), context, new Function1() { // from class: l82.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43271t.e.m136564w(c46412f, buttonData, interfaceC29132d, (List) obj);
                        }
                    }, null, 8, null);
                }
            } else if (C26586a.m78903b(buttonData) != null) {
                if (c46412f != null) {
                    c46412f.m146220Y3(buttonData.getIdentitySecondaryButton());
                }
                if (c46412f != null) {
                    AbstractC29130b.m86703r3(c46412f, c46412f.m146208F3(), context, new Function1() { // from class: l82.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43271t.e.m136566y(c46412f, buttonData, interfaceC29132d, (List) obj);
                        }
                    }, null, 8, null);
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m136564w(C46412f c46412f, IdentityButtonsSheet.Button button, final InterfaceC29132d interfaceC29132d, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c46412f.m146219X3(it);
            C46412f.m146191J3(c46412f, button.getIdentitySecondaryButton().getAction(), null, new Function1() { // from class: l82.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C43271t.e.m136565x(interfaceC29132d, (String) obj);
                }
            }, 2, null);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m136565x(InterfaceC29132d interfaceC29132d, String str) {
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86710a(interfaceC29132d, str, EnumC29133e.f108135g, null, null, null, null, null, 112, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m136566y(C46412f c46412f, IdentityButtonsSheet.Button button, final InterfaceC29132d interfaceC29132d, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c46412f.m146221Z3(it);
            C46412f.m146193M3(c46412f, button.getIdentitySecondaryButton().getAction(), null, new Function1() { // from class: l82.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C43271t.e.m136555C(interfaceC29132d, (String) obj);
                }
            }, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m136567n(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public final void m136567n(InterfaceC3048a interfaceC3048a, int i14) {
            IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton otherOptionsButton;
            IdentityOtherOptionsButton identityOtherOptionsButton;
            IdentityOtherOptionsButton.ClickAction clickAction;
            IdentityOpenSheetAction identityOpenSheetAction;
            IdentityOpenSheetAction.Sheet sheet;
            IdentityButtonsSheet identityButtonsSheet;
            IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton otherOptionsButton2;
            IdentityOtherOptionsButton identityOtherOptionsButton2;
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M146224y3;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1799975872, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmPassword.otherWaysSignInBottomSheetDialog.<anonymous> (ConfirmPassword.kt:440)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C46412f c46412f = this.f173017d;
            String heading = null;
            IdentityButtonsSheet.Button value = (c46412f == null || (interfaceC53449i1M146224y3 = c46412f.m146224y3()) == null) ? null : interfaceC53449i1M146224y3.getValue();
            IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse = this.f173018e;
            List<IdentityButtonsSheet.Button> listM108391a = (identityAuthenticateByPasswordFormResponse == null || (otherOptionsButton2 = identityAuthenticateByPasswordFormResponse.getOtherOptionsButton()) == null || (identityOtherOptionsButton2 = otherOptionsButton2.getIdentityOtherOptionsButton()) == null) ? null : C36241a.m108391a(identityOtherOptionsButton2);
            IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse2 = this.f173018e;
            if (identityAuthenticateByPasswordFormResponse2 != null && (otherOptionsButton = identityAuthenticateByPasswordFormResponse2.getOtherOptionsButton()) != null && (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) != null && (clickAction = identityOtherOptionsButton.getClickAction()) != null && (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) != null && (sheet = identityOpenSheetAction.getSheet()) != null && (identityButtonsSheet = sheet.getIdentityButtonsSheet()) != null) {
                heading = identityButtonsSheet.getHeading();
            }
            if (heading == null) {
                heading = "";
            }
            String str = heading;
            interfaceC3048a.mo12271u(-370570858);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f173018e) | interfaceC3048a.mo12203Q(this.f173019f) | interfaceC3048a.mo12203Q(this.f173020g);
            final IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse3 = this.f173018e;
            final InterfaceC74590v interfaceC74590v = this.f173019f;
            final C20475j c20475j = this.f173020g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: l82.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43271t.e.m136562r(identityAuthenticateByPasswordFormResponse3, interfaceC74590v, c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-370558400);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f173017d) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.f173021h);
            final C46412f c46412f2 = this.f173017d;
            final InterfaceC29132d interfaceC29132d = this.f173021h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: l82.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43271t.e.m136563v(c46412f2, context, interfaceC29132d, (IdentityButtonsSheet.Button) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C26594i.m78917m(value, listM108391a, str, function0, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m136508A(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, C46412f runOnce) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM136500g;
        Intrinsics.checkNotNullParameter(runOnce, "$this$runOnce");
        if (identityAuthenticateByPasswordFormResponse != null && (loginAnalyticsInteractionEventM136500g = C43251a.m136500g(identityAuthenticateByPasswordFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM136500g, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m136509B(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, InterfaceC29132d interfaceC29132d) {
        String strM136498e;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM136499f;
        if (identityAuthenticateByPasswordFormResponse != null && (loginAnalyticsInteractionEventM136499f = C43251a.m136499f(identityAuthenticateByPasswordFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM136499f, interfaceC74590v);
        }
        if (identityAuthenticateByPasswordFormResponse != null && (strM136498e = C43251a.m136498e(identityAuthenticateByPasswordFormResponse)) != null && interfaceC29132d != null) {
            interfaceC29132d.goToWebView(strM136498e);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m136510C(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, final InterfaceC74590v interfaceC74590v, final C46412f c46412f, Context context, final InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM136502i;
        if (identityAuthenticateByPasswordFormResponse != null && (loginAnalyticsInteractionEventM136502i = C43251a.m136502i(identityAuthenticateByPasswordFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM136502i, interfaceC74590v);
        }
        String strM198688b = C63877f.m198688b(identityAuthenticateByPasswordFormResponse != null ? C43251a.m136505l(identityAuthenticateByPasswordFormResponse) : null, c46412f.m146204B3().getValue(), false, 2, null);
        if (strM198688b.length() > 0) {
            c46412f.m146223b4(strM198688b);
        } else {
            c46412f.m146223b4("");
            AbstractC29130b.m86703r3(c46412f, c46412f.m146225z3(), context, new Function1() { // from class: l82.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C43271t.m136511D(c46412f, interfaceC74590v, interfaceC29132d, (List) obj);
                }
            }, null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m136511D(C46412f c46412f, InterfaceC74590v interfaceC74590v, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c46412f.m146216U3(it);
        c46412f.m146210H3(interfaceC74590v, new Function6() { // from class: l82.j
            @Override // kotlin.jvm.functions.Function6
            /* renamed from: p */
            public final Object mo10115p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return C43271t.m136512E(interfaceC29132d, (String) obj, (String) obj2, (String) obj3, (IdentityVerifyPasswordAuthenticationSuccessResponse.Profile) obj4, (IdentityVerifyPasswordAuthenticationSuccessResponse.LoyaltyMembershipInfo) obj5, (MigrationIdentifiers) obj6);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m136512E(InterfaceC29132d interfaceC29132d, String str, String str2, String str3, IdentityVerifyPasswordAuthenticationSuccessResponse.Profile profile, IdentityVerifyPasswordAuthenticationSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo, MigrationIdentifiers migrationIdentifiers) {
        Intrinsics.checkNotNullParameter(migrationIdentifiers, "migrationIdentifiers");
        if (Intrinsics.m123810e(str2, hk1.f192321g.getRawValue())) {
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86710a(interfaceC29132d, str, EnumC29133e.f108132d, null, null, null, null, null, 112, null);
            }
        } else if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86711b(interfaceC29132d, str, str2, str3, profile != null ? profile.getIdentityProfile() : null, loyaltyMembershipInfo != null ? loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo() : null, null, migrationIdentifiers, null, 160, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m136513F(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC29132d interfaceC29132d, C46412f c46412f, EnumC54971t enumC54971t, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m136549x(identityAuthenticateByPasswordFormResponse, interfaceC29132d, c46412f, enumC54971t, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m136514G(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC29132d interfaceC29132d, C46412f c46412f, EnumC54971t enumC54971t, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m136549x(identityAuthenticateByPasswordFormResponse, interfaceC29132d, c46412f, enumC54971t, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m136515H(final IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, final InterfaceC29132d interfaceC29132d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1256637866);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByPasswordFormResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1256637866, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmPassword.EnterSecureCodeButton (ConfirmPassword.kt:359)");
            }
            if ((identityAuthenticateByPasswordFormResponse != null ? identityAuthenticateByPasswordFormResponse.getEmailAuthButton() : null) != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, C43251a.m136507n(identityAuthenticateByPasswordFormResponse), false, false, false, null, 122, null);
                boolean z14 = true;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(877947810);
                if ((i15 & 112) != 32 && ((i15 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                    z14 = false;
                }
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: l82.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43271t.m136516I(interfaceC29132d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7352o, null, interfaceC3048aMo12172C, 0, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l82.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43271t.m136517J(identityAuthenticateByPasswordFormResponse, interfaceC29132d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m136516I(InterfaceC29132d interfaceC29132d) {
        if (interfaceC29132d != null) {
            interfaceC29132d.onBackButtonClicked();
        }
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m136517J(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m136515H(identityAuthenticateByPasswordFormResponse, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m136518K(final IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1460975010);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByPasswordFormResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1460975010, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmPassword.PasswordHeaderItems (ConfirmPassword.kt:346)");
            }
            String heading = identityAuthenticateByPasswordFormResponse != null ? identityAuthenticateByPasswordFormResponse.getHeading() : null;
            C9300p0.m36515j0(heading == null ? "" : heading, null, null, interfaceC3048aMo12172C, 0, 6);
            String emailLabel = identityAuthenticateByPasswordFormResponse != null ? identityAuthenticateByPasswordFormResponse.getEmailLabel() : null;
            C18465v0.m46468a(emailLabel == null ? "" : emailLabel, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l82.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43271t.m136519L(identityAuthenticateByPasswordFormResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m136519L(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m136518K(identityAuthenticateByPasswordFormResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m136520M(final IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, @NotNull final C20475j dialogHelper, final C46412f c46412f, final InterfaceC29132d interfaceC29132d, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1612992615);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByPasswordFormResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogHelper) : interfaceC3048aMo12172C.mo12203Q(dialogHelper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c46412f) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1612992615, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmPassword.ShowOtherOptionsButton (ConfirmPassword.kt:383)");
            }
            if ((identityAuthenticateByPasswordFormResponse != null ? identityAuthenticateByPasswordFormResponse.getOtherOptionsButton() : null) != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, C43251a.m136507n(identityAuthenticateByPasswordFormResponse), false, false, false, null, 122, null);
                boolean z14 = true;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(1151247479);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByPasswordFormResponse) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(dialogHelper))) | interfaceC3048aMo12172C.mo12203Q(c46412f);
                if ((i15 & 7168) != 2048 && ((i15 & 4096) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                    z14 = false;
                }
                boolean z15 = zMo12203Q | z14;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: l82.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43271t.m136521N(identityAuthenticateByPasswordFormResponse, tracking, dialogHelper, c46412f, interfaceC29132d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7352o, null, interfaceC3048aMo12172C, 0, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l82.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43271t.m136522O(identityAuthenticateByPasswordFormResponse, dialogHelper, c46412f, interfaceC29132d, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m136521N(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, C20475j c20475j, C46412f c46412f, InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM136504k;
        if (identityAuthenticateByPasswordFormResponse != null && (loginAnalyticsInteractionEventM136504k = C43251a.m136504k(identityAuthenticateByPasswordFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM136504k, interfaceC74590v);
        }
        C20475j.m59705i(c20475j, m136524Q(identityAuthenticateByPasswordFormResponse, c20475j, c46412f, interfaceC29132d, interfaceC74590v), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m136522O(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, C20475j c20475j, C46412f c46412f, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m136520M(identityAuthenticateByPasswordFormResponse, c20475j, c46412f, interfaceC29132d, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: P */
    public static final C46412f m136523P(@NotNull ContextInput context, @NotNull IdentityClientContextInput identityClientContextInput, IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, @NotNull C71867l atoProcessor, @NotNull InterfaceC74589u telemetry, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        interfaceC3048a.mo12271u(1571195623);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1571195623, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmPassword.getConfirmPasswordViewModel (ConfirmPassword.kt:416)");
        }
        C46413g c46413g = new C46413g(context, identityClientContextInput, identityAuthenticateByPasswordFormResponse, atoProcessor, C66892f0.m209696u(interfaceC3048a, 0), C66892f0.m209696u(interfaceC3048a, 0), telemetry);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C46412f.class), interfaceC4101i1M258235a, null, c46413g, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C46412f c46412f = (C46412f) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c46412f;
    }

    /* renamed from: Q */
    public static final BottomSheetDialogData m136524Q(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, final C20475j c20475j, C46412f c46412f, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v) {
        return new BottomSheetDialogData(new Function0() { // from class: l82.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C43271t.m136525R(c20475j);
            }
        }, C76975c.m241306c(1799975872, true, new e(c46412f, identityAuthenticateByPasswordFormResponse, interfaceC74590v, c20475j, interfaceC29132d)), 0, 4, null);
    }

    /* renamed from: R */
    public static final Unit m136525R(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136544s(@org.jetbrains.annotations.NotNull final md0.ContextInput r27, @org.jetbrains.annotations.NotNull final md0.IdentityClientContextInput r28, @org.jetbrains.annotations.NotNull final md0.IdentityAuthenticateByPasswordFormRequestInput r29, wz2.EnumC81214a r30, uz2.EnumC76865f r31, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r32, nd3.EnumC54971t r33, t72.C71867l r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l82.C43271t.m136544s(md0.u40, md0.rj1, md0.gj1, wz2.a, uz2.f, g82.d, nd3.t, t72.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final String m136545t() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: u */
    public static final Unit m136546u(ContextInput contextInput, IdentityClientContextInput identityClientContextInput, IdentityAuthenticateByPasswordFormRequestInput identityAuthenticateByPasswordFormRequestInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC29132d interfaceC29132d, EnumC54971t enumC54971t, C71867l c71867l, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m136544s(contextInput, identityClientContextInput, identityAuthenticateByPasswordFormRequestInput, enumC81214a, enumC76865f, interfaceC29132d, enumC54971t, c71867l, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011e  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136547v(@org.jetbrains.annotations.NotNull final md0.ContextInput r24, @org.jetbrains.annotations.NotNull final md0.IdentityClientContextInput r25, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<bw.IdentityAuthenticateByPasswordFormQuery.Data>> r26, final g82.InterfaceC29132d r27, java.lang.String r28, nd3.EnumC54971t r29, t72.C71867l r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l82.C43271t.m136547v(md0.u40, md0.rj1, n0.d3, g82.d, java.lang.String, nd3.t, t72.l, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m136548w(ContextInput contextInput, IdentityClientContextInput identityClientContextInput, InterfaceC53426d3 interfaceC53426d3, InterfaceC29132d interfaceC29132d, String str, EnumC54971t enumC54971t, C71867l c71867l, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m136547v(contextInput, identityClientContextInput, interfaceC53426d3, interfaceC29132d, str, enumC54971t, c71867l, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136549x(final p191dw.IdentityAuthenticateByPasswordFormResponse r36, g82.InterfaceC29132d r37, @org.jetbrains.annotations.NotNull final m82.C46412f r38, nd3.EnumC54971t r39, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l82.C43271t.m136549x(dw.d2, g82.d, m82.f, nd3.t, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m136550y(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, InterfaceC74590v interfaceC74590v, InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM136494a;
        if (identityAuthenticateByPasswordFormResponse != null && (loginAnalyticsInteractionEventM136494a = C43251a.m136494a(identityAuthenticateByPasswordFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM136494a, interfaceC74590v);
        }
        if (interfaceC29132d != null) {
            interfaceC29132d.onBackButtonClicked();
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m136551z(C46412f c46412f, final IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, final InterfaceC74590v interfaceC74590v, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C9302q0.m36551d(c46412f, new Function1() { // from class: l82.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C43271t.m136508A(identityAuthenticateByPasswordFormResponse, interfaceC74590v, (C46412f) obj);
            }
        });
        c46412f.m146222a4(it);
        return Unit.f159932a;
    }
}

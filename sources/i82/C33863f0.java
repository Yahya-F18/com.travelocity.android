package i82;

import a03.InterfaceC0087n;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bw.IdentityAuthenticateByOTPFormQuery;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.common.C9280g1;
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
import i82.C33863f0;
import j82.C36241a;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C20488n0;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.ContextInput;
import md0.IdentityAuthenticateByOTPFormRequestInput;
import md0.IdentityClientContextInput;
import md0.ak1;
import md0.hk1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByOTPFormResponse;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentityOpenSheetAction;
import p191dw.IdentityVerifyOTPAuthenticationSuccessResponse;
import p251fw.AlternativeOTPButton;
import p251fw.IdentityLoadVerifyPasswordAction;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentitySecondaryButton;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p307i2.C33519j;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import sb3.EnumC68191p;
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

/* compiled from: ConfirmEmail.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ae\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a{\u0010\u001c\u001a\u00020\u00122\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00152\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001aU\u0010'\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010\u0001\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(\u001a)\u0010)\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b)\u0010*\u001a3\u0010+\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b-\u0010.\u001a)\u0010/\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b/\u00100\u001a)\u00101\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b1\u00102\u001a)\u00103\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b3\u00102\u001a;\u00106\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00105\u001a\u0002042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b6\u00107\u001a5\u0010;\u001a\u00020\u00122\u0006\u00108\u001a\u00020 2\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b;\u0010<\u001a7\u0010A\u001a\u00020 2\u0006\u0010=\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010B\u001a=\u0010D\u001a\u00020C2\u0006\u0010=\u001a\u00020\u001e2\u0006\u00105\u001a\u0002042\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bD\u0010E\u001a;\u0010F\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0001\u001a\u00020&2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/rj1;", "identityClientContextInput", "Lmd0/ej1;", "requestInput", "Lg82/d;", "smsOTPNavigationActionHandler", "", ULScreensKt.SCENARIO, "Lnd3/t;", "toolbarIcon", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lt72/l;", "atoProcessor", "", "H", "(Lmd0/u40;Lmd0/rj1;Lmd0/ej1;Lg82/d;Ljava/lang/String;Lnd3/t;Lwz2/a;Luz2/f;Lt72/l;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lbw/h$b;", "stateResponse", "email", "Lkotlin/Function0;", "retry", "K", "(Ln0/d3;Ljava/lang/String;Ljava/lang/String;Lmd0/u40;Lmd0/rj1;Lg82/d;Lnd3/t;Lt72/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ldw/t1;", "confirmEmailSuccessResponse", "Li82/l1;", "confirmEmailViewModel", "Ltz2/v;", "tracking", "Lcom/eg/shareduicomponents/identity/common/g1;", "smsRetrieverWrapper", "Landroid/content/Context;", "M", "(Ldw/t1;Li82/l1;Lg82/d;Lnd3/t;Ltz2/v;Lcom/eg/shareduicomponents/identity/common/g1;Landroid/content/Context;Landroidx/compose/runtime/a;II)V", "l0", "(Li82/l1;Ldw/t1;Lg82/d;Landroidx/compose/runtime/a;I)V", "X", "(Li82/l1;Ldw/t1;Lg82/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", "e0", "(Ldw/t1;Landroidx/compose/runtime/a;I)V", "a0", "(Ldw/t1;Li82/l1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "j0", "(Li82/l1;Ldw/t1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "R", "Lcq1/j;", "dialogHelper", "g0", "(Li82/l1;Ldw/t1;Lcq1/j;Lg82/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", "viewModel", "Lfw/a;", "alternativeOTPButton", "E", "(Li82/l1;Lfw/a;Lg82/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", ReqResponseLog.KEY_RESPONSE, "contextInput", "Ltz2/u;", "telemetry", "o0", "(Ldw/t1;Lmd0/u40;Lmd0/rj1;Lt72/l;Ltz2/u;Landroidx/compose/runtime/a;I)Li82/l1;", "Lcq1/f;", "u0", "(Ldw/t1;Lcq1/j;Li82/l1;Lg82/d;Ltz2/v;)Lcq1/f;", "p0", "(Ltz2/v;Ldw/t1;Li82/l1;Landroid/content/Context;Lg82/d;)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i82.f0 */
/* loaded from: classes19.dex */
public final class C33863f0 {

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ConfirmEmailKt$ConfirmEmail$1$1", m123675f = "ConfirmEmail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i82.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128220d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<IdentityAuthenticateByOTPFormQuery.Data> f128221e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAuthenticateByOTPFormQuery f128222f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f128223g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f128224h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<IdentityAuthenticateByOTPFormQuery.Data> interfaceC0087n, IdentityAuthenticateByOTPFormQuery identityAuthenticateByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f128221e = interfaceC0087n;
            this.f128222f = identityAuthenticateByOTPFormQuery;
            this.f128223g = enumC81214a;
            this.f128224h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f128221e, this.f128222f, this.f128223g, this.f128224h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f128220d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f128221e.mo241L2(this.f128222f, this.f128223g, this.f128224h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i82.f0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityAuthenticateByOTPFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityAuthenticateByOTPFormQuery.Data>> f128225d;

        /* renamed from: e */
        public final /* synthetic */ String f128226e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAuthenticateByOTPFormRequestInput f128227f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f128228g;

        /* renamed from: h */
        public final /* synthetic */ IdentityClientContextInput f128229h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC29132d f128230i;

        /* renamed from: j */
        public final /* synthetic */ EnumC54971t f128231j;

        /* renamed from: k */
        public final /* synthetic */ C71867l f128232k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC0087n<IdentityAuthenticateByOTPFormQuery.Data> f128233l;

        /* renamed from: m */
        public final /* synthetic */ IdentityAuthenticateByOTPFormQuery f128234m;

        /* renamed from: n */
        public final /* synthetic */ EnumC81214a f128235n;

        /* renamed from: o */
        public final /* synthetic */ EnumC76865f f128236o;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<IdentityAuthenticateByOTPFormQuery.Data>> interfaceC53426d3, String str, IdentityAuthenticateByOTPFormRequestInput identityAuthenticateByOTPFormRequestInput, ContextInput contextInput, IdentityClientContextInput identityClientContextInput, InterfaceC29132d interfaceC29132d, EnumC54971t enumC54971t, C71867l c71867l, InterfaceC0087n<IdentityAuthenticateByOTPFormQuery.Data> interfaceC0087n, IdentityAuthenticateByOTPFormQuery identityAuthenticateByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f128225d = interfaceC53426d3;
            this.f128226e = str;
            this.f128227f = identityAuthenticateByOTPFormRequestInput;
            this.f128228g = contextInput;
            this.f128229h = identityClientContextInput;
            this.f128230i = interfaceC29132d;
            this.f128231j = enumC54971t;
            this.f128232k = c71867l;
            this.f128233l = interfaceC0087n;
            this.f128234m = identityAuthenticateByOTPFormQuery;
            this.f128235n = enumC81214a;
            this.f128236o = enumC76865f;
        }

        /* renamed from: h */
        public static final Unit m100682h(InterfaceC0087n interfaceC0087n, IdentityAuthenticateByOTPFormQuery identityAuthenticateByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            interfaceC0087n.mo241L2(identityAuthenticateByOTPFormQuery, enumC81214a, enumC76865f, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m100683g(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<IdentityAuthenticateByOTPFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-910699075, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ConfirmEmail.<anonymous> (ConfirmEmail.kt:115)");
            }
            InterfaceC53426d3<AbstractC76863d<IdentityAuthenticateByOTPFormQuery.Data>> interfaceC53426d3 = this.f128225d;
            String str = this.f128226e;
            String strM146515a = this.f128227f.m149440b().m146515a();
            ContextInput contextInput = this.f128228g;
            IdentityClientContextInput identityClientContextInput = this.f128229h;
            InterfaceC29132d interfaceC29132d = this.f128230i;
            EnumC54971t enumC54971t = this.f128231j;
            C71867l c71867l = this.f128232k;
            interfaceC3048a.mo12271u(-1953406973);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f128233l) | interfaceC3048a.mo12203Q(this.f128234m) | interfaceC3048a.mo12268t(this.f128235n) | interfaceC3048a.mo12268t(this.f128236o);
            final InterfaceC0087n<IdentityAuthenticateByOTPFormQuery.Data> interfaceC0087n = this.f128233l;
            final IdentityAuthenticateByOTPFormQuery identityAuthenticateByOTPFormQuery = this.f128234m;
            final EnumC81214a enumC81214a = this.f128235n;
            final EnumC76865f enumC76865f = this.f128236o;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i82.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33863f0.b.m100682h(interfaceC0087n, identityAuthenticateByOTPFormQuery, enumC81214a, enumC76865f);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C33863f0.m100617K(interfaceC53426d3, str, strM146515a, contextInput, identityClientContextInput, interfaceC29132d, enumC54971t, c71867l, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityAuthenticateByOTPFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m100683g(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ConfirmEmailKt$ConfirmEmailState$2$1", m123675f = "ConfirmEmail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i82.f0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128237d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f128238e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74589u interfaceC74589u, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f128238e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f128238e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f128237d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C9286i1.m36446f(this.f128238e, "LoginTelemetry.VerifyEmailSmsOtpQuery");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ConfirmEmailKt$ConfirmEmailUI$3$2$1", m123675f = "ConfirmEmail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i82.f0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128239d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f128240e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAuthenticateByOTPFormResponse f128241f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f128240e = interfaceC74590v;
            this.f128241f = identityAuthenticateByOTPFormResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f128240e, this.f128241f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEventM100600i;
            C23268a.m68194g();
            if (this.f128239d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f128240e != null && (loginAnalyticsImpressionEventM100600i = C33847a.m100600i(this.f128241f)) != null) {
                C9318y0.m36583c(loginAnalyticsImpressionEventM100600i, this.f128240e);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ConfirmEmailKt$ShowButtonOrLoading$1$1", m123675f = "ConfirmEmail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i82.f0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128242d;

        /* renamed from: e */
        public final /* synthetic */ C33882l1 f128243e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAuthenticateByOTPFormResponse f128244f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f128243e = c33882l1;
            this.f128244f = identityAuthenticateByOTPFormResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f128243e, this.f128244f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f128242d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f128243e.m100793o5(this.f128244f.getContinueButton());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ConfirmEmailKt$ShowResendButton$1$1", m123675f = "ConfirmEmail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i82.f0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128245d;

        /* renamed from: e */
        public final /* synthetic */ C33882l1 f128246e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C33882l1 c33882l1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f128246e = c33882l1;
        }

        /* renamed from: w */
        public static final Unit m100686w(C33882l1 c33882l1, int i14) {
            c33882l1.m100779g5(i14);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m100687x(C33882l1 c33882l1) {
            c33882l1.m100771c5();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f128246e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f128245d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final C33882l1 c33882l1 = this.f128246e;
            Function1 function1 = new Function1() { // from class: i82.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C33863f0.f.m100686w(c33882l1, ((Integer) obj2).intValue());
                }
            };
            final C33882l1 c33882l12 = this.f128246e;
            C33882l1.m100738t5(c33882l1, 0, function1, new Function0() { // from class: i82.i0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C33863f0.f.m100687x(c33882l12);
                }
            }, 1, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmEmail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i82.f0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33882l1 f128247d;

        /* renamed from: e */
        public final /* synthetic */ IdentityAuthenticateByOTPFormResponse f128248e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f128249f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f128250g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29132d f128251h;

        public g(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, InterfaceC74590v interfaceC74590v, C20475j c20475j, InterfaceC29132d interfaceC29132d) {
            this.f128247d = c33882l1;
            this.f128248e = identityAuthenticateByOTPFormResponse;
            this.f128249f = interfaceC74590v;
            this.f128250g = c20475j;
            this.f128251h = interfaceC29132d;
        }

        /* renamed from: i */
        public static final Unit m100690i(InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C20475j c20475j) {
            IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton;
            IdentityOtherOptionsButton identityOtherOptionsButton;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM86706a;
            if (interfaceC74590v != null && (otherOptionsButton = identityAuthenticateByOTPFormResponse.getOtherOptionsButton()) != null && (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) != null && (loginAnalyticsInteractionEventM86706a = C29131c.m86706a(identityOtherOptionsButton)) != null) {
                C9318y0.m36584d(loginAnalyticsInteractionEventM86706a, interfaceC74590v);
            }
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m100691k(C33882l1 c33882l1, Context context, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, IdentityButtonsSheet.Button button) {
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M100766a4;
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M100766a42;
            Intrinsics.checkNotNullParameter(button, "button");
            if (c33882l1 != null && (interfaceC53449i1M100766a42 = c33882l1.m100766a4()) != null) {
                interfaceC53449i1M100766a42.setValue(button);
            }
            IdentitySecondaryButton.Action action = button.getIdentitySecondaryButton().getAction();
            if (action.getIdentitySendEmailOTPAction() != null) {
                if (c33882l1 != null) {
                    c33882l1.m100800t4(context, action.getIdentitySendEmailOTPAction(), interfaceC29132d, interfaceC74590v);
                }
            } else if (C26586a.m78904c(button) != null) {
                if (c33882l1 != null && (interfaceC53449i1M100766a4 = c33882l1.m100766a4()) != null) {
                    interfaceC53449i1M100766a4.setValue(null);
                }
                if (interfaceC29132d != null) {
                    IdentityLoadVerifyPasswordAction identityLoadVerifyPasswordActionM78904c = C26586a.m78904c(button);
                    InterfaceC29132d.a.m86710a(interfaceC29132d, identityLoadVerifyPasswordActionM78904c != null ? identityLoadVerifyPasswordActionM78904c.getLoadVerifyPasswordContext() : null, EnumC29133e.f108137i, null, null, null, null, null, 112, null);
                }
            } else if (action.getIdentitySendSMSOTPAction() != null && c33882l1 != null) {
                c33882l1.m100803w4(context, action.getIdentitySendSMSOTPAction(), interfaceC29132d, interfaceC74590v);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m100692h(InterfaceC3048a interfaceC3048a, int i14) {
            IdentityOtherOptionsButton identityOtherOptionsButton;
            IdentityOtherOptionsButton.ClickAction clickAction;
            IdentityOpenSheetAction identityOpenSheetAction;
            IdentityOpenSheetAction.Sheet sheet;
            IdentityButtonsSheet identityButtonsSheet;
            IdentityOtherOptionsButton identityOtherOptionsButton2;
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M100766a4;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1893438449, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.otherWaysSignInBottomSheetDialog.<anonymous> (ConfirmEmail.kt:624)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C33882l1 c33882l1 = this.f128247d;
            String heading = null;
            IdentityButtonsSheet.Button value = (c33882l1 == null || (interfaceC53449i1M100766a4 = c33882l1.m100766a4()) == null) ? null : interfaceC53449i1M100766a4.getValue();
            IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton = this.f128248e.getOtherOptionsButton();
            List<IdentityButtonsSheet.Button> listM108391a = (otherOptionsButton == null || (identityOtherOptionsButton2 = otherOptionsButton.getIdentityOtherOptionsButton()) == null) ? null : C36241a.m108391a(identityOtherOptionsButton2);
            IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton2 = this.f128248e.getOtherOptionsButton();
            if (otherOptionsButton2 != null && (identityOtherOptionsButton = otherOptionsButton2.getIdentityOtherOptionsButton()) != null && (clickAction = identityOtherOptionsButton.getClickAction()) != null && (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) != null && (sheet = identityOpenSheetAction.getSheet()) != null && (identityButtonsSheet = sheet.getIdentityButtonsSheet()) != null) {
                heading = identityButtonsSheet.getHeading();
            }
            if (heading == null) {
                heading = "";
            }
            String str = heading;
            interfaceC3048a.mo12271u(1677046573);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f128249f) | interfaceC3048a.mo12203Q(this.f128248e) | interfaceC3048a.mo12203Q(this.f128250g);
            final InterfaceC74590v interfaceC74590v = this.f128249f;
            final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse = this.f128248e;
            final C20475j c20475j = this.f128250g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i82.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33863f0.g.m100690i(interfaceC74590v, identityAuthenticateByOTPFormResponse, c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1677060708);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f128247d) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.f128251h) | interfaceC3048a.mo12203Q(this.f128249f);
            final C33882l1 c33882l12 = this.f128247d;
            final InterfaceC29132d interfaceC29132d = this.f128251h;
            final InterfaceC74590v interfaceC74590v2 = this.f128249f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: i82.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33863f0.g.m100691k(c33882l12, context, interfaceC29132d, interfaceC74590v2, (IdentityButtonsSheet.Button) obj);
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m100692h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: E */
    public static final void m100611E(@NotNull final C33882l1 viewModel, final AlternativeOTPButton alternativeOTPButton, final InterfaceC29132d interfaceC29132d, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1616787563);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(alternativeOTPButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1616787563, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.AlternativeOTPButton (ConfirmEmail.kt:555)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (alternativeOTPButton != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, alternativeOTPButton.getButton().getLoginUITertiaryButton().getPrimary(), false, ((Boolean) C77246a.m242495c(viewModel.m100765Z3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue(), false, null, 106, null);
                boolean z14 = true;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(747646798);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(alternativeOTPButton) | interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(context);
                if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                    z14 = false;
                }
                boolean zMo12203Q2 = zMo12203Q | z14 | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: i82.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33863f0.m100612F(alternativeOTPButton, viewModel, context, interfaceC29132d, interfaceC74590v);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100613G(viewModel, alternativeOTPButton, interfaceC29132d, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m100612F(AlternativeOTPButton alternativeOTPButton, C33882l1 c33882l1, Context context, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v) {
        AlternativeOTPButton.Action action = alternativeOTPButton.getAction();
        if (action.getIdentitySendEmailOTPAction() != null) {
            c33882l1.m100800t4(context, action.getIdentitySendEmailOTPAction(), interfaceC29132d, interfaceC74590v);
        } else if (action.getIdentitySendSMSOTPAction() != null) {
            c33882l1.m100803w4(context, action.getIdentitySendSMSOTPAction(), interfaceC29132d, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m100613G(C33882l1 c33882l1, AlternativeOTPButton alternativeOTPButton, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100611E(c33882l1, alternativeOTPButton, interfaceC29132d, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100614H(@org.jetbrains.annotations.NotNull final md0.ContextInput r28, @org.jetbrains.annotations.NotNull final md0.IdentityClientContextInput r29, @org.jetbrains.annotations.NotNull final md0.IdentityAuthenticateByOTPFormRequestInput r30, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r31, java.lang.String r32, nd3.EnumC54971t r33, wz2.EnumC81214a r34, uz2.EnumC76865f r35, t72.C71867l r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i82.C33863f0.m100614H(md0.u40, md0.rj1, md0.ej1, g82.d, java.lang.String, nd3.t, wz2.a, uz2.f, t72.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final String m100615I() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: J */
    public static final Unit m100616J(ContextInput contextInput, IdentityClientContextInput identityClientContextInput, IdentityAuthenticateByOTPFormRequestInput identityAuthenticateByOTPFormRequestInput, InterfaceC29132d interfaceC29132d, String str, EnumC54971t enumC54971t, EnumC81214a enumC81214a, EnumC76865f enumC76865f, C71867l c71867l, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m100614H(contextInput, identityClientContextInput, identityAuthenticateByOTPFormRequestInput, interfaceC29132d, str, enumC54971t, enumC81214a, enumC76865f, c71867l, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100617K(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<bw.IdentityAuthenticateByOTPFormQuery.Data>> r26, java.lang.String r27, java.lang.String r28, @org.jetbrains.annotations.NotNull final md0.ContextInput r29, @org.jetbrains.annotations.NotNull final md0.IdentityClientContextInput r30, g82.InterfaceC29132d r31, nd3.EnumC54971t r32, t72.C71867l r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i82.C33863f0.m100617K(n0.d3, java.lang.String, java.lang.String, md0.u40, md0.rj1, g82.d, nd3.t, t72.l, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m100618L(InterfaceC53426d3 interfaceC53426d3, String str, String str2, ContextInput contextInput, IdentityClientContextInput identityClientContextInput, InterfaceC29132d interfaceC29132d, EnumC54971t enumC54971t, C71867l c71867l, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m100617K(interfaceC53426d3, str, str2, contextInput, identityClientContextInput, interfaceC29132d, enumC54971t, c71867l, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100619M(@org.jetbrains.annotations.NotNull final p191dw.IdentityAuthenticateByOTPFormResponse r31, @org.jetbrains.annotations.NotNull final i82.C33882l1 r32, g82.InterfaceC29132d r33, nd3.EnumC54971t r34, tz2.InterfaceC74590v r35, com.p063eg.shareduicomponents.identity.common.C9280g1 r36, android.content.Context r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i82.C33863f0.m100619M(dw.t1, i82.l1, g82.d, nd3.t, tz2.v, com.eg.shareduicomponents.identity.common.g1, android.content.Context, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m100620N(IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C33882l1 c33882l1, InterfaceC29132d interfaceC29132d, EnumC54971t enumC54971t, InterfaceC74590v interfaceC74590v, C9280g1 c9280g1, Context context, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m100619M(identityAuthenticateByOTPFormResponse, c33882l1, interfaceC29132d, enumC54971t, interfaceC74590v, c9280g1, context, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m100621O(C33882l1 c33882l1, InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, Context context, InterfaceC29132d interfaceC29132d, String otp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        c33882l1.m100753D4(otp);
        m100664p0(interfaceC74590v, identityAuthenticateByOTPFormResponse, c33882l1, context, interfaceC29132d);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m100622P(InterfaceC74590v interfaceC74590v, InterfaceC29132d interfaceC29132d, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM100604m;
        if (interfaceC74590v != null && (loginAnalyticsInteractionEventM100604m = C33847a.m100604m(identityAuthenticateByOTPFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM100604m, interfaceC74590v);
        }
        if (interfaceC29132d != null) {
            interfaceC29132d.onBackButtonClicked();
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m100623Q(IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C33882l1 c33882l1, InterfaceC29132d interfaceC29132d, EnumC54971t enumC54971t, InterfaceC74590v interfaceC74590v, C9280g1 c9280g1, Context context, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m100619M(identityAuthenticateByOTPFormResponse, c33882l1, interfaceC29132d, enumC54971t, interfaceC74590v, c9280g1, context, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m100624R(@NotNull final C33882l1 confirmEmailViewModel, @NotNull final IdentityAuthenticateByOTPFormResponse confirmEmailSuccessResponse, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(confirmEmailViewModel, "confirmEmailViewModel");
        Intrinsics.checkNotNullParameter(confirmEmailSuccessResponse, "confirmEmailSuccessResponse");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-393338579);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(confirmEmailViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(confirmEmailSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-393338579, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ResendCodeButton (ConfirmEmail.kt:473)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, (String) C77246a.m242495c(confirmEmailViewModel.m100784j4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue(), false, ((Boolean) C77246a.m242495c(confirmEmailViewModel.m100782i4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue(), false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(1306681955);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(confirmEmailSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(confirmEmailViewModel) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i82.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33863f0.m100625S(interfaceC74590v, confirmEmailSuccessResponse, confirmEmailViewModel, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7352o, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100629W(confirmEmailViewModel, confirmEmailSuccessResponse, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.List] */
    /* renamed from: S */
    public static final Unit m100625S(final InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, final C33882l1 c33882l1, Context context) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM100602k;
        if (interfaceC74590v != null && (loginAnalyticsInteractionEventM100602k = C33847a.m100602k(identityAuthenticateByOTPFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM100602k, interfaceC74590v);
        }
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = identityAuthenticateByOTPFormResponse.getResendCodeButton();
        c33882l1.m100781h5(resendCodeButton != null ? resendCodeButton.getIdentityResendCodeButton() : null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = C41063f.m123527n();
        c33882l1.m100762X3(new Function0() { // from class: i82.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33863f0.m100626T(objectRef, c33882l1);
            }
        }, new Function0() { // from class: i82.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33863f0.m100627U(objectRef, c33882l1);
            }
        });
        AbstractC29130b.m86703r3(c33882l1, (List) objectRef.f160328d, context, new Function1() { // from class: i82.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33863f0.m100628V(c33882l1, interfaceC74590v, (List) obj);
            }
        }, null, 8, null);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    /* renamed from: T */
    public static final Unit m100626T(Ref.ObjectRef objectRef, C33882l1 c33882l1) {
        objectRef.f160328d = c33882l1.m100786l4();
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    /* renamed from: U */
    public static final Unit m100627U(Ref.ObjectRef objectRef, C33882l1 c33882l1) {
        objectRef.f160328d = c33882l1.m100785k4();
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m100628V(C33882l1 c33882l1, InterfaceC74590v interfaceC74590v, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33882l1.m100783i5(it);
        c33882l1.m100754E4(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m100629W(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100624R(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m100630X(final C33882l1 c33882l1, final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, final InterfaceC29132d interfaceC29132d, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(766476355);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33882l1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(766476355, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ShowButtonOrLoading (ConfirmEmail.kt:349)");
            }
            if (((Boolean) C77246a.m242495c(c33882l1.m100790n4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-1895205029);
                C20488n0.m59765b(C1998d1.m7352o(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1894985363);
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1185797728);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c33882l1) | interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new e(c33882l1, identityAuthenticateByOTPFormResponse, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
                String strM100592a = C33847a.m100592a(identityAuthenticateByOTPFormResponse);
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(1185810811);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse) | interfaceC3048aMo12172C.mo12203Q(c33882l1) | interfaceC3048aMo12172C.mo12203Q(context) | ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d)));
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: i82.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33863f0.m100631Y(interfaceC74590v, identityAuthenticateByOTPFormResponse, c33882l1, context, interfaceC29132d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O2 = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(primary, (Function0) objMo12199O2, modifierM7573h, null, strM100592a, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100632Z(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC29132d, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m100631Y(InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C33882l1 c33882l1, Context context, InterfaceC29132d interfaceC29132d) {
        m100664p0(interfaceC74590v, identityAuthenticateByOTPFormResponse, c33882l1, context, interfaceC29132d);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m100632Z(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100630X(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC29132d, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m100634a0(final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, final C33882l1 c33882l1, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1140262534);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c33882l1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1140262534, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ShowEmailInputField (ConfirmEmail.kt:403)");
            }
            String strM100593b = C33847a.m100593b(identityAuthenticateByOTPFormResponse);
            EnumC68191p enumC68191p = EnumC68191p.f272823k;
            String value = c33882l1.m100776f4().getValue();
            String strM100594c = C33847a.m100594c(identityAuthenticateByOTPFormResponse);
            boolean zBooleanValue = ((Boolean) C77246a.m242495c(c33882l1.m100794p4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue();
            String value2 = c33882l1.m100772d4().getValue();
            interfaceC3048aMo12172C.mo12271u(1033371288);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c33882l1) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: i82.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33863f0.m100636b0(c33882l1, interfaceC74590v, identityAuthenticateByOTPFormResponse, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75356c.m236281d(strM100593b, null, enumC68191p, value, strM100594c, value2, null, null, null, zBooleanValue, false, false, 0, null, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 384, 0, 130498);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100640d0(identityAuthenticateByOTPFormResponse, c33882l1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m100636b0(C33882l1 c33882l1, final InterfaceC74590v interfaceC74590v, final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33882l1.m100753D4(StringsKt.m130352t1(it).toString());
        C9302q0.m36551d(c33882l1, new Function1() { // from class: i82.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33863f0.m100638c0(interfaceC74590v, identityAuthenticateByOTPFormResponse, (C33882l1) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m100638c0(InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C33882l1 runOnce) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM100597f;
        Intrinsics.checkNotNullParameter(runOnce, "$this$runOnce");
        if (interfaceC74590v != null && (loginAnalyticsInteractionEventM100597f = C33847a.m100597f(identityAuthenticateByOTPFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM100597f, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m100640d0(IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C33882l1 c33882l1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100634a0(identityAuthenticateByOTPFormResponse, c33882l1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m100642e0(final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(559896811);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(559896811, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ShowHeadingDescription (ConfirmEmail.kt:386)");
            }
            String heading = identityAuthenticateByOTPFormResponse.getHeading();
            C9300p0.m36515j0(heading == null ? "" : heading, null, null, interfaceC3048aMo12172C, 0, 6);
            String description = identityAuthenticateByOTPFormResponse.getDescription();
            String str = description == null ? "" : description;
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, cVar, C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 5, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100644f0(identityAuthenticateByOTPFormResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m100644f0(IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100642e0(identityAuthenticateByOTPFormResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m100646g0(@NotNull final C33882l1 confirmEmailViewModel, @NotNull final IdentityAuthenticateByOTPFormResponse confirmEmailSuccessResponse, @NotNull final C20475j dialogHelper, final InterfaceC29132d interfaceC29132d, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(confirmEmailViewModel, "confirmEmailViewModel");
        Intrinsics.checkNotNullParameter(confirmEmailSuccessResponse, "confirmEmailSuccessResponse");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-630709397);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(confirmEmailViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(confirmEmailSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogHelper) : interfaceC3048aMo12172C.mo12203Q(dialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-630709397, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ShowOtherWaysToSignIn (ConfirmEmail.kt:520)");
            }
            if (C33847a.m100598g(confirmEmailSuccessResponse) != null) {
                int i16 = i15;
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, C33847a.m100599h(confirmEmailSuccessResponse), false, ((Boolean) C77246a.m242495c(confirmEmailViewModel.m100778g4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue(), false, null, 106, null);
                boolean z14 = true;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-2143831078);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(confirmEmailSuccessResponse) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(dialogHelper))) | interfaceC3048aMo12172C.mo12203Q(confirmEmailViewModel);
                if ((i16 & 7168) != 2048 && ((i16 & 4096) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                    z14 = false;
                }
                boolean z15 = zMo12203Q | z14;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: i82.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33863f0.m100648h0(interfaceC74590v, confirmEmailSuccessResponse, dialogHelper, confirmEmailViewModel, interfaceC29132d);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100650i0(confirmEmailViewModel, confirmEmailSuccessResponse, dialogHelper, interfaceC29132d, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m100648h0(InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C20475j c20475j, C33882l1 c33882l1, InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM100603l;
        if (interfaceC74590v != null && (loginAnalyticsInteractionEventM100603l = C33847a.m100603l(identityAuthenticateByOTPFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM100603l, interfaceC74590v);
        }
        C20475j.m59705i(c20475j, m100674u0(identityAuthenticateByOTPFormResponse, c20475j, c33882l1, interfaceC29132d, interfaceC74590v), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m100650i0(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C20475j c20475j, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100646g0(c33882l1, identityAuthenticateByOTPFormResponse, c20475j, interfaceC29132d, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m100652j0(final C33882l1 c33882l1, final IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        IdentityResendCodeButton identityResendCodeButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(158870013);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33882l1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(identityAuthenticateByOTPFormResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(158870013, i16, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ShowResendButton (ConfirmEmail.kt:429)");
            }
            IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = identityAuthenticateByOTPFormResponse.getResendCodeButton();
            String description = (resendCodeButton == null || (identityResendCodeButton = resendCodeButton.getIdentityResendCodeButton()) == null) ? null : identityResendCodeButton.getDescription();
            if (description == null || description.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(2038130886);
                m100624R(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC74590v, interfaceC3048aMo12172C, i16 & 1022);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2037053884);
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-1596856330);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c33882l1);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new f(c33882l1, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                if (((Boolean) C77246a.m242495c(c33882l1.m100792o4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue()) {
                    interfaceC3048aMo12172C.mo12271u(2037957038);
                    m100624R(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC74590v, interfaceC3048aMo12172C, i16 & 1022);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(2037508747);
                    C18465v0.m46468a((String) C77246a.m242495c(c33882l1.m100788m4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue(), new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100654k0(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m100654k0(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100652j0(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m100656l0(@NotNull final C33882l1 confirmEmailViewModel, @NotNull final IdentityAuthenticateByOTPFormResponse confirmEmailSuccessResponse, final InterfaceC29132d interfaceC29132d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(confirmEmailViewModel, "confirmEmailViewModel");
        Intrinsics.checkNotNullParameter(confirmEmailSuccessResponse, "confirmEmailSuccessResponse");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(973141237);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(confirmEmailViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(confirmEmailSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(973141237, i16, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.ShowUsePasswordInsteadButton (ConfirmEmail.kt:319)");
            }
            if (C33847a.m100605n(confirmEmailSuccessResponse).length() > 0) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, C33847a.m100605n(confirmEmailSuccessResponse), false, ((Boolean) C77246a.m242495c(confirmEmailViewModel.m100796q4(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue(), false, null, 106, null);
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(1288249765);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(confirmEmailViewModel) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d)));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: i82.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33863f0.m100658m0(interfaceC29132d, confirmEmailViewModel);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i82.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33863f0.m100660n0(confirmEmailViewModel, confirmEmailSuccessResponse, interfaceC29132d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m100658m0(InterfaceC29132d interfaceC29132d, C33882l1 c33882l1) {
        if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86710a(interfaceC29132d, null, EnumC29133e.f108137i, c33882l1.getEmail(), null, null, null, null, 112, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m100660n0(C33882l1 c33882l1, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100656l0(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: o0 */
    public static final C33882l1 m100662o0(@NotNull IdentityAuthenticateByOTPFormResponse response, @NotNull ContextInput contextInput, @NotNull IdentityClientContextInput identityClientContextInput, @NotNull C71867l atoProcessor, @NotNull InterfaceC74589u telemetry, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        interfaceC3048a.mo12271u(1008780089);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1008780089, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmEmail.getConfirmEmailViewModel (ConfirmEmail.kt:599)");
        }
        C33885m1 c33885m1 = new C33885m1(response, C66892f0.m209696u(interfaceC3048a, 0), C66892f0.m209696u(interfaceC3048a, 0), C66892f0.m209696u(interfaceC3048a, 0), contextInput, identityClientContextInput, null, atoProcessor, telemetry, 64, null);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C33882l1.class), interfaceC4101i1M258235a, null, c33885m1, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C33882l1 c33882l1 = (C33882l1) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c33882l1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
    /* renamed from: p0 */
    public static final void m100664p0(final InterfaceC74590v interfaceC74590v, IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, final C33882l1 c33882l1, Context context, final InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM100596e;
        if (interfaceC74590v != null && (loginAnalyticsInteractionEventM100596e = C33847a.m100596e(identityAuthenticateByOTPFormResponse)) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM100596e, interfaceC74590v);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = new ArrayList();
        c33882l1.m100764Y3(new Function0() { // from class: i82.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33863f0.m100666q0(objectRef, c33882l1);
            }
        }, new Function0() { // from class: i82.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33863f0.m100668r0(objectRef, c33882l1);
            }
        });
        AbstractC29130b.m86703r3(c33882l1, (List) objectRef.f160328d, context, new Function1() { // from class: i82.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33863f0.m100670s0(c33882l1, interfaceC74590v, interfaceC29132d, (List) obj);
            }
        }, null, 8, null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    /* renamed from: q0 */
    public static final Unit m100666q0(Ref.ObjectRef objectRef, C33882l1 c33882l1) {
        objectRef.f160328d = c33882l1.m100798s4();
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    /* renamed from: r0 */
    public static final Unit m100668r0(Ref.ObjectRef objectRef, C33882l1 c33882l1) {
        objectRef.f160328d = c33882l1.m100797r4();
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m100670s0(C33882l1 c33882l1, InterfaceC74590v interfaceC74590v, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33882l1.m100795p5(it);
        c33882l1.m100751A4(interfaceC74590v, new Function7() { // from class: i82.q
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return C33863f0.m100672t0(interfaceC29132d, (String) obj, (hk1) obj2, (ak1) obj3, (String) obj4, (IdentityVerifyOTPAuthenticationSuccessResponse.Profile) obj5, (IdentityVerifyOTPAuthenticationSuccessResponse.LoyaltyMembershipInfo) obj6, (MigrationIdentifiers) obj7);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m100672t0(InterfaceC29132d interfaceC29132d, String str, hk1 hk1Var, ak1 ak1Var, String str2, IdentityVerifyOTPAuthenticationSuccessResponse.Profile profile, IdentityVerifyOTPAuthenticationSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo, MigrationIdentifiers migrationIdentifiers) {
        if (hk1Var == hk1.f192321g) {
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86710a(interfaceC29132d, str, EnumC29133e.f108132d, null, null, hk1Var, ak1Var, null, 64, null);
            }
        } else if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86711b(interfaceC29132d, str, hk1Var != null ? hk1Var.getRawValue() : null, str2, profile != null ? profile.getIdentityProfile() : null, loyaltyMembershipInfo != null ? loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo() : null, null, migrationIdentifiers, null, 160, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final BottomSheetDialogData m100674u0(IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, final C20475j c20475j, C33882l1 c33882l1, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v) {
        return new BottomSheetDialogData(new Function0() { // from class: i82.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33863f0.m100676v0(c20475j);
            }
        }, C76975c.m241306c(1893438449, true, new g(c33882l1, identityAuthenticateByOTPFormResponse, interfaceC74590v, c20475j, interfaceC29132d)), 0, 4, null);
    }

    /* renamed from: v0 */
    public static final Unit m100676v0(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }
}

package j82;

import a03.C0083j;
import a03.InterfaceC0087n;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bw.IdentityUserAuthenticatorsListQuery;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.C9257R;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9316x0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import f82.C26586a;
import f82.C26594i;
import g82.AbstractC29130b;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import j82.C36259s;
import java.util.List;
import java.util.UUID;
import k82.C38876b;
import ke.UiBanner;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C20488n0;
import kotlin.C20498q1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53854e;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md3.AbstractC52073a;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentityOpenSheetAction;
import p191dw.IdentitySendEmailOTPAction;
import p191dw.IdentityUserAuthenticatorsListSuccessResponse;
import p251fw.IdentityLoadVerifyPasswordAction;
import p251fw.IdentityOtherOptionsButton;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66892f0;
import t72.C71867l;
import t72.C71869n;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ConfirmPhoneNumber.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ai\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aI\u0010\u001e\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aG\u0010#\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0003H\u0003¢\u0006\u0004\b%\u0010&\u001aC\u0010)\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010(\u001a\u00020'2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b)\u0010*\u001aK\u0010.\u001a\u00020-2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010,\u001a\u00020+2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010(\u001a\u00020'2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lj82/y;", Navigation.CAR_SEARCH_PARAMS, "Ln0/d3;", "Ldw/w4;", "state", "Lg82/d;", "smsOTPNavigationActionHandler", "Lt72/l;", "atoProcessor", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function0;", "", "retry", "r", "(Lj82/y;Ln0/d3;Lg82/d;Lt72/l;Lwz2/a;Luz2/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "La03/n;", "Lbw/l$b;", "viewModel", "Lbw/l;", "query", "M", "(La03/n;Lbw/l;Lwz2/a;Luz2/f;)V", ReqResponseLog.KEY_RESPONSE, "Ltz2/v;", "tracking", "Ltz2/u;", "telemetry", "B", "(Lt72/l;Ldw/w4;Lkotlin/jvm/functions/Function0;Lg82/d;Ltz2/v;Ltz2/u;Landroidx/compose/runtime/a;I)V", "authListSuccessResponse", "Lk82/b;", "confirmNumberViewModel", "w", "(Ldw/w4;Lkotlin/jvm/functions/Function0;Lg82/d;Lk82/b;Ltz2/v;Ltz2/u;Landroidx/compose/runtime/a;I)V", "D", "(Ldw/w4;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "contextInput", "F", "(Ldw/w4;Lk82/b;Lmd0/u40;Lg82/d;Ltz2/v;Ltz2/u;Landroidx/compose/runtime/a;I)V", "Lcq1/j;", "dialogHelper", "Lcq1/f;", "Q", "(Ldw/w4;Lcq1/j;Lk82/b;Lmd0/u40;Lg82/d;Ltz2/v;Ltz2/u;)Lcq1/f;", "N", "(Lt72/l;Landroidx/compose/runtime/a;I)Lk82/b;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j82.s */
/* loaded from: classes19.dex */
public final class C36259s {

    /* compiled from: ConfirmPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ConfirmPhoneNumberKt$ConfirmPhoneNumber$2$1", m123675f = "ConfirmPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j82.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f139142d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<IdentityUserAuthenticatorsListQuery.Data> f139143e;

        /* renamed from: f */
        public final /* synthetic */ IdentityUserAuthenticatorsListQuery f139144f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f139145g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f139146h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<IdentityUserAuthenticatorsListQuery.Data> interfaceC0087n, IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f139143e = interfaceC0087n;
            this.f139144f = identityUserAuthenticatorsListQuery;
            this.f139145g = enumC81214a;
            this.f139146h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f139143e, this.f139144f, this.f139145g, this.f139146h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f139142d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C36259s.m108418M(this.f139143e, this.f139144f, this.f139145g, this.f139146h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j82.s$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityUserAuthenticatorsListQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityUserAuthenticatorsListQuery.Data>> f139147d;

        /* renamed from: e */
        public final /* synthetic */ C71867l f139148e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0087n<IdentityUserAuthenticatorsListQuery.Data> f139149f;

        /* renamed from: g */
        public final /* synthetic */ IdentityUserAuthenticatorsListQuery f139150g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f139151h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76865f f139152i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC29132d f139153j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74590v f139154k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC74589u f139155l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<IdentityUserAuthenticatorsListQuery.Data>> interfaceC53426d3, C71867l c71867l, InterfaceC0087n<IdentityUserAuthenticatorsListQuery.Data> interfaceC0087n, IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
            this.f139147d = interfaceC53426d3;
            this.f139148e = c71867l;
            this.f139149f = interfaceC0087n;
            this.f139150g = identityUserAuthenticatorsListQuery;
            this.f139151h = enumC81214a;
            this.f139152i = enumC76865f;
            this.f139153j = interfaceC29132d;
            this.f139154k = interfaceC74590v;
            this.f139155l = interfaceC74589u;
        }

        /* renamed from: h */
        public static final Unit m108451h(InterfaceC0087n interfaceC0087n, IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            C36259s.m108418M(interfaceC0087n, identityUserAuthenticatorsListQuery, enumC81214a, enumC76865f);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m108452g(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<IdentityUserAuthenticatorsListQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            IdentityUserAuthenticatorsListQuery.IdentityUserAuthenticatorsList identityUserAuthenticatorsList;
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1938260432, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ConfirmPhoneNumber.<anonymous> (ConfirmPhoneNumber.kt:114)");
            }
            IdentityUserAuthenticatorsListQuery.Data dataMo240752a = this.f139147d.getValue().mo240752a();
            IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse = (dataMo240752a == null || (identityUserAuthenticatorsList = dataMo240752a.getIdentityUserAuthenticatorsList()) == null) ? null : identityUserAuthenticatorsList.getIdentityUserAuthenticatorsListSuccessResponse();
            if (identityUserAuthenticatorsListSuccessResponse != null) {
                C71867l c71867l = this.f139148e;
                final InterfaceC0087n<IdentityUserAuthenticatorsListQuery.Data> interfaceC0087n = this.f139149f;
                final IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery = this.f139150g;
                final EnumC81214a enumC81214a = this.f139151h;
                final EnumC76865f enumC76865f = this.f139152i;
                InterfaceC29132d interfaceC29132d = this.f139153j;
                InterfaceC74590v interfaceC74590v = this.f139154k;
                InterfaceC74589u interfaceC74589u = this.f139155l;
                interfaceC3048a.mo12271u(1653356573);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087n) | interfaceC3048a.mo12203Q(identityUserAuthenticatorsListQuery) | interfaceC3048a.mo12268t(enumC81214a) | interfaceC3048a.mo12268t(enumC76865f);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: j82.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36259s.b.m108451h(interfaceC0087n, identityUserAuthenticatorsListQuery, enumC81214a, enumC76865f);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C36259s.m108407B(c71867l, identityUserAuthenticatorsListSuccessResponse, (Function0) objMo12199O, interfaceC29132d, interfaceC74590v, interfaceC74589u, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityUserAuthenticatorsListQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m108452g(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfirmPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ConfirmPhoneNumberKt$ConfirmPhoneNumber$4$1", m123675f = "ConfirmPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j82.s$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f139156d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f139157e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC74589u interfaceC74589u, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f139157e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f139157e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f139156d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C9286i1.m36446f(this.f139157e, "LoginTelemetry.AuthenticatorListQuery");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ConfirmPhoneNumberKt$ConfirmPhoneNumberSuccess$1$1", m123675f = "ConfirmPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j82.s$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f139158d;

        /* renamed from: e */
        public final /* synthetic */ C38876b f139159e;

        /* renamed from: f */
        public final /* synthetic */ IdentityUserAuthenticatorsListSuccessResponse f139160f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C38876b c38876b, IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f139159e = c38876b;
            this.f139160f = identityUserAuthenticatorsListSuccessResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f139159e, this.f139160f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f139158d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f139159e.m116132E3(this.f139160f, EnumC36266z.f139194d);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ConfirmPhoneNumberKt$ConfirmPhoneNumberSuccess$3$2$2$1", m123675f = "ConfirmPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j82.s$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f139161d;

        /* renamed from: e */
        public final /* synthetic */ IdentityUserAuthenticatorsListSuccessResponse f139162e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f139163f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f139162e = identityUserAuthenticatorsListSuccessResponse;
            this.f139163f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f139162e, this.f139163f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f139161d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEventM108397g = C36241a.m108397g(this.f139162e);
            if (loginAnalyticsImpressionEventM108397g != null) {
                C9318y0.m36583c(loginAnalyticsImpressionEventM108397g, this.f139163f);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j82.s$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C38876b f139164d;

        /* renamed from: e */
        public final /* synthetic */ IdentityUserAuthenticatorsListSuccessResponse f139165e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f139166f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f139167g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f139168h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f139169i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC29132d f139170j;

        public f(C38876b c38876b, IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, C20475j c20475j, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC29132d interfaceC29132d) {
            this.f139164d = c38876b;
            this.f139165e = identityUserAuthenticatorsListSuccessResponse;
            this.f139166f = c20475j;
            this.f139167g = contextInput;
            this.f139168h = interfaceC74590v;
            this.f139169i = interfaceC74589u;
            this.f139170j = interfaceC29132d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final Unit m108457m(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m108458n(final C38876b c38876b, IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, Context context, final InterfaceC29132d interfaceC29132d, final ContextInput contextInput, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, final IdentityButtonsSheet.Button bottomSheetButtonData) {
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M116137v3;
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M116137v32;
            Intrinsics.checkNotNullParameter(bottomSheetButtonData, "bottomSheetButtonData");
            if (c38876b != null && (interfaceC53449i1M116137v32 = c38876b.m116137v3()) != null) {
                interfaceC53449i1M116137v32.setValue(bottomSheetButtonData);
            }
            if (C26586a.m78902a(bottomSheetButtonData) != null) {
                if (c38876b != null) {
                    c38876b.m116132E3(identityUserAuthenticatorsListSuccessResponse, EnumC36266z.f139195e);
                }
                if (c38876b != null) {
                    AbstractC29130b.m86703r3(c38876b, c38876b.m116138w3(), context, new Function1() { // from class: j82.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36259s.f.m108459r(c38876b, contextInput, bottomSheetButtonData, interfaceC74590v, interfaceC74589u, interfaceC29132d, (List) obj);
                        }
                    }, null, 8, null);
                }
            } else if (C26586a.m78904c(bottomSheetButtonData) != null) {
                if (c38876b != null && (interfaceC53449i1M116137v3 = c38876b.m116137v3()) != null) {
                    interfaceC53449i1M116137v3.setValue(null);
                }
                if (interfaceC29132d != null) {
                    IdentityLoadVerifyPasswordAction identityLoadVerifyPasswordActionM78904c = C26586a.m78904c(bottomSheetButtonData);
                    String loadVerifyPasswordContext = identityLoadVerifyPasswordActionM78904c != null ? identityLoadVerifyPasswordActionM78904c.getLoadVerifyPasswordContext() : null;
                    if (loadVerifyPasswordContext == null) {
                        loadVerifyPasswordContext = "";
                    }
                    InterfaceC29132d.a.m86710a(interfaceC29132d, loadVerifyPasswordContext, EnumC29133e.f108137i, null, null, null, null, null, 112, null);
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m108459r(C38876b c38876b, ContextInput contextInput, IdentityButtonsSheet.Button button, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, final InterfaceC29132d interfaceC29132d, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EnumC36266z enumC36266z = EnumC36266z.f139195e;
            c38876b.m116134G3(enumC36266z, it);
            IdentitySendEmailOTPAction identitySendEmailOTPActionM78902a = C26586a.m78902a(button);
            String sendEmailOTPContext = identitySendEmailOTPActionM78902a != null ? identitySendEmailOTPActionM78902a.getSendEmailOTPContext() : null;
            if (sendEmailOTPContext == null) {
                sendEmailOTPContext = "";
            }
            c38876b.m116131C3(contextInput, sendEmailOTPContext, enumC36266z, interfaceC74590v, interfaceC74589u, new Function1() { // from class: j82.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C36259s.f.m108460v(interfaceC29132d, (String) obj);
                }
            });
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m108460v(InterfaceC29132d interfaceC29132d, String context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86710a(interfaceC29132d, context, EnumC29133e.f108135g, null, null, null, null, null, 112, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m108461k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m108461k(InterfaceC3048a interfaceC3048a, int i14) {
            IdentityOtherOptionsButton.ClickAction clickAction;
            IdentityOpenSheetAction identityOpenSheetAction;
            IdentityOpenSheetAction.Sheet sheet;
            IdentityButtonsSheet identityButtonsSheet;
            InterfaceC53449i1<IdentityButtonsSheet.Button> interfaceC53449i1M116137v3;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1205334654, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.otherWaysSignInBottomSheetDialog.<anonymous> (ConfirmPhoneNumber.kt:377)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C38876b c38876b = this.f139164d;
            String heading = null;
            IdentityButtonsSheet.Button value = (c38876b == null || (interfaceC53449i1M116137v3 = c38876b.m116137v3()) == null) ? null : interfaceC53449i1M116137v3.getValue();
            IdentityOtherOptionsButton identityOtherOptionsButtonM108393c = C36241a.m108393c(this.f139165e);
            List<IdentityButtonsSheet.Button> listM108391a = identityOtherOptionsButtonM108393c != null ? C36241a.m108391a(identityOtherOptionsButtonM108393c) : null;
            IdentityOtherOptionsButton identityOtherOptionsButtonM108393c2 = C36241a.m108393c(this.f139165e);
            if (identityOtherOptionsButtonM108393c2 != null && (clickAction = identityOtherOptionsButtonM108393c2.getClickAction()) != null && (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) != null && (sheet = identityOpenSheetAction.getSheet()) != null && (identityButtonsSheet = sheet.getIdentityButtonsSheet()) != null) {
                heading = identityButtonsSheet.getHeading();
            }
            if (heading == null) {
                heading = "";
            }
            String str = heading;
            interfaceC3048a.mo12271u(1595111661);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f139166f);
            final C20475j c20475j = this.f139166f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: j82.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36259s.f.m108457m(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1595115409);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f139164d) | interfaceC3048a.mo12203Q(this.f139165e) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.f139167g) | interfaceC3048a.mo12203Q(this.f139168h) | interfaceC3048a.mo12203Q(this.f139169i) | interfaceC3048a.mo12203Q(this.f139170j);
            final C38876b c38876b2 = this.f139164d;
            final IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse = this.f139165e;
            final InterfaceC29132d interfaceC29132d = this.f139170j;
            final ContextInput contextInput = this.f139167g;
            final InterfaceC74590v interfaceC74590v = this.f139168h;
            final InterfaceC74589u interfaceC74589u = this.f139169i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function1() { // from class: j82.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C36259s.f.m108458n(c38876b2, identityUserAuthenticatorsListSuccessResponse, context, interfaceC29132d, contextInput, interfaceC74590v, interfaceC74589u, (IdentityButtonsSheet.Button) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048a.mo12262r();
            C26594i.m78917m(value, listM108391a, str, function0, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m108406A(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, Function0 function0, InterfaceC29132d interfaceC29132d, C38876b c38876b, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m108446w(identityUserAuthenticatorsListSuccessResponse, function0, interfaceC29132d, c38876b, interfaceC74590v, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m108407B(final C71867l c71867l, final IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, final Function0<Unit> function0, final InterfaceC29132d interfaceC29132d, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Function0<Unit> function02;
        InterfaceC74590v interfaceC74590v2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1634378039);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c71867l) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(identityUserAuthenticatorsListSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1634378039, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.InitConfirmPhoneNumberScreen (ConfirmPhoneNumber.kt:195)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String locale = C66892f0.m209675E(interfaceC3048aMo12172C, 0).getLocale();
            interfaceC3048aMo12172C.mo12271u(1366772913);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = c71867l == null ? C71869n.m224285a(context, C71869n.m224287c(locale), interfaceC74589u) : c71867l;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m108446w(identityUserAuthenticatorsListSuccessResponse, function02, interfaceC29132d, m108419N((C71867l) objMo12199O, interfaceC3048aMo12172C, 0), interfaceC74590v2, interfaceC74589u, interfaceC3048aMo12172C, (i15 & 458752) | ((i15 >> 3) & 1022) | (57344 & i15));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j82.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36259s.m108408C(c71867l, identityUserAuthenticatorsListSuccessResponse, function0, interfaceC29132d, interfaceC74590v, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m108408C(C71867l c71867l, IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, Function0 function0, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m108407B(c71867l, identityUserAuthenticatorsListSuccessResponse, function0, interfaceC29132d, interfaceC74590v, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m108409D(final IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1640830338);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityUserAuthenticatorsListSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1640830338, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ShowHeadingDescription (ConfirmPhoneNumber.kt:302)");
            }
            String heading = identityUserAuthenticatorsListSuccessResponse.getHeading();
            C9300p0.m36515j0(heading == null ? "" : heading, null, null, interfaceC3048aMo12172C, 0, 6);
            String description = identityUserAuthenticatorsListSuccessResponse.getDescription();
            C18465v0.m46468a(description == null ? "" : description, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j82.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36259s.m108410E(identityUserAuthenticatorsListSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m108410E(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m108409D(identityUserAuthenticatorsListSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m108411F(final IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, final C38876b c38876b, final ContextInput contextInput, final InterfaceC29132d interfaceC29132d, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53449i1<EnumC36266z> interfaceC53449i1M116129A3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(73254443);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityUserAuthenticatorsListSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c38876b) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(73254443, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ShowLoadingButton (ConfirmPhoneNumber.kt:319)");
            }
            if (((c38876b == null || (interfaceC53449i1M116129A3 = c38876b.m116129A3()) == null) ? null : interfaceC53449i1M116129A3.getValue()) != null) {
                interfaceC3048aMo12172C.mo12271u(-1548341250);
                C20488n0.m59765b(C1998d1.m7352o(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1548099295);
                final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
                String strM108398h = C36241a.m108398h(identityUserAuthenticatorsListSuccessResponse);
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-49931598);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(identityUserAuthenticatorsListSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(c38876b) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(contextInput) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 7168) == 2048 || ((i15 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d)));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: j82.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36259s.m108412G(identityUserAuthenticatorsListSuccessResponse, interfaceC74590v, c38876b, context, contextInput, interfaceC74589u, interfaceC29132d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM7352o, null, strM108398h, null, false, false, false, null, interfaceC3048a2, 6, 1000);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j82.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36259s.m108415J(identityUserAuthenticatorsListSuccessResponse, c38876b, contextInput, interfaceC29132d, interfaceC74590v, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m108412G(final IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, InterfaceC74590v interfaceC74590v, final C38876b c38876b, Context context, final ContextInput contextInput, final InterfaceC74589u interfaceC74589u, final InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM108399i = C36241a.m108399i(identityUserAuthenticatorsListSuccessResponse);
        if (loginAnalyticsInteractionEventM108399i != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM108399i, interfaceC74590v);
        }
        if (c38876b != null) {
            AbstractC29130b.m86703r3(c38876b, c38876b.m116139x3(), context, new Function1() { // from class: j82.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C36259s.m108413H(c38876b, contextInput, identityUserAuthenticatorsListSuccessResponse, interfaceC74589u, interfaceC29132d, (List) obj);
                }
            }, null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m108413H(C38876b c38876b, ContextInput contextInput, IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, InterfaceC74589u interfaceC74589u, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EnumC36266z enumC36266z = EnumC36266z.f139194d;
        c38876b.m116134G3(enumC36266z, it);
        c38876b.m116131C3(contextInput, C36241a.m108402l(identityUserAuthenticatorsListSuccessResponse), enumC36266z, null, interfaceC74589u, new Function1() { // from class: j82.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C36259s.m108414I(interfaceC29132d, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m108414I(InterfaceC29132d interfaceC29132d, String sendOTPContext) {
        Intrinsics.checkNotNullParameter(sendOTPContext, "sendOTPContext");
        if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86710a(interfaceC29132d, sendOTPContext, EnumC29133e.f108134f, null, null, null, null, null, 112, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m108415J(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, C38876b c38876b, ContextInput contextInput, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m108411F(identityUserAuthenticatorsListSuccessResponse, c38876b, contextInput, interfaceC29132d, interfaceC74590v, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m108418M(InterfaceC0087n<IdentityUserAuthenticatorsListQuery.Data> interfaceC0087n, IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        if (identityUserAuthenticatorsListQuery != null) {
            interfaceC0087n.mo241L2(identityUserAuthenticatorsListQuery, enumC81214a, enumC76865f, true);
        }
    }

    @NotNull
    /* renamed from: N */
    public static final C38876b m108419N(@NotNull final C71867l atoProcessor, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        interfaceC3048a.mo12271u(1952179304);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1952179304, i14, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.getConfirmNumberViewModel (ConfirmPhoneNumber.kt:438)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(1394752832);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function0() { // from class: j82.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C36259s.m108420O();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        final C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(1394759856);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c0083jM209696u) | interfaceC3048a.mo12203Q(atoProcessor);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0() { // from class: j82.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C36259s.m108421P(c0083jM209696u, atoProcessor);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C38876b.class), interfaceC4101i1M258235a, str, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        C38876b c38876b = (C38876b) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c38876b;
    }

    /* renamed from: O */
    public static final String m108420O() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: P */
    public static final AbstractC4086d1 m108421P(C0083j c0083j, C71867l c71867l) {
        return new C38876b(c0083j, c71867l);
    }

    /* renamed from: Q */
    public static final BottomSheetDialogData m108422Q(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, final C20475j c20475j, C38876b c38876b, ContextInput contextInput, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        return new BottomSheetDialogData(new Function0() { // from class: j82.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36259s.m108423R(c20475j);
            }
        }, C76975c.m241306c(1205334654, true, new f(c38876b, identityUserAuthenticatorsListSuccessResponse, c20475j, contextInput, interfaceC74590v, interfaceC74589u, interfaceC29132d)), 0, 4, null);
    }

    /* renamed from: R */
    public static final Unit m108423R(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m108441r(j82.IdentityUserAuthenticatorsListQueryParams r36, kotlin.InterfaceC53426d3<p191dw.IdentityUserAuthenticatorsListSuccessResponse> r37, g82.InterfaceC29132d r38, t72.C71867l r39, wz2.EnumC81214a r40, uz2.EnumC76865f r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.C36259s.m108441r(j82.y, n0.d3, g82.d, t72.l, wz2.a, uz2.f, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m108442s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m108443t(IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams, InterfaceC53426d3 interfaceC53426d3, InterfaceC29132d interfaceC29132d, C71867l c71867l, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108441r(identityUserAuthenticatorsListQueryParams, interfaceC53426d3, interfaceC29132d, c71867l, enumC81214a, enumC76865f, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final String m108444u() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: v */
    public static final Unit m108445v(InterfaceC0087n interfaceC0087n, IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        m108418M(interfaceC0087n, identityUserAuthenticatorsListQuery, enumC81214a, enumC76865f);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m108446w(@NotNull final IdentityUserAuthenticatorsListSuccessResponse authListSuccessResponse, @NotNull final Function0<Unit> retry, final InterfaceC29132d interfaceC29132d, @NotNull final C38876b confirmNumberViewModel, @NotNull final InterfaceC74590v tracking, @NotNull final InterfaceC74589u telemetry, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        boolean z14;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048a4;
        Intrinsics.checkNotNullParameter(authListSuccessResponse, "authListSuccessResponse");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(confirmNumberViewModel, "confirmNumberViewModel");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-431027713);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(authListSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(confirmNumberViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(telemetry) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a4 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-431027713, i15, -1, "com.eg.shareduicomponents.identity.smsotp.confirmNumber.ConfirmPhoneNumberSuccess (ConfirmPhoneNumber.kt:221)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1444940793);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(confirmNumberViewModel) | interfaceC3048aMo12172C.mo12203Q(authListSuccessResponse);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(confirmNumberViewModel, authListSuccessResponse, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            if (confirmNumberViewModel.m116141z3().getValue() != null) {
                interfaceC3048aMo12172C.mo12271u(-1843283084);
                Throwable value = confirmNumberViewModel.m116141z3().getValue();
                if (value != null) {
                    interfaceC3048aMo12172C.mo12271u(-1444931583);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(confirmNumberViewModel) | ((i15 & 112) == 32);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: j82.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36259s.m108447x(retry, confirmNumberViewModel);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C53854e.m168754e(value, (Function0) objMo12199O2, interfaceC29132d, interfaceC3048aMo12172C, i15 & 896);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a3 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1842956437);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.b bVarM12804g = companion.m12804g();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                String strM223057b = C71330i.m223057b(C9257R.string.dismiss, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(2132926125);
                int i16 = i15 & 896;
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(authListSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking) | (i16 == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d)));
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: j82.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36259s.m108448y(authListSuccessResponse, tracking, interfaceC29132d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20498q1.m59790b(null, null, strM223057b, enumC54971t, (Function0) objMo12199O3, interfaceC3048aMo12172C, 3072, 3);
                C18518c c18518c = C18518c.f60317a;
                Modifier modifierM7559C = C2043r1.m7559C(companion2, 0.0f, C9316x0.m36580a(c18518c), 1, null);
                int i17 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM7559C, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48152F5(interfaceC3048aMo12172C, i17), 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                UiBanner value2 = confirmNumberViewModel.m116140y3().getValue();
                interfaceC3048aMo12172C.mo12271u(76707441);
                if (value2 == null) {
                    z14 = false;
                } else {
                    z14 = false;
                    C9300p0.m36543x0(value2, "ConfirmPhoneNumberBanner", interfaceC3048aMo12172C, 48, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(76712490);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(authListSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new e(authListSuccessResponse, tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12271u(76717995);
                final C20475j c20475j = new C20475j();
                c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
                interfaceC3048aMo12172C.mo12262r();
                int i18 = i15 & 14;
                m108409D(authListSuccessResponse, interfaceC3048aMo12172C, i18);
                boolean z15 = z14;
                int i19 = i15;
                m108411F(authListSuccessResponse, confirmNumberViewModel, contextInputM209675E, interfaceC29132d, tracking, telemetry, interfaceC3048aMo12172C, i18 | ((i15 >> 6) & 112) | ((i15 << 3) & 7168) | (57344 & i15) | (458752 & i15));
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, C36241a.m108404n(authListSuccessResponse), false, confirmNumberViewModel.m116129A3().getValue() != EnumC36266z.f139194d ? true : z15, false, null, 106, null);
                Modifier modifierM7352o2 = C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(76748242);
                boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(authListSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(confirmNumberViewModel) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | ((i16 == 256 || ((i19 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) ? true : z15) | interfaceC3048aMo12172C.mo12203Q(telemetry);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    InterfaceC3048a interfaceC3048a5 = interfaceC3048aMo12172C;
                    Object obj = new Function0() { // from class: j82.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36259s.m108449z(authListSuccessResponse, tracking, c20475j, confirmNumberViewModel, contextInputM209675E, interfaceC29132d, telemetry);
                        }
                    };
                    interfaceC3048a5.mo12187I(obj);
                    objMo12199O5 = obj;
                    interfaceC3048a2 = interfaceC3048a5;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O5, modifierM7352o2, null, interfaceC3048a2, 0, 8);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
                interfaceC3048a3 = interfaceC3048a2;
            }
            interfaceC3048a4 = interfaceC3048a3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a4 = interfaceC3048a3;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a4.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j82.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C36259s.m108406A(authListSuccessResponse, retry, interfaceC29132d, confirmNumberViewModel, tracking, telemetry, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m108447x(Function0 function0, C38876b c38876b) {
        function0.invoke();
        c38876b.m116133F3(null);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m108448y(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, InterfaceC74590v interfaceC74590v, InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM108405o = C36241a.m108405o(identityUserAuthenticatorsListSuccessResponse);
        if (loginAnalyticsInteractionEventM108405o != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM108405o, interfaceC74590v);
        }
        if (interfaceC29132d != null) {
            interfaceC29132d.onBackButtonClicked();
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m108449z(IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse, InterfaceC74590v interfaceC74590v, C20475j c20475j, C38876b c38876b, ContextInput contextInput, InterfaceC29132d interfaceC29132d, InterfaceC74589u interfaceC74589u) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM108392b = C36241a.m108392b(identityUserAuthenticatorsListSuccessResponse);
        if (loginAnalyticsInteractionEventM108392b != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM108392b, interfaceC74590v);
        }
        C20475j.m59705i(c20475j, m108422Q(identityUserAuthenticatorsListSuccessResponse, c20475j, c38876b, contextInput, interfaceC29132d, interfaceC74590v, interfaceC74589u), false, false, 6, null);
        return Unit.f159932a;
    }
}

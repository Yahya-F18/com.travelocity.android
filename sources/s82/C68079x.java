package s82;

import a03.C0083j;
import a03.InterfaceC0087n;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2749h3;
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
import bw.IdentityAddIdentifierByOTPFormQuery;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.C9257R;
import com.p063eg.shareduicomponents.identity.common.C9280g1;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9316x0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import java.util.List;
import java.util.UUID;
import ke.UiBanner;
import kotlin.C20488n0;
import kotlin.C20498q1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.C90424k;
import kotlin.C90425m;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import md0.ContextInput;
import md0.IdentityClientContextInput;
import md0.IdentityClientInfoInput;
import md3.AbstractC52073a;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddIdentifierByOTPFormSuccessResponse;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityResendOTPAction;
import p251fw.IdentityVerifyOTPAction;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginEGDSNumberInputField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginUIPrimaryButton;
import p307i2.C33529t;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import re.UiToolbarFragment;
import rz2.C66892f0;
import s82.C68079x;
import sb3.EnumC68191p;
import sb3.EnumC68193r;
import si2.C68779c;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: VerifyOTP.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\u001a[\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a]\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010#\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a/\u0010&\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b&\u0010'\u001aC\u0010,\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b,\u0010-\u001aO\u00105\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\n2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020\n2\u0006\u00104\u001a\u0002032\u0006\u0010)\u001a\u00020(2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b5\u00106\u001a/\u00109\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\r\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0007¢\u0006\u0004\b9\u0010:¨\u0006<²\u0006\u000e\u0010;\u001a\u00020/8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "contextInput", "Lmd0/sj1;", "identityClientInfo", "Lmd0/rj1;", "identityClientContextInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "sendOTPContext", "Lg82/d;", "smsOTPNavigationActionHandler", "Lt72/l;", "atoProcessor", "", "x", "(Lmd0/u40;Lmd0/sj1;Lmd0/rj1;Lwz2/a;Luz2/f;Ljava/lang/String;Lg82/d;Lt72/l;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lbw/d$b;", "state", "Ltz2/u;", "telemetry", "Lkotlin/Function0;", "retry", "B", "(Ln0/d3;Lmd0/u40;Lmd0/sj1;Lg82/d;Lt72/l;Ltz2/u;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ldw/s;", ReqResponseLog.KEY_RESPONSE, "Ls82/d0;", "viewModel", "Ltz2/v;", "tracking", "O", "(Ldw/s;Ls82/d0;Lg82/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", "identityAddIdentifierByOTPFormSuccessResponse", "L", "(Lmd0/u40;Lmd0/sj1;Ldw/s;Lt72/l;Landroidx/compose/runtime/a;I)Ls82/d0;", "Ls82/f;", "verifyOTPActionHandler", "Lcom/eg/shareduicomponents/identity/common/g1;", "smsRetrieverWrapper", "A", "(Ldw/s;Ls82/f;Ls82/d0;Lg82/d;Ltz2/v;Lcom/eg/shareduicomponents/identity/common/g1;Landroidx/compose/runtime/a;II)V", "errorMessage", "", "isContinueButtonEnable", "isResendButtonEnable", "resendButtonText", "Landroidx/compose/material/h3;", "snackBarHostState", "z", "(Ldw/s;Ljava/lang/String;ZZLjava/lang/String;Landroidx/compose/material/h3;Ls82/f;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", "error", "r", "(Ljava/lang/Throwable;Lg82/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "networkUnavailable", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s82.x */
/* loaded from: classes19.dex */
public final class C68079x {

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s82.x$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, InterfaceC29132d.class, "onBackButtonClicked", "onBackButtonClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC29132d) this.receiver).onBackButtonClicked();
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPKt$VerifyOTP$1$1", m123675f = "VerifyOTP.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s82.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272274d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> f272275e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAddIdentifierByOTPFormQuery f272276f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f272277g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f272278h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> interfaceC0087n, IdentityAddIdentifierByOTPFormQuery identityAddIdentifierByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f272275e = interfaceC0087n;
            this.f272276f = identityAddIdentifierByOTPFormQuery;
            this.f272277g = enumC81214a;
            this.f272278h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f272275e, this.f272276f, this.f272277g, this.f272278h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f272274d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f272275e.mo241L2(this.f272276f, this.f272277g, this.f272278h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s82.x$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityAddIdentifierByOTPFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data>> f272279d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f272280e;

        /* renamed from: f */
        public final /* synthetic */ IdentityClientInfoInput f272281f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC29132d f272282g;

        /* renamed from: h */
        public final /* synthetic */ C71867l f272283h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f272284i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> f272285j;

        /* renamed from: k */
        public final /* synthetic */ IdentityAddIdentifierByOTPFormQuery f272286k;

        /* renamed from: l */
        public final /* synthetic */ EnumC81214a f272287l;

        /* renamed from: m */
        public final /* synthetic */ EnumC76865f f272288m;

        /* compiled from: VerifyOTP.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: s82.x$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data>> f272289d;

            /* renamed from: e */
            public final /* synthetic */ ContextInput f272290e;

            /* renamed from: f */
            public final /* synthetic */ IdentityClientInfoInput f272291f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC29132d f272292g;

            /* renamed from: h */
            public final /* synthetic */ C71867l f272293h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74589u f272294i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> f272295j;

            /* renamed from: k */
            public final /* synthetic */ IdentityAddIdentifierByOTPFormQuery f272296k;

            /* renamed from: l */
            public final /* synthetic */ EnumC81214a f272297l;

            /* renamed from: m */
            public final /* synthetic */ EnumC76865f f272298m;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53426d3<? extends AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data>> interfaceC53426d3, ContextInput contextInput, IdentityClientInfoInput identityClientInfoInput, InterfaceC29132d interfaceC29132d, C71867l c71867l, InterfaceC74589u interfaceC74589u, InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> interfaceC0087n, IdentityAddIdentifierByOTPFormQuery identityAddIdentifierByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
                this.f272289d = interfaceC53426d3;
                this.f272290e = contextInput;
                this.f272291f = identityClientInfoInput;
                this.f272292g = interfaceC29132d;
                this.f272293h = c71867l;
                this.f272294i = interfaceC74589u;
                this.f272295j = interfaceC0087n;
                this.f272296k = identityAddIdentifierByOTPFormQuery;
                this.f272297l = enumC81214a;
                this.f272298m = enumC76865f;
            }

            /* renamed from: h */
            public static final Unit m213698h(InterfaceC0087n interfaceC0087n, IdentityAddIdentifierByOTPFormQuery identityAddIdentifierByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
                interfaceC0087n.mo241L2(identityAddIdentifierByOTPFormQuery, enumC81214a, enumC76865f, true);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m213699g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1330435193, i14, -1, "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTP.<anonymous>.<anonymous> (VerifyOTP.kt:124)");
                }
                InterfaceC53426d3<AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data>> interfaceC53426d3 = this.f272289d;
                ContextInput contextInput = this.f272290e;
                IdentityClientInfoInput identityClientInfoInput = this.f272291f;
                InterfaceC29132d interfaceC29132d = this.f272292g;
                C71867l c71867l = this.f272293h;
                InterfaceC74589u interfaceC74589u = this.f272294i;
                interfaceC3048a.mo12271u(1641490420);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f272295j) | interfaceC3048a.mo12203Q(this.f272296k) | interfaceC3048a.mo12268t(this.f272297l) | interfaceC3048a.mo12268t(this.f272298m);
                final InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> interfaceC0087n = this.f272295j;
                final IdentityAddIdentifierByOTPFormQuery identityAddIdentifierByOTPFormQuery = this.f272296k;
                final EnumC81214a enumC81214a = this.f272297l;
                final EnumC76865f enumC76865f = this.f272298m;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: s82.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68079x.c.a.m213698h(interfaceC0087n, identityAddIdentifierByOTPFormQuery, enumC81214a, enumC76865f);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C68079x.m213654B(interfaceC53426d3, contextInput, identityClientInfoInput, interfaceC29132d, c71867l, interfaceC74589u, (Function0) objMo12199O, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m213699g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data>> interfaceC53426d3, ContextInput contextInput, IdentityClientInfoInput identityClientInfoInput, InterfaceC29132d interfaceC29132d, C71867l c71867l, InterfaceC74589u interfaceC74589u, InterfaceC0087n<IdentityAddIdentifierByOTPFormQuery.Data> interfaceC0087n, IdentityAddIdentifierByOTPFormQuery identityAddIdentifierByOTPFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f272279d = interfaceC53426d3;
            this.f272280e = contextInput;
            this.f272281f = identityClientInfoInput;
            this.f272282g = interfaceC29132d;
            this.f272283h = c71867l;
            this.f272284i = interfaceC74589u;
            this.f272285j = interfaceC0087n;
            this.f272286k = identityAddIdentifierByOTPFormQuery;
            this.f272287l = enumC81214a;
            this.f272288m = enumC76865f;
        }

        /* renamed from: a */
        public final void m213696a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(734332999, i14, -1, "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTP.<anonymous> (VerifyOTP.kt:123)");
            }
            C53482q.m167586b(new C53504v1[0], C76975c.m241308e(-1330435193, true, new a(this.f272279d, this.f272280e, this.f272281f, this.f272282g, this.f272283h, this.f272284i, this.f272285j, this.f272286k, this.f272287l, this.f272288m), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityAddIdentifierByOTPFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m213696a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPKt$VerifyOTPScreen$1$1$1", m123675f = "VerifyOTP.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s82.x$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272299d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f272300e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC74589u interfaceC74589u, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f272300e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f272300e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f272299d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C9286i1.m36446f(this.f272300e, "LoginTelemetry.VerifySmsOtpQuery");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPKt$VerifyOTPScreen$4$1", m123675f = "VerifyOTP.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s82.x$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272301d;

        /* renamed from: e */
        public final /* synthetic */ C68059d0 f272302e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C68059d0 c68059d0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f272302e = c68059d0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f272302e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f272301d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68059d0.m213593a4(this.f272302e, 0, null, null, 7, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPKt$VerifyOTPScreen$8$1$1", m123675f = "VerifyOTP.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s82.x$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272303d;

        /* renamed from: e */
        public final /* synthetic */ IdentityAddIdentifierByOTPFormSuccessResponse f272304e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f272305f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f272304e = identityAddIdentifierByOTPFormSuccessResponse;
            this.f272305f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f272304e, this.f272305f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;
            C23268a.m68194g();
            if (this.f272303d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<IdentityAddIdentifierByOTPFormSuccessResponse.Analytic> listM68990a = this.f272304e.m68990a();
            IdentityAddIdentifierByOTPFormSuccessResponse.Analytic analytic = listM68990a != null ? (IdentityAddIdentifierByOTPFormSuccessResponse.Analytic) CollectionsKt.firstOrNull(listM68990a) : null;
            if (analytic != null && (loginAnalyticsImpressionEvent = analytic.getLoginAnalyticsImpressionEvent()) != null) {
                C9318y0.m36583c(loginAnalyticsImpressionEvent, this.f272305f);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPKt$VerifyOTPScreen$8$3$1", m123675f = "VerifyOTP.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s82.x$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272306d;

        /* renamed from: e */
        public final /* synthetic */ C68061f f272307e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAddIdentifierByOTPFormSuccessResponse f272308f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C68061f c68061f, IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f272307e = c68061f;
            this.f272308f = identityAddIdentifierByOTPFormSuccessResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f272307e, this.f272308f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IdentityResendCodeButton identityResendCodeButton;
            IdentityResendCodeButton.Action action;
            IdentityResendOTPAction identityResendOTPAction;
            LoginPrimaryButton loginPrimaryButton;
            LoginPrimaryButton.Action action2;
            IdentityVerifyOTPAction identityVerifyOTPAction;
            C23268a.m68194g();
            if (this.f272306d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68061f c68061f = this.f272307e;
            IdentityAddIdentifierByOTPFormSuccessResponse.ContinueButton continueButton = this.f272308f.getContinueButton();
            List<IdentityResendOTPAction.AccountTakeOverWidget> listM83870a = null;
            c68061f.m213636c((continueButton == null || (loginPrimaryButton = continueButton.getLoginPrimaryButton()) == null || (action2 = loginPrimaryButton.getAction()) == null || (identityVerifyOTPAction = action2.getIdentityVerifyOTPAction()) == null) ? null : identityVerifyOTPAction.m83919a());
            C68061f c68061f2 = this.f272307e;
            IdentityAddIdentifierByOTPFormSuccessResponse.ResendCodeButton resendCodeButton = this.f272308f.getResendCodeButton();
            if (resendCodeButton != null && (identityResendCodeButton = resendCodeButton.getIdentityResendCodeButton()) != null && (action = identityResendCodeButton.getAction()) != null && (identityResendOTPAction = action.getIdentityResendOTPAction()) != null) {
                listM83870a = identityResendOTPAction.m83870a();
            }
            c68061f2.m213637d(listM83870a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VerifyOTP.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s82.x$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        public h(Object obj) {
            super(0, obj, InterfaceC29132d.class, "onBackButtonClicked", "onBackButtonClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC29132d) this.receiver).onBackButtonClicked();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c9  */
    /* JADX WARN: Type inference failed for: r4v30, types: [T, java.lang.Object] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m213653A(@org.jetbrains.annotations.NotNull final p191dw.IdentityAddIdentifierByOTPFormSuccessResponse r21, @org.jetbrains.annotations.NotNull s82.C68061f r22, @org.jetbrains.annotations.NotNull final s82.C68059d0 r23, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r24, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r25, com.p063eg.shareduicomponents.identity.common.C9280g1 r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s82.C68079x.m213653A(dw.s, s82.f, s82.d0, g82.d, tz2.v, com.eg.shareduicomponents.identity.common.g1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m213654B(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<bw.IdentityAddIdentifierByOTPFormQuery.Data>> r19, @org.jetbrains.annotations.NotNull final md0.ContextInput r20, @org.jetbrains.annotations.NotNull final md0.IdentityClientInfoInput r21, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r22, t72.C71867l r23, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s82.C68079x.m213654B(n0.d3, md0.u40, md0.sj1, g82.d, t72.l, tz2.u, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public static final Unit m213655C(C68061f c68061f, Ref.ObjectRef objectRef, String otp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        c68061f.m213642i(otp);
        c68061f.m213647p(otp);
        c68061f.m213645l((Context) objectRef.f160328d);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m213656D(C68059d0 c68059d0, Pair pair, C68061f c68061f) {
        c68059d0.m213611H3().setValue(null);
        if (pair.m122970e() == EnumC68052a.f272141d) {
            c68061f.m213641h();
        } else if (pair.m122970e() == EnumC68052a.f272142e) {
            c68061f.m213643j();
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m213657E(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, C68061f c68061f, C68059d0 c68059d0, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, C9280g1 c9280g1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m213653A(identityAddIdentifierByOTPFormSuccessResponse, c68061f, c68059d0, interfaceC29132d, interfaceC74590v, c9280g1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m213658F(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, InterfaceC74590v interfaceC74590v, C68061f c68061f) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM213587s = C68054b.m213587s(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginAnalyticsInteractionEventM213587s != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM213587s, interfaceC74590v);
        }
        c68061f.m213644k();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m213659G(C68061f c68061f, IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, InterfaceC74590v interfaceC74590v, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c68061f.m213642i(StringsKt.m130352t1(it).toString());
        c68061f.m213647p(StringsKt.m130352t1(it).toString());
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM213574f = C68054b.m213574f(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginAnalyticsInteractionEventM213574f != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM213574f, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m213660H(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, InterfaceC74590v interfaceC74590v, C68061f c68061f, Context context) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM213575g = C68054b.m213575g(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginAnalyticsInteractionEventM213575g != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM213575g, interfaceC74590v);
        }
        c68061f.m213645l(context);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m213661I(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, InterfaceC74590v interfaceC74590v, C68061f c68061f, Context context) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM213580l = C68054b.m213580l(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginAnalyticsInteractionEventM213580l != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM213580l, interfaceC74590v);
        }
        c68061f.m213646n(context);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m213662J(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, String str, boolean z14, boolean z15, String str2, C2749h3 c2749h3, C68061f c68061f, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m213695z(identityAddIdentifierByOTPFormSuccessResponse, str, z14, z15, str2, c2749h3, c68061f, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m213663K(InterfaceC53426d3 interfaceC53426d3, ContextInput contextInput, IdentityClientInfoInput identityClientInfoInput, InterfaceC29132d interfaceC29132d, C71867l c71867l, InterfaceC74589u interfaceC74589u, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m213654B(interfaceC53426d3, contextInput, identityClientInfoInput, interfaceC29132d, c71867l, interfaceC74589u, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final C68059d0 m213664L(final ContextInput contextInput, final IdentityClientInfoInput identityClientInfoInput, final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, final C71867l c71867l, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(402365456);
        if (C3049b.m12463J()) {
            C3049b.m12472S(402365456, i14, -1, "com.eg.shareduicomponents.identity.smsotp.verifyOTP.getViewModel (VerifyOTP.kt:241)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-558055978);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function0() { // from class: s82.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C68079x.m213665M();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        final C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a, 0);
        final C0083j c0083jM209696u2 = C66892f0.m209696u(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-558048803);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(contextInput) | interfaceC3048a.mo12203Q(identityClientInfoInput) | interfaceC3048a.mo12203Q(c0083jM209696u) | interfaceC3048a.mo12203Q(c0083jM209696u2) | interfaceC3048a.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse) | interfaceC3048a.mo12203Q(c71867l);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            Object obj = new Function0() { // from class: s82.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C68079x.m213666N(contextInput, identityClientInfoInput, c0083jM209696u, c0083jM209696u2, identityAddIdentifierByOTPFormSuccessResponse, c71867l);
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
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C68059d0.class), interfaceC4101i1M258235a, str, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        Intrinsics.m123813h(abstractC4086d1M258242e, "null cannot be cast to non-null type com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPViewModel");
        C68059d0 c68059d0 = (C68059d0) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c68059d0;
    }

    /* renamed from: M */
    public static final String m213665M() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: N */
    public static final AbstractC4086d1 m213666N(ContextInput contextInput, IdentityClientInfoInput identityClientInfoInput, C0083j c0083j, C0083j c0083j2, IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, C71867l c71867l) {
        return new C68059d0(contextInput, identityClientInfoInput, c0083j, c0083j2, identityAddIdentifierByOTPFormSuccessResponse, C84060e1.m264495b(), c71867l);
    }

    /* renamed from: O */
    public static final void m213667O(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, C68059d0 c68059d0, final InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse2;
        final C68059d0 c68059d02;
        final InterfaceC29132d interfaceC29132d2;
        final InterfaceC74590v interfaceC74590v2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(123487379);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c68059d0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC74590v2 = interfaceC74590v;
            interfaceC29132d2 = interfaceC29132d;
            c68059d02 = c68059d0;
            identityAddIdentifierByOTPFormSuccessResponse2 = identityAddIdentifierByOTPFormSuccessResponse;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(123487379, i15, -1, "com.eg.shareduicomponents.identity.smsotp.verifyOTP.navigatetoVerifyOtpScreen (VerifyOTP.kt:209)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-942545860);
            int i16 = i15 & 896;
            boolean z14 = true;
            boolean z15 = i16 == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(interfaceC29132d);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function0 function0 = (Function0) ((KFunction) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-942542952);
            if (i16 != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                z14 = false;
            }
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function2() { // from class: s82.p
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C68079x.m213668P(interfaceC29132d, (String) obj, (String) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C68061f c68061f = new C68061f(c68059d0, function0, (Function2) objMo12199O2);
            C9280g1 c9280g1 = new C9280g1(context);
            int i17 = i15 & 14;
            int i18 = i15 << 3;
            m213653A(identityAddIdentifierByOTPFormSuccessResponse, c68061f, c68059d0, interfaceC29132d, interfaceC74590v, c9280g1, interfaceC3048aMo12172C, i17 | (i18 & 896) | (i18 & 7168) | (i18 & 57344), 0);
            identityAddIdentifierByOTPFormSuccessResponse2 = identityAddIdentifierByOTPFormSuccessResponse;
            c68059d02 = c68059d0;
            interfaceC29132d2 = interfaceC29132d;
            interfaceC74590v2 = interfaceC74590v;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s82.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68079x.m213669Q(identityAddIdentifierByOTPFormSuccessResponse2, c68059d02, interfaceC29132d2, interfaceC74590v2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m213668P(InterfaceC29132d interfaceC29132d, String str, String str2) {
        InterfaceC29132d.a.m86711b(interfaceC29132d, str, null, null, null, null, str2, null, EnumC29133e.f108139k, 64, null);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m213669Q(IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, C68059d0 c68059d0, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m213667O(identityAddIdentifierByOTPFormSuccessResponse, c68059d0, interfaceC29132d, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m213687r(final Throwable th4, @NotNull final InterfaceC29132d smsOTPNavigationActionHandler, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(smsOTPNavigationActionHandler, "smsOTPNavigationActionHandler");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(617606584);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(th4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(smsOTPNavigationActionHandler) : interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(617606584, i15, -1, "com.eg.shareduicomponents.identity.smsotp.verifyOTP.ShowErrorPage (VerifyOTP.kt:476)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-930096473);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C68779c(context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-930094135);
            boolean zM214976e = ((C68779c) objMo12199O).m214976e();
            boolean z14 = true;
            if (!zM214976e || (th4 instanceof ApolloNetworkException)) {
                interfaceC3048aMo12172C.mo12271u(-930090925);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                if (m213688s(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(-930081424);
                    boolean z15 = (i15 & 896) == 256;
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: s82.r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C68079x.m213690u(retry, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function0 function0 = (Function0) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-930086788);
                    boolean z16 = (i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler));
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: s82.s
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C68079x.m213691v(smsOTPNavigationActionHandler, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90425m.m168771b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-930075356);
            if ((i15 & 112) != 32 && ((i15 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler))) {
                z14 = false;
            }
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new a(smsOTPNavigationActionHandler);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90424k.m168765e(retry, (Function0) ((KFunction) objMo12199O5), interfaceC3048aMo12172C, (i15 >> 6) & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s82.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68079x.m213692w(th4, smsOTPNavigationActionHandler, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final boolean m213688s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m213689t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final Unit m213690u(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m213689t(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m213691v(InterfaceC29132d interfaceC29132d, InterfaceC53449i1 interfaceC53449i1) {
        m213689t(interfaceC53449i1, false);
        interfaceC29132d.onBackButtonClicked();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m213692w(Throwable th4, InterfaceC29132d interfaceC29132d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m213687r(th4, interfaceC29132d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m213693x(@org.jetbrains.annotations.NotNull final md0.ContextInput r27, @org.jetbrains.annotations.NotNull final md0.IdentityClientInfoInput r28, @org.jetbrains.annotations.NotNull final md0.IdentityClientContextInput r29, wz2.EnumC81214a r30, uz2.EnumC76865f r31, java.lang.String r32, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r33, t72.C71867l r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s82.C68079x.m213693x(md0.u40, md0.sj1, md0.rj1, wz2.a, uz2.f, java.lang.String, g82.d, t72.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m213694y(ContextInput contextInput, IdentityClientInfoInput identityClientInfoInput, IdentityClientContextInput identityClientContextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, String str, InterfaceC29132d interfaceC29132d, C71867l c71867l, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m213693x(contextInput, identityClientInfoInput, identityClientContextInput, enumC81214a, enumC76865f, str, interfaceC29132d, c71867l, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m213695z(@NotNull final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, @NotNull final String errorMessage, final boolean z14, final boolean z15, @NotNull final String resendButtonText, @NotNull final C2749h3 snackBarHostState, @NotNull final C68061f verifyOTPActionHandler, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        int i17;
        Modifier.Companion companion;
        Continuation continuation;
        C18518c c18518c;
        Modifier.Companion companion2;
        int i18;
        int i19;
        float f14;
        final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse2;
        final InterfaceC74590v interfaceC74590v;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC74590v interfaceC74590v2;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "identityAddIdentifierByOTPFormSuccessResponse");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(resendButtonText, "resendButtonText");
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(verifyOTPActionHandler, "verifyOTPActionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1787796533);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorMessage) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(resendButtonText) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(verifyOTPActionHandler) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            identityAddIdentifierByOTPFormSuccessResponse2 = identityAddIdentifierByOTPFormSuccessResponse;
            interfaceC74590v2 = tracking;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1787796533, i15, -1, "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPScreen (VerifyOTP.kt:327)");
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i24 = C18516a.f60311b;
            Modifier modifierM6778d = C1882e.m6778d(companion3, c18516a.m46865F0(interfaceC3048aMo12172C, i24), null, 2, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion4.m12804g();
            C2008g c2008g = C2008g.f10113a;
            int i25 = i15;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(153311195);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new f(identityAddIdentifierByOTPFormSuccessResponse, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            UiToolbarFragment uiToolbarFragmentM213586r = C68054b.m213586r(identityAddIdentifierByOTPFormSuccessResponse);
            interfaceC3048aMo12172C.mo12271u(153324188);
            if (uiToolbarFragmentM213586r == null) {
                continuation = null;
                i16 = i24;
                companion = companion3;
                i17 = i25;
            } else {
                String primary = uiToolbarFragmentM213586r.getPrimary();
                if (primary == null) {
                    primary = "";
                }
                String strM223057b = C71330i.m223057b(C9257R.string.back, interfaceC3048aMo12172C, 0);
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                interfaceC3048aMo12172C.mo12271u(-259181441);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(verifyOTPActionHandler);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: s82.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68079x.m213658F(identityAddIdentifierByOTPFormSuccessResponse, tracking, verifyOTPActionHandler);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                i16 = i24;
                i17 = i25;
                companion = companion3;
                continuation = null;
                C20498q1.m59790b(null, primary, strM223057b, enumC54971t, function0, interfaceC3048aMo12172C, 3072, 1);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(153342764);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(verifyOTPActionHandler) | interfaceC3048aMo12172C.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new g(verifyOTPActionHandler, identityAddIdentifierByOTPFormSuccessResponse, continuation);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            C18518c c18518c2 = C18518c.f60317a;
            Modifier.Companion companion6 = companion;
            Modifier modifierM7559C = C2043r1.m7559C(companion6, 0.0f, C9316x0.m36580a(c18518c2), 1, continuation);
            int i26 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7559C, c18518c2.m48144E5(interfaceC3048aMo12172C, i26), 0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i26), c18518c2.m48152F5(interfaceC3048aMo12172C, i26), 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            UiBanner uiBannerM213651t = verifyOTPActionHandler.m213651t();
            interfaceC3048aMo12172C.mo12271u(-259143422);
            if (uiBannerM213651t != null) {
                C9300p0.m36543x0(uiBannerM213651t, "InputPhoneNumberBanner", interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            String heading = identityAddIdentifierByOTPFormSuccessResponse.getHeading();
            if (heading == null) {
                heading = "";
            }
            C9300p0.m36515j0(heading, null, null, interfaceC3048aMo12172C, 0, 6);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion6, 0.0f, c18518c2.m48517z5(interfaceC3048aMo12172C, i26), 0.0f, 0.0f, 13, null);
            String description = identityAddIdentifierByOTPFormSuccessResponse.getDescription();
            if (description == null) {
                description = "";
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            C18465v0.m46468a(description, new AbstractC52073a.c(null, null, 0, null, 15, null), modifierM7352o2, C33529t.INSTANCE.m99605c(), 0, null, interfaceC3048a3, (AbstractC52073a.c.f208127f << 3) | 3072, 48);
            LoginEGDSNumberInputField loginEGDSNumberInputFieldM213577i = C68054b.m213577i(identityAddIdentifierByOTPFormSuccessResponse);
            String label = loginEGDSNumberInputFieldM213577i != null ? loginEGDSNumberInputFieldM213577i.getLabel() : null;
            if (label == null) {
                label = "";
            }
            EnumC68191p enumC68191p = EnumC68191p.f272823k;
            String strValueOf = String.valueOf(verifyOTPActionHandler.m213638e());
            String placeholder = loginEGDSNumberInputFieldM213577i != null ? loginEGDSNumberInputFieldM213577i.getPlaceholder() : null;
            String str = placeholder != null ? placeholder : "";
            Modifier modifierM7352o3 = C1998d1.m7352o(companion6, 0.0f, c18518c2.m48152F5(interfaceC3048a3, i26), 0.0f, 0.0f, 13, null);
            interfaceC3048a3.mo12271u(-259110109);
            boolean zMo12203Q4 = interfaceC3048a3.mo12203Q(verifyOTPActionHandler) | interfaceC3048a3.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse) | interfaceC3048a3.mo12203Q(tracking);
            Object objMo12199O4 = interfaceC3048a3.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: s82.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68079x.m213659G(verifyOTPActionHandler, identityAddIdentifierByOTPFormSuccessResponse, tracking, (String) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O4);
            }
            interfaceC3048a3.mo12262r();
            C75356c.m236281d(label, modifierM7352o3, enumC68191p, strValueOf, str, errorMessage, null, null, null, true, false, false, 0, null, null, null, null, (Function1) objMo12199O4, interfaceC3048a3, ((i17 << 12) & 458752) | 806879616, 0, 130432);
            final Context context = (Context) interfaceC3048a3.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            if (verifyOTPActionHandler.m213652u()) {
                interfaceC3048a3.mo12271u(-259089937);
                companion2 = companion6;
                i19 = 1;
                f14 = 0.0f;
                Modifier modifierM7573h = C2043r1.m7573h(C1882e.m6778d(companion6, c18516a.m46865F0(interfaceC3048a3, i16), null, 2, null), 0.0f, 1, null);
                c18518c = c18518c2;
                i18 = i26;
                C20488n0.m59765b(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48144E5(interfaceC3048a3, i18), 0.0f, 0.0f, 13, null), interfaceC3048a3, 0, 0);
                interfaceC3048a3.mo12262r();
                identityAddIdentifierByOTPFormSuccessResponse2 = identityAddIdentifierByOTPFormSuccessResponse;
                interfaceC74590v = tracking;
                interfaceC3048a2 = interfaceC3048a3;
            } else {
                c18518c = c18518c2;
                companion2 = companion6;
                i18 = i26;
                i19 = 1;
                f14 = 0.0f;
                interfaceC3048a3.mo12271u(-259081230);
                AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340254h);
                LoginUIPrimaryButton loginUIPrimaryButtonM213569a = C68054b.m213569a(identityAddIdentifierByOTPFormSuccessResponse);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary2, null, loginUIPrimaryButtonM213569a != null ? loginUIPrimaryButtonM213569a.getPrimary() : null, false, z14, false, null, 106, null);
                interfaceC3048a3.mo12271u(-259069920);
                identityAddIdentifierByOTPFormSuccessResponse2 = identityAddIdentifierByOTPFormSuccessResponse;
                interfaceC74590v = tracking;
                boolean zMo12203Q5 = interfaceC3048a3.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse2) | interfaceC3048a3.mo12203Q(interfaceC74590v) | interfaceC3048a3.mo12203Q(verifyOTPActionHandler) | interfaceC3048a3.mo12203Q(context);
                Object objMo12199O5 = interfaceC3048a3.mo12199O();
                if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: s82.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68079x.m213660H(identityAddIdentifierByOTPFormSuccessResponse2, interfaceC74590v, verifyOTPActionHandler, context);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O5);
                }
                interfaceC3048a3.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O5, C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, c18518c.m48128C5(interfaceC3048a3, i18), 0.0f, 0.0f, 13, null), null, interfaceC3048a3, 0, 8);
                interfaceC3048a2 = interfaceC3048a3;
                interfaceC3048a2.mo12262r();
            }
            Modifier modifierM7573h2 = C2043r1.m7573h(companion2, f14, i19, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion4.m12804g(), interfaceC3048a2, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7573h2);
            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
            float fM48128C5 = c18518c.m48128C5(interfaceC3048a2, i18);
            interfaceC74590v2 = interfaceC74590v;
            Modifier.Companion companion7 = companion2;
            Modifier modifierM7352o4 = C1998d1.m7352o(companion7, 0.0f, fM48128C5, 0.0f, 0.0f, 13, null);
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, resendButtonText, false, z15, false, null, 106, null);
            interfaceC3048a2.mo12271u(-151376954);
            boolean zMo12203Q6 = interfaceC3048a2.mo12203Q(identityAddIdentifierByOTPFormSuccessResponse2) | interfaceC3048a2.mo12203Q(interfaceC74590v2) | interfaceC3048a2.mo12203Q(verifyOTPActionHandler) | interfaceC3048a2.mo12203Q(context);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function0() { // from class: s82.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68079x.m213661I(identityAddIdentifierByOTPFormSuccessResponse2, interfaceC74590v2, verifyOTPActionHandler, context);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048aMo12172C = interfaceC3048a2;
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O6, modifierM7352o4, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7571f = C2043r1.m7571f(companion7, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
            C18467w0.m46480b(C2024l.f10204a.mo7508d(companion7, companion4.m12799b()), snackBarHostState, EnumC68193r.f272842d, interfaceC3048aMo12172C, ((i17 >> 12) & 112) | 384, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC74590v interfaceC74590v3 = interfaceC74590v2;
            final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse3 = identityAddIdentifierByOTPFormSuccessResponse2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s82.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68079x.m213662J(identityAddIdentifierByOTPFormSuccessResponse3, errorMessage, z14, z15, resendButtonText, snackBarHostState, verifyOTPActionHandler, interfaceC74590v3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

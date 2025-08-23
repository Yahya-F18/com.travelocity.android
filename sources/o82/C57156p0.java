package o82;

import a03.C0083j;
import a03.InterfaceC0087n;
import a82.C0341c;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5625s0;
import bw.InputPhoneNumberQuery;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.C9257R;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9302q0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import d82.C21369c;
import du3.C23268a;
import g82.AbstractC29130b;
import g82.C29131c;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.C20488n0;
import kotlin.C20498q1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.C90424k;
import kotlin.C90425m;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.IdentityAddPhoneFormRequestInput;
import md0.IdentityClientContextInput;
import md0.IdentityClientInfoInput;
import md0.hk1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import o82.C57156p0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneFormSuccessResponse;
import p191dw.IdentityAddPhoneReAuthenticationResponse;
import p191dw.IdentityAddPhoneSendOTPSubmitSuccessResponse;
import p191dw.IdentitySendOTPAuthenticationSuccessResponse;
import p251fw.DeletePhoneNumberButton;
import p251fw.IdentityDeleteDialogAction;
import p251fw.IdentitySendCodeAction;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginBasicSelect;
import p251fw.LoginNumberInputField;
import p251fw.LoginPhoneNumberField;
import p251fw.LoginTertiaryButton;
import p251fw.LoginUITertiaryButton;
import p607t1.C71330i;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import p82.C59705c;
import r72.C63812a;
import r82.C63877f;
import r82.CustomValidationMessage;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EnumC68191p;
import sb3.Option;
import si2.C68779c;
import t72.C71867l;
import t72.C71869n;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import z72.C86918f;

/* compiled from: InputPhoneNumber.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aW\u0010!\u001a\u00020\u00122\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001a'\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b%\u0010&\u001a-\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0007¢\u0006\u0004\b)\u0010*\u001a#\u0010-\u001a\u00020\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.\u001aQ\u00103\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00102\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0001¢\u0006\u0004\b3\u00104\u001aA\u00105\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00102\u001a\u0002012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b5\u00106\u001a\u001f\u00107\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b7\u00108\u001a=\u00109\u001a\u00020\u00122\u0006\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b9\u0010:\u001aG\u0010;\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b;\u0010<\u001aa\u0010A\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010,\u001a\u00020+2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00002\u0006\u00102\u001a\u0002012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\bA\u0010B\u001a;\u0010C\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u00102\u001a\u0002012\u0006\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\bC\u0010D\u001a)\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020E2\u0006\u0010,\u001a\u00020+2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bG\u0010H\u001a%\u0010K\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0003¢\u0006\u0004\bK\u0010L\u001a+\u0010O\u001a\u00020\u00122\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\bO\u0010P\u001a)\u0010S\u001a\u00020\u00122\u0006\u0010N\u001a\u00020M2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bS\u0010T\u001a7\u0010V\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020UH\u0002¢\u0006\u0004\bV\u0010W\u001a1\u0010X\u001a\u00020\u00122\u0006\u0010N\u001a\u00020M2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010R\u001a\u00020Q2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\bX\u0010Y\u001a\u0017\u0010\\\u001a\u00020\u00122\u0006\u0010[\u001a\u00020ZH\u0003¢\u0006\u0004\b\\\u0010]¨\u0006_²\u0006\u000e\u0010^\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/sj1;", "identityClientInfo", "Lmd0/rj1;", "identityClientContextInput", "Lmd0/gi1;", ReqResponseLog.KEY_REQUEST, "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "disableBackPress", "Lg82/d;", "smsOTPNavigationActionHandler", "Lt72/l;", "atoProcessor", "", "e0", "(Lmd0/u40;Lmd0/sj1;Lmd0/rj1;Lmd0/gi1;Lwz2/a;Luz2/f;ZLg82/d;Lt72/l;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lbw/s$b;", "state", "Lmd0/hk1;", "loginType", "Lp82/c;", "viewModel", "Ltz2/u;", "telemetry", "Lkotlin/Function0;", "retry", "f0", "(Ln0/d3;Lg82/d;Lmd0/hk1;Lp82/c;Ltz2/u;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ldw/n0;", "reAuthenticationResponse", "r0", "(Ldw/n0;Lg82/d;Lp82/c;Landroidx/compose/runtime/a;I)V", "", "error", "z0", "(Ljava/lang/Throwable;Lg82/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "P0", "(Lt72/l;Ltz2/v;Landroidx/compose/runtime/a;II)Lp82/c;", "Ldw/f0;", "fragment", "Landroidx/compose/ui/Modifier;", "modifier", "a0", "(Ldw/f0;Landroidx/compose/ui/Modifier;Lg82/d;Lp82/c;Lmd0/hk1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "l0", "(Ldw/f0;Landroidx/compose/ui/Modifier;Lp82/c;Lg82/d;Lmd0/hk1;Landroidx/compose/runtime/a;II)V", "Q", "(Lp82/c;Lg82/d;Landroidx/compose/runtime/a;I)V", "j0", "(Landroidx/compose/ui/Modifier;Ldw/f0;Lmd0/hk1;Lp82/c;Lg82/d;Landroidx/compose/runtime/a;I)V", "J0", "(Ldw/f0;Landroidx/compose/ui/Modifier;Lp82/c;Lg82/d;Lmd0/hk1;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lfw/s5$b;", ReqResponseLog.KEY_RESPONSE, "identityClientInfoInput", "contextInput", "u0", "(Ldw/f0;Lfw/s5$b;Ltz2/v;Lp82/c;Lg82/d;Lmd0/sj1;Lmd0/u40;Landroidx/compose/ui/Modifier;Lmd0/hk1;Landroidx/compose/runtime/a;II)V", "G0", "(Ldw/f0;Lp82/c;Landroidx/compose/ui/Modifier;Ltz2/v;Lg82/d;Landroidx/compose/runtime/a;I)V", "Lfw/j;", "button", "N", "(Lfw/j;Ltz2/v;Lp82/c;Landroidx/compose/runtime/a;I)V", "showLoading", "showButton", "U0", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lfw/w8;", "data", "n0", "(Lfw/w8;Lp82/c;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "rowScope", "T", "(Lfw/w8;Lp82/c;Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "W0", "(Lmd0/u40;Lg82/d;Ldw/n0;Lp82/c;Landroid/content/Context;)V", "W", "(Lfw/w8;Lp82/c;Landroidx/compose/foundation/layout/o1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lr82/a;", GrowthMobileProviderImpl.MESSAGE, "p0", "(Lr82/a;Landroidx/compose/runtime/a;I)V", "networkUnavailable", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o82.p0 */
/* loaded from: classes19.dex */
public final class C57156p0 {

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumberKt$InputPhoneData$2$1", m123675f = "InputPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o82.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f226513d;

        /* renamed from: e */
        public final /* synthetic */ C59705c f226514e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAddPhoneFormSuccessResponse.Analytic f226515f;

        /* renamed from: g */
        public final /* synthetic */ IdentityAddPhoneFormSuccessResponse f226516g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f226517h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C59705c c59705c, IdentityAddPhoneFormSuccessResponse.Analytic analytic, IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f226514e = c59705c;
            this.f226515f = analytic;
            this.f226516g = identityAddPhoneFormSuccessResponse;
            this.f226517h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f226514e, this.f226515f, this.f226516g, this.f226517h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;
            List<Object> listM186667w3;
            IdentityAddPhoneFormSuccessResponse.SendCodeButton sendCodeButton;
            C23268a.m68194g();
            if (this.f226513d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C59705c c59705c = this.f226514e;
            if (c59705c != null && (listM186667w3 = c59705c.m186667w3()) != null) {
                C59705c c59705c2 = this.f226514e;
                IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse = this.f226516g;
                if (listM186667w3.isEmpty()) {
                    c59705c2.m186661V3((identityAddPhoneFormSuccessResponse == null || (sendCodeButton = identityAddPhoneFormSuccessResponse.getSendCodeButton()) == null) ? null : sendCodeButton.getLoginPrimaryButton());
                }
            }
            IdentityAddPhoneFormSuccessResponse.Analytic analytic = this.f226515f;
            if (analytic != null && (loginAnalyticsImpressionEvent = analytic.getLoginAnalyticsImpressionEvent()) != null) {
                C9318y0.m36583c(loginAnalyticsImpressionEvent, this.f226517h);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o82.p0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59705c f226518d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC29132d f226519e;

        public b(C59705c c59705c, InterfaceC29132d interfaceC29132d) {
            this.f226518d = c59705c;
            this.f226519e = interfaceC29132d;
        }

        /* renamed from: h */
        public static final Unit m178156h(C59705c c59705c, InterfaceC29132d interfaceC29132d) {
            InterfaceC53449i1<Boolean> interfaceC53449i1M186668x3;
            if (c59705c != null && (interfaceC53449i1M186668x3 = c59705c.m186668x3()) != null) {
                interfaceC53449i1M186668x3.setValue(Boolean.TRUE);
            }
            interfaceC29132d.onSkip();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m178157g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2142577266, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneData.<anonymous> (InputPhoneNumber.kt:401)");
            }
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String strM223057b = C71330i.m223057b(C9257R.string.dismiss, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-116222956);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f226518d) | interfaceC3048a.mo12203Q(this.f226519e);
            final C59705c c59705c = this.f226518d;
            final InterfaceC29132d interfaceC29132d = this.f226519e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o82.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57156p0.b.m178156h(c59705c, interfaceC29132d);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20498q1.m59790b(null, null, strM223057b, enumC54971t, (Function0) objMo12199O, interfaceC3048a, 3072, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m178157g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o82.p0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityAddPhoneFormSuccessResponse f226520d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f226521e;

        /* renamed from: f */
        public final /* synthetic */ C59705c f226522f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC29132d f226523g;

        /* renamed from: h */
        public final /* synthetic */ hk1 f226524h;

        public c(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, Modifier modifier, C59705c c59705c, InterfaceC29132d interfaceC29132d, hk1 hk1Var) {
            this.f226520d = identityAddPhoneFormSuccessResponse;
            this.f226521e = modifier;
            this.f226522f = c59705c;
            this.f226523g = interfaceC29132d;
            this.f226524h = hk1Var;
        }

        /* renamed from: a */
        public final void m178158a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1595435189, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneData.<anonymous> (InputPhoneNumber.kt:411)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, it);
            IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse = this.f226520d;
            Modifier modifier = this.f226521e;
            C59705c c59705c = this.f226522f;
            InterfaceC29132d interfaceC29132d = this.f226523g;
            hk1 hk1Var = this.f226524h;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C57156p0.m178126l0(identityAddPhoneFormSuccessResponse, modifier, c59705c, interfaceC29132d, hk1Var, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m178158a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumberKt$InputPhoneNumber$2$1", m123675f = "InputPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o82.p0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f226525d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<InputPhoneNumberQuery.Data> f226526e;

        /* renamed from: f */
        public final /* synthetic */ InputPhoneNumberQuery f226527f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f226528g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f226529h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0087n<InputPhoneNumberQuery.Data> interfaceC0087n, InputPhoneNumberQuery inputPhoneNumberQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f226526e = interfaceC0087n;
            this.f226527f = inputPhoneNumberQuery;
            this.f226528g = enumC81214a;
            this.f226529h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f226526e, this.f226527f, this.f226528g, this.f226529h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f226525d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f226526e.mo241L2(this.f226527f, this.f226528g, this.f226529h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o82.p0$e */
    public static final class e implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends InputPhoneNumberQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityClientInfoInput f226530d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<InputPhoneNumberQuery.Data>> f226531e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC29132d f226532f;

        /* renamed from: g */
        public final /* synthetic */ IdentityAddPhoneFormRequestInput f226533g;

        /* renamed from: h */
        public final /* synthetic */ C71867l f226534h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0087n<InputPhoneNumberQuery.Data> f226535i;

        /* renamed from: j */
        public final /* synthetic */ InputPhoneNumberQuery f226536j;

        /* renamed from: k */
        public final /* synthetic */ EnumC81214a f226537k;

        /* renamed from: l */
        public final /* synthetic */ EnumC76865f f226538l;

        /* compiled from: InputPhoneNumber.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o82.p0$e$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<InputPhoneNumberQuery.Data>> f226539d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC29132d f226540e;

            /* renamed from: f */
            public final /* synthetic */ IdentityAddPhoneFormRequestInput f226541f;

            /* renamed from: g */
            public final /* synthetic */ C71867l f226542g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC0087n<InputPhoneNumberQuery.Data> f226543h;

            /* renamed from: i */
            public final /* synthetic */ InputPhoneNumberQuery f226544i;

            /* renamed from: j */
            public final /* synthetic */ EnumC81214a f226545j;

            /* renamed from: k */
            public final /* synthetic */ EnumC76865f f226546k;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53426d3<? extends AbstractC76863d<InputPhoneNumberQuery.Data>> interfaceC53426d3, InterfaceC29132d interfaceC29132d, IdentityAddPhoneFormRequestInput identityAddPhoneFormRequestInput, C71867l c71867l, InterfaceC0087n<InputPhoneNumberQuery.Data> interfaceC0087n, InputPhoneNumberQuery inputPhoneNumberQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
                this.f226539d = interfaceC53426d3;
                this.f226540e = interfaceC29132d;
                this.f226541f = identityAddPhoneFormRequestInput;
                this.f226542g = c71867l;
                this.f226543h = interfaceC0087n;
                this.f226544i = inputPhoneNumberQuery;
                this.f226545j = enumC81214a;
                this.f226546k = enumC76865f;
            }

            /* renamed from: h */
            public static final Unit m178161h(InterfaceC0087n interfaceC0087n, InputPhoneNumberQuery inputPhoneNumberQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
                interfaceC0087n.mo241L2(inputPhoneNumberQuery, enumC81214a, enumC76865f, true);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m178162g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-64806445, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumber.<anonymous>.<anonymous> (InputPhoneNumber.kt:153)");
                }
                InterfaceC53426d3<AbstractC76863d<InputPhoneNumberQuery.Data>> interfaceC53426d3 = this.f226539d;
                InterfaceC29132d interfaceC29132d = this.f226540e;
                hk1 hk1VarM146515a = this.f226541f.m150535b().m146515a();
                C59705c c59705cM178083P0 = C57156p0.m178083P0(this.f226542g, null, interfaceC3048a, 0, 2);
                InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
                interfaceC3048a.mo12271u(-1312505122);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f226543h) | interfaceC3048a.mo12203Q(this.f226544i) | interfaceC3048a.mo12268t(this.f226545j) | interfaceC3048a.mo12268t(this.f226546k);
                final InterfaceC0087n<InputPhoneNumberQuery.Data> interfaceC0087n = this.f226543h;
                final InputPhoneNumberQuery inputPhoneNumberQuery = this.f226544i;
                final EnumC81214a enumC81214a = this.f226545j;
                final EnumC76865f enumC76865f = this.f226546k;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o82.r0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57156p0.e.a.m178161h(interfaceC0087n, inputPhoneNumberQuery, enumC81214a, enumC76865f);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C57156p0.m178114f0(interfaceC53426d3, interfaceC29132d, hk1VarM146515a, c59705cM178083P0, interfaceC74589u, (Function0) objMo12199O, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m178162g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(IdentityClientInfoInput identityClientInfoInput, InterfaceC53426d3<? extends AbstractC76863d<InputPhoneNumberQuery.Data>> interfaceC53426d3, InterfaceC29132d interfaceC29132d, IdentityAddPhoneFormRequestInput identityAddPhoneFormRequestInput, C71867l c71867l, InterfaceC0087n<InputPhoneNumberQuery.Data> interfaceC0087n, InputPhoneNumberQuery inputPhoneNumberQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f226530d = identityClientInfoInput;
            this.f226531e = interfaceC53426d3;
            this.f226532f = interfaceC29132d;
            this.f226533g = identityAddPhoneFormRequestInput;
            this.f226534h = c71867l;
            this.f226535i = interfaceC0087n;
            this.f226536j = inputPhoneNumberQuery;
            this.f226537k = enumC81214a;
            this.f226538l = enumC76865f;
        }

        /* renamed from: a */
        public final void m178159a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<InputPhoneNumberQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(971500819, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumber.<anonymous> (InputPhoneNumber.kt:152)");
            }
            C53482q.m167585a(C21369c.m62740e().m167645d(this.f226530d), C76975c.m241308e(-64806445, true, new a(this.f226531e, this.f226532f, this.f226533g, this.f226534h, this.f226535i, this.f226536j, this.f226537k, this.f226538l), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends InputPhoneNumberQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m178159a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumberKt$InputPhoneNumber$5$1", m123675f = "InputPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o82.p0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f226547d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f226548e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC74589u interfaceC74589u, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f226548e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f226548e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f226547d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C9286i1.m36446f(this.f226548e, "LoginTelemetry.InputPhoneQuery");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumberKt$ReAuthentication$3$1", m123675f = "InputPhoneNumber.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o82.p0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f226549d;

        /* renamed from: e */
        public final /* synthetic */ C59705c f226550e;

        /* renamed from: f */
        public final /* synthetic */ IdentityAddPhoneReAuthenticationResponse f226551f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f226552g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29132d f226553h;

        /* renamed from: i */
        public final /* synthetic */ Context f226554i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C59705c c59705c, IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse, ContextInput contextInput, InterfaceC29132d interfaceC29132d, Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f226550e = c59705c;
            this.f226551f = identityAddPhoneReAuthenticationResponse;
            this.f226552g = contextInput;
            this.f226553h = interfaceC29132d;
            this.f226554i = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f226550e, this.f226551f, this.f226552g, this.f226553h, this.f226554i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f226549d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f226550e.m186660U3(this.f226551f.m68832a());
            C57156p0.m178097W0(this.f226552g, this.f226553h, this.f226551f, this.f226550e, this.f226554i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o82.p0$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityAddPhoneFormSuccessResponse f226555d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySendCodeAction.Analytic f226556e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f226557f;

        /* renamed from: g */
        public final /* synthetic */ C59705c f226558g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29132d f226559h;

        /* renamed from: i */
        public final /* synthetic */ IdentityClientInfoInput f226560i;

        /* renamed from: j */
        public final /* synthetic */ ContextInput f226561j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f226562k;

        /* renamed from: l */
        public final /* synthetic */ hk1 f226563l;

        public h(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, IdentitySendCodeAction.Analytic analytic, InterfaceC74590v interfaceC74590v, C59705c c59705c, InterfaceC29132d interfaceC29132d, IdentityClientInfoInput identityClientInfoInput, ContextInput contextInput, Modifier modifier, hk1 hk1Var) {
            this.f226555d = identityAddPhoneFormSuccessResponse;
            this.f226556e = analytic;
            this.f226557f = interfaceC74590v;
            this.f226558g = c59705c;
            this.f226559h = interfaceC29132d;
            this.f226560i = identityClientInfoInput;
            this.f226561j = contextInput;
            this.f226562k = modifier;
            this.f226563l = hk1Var;
        }

        /* renamed from: a */
        public final void m178163a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1642808100, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.SubmitAndRetryButtons.<anonymous>.<anonymous> (InputPhoneNumber.kt:525)");
            }
            C57156p0.m178144u0(this.f226555d, this.f226556e, this.f226557f, this.f226558g, this.f226559h, this.f226560i, this.f226561j, this.f226562k, this.f226563l, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m178163a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InputPhoneNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o82.p0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityAddPhoneFormSuccessResponse f226564d;

        /* renamed from: e */
        public final /* synthetic */ C59705c f226565e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f226566f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f226567g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29132d f226568h;

        public i(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, C59705c c59705c, Modifier modifier, InterfaceC74590v interfaceC74590v, InterfaceC29132d interfaceC29132d) {
            this.f226564d = identityAddPhoneFormSuccessResponse;
            this.f226565e = c59705c;
            this.f226566f = modifier;
            this.f226567g = interfaceC74590v;
            this.f226568h = interfaceC29132d;
        }

        /* renamed from: a */
        public final void m178164a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1757531277, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.SubmitAndRetryButtons.<anonymous>.<anonymous> (InputPhoneNumber.kt:542)");
            }
            C57156p0.m178065G0(this.f226564d, this.f226565e, this.f226566f, this.f226567g, this.f226568h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m178164a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final boolean m178053A0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B0 */
    public static final void m178055B0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C0 */
    public static final Unit m178057C0(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m178055B0(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m178059D0(InterfaceC29132d interfaceC29132d, InterfaceC53449i1 interfaceC53449i1) {
        m178055B0(interfaceC53449i1, false);
        interfaceC29132d.onSkip();
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m178061E0(InterfaceC29132d interfaceC29132d) {
        interfaceC29132d.onSkip();
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m178063F0(Throwable th4, InterfaceC29132d interfaceC29132d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178154z0(th4, interfaceC29132d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m178065G0(final IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, final C59705c c59705c, final Modifier modifier, final InterfaceC74590v interfaceC74590v, final InterfaceC29132d interfaceC29132d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        EnumC57125a enumC57125a;
        IdentityAddPhoneFormSuccessResponse.SkipNowButton skipNowButton;
        LoginTertiaryButton loginTertiaryButton;
        LoginTertiaryButton.Button button;
        LoginUITertiaryButton loginUITertiaryButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(248279851);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAddPhoneFormSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(248279851, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.ShowSkipNowButton (InputPhoneNumber.kt:631)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = null;
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null);
            String primary = (identityAddPhoneFormSuccessResponse == null || (skipNowButton = identityAddPhoneFormSuccessResponse.getSkipNowButton()) == null || (loginTertiaryButton = skipNowButton.getLoginTertiaryButton()) == null || (button = loginTertiaryButton.getButton()) == null || (loginUITertiaryButton = button.getLoginUITertiaryButton()) == null) ? null : loginUITertiaryButton.getPrimary();
            InterfaceC5625s0<EnumC57125a> interfaceC5625s0M186648G3 = c59705c != null ? c59705c.m186648G3() : null;
            interfaceC3048aMo12172C.mo12271u(1993099380);
            if (interfaceC5625s0M186648G3 == null) {
                i17 = i15;
                i16 = 32768;
                enumC57125a = null;
            } else {
                i16 = 32768;
                i17 = i15;
                enumC57125a = null;
                interfaceC53426d3M242495c = C77246a.m242495c(interfaceC5625s0M186648G3, null, null, null, interfaceC3048aMo12172C, 0, 7);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z14 = false;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(tertiary, null, primary, false, (interfaceC53426d3M242495c != null ? (EnumC57125a) interfaceC53426d3M242495c.getValue() : enumC57125a) == null, false, null, 106, null);
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(modifier, 0.0f, 1, enumC57125a), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(1993105407);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(identityAddPhoneFormSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(c59705c);
            if ((i17 & 57344) == 16384 || ((i17 & i16) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                z14 = true;
            }
            boolean z15 = zMo12203Q | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o82.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57156p0.m178067H0(identityAddPhoneFormSuccessResponse, interfaceC74590v, c59705c, interfaceC29132d);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178069I0(identityAddPhoneFormSuccessResponse, c59705c, modifier, interfaceC74590v, interfaceC29132d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m178067H0(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, InterfaceC74590v interfaceC74590v, C59705c c59705c, InterfaceC29132d interfaceC29132d) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM86709d = identityAddPhoneFormSuccessResponse != null ? C29131c.m86709d(identityAddPhoneFormSuccessResponse) : null;
        if (loginAnalyticsInteractionEventM86709d != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventM86709d, interfaceC74590v);
        }
        if (c59705c != null) {
            c59705c.m186663X3(EnumC57125a.f226392d);
        }
        interfaceC29132d.onSkip();
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m178069I0(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, C59705c c59705c, Modifier modifier, InterfaceC74590v interfaceC74590v, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178065G0(identityAddPhoneFormSuccessResponse, c59705c, modifier, interfaceC74590v, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0185  */
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178071J0(final p191dw.IdentityAddPhoneFormSuccessResponse r19, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, final p82.C59705c r21, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r22, md0.hk1 r23, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o82.C57156p0.m178071J0(dw.f0, androidx.compose.ui.Modifier, p82.c, g82.d, md0.hk1, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K0 */
    public static final Unit m178073K0(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, Modifier modifier, C59705c c59705c, InterfaceC29132d interfaceC29132d, hk1 hk1Var, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178071J0(identityAddPhoneFormSuccessResponse, modifier, c59705c, interfaceC29132d, hk1Var, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m178078N(final DeletePhoneNumberButton deletePhoneNumberButton, final InterfaceC74590v interfaceC74590v, final C59705c c59705c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-815436869);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(deletePhoneNumberButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-815436869, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.DeletePhoneNumberButton (InputPhoneNumber.kt:658)");
            }
            LoginUITertiaryButton loginUITertiaryButton = deletePhoneNumberButton.getButton().getLoginUITertiaryButton();
            boolean z14 = (c59705c == null || c59705c.isLoading()) ? false : true;
            final DeletePhoneNumberButton.ClickAction clickAction = deletePhoneNumberButton.getClickAction();
            String primary = loginUITertiaryButton.getPrimary();
            if (primary == null) {
                primary = "";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(primary, EnumC72105i.f289076g, false, z14, 0.0f, 0, null, 116, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "DeletePhoneNumberButton");
            interfaceC3048aMo12172C.mo12271u(402771824);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clickAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(c59705c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o82.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57156p0.m178080O(clickAction, interfaceC74590v, c59705c);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178082P(deletePhoneNumberButton, interfaceC74590v, c59705c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m178080O(DeletePhoneNumberButton.ClickAction clickAction, InterfaceC74590v interfaceC74590v, C59705c c59705c) {
        IdentityDeleteDialogAction identityDeleteDialogAction;
        IdentityDeleteDialogAction identityDeleteDialogAction2;
        List<IdentityDeleteDialogAction.Analytic> listM83985a;
        IdentityDeleteDialogAction.Analytic analytic;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        if (clickAction != null && (identityDeleteDialogAction2 = clickAction.getIdentityDeleteDialogAction()) != null && (listM83985a = identityDeleteDialogAction2.m83985a()) != null && (analytic = (IdentityDeleteDialogAction.Analytic) CollectionsKt.firstOrNull(listM83985a)) != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74590v);
        }
        if (clickAction != null && (identityDeleteDialogAction = clickAction.getIdentityDeleteDialogAction()) != null && c59705c != null) {
            c59705c.m186664Y3(identityDeleteDialogAction.getDialog().getIdentityDeleteDialog());
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m178082P(DeletePhoneNumberButton deletePhoneNumberButton, InterfaceC74590v interfaceC74590v, C59705c c59705c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178078N(deletePhoneNumberButton, interfaceC74590v, c59705c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: P0 */
    public static final C59705c m178083P0(C71867l c71867l, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1674183693);
        final InterfaceC74590v tracking = (i15 & 2) != 0 ? ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking() : interfaceC74590v;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1674183693, i14, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.getInputPhoneViewModel (InputPhoneNumber.kt:313)");
        }
        final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        String locale = contextInputM209675E.getLocale();
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(-1900009197);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object objM224285a = c71867l == null ? C71869n.m224285a(context, C71869n.m224287c(locale), interfaceC74589u) : c71867l;
            interfaceC3048a.mo12187I(objM224285a);
            objMo12199O = objM224285a;
        }
        final C71867l c71867l2 = (C71867l) objMo12199O;
        interfaceC3048a.mo12262r();
        final C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a, 0);
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1899997537);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0() { // from class: o82.i0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C57156p0.m178085Q0();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        String str = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048a, 3072, 6);
        interfaceC3048a.mo12271u(-1899995616);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c0083jM209696u) | interfaceC3048a.mo12203Q(contextInputM209675E) | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function0() { // from class: o82.j0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C57156p0.m178087R0(c0083jM209696u, contextInputM209675E, tracking);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O3);
        interfaceC3048a.mo12197N(1729797275);
        C81550a c81550a = C81550a.f337110a;
        InterfaceC4101i1 interfaceC4101i1M258235a = c81550a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C0341c.class), interfaceC4101i1M258235a, str, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        final C0341c c0341c = (C0341c) abstractC4086d1M258242e;
        Object[] objArr2 = new Object[0];
        interfaceC3048a.mo12271u(-1899985601);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new Function0() { // from class: o82.k0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C57156p0.m178089S0();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        String str2 = (String) C81225c.m256795d(objArr2, null, null, (Function0) objMo12199O4, interfaceC3048a, 3072, 6);
        interfaceC3048a.mo12271u(-1899983637);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c0083jM209696u) | interfaceC3048a.mo12203Q(c0341c) | interfaceC3048a.mo12203Q(c71867l2);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new Function0() { // from class: o82.l0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C57156p0.m178091T0(c0083jM209696u, c0341c, c71867l2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a2 = new C63812a((Function0) objMo12199O5);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a2 = c81550a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a2 == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e2 = C81552c.m258242e(Reflection.m123839c(C59705c.class), interfaceC4101i1M258235a2, str2, c63812a2, interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        C59705c c59705c = (C59705c) abstractC4086d1M258242e2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c59705c;
    }

    /* renamed from: Q */
    public static final void m178084Q(@NotNull final C59705c viewModel, @NotNull final InterfaceC29132d smsOTPNavigationActionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(smsOTPNavigationActionHandler, "smsOTPNavigationActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(363220012);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(smsOTPNavigationActionHandler) : interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(363220012, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.DeletePhoneNumberDialog (InputPhoneNumber.kt:465)");
            }
            interfaceC3048aMo12172C.mo12271u(173280374);
            boolean z14 = (i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: o82.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57156p0.m178086R(smsOTPNavigationActionHandler, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C86918f.m272730f(viewModel, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178088S(viewModel, smsOTPNavigationActionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final String m178085Q0() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: R */
    public static final Unit m178086R(InterfaceC29132d interfaceC29132d, String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        InterfaceC29132d.a.m86711b(interfaceC29132d, null, null, null, null, null, toast, null, null, 128, null);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final AbstractC4086d1 m178087R0(C0083j c0083j, ContextInput contextInput, InterfaceC74590v interfaceC74590v) {
        return new C0341c(c0083j, contextInput, interfaceC74590v);
    }

    /* renamed from: S */
    public static final Unit m178088S(C59705c c59705c, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178084Q(c59705c, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final String m178089S0() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: T */
    public static final void m178090T(@NotNull final LoginPhoneNumberField data, final C59705c c59705c, @NotNull final InterfaceC2035o1 rowScope, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53426d3 interfaceC53426d3;
        Object obj;
        Modifier modifier;
        final InterfaceC53449i1 interfaceC53449i1;
        InterfaceC53426d3 interfaceC53426d3M242495c;
        String str;
        String strM186642A3;
        String strM186670z3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rowScope, "rowScope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1884232541);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(rowScope) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1884232541, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.HandleCountryCodeSelection (InputPhoneNumber.kt:724)");
            }
            List<LoginBasicSelect.Option> listM84544c = data.getCountryCode().getLoginIdentityBasicSelect().getInput().getLoginBasicSelect().m84544c();
            interfaceC3048aMo12172C.mo12271u(-294408748);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            String str2 = "";
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                if (c59705c != null) {
                    List<LoginNumberInputField.CustomValidation> listM84265b = data.getPhoneNumber().getLoginNumberInputField().m84265b();
                    if (listM84265b == null) {
                        listM84265b = C41063f.m123527n();
                    }
                    c59705c.m186651J3(listM84544c, listM84265b);
                }
                if (c59705c == null || (strM186642A3 = c59705c.getCountryCodeLabel()) == null) {
                    strM186642A3 = "";
                }
                if (c59705c == null || (strM186670z3 = c59705c.getCountryCode()) == null) {
                    strM186670z3 = "";
                }
                objMo12199O = C53513x2.m167685f(new Option(strM186642A3, strM186670z3), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC5625s0<String> interfaceC5625s0M186646E3 = c59705c != null ? c59705c.m186646E3() : null;
            interfaceC3048aMo12172C.mo12271u(-294397373);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = interfaceC5625s0M186646E3 == null ? null : C77246a.m242495c(interfaceC5625s0M186646E3, null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC5625s0<EnumC57125a> interfaceC5625s0M186648G3 = null;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(rowScope, Modifier.INSTANCE, 1.6f, false, 2, null);
            List<LoginBasicSelect.Option> list = listM84544c;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (LoginBasicSelect.Option option : list) {
                arrayList.add(new Option(option.getLabel(), option.getValue()));
            }
            Option option2 = new Option(((Option) interfaceC53449i12.getValue()).getLabel(), ((Option) interfaceC53449i12.getValue()).getIdentifier());
            interfaceC3048aMo12172C.mo12271u(-2146091961);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (c59705c != null) {
                interfaceC53426d3 = null;
                interfaceC5625s0M186648G3 = c59705c.m186648G3();
            } else {
                interfaceC53426d3 = null;
            }
            interfaceC3048aMo12172C.mo12271u(-2146089214);
            if (interfaceC5625s0M186648G3 == null) {
                modifier = modifierM7538e;
                interfaceC53426d3M242495c = interfaceC53426d3;
                obj = interfaceC53426d3M242495c;
                interfaceC53449i1 = interfaceC53449i12;
            } else {
                obj = interfaceC53426d3;
                modifier = modifierM7538e;
                interfaceC53449i1 = interfaceC53449i12;
                interfaceC53426d3M242495c = C77246a.m242495c(interfaceC5625s0M186648G3, null, null, null, interfaceC3048aMo12172C, 0, 7);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (interfaceC53426d3M242495c != null) {
                obj = (EnumC57125a) interfaceC53426d3M242495c.getValue();
            }
            boolean z14 = false;
            if (obj == null && !data.getCountryCode().getLoginIdentityBasicSelect().getInput().getLoginBasicSelect().getDisabled() && !data.getCountryCode().getLoginIdentityBasicSelect().getInput().getLoginBasicSelect().getReadOnly()) {
                z14 = true;
            }
            boolean z15 = z14;
            boolean readOnly = data.getCountryCode().getLoginIdentityBasicSelect().getInput().getLoginBasicSelect().getReadOnly();
            if (interfaceC53426d3M242495c2 != null && (str = (String) interfaceC53426d3M242495c2.getValue()) != null && str.length() > 0) {
                str2 = " ";
            }
            String str3 = str2;
            String label = data.getCountryCode().getLoginIdentityBasicSelect().getInput().getLoginBasicSelect().getLabel();
            interfaceC3048aMo12172C.mo12271u(-2146103149);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59705c) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: o82.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C57156p0.m178092U(c59705c, interfaceC53449i1, data, (Option) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75354a.m236218b(arrayList, option2, (Function1) objMo12199O3, interfaceC53449i13, modifier, null, label, null, null, false, str3, readOnly, z15, null, interfaceC3048aMo12172C, 3072, 0, 9120);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C57156p0.m178094V(data, c59705c, rowScope, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: T0 */
    public static final AbstractC4086d1 m178091T0(C0083j c0083j, C0341c c0341c, C71867l c71867l) {
        return new C59705c(c0083j, c0341c, c71867l);
    }

    /* renamed from: U */
    public static final Unit m178092U(C59705c c59705c, InterfaceC53449i1 interfaceC53449i1, LoginPhoneNumberField loginPhoneNumberField, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (c59705c != null) {
            c59705c.m186657R3(it.getIdentifier());
        }
        if (c59705c != null) {
            c59705c.m186658S3(it.getLabel());
        }
        interfaceC53449i1.setValue(it);
        if (c59705c != null) {
            List<LoginNumberInputField.CustomValidation> listM84265b = loginPhoneNumberField.getPhoneNumber().getLoginNumberInputField().m84265b();
            if (listM84265b == null) {
                listM84265b = C41063f.m123527n();
            }
            c59705c.m186649H3(listM84265b);
        }
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final void m178093U0(final boolean z14, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-931004347);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-931004347, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.showComponentOrLoader (InputPhoneNumber.kt:686)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1478151156);
                C20488n0.m59765b(C1998d1.m7352o(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1421771394);
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178095V0(z14, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m178094V(LoginPhoneNumberField loginPhoneNumberField, C59705c c59705c, InterfaceC2035o1 interfaceC2035o1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178090T(loginPhoneNumberField, c59705c, interfaceC2035o1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m178095V0(boolean z14, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178093U0(z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [n0.d3] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* renamed from: W */
    public static final void m178096W(@NotNull final LoginPhoneNumberField data, final C59705c c59705c, @NotNull final InterfaceC2035o1 rowScope, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        boolean zBooleanValue;
        InterfaceC5625s0<String> interfaceC5625s0;
        final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        InterfaceC5625s0<String> interfaceC5625s0M186646E3;
        String str2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rowScope, "rowScope");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1893288238);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(rowScope) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1893288238, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.HandlePhoneNumberInput (InputPhoneNumber.kt:811)");
            }
            LoginNumberInputField loginNumberInputField = data.getPhoneNumber().getLoginNumberInputField();
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventM86707b = C29131c.m86707b(data);
            interfaceC3048aMo12172C.mo12271u(1385454371);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            String str3 = "";
            InterfaceC53426d3 interfaceC53426d3M242495c = null;
            if (objMo12199O == companion.m12453a()) {
                if (c59705c != null) {
                    String value = loginNumberInputField.getInput().getLoginEGDSNumberInputField().getValue();
                    if (value == null) {
                        value = "";
                    }
                    List<LoginNumberInputField.CustomValidation> listM84265b = data.getPhoneNumber().getLoginNumberInputField().m84265b();
                    if (listM84265b == null) {
                        listM84265b = C41063f.m123527n();
                    }
                    c59705c.m186652K3(value, listM84265b);
                }
                objMo12199O = C53513x2.m167685f(c59705c != null ? c59705c.getContactNumber() : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String label = loginNumberInputField.getInput().getLoginEGDSNumberInputField().getLabel();
            String str4 = label == null ? "" : label;
            EnumC68191p enumC68191p = EnumC68191p.f272823k;
            String placeholder = loginNumberInputField.getInput().getLoginEGDSNumberInputField().getPlaceholder();
            Boolean required = loginNumberInputField.getInput().getLoginEGDSNumberInputField().getRequired();
            if (required != null) {
                str = str4;
                zBooleanValue = required.booleanValue();
            } else {
                str = str4;
                zBooleanValue = true;
            }
            InterfaceC5625s0<EnumC57125a> interfaceC5625s0M186648G3 = c59705c != null ? c59705c.m186648G3() : null;
            interfaceC3048aMo12172C.mo12271u(1385476749);
            if (interfaceC5625s0M186648G3 == null) {
                interfaceC5625s0 = null;
            } else {
                interfaceC5625s0 = null;
                interfaceC53426d3M242495c = C77246a.m242495c(interfaceC5625s0M186648G3, null, null, null, interfaceC3048aMo12172C, 0, 7);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z14 = (interfaceC53426d3M242495c != null ? (EnumC57125a) interfaceC53426d3M242495c.getValue() : interfaceC5625s0) == null;
            String str5 = (String) interfaceC53449i1.getValue();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(rowScope, Modifier.INSTANCE, 2.0f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(1385497456);
            if (c59705c != null) {
                loginAnalyticsInteractionEvent = loginAnalyticsInteractionEventM86707b;
                interfaceC5625s0M186646E3 = c59705c.m186646E3();
            } else {
                loginAnalyticsInteractionEvent = loginAnalyticsInteractionEventM86707b;
                interfaceC5625s0M186646E3 = interfaceC5625s0;
            }
            interfaceC3048aMo12172C.mo12271u(403965420);
            ?? M242495c = interfaceC5625s0M186646E3 == null ? interfaceC5625s0 : C77246a.m242495c(interfaceC5625s0M186646E3, null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12262r();
            if (M242495c != 0 && (str2 = (String) M242495c.getValue()) != null && str2.length() > 0) {
                str3 = (String) C77246a.m242495c(c59705c.m186646E3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            }
            String str6 = str3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(403946878);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59705c) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12268t(loginAnalyticsInteractionEvent) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: o82.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57156p0.m178098X(c59705c, interfaceC53449i1, data, loginAnalyticsInteractionEvent, tracking, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O2 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C75356c.m236281d(str, modifierM7538e, enumC68191p, str5, placeholder, str6, null, null, null, z14, zBooleanValue, false, 0, null, null, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 384, 0, 129472);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178102Z(data, c59705c, rowScope, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W0 */
    public static final void m178097W0(final ContextInput contextInput, final InterfaceC29132d interfaceC29132d, final IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse, final C59705c c59705c, Context context) {
        AbstractC29130b.m86703r3(c59705c, c59705c.m186667w3(), context, new Function1() { // from class: o82.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C57156p0.m178099X0(c59705c, contextInput, identityAddPhoneReAuthenticationResponse, interfaceC29132d, (List) obj);
            }
        }, null, 8, null);
    }

    /* renamed from: X */
    public static final Unit m178098X(C59705c c59705c, InterfaceC53449i1 interfaceC53449i1, LoginPhoneNumberField loginPhoneNumberField, final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, final InterfaceC74590v interfaceC74590v, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (c59705c != null) {
            c59705c.m186656Q3(it);
        }
        interfaceC53449i1.setValue(it);
        if (c59705c != null) {
            List<LoginNumberInputField.CustomValidation> listM84265b = loginPhoneNumberField.getPhoneNumber().getLoginNumberInputField().m84265b();
            if (listM84265b == null) {
                listM84265b = C41063f.m123527n();
            }
            c59705c.m186649H3(listM84265b);
        }
        if (c59705c != null) {
            C9302q0.m36551d(c59705c, new Function1() { // from class: o82.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C57156p0.m178100Y(loginAnalyticsInteractionEvent, interfaceC74590v, (C59705c) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final Unit m178099X0(C59705c c59705c, ContextInput contextInput, IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c59705c.m186662W3(it);
        c59705c.m186654M3(contextInput, identityAddPhoneReAuthenticationResponse.getSendOTPContext(), new Function1() { // from class: o82.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C57156p0.m178101Y0(interfaceC29132d, (IdentitySendOTPAuthenticationSuccessResponse) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m178100Y(LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, InterfaceC74590v interfaceC74590v, C59705c runOnce) {
        Intrinsics.checkNotNullParameter(runOnce, "$this$runOnce");
        if (loginAnalyticsInteractionEvent != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: Y0 */
    public static final Unit m178101Y0(InterfaceC29132d interfaceC29132d, IdentitySendOTPAuthenticationSuccessResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC29132d.a.m86710a(interfaceC29132d, it.getSendOTPContext(), EnumC29133e.f108134f, null, null, null, null, null, 112, null);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m178102Z(LoginPhoneNumberField loginPhoneNumberField, C59705c c59705c, InterfaceC2035o1 interfaceC2035o1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178096W(loginPhoneNumberField, c59705c, interfaceC2035o1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178104a0(final p191dw.IdentityAddPhoneFormSuccessResponse r35, androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r37, final p82.C59705c r38, md0.hk1 r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o82.C57156p0.m178104a0(dw.f0, androidx.compose.ui.Modifier, g82.d, p82.c, md0.hk1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m178106b0() {
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m178108c0(C59705c c59705c, Function0 function0) {
        c59705c.m186644C3().setValue(null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m178110d0(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, Modifier modifier, InterfaceC29132d interfaceC29132d, C59705c c59705c, hk1 hk1Var, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178104a0(identityAddPhoneFormSuccessResponse, modifier, interfaceC29132d, c59705c, hk1Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178112e0(@org.jetbrains.annotations.NotNull final md0.ContextInput r28, @org.jetbrains.annotations.NotNull final md0.IdentityClientInfoInput r29, @org.jetbrains.annotations.NotNull final md0.IdentityClientContextInput r30, @org.jetbrains.annotations.NotNull final md0.IdentityAddPhoneFormRequestInput r31, wz2.EnumC81214a r32, uz2.EnumC76865f r33, boolean r34, @org.jetbrains.annotations.NotNull final g82.InterfaceC29132d r35, t72.C71867l r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o82.C57156p0.m178112e0(md0.u40, md0.sj1, md0.rj1, md0.gi1, wz2.a, uz2.f, boolean, g82.d, t72.l, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0121  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178114f0(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<bw.InputPhoneNumberQuery.Data>> r22, @org.jetbrains.annotations.NotNull g82.InterfaceC29132d r23, md0.hk1 r24, p82.C59705c r25, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o82.C57156p0.m178114f0(n0.d3, g82.d, md0.hk1, p82.c, tz2.u, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g0 */
    public static final Unit m178116g0() {
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m178118h0(ContextInput contextInput, IdentityClientInfoInput identityClientInfoInput, IdentityClientContextInput identityClientContextInput, IdentityAddPhoneFormRequestInput identityAddPhoneFormRequestInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, InterfaceC29132d interfaceC29132d, C71867l c71867l, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178112e0(contextInput, identityClientInfoInput, identityClientContextInput, identityAddPhoneFormRequestInput, enumC81214a, enumC76865f, z14, interfaceC29132d, c71867l, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m178120i0(InterfaceC53426d3 interfaceC53426d3, InterfaceC29132d interfaceC29132d, hk1 hk1Var, C59705c c59705c, InterfaceC74589u interfaceC74589u, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178114f0(interfaceC53426d3, interfaceC29132d, hk1Var, c59705c, interfaceC74589u, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m178122j0(final Modifier modifier, final IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, final hk1 hk1Var, final C59705c c59705c, final InterfaceC29132d interfaceC29132d, InterfaceC3048a interfaceC3048a, final int i14) {
        Modifier modifier2;
        int i15;
        hk1 hk1Var2;
        IdentityAddPhoneFormSuccessResponse.DeletePhoneNumberButton deletePhoneNumberButton;
        IdentityAddPhoneFormSuccessResponse.PrivacyStatement privacyStatement;
        IdentityAddPhoneFormSuccessResponse.PhoneNumberField phoneNumberField;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(419865107);
        if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(identityAddPhoneFormSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            hk1Var2 = hk1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(hk1Var2) ? 256 : 128;
        } else {
            hk1Var2 = hk1Var;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(419865107, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.InputPhoneNumberContent (InputPhoneNumber.kt:483)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            DeletePhoneNumberButton deletePhoneNumberButton2 = null;
            String heading = identityAddPhoneFormSuccessResponse != null ? identityAddPhoneFormSuccessResponse.getHeading() : null;
            String description = identityAddPhoneFormSuccessResponse != null ? identityAddPhoneFormSuccessResponse.getDescription() : null;
            C9300p0.m36515j0(heading == null ? "" : heading, null, null, interfaceC3048aMo12172C, 0, 6);
            String str = description == null ? "" : description;
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, cVar, C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 5, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m178130n0((identityAddPhoneFormSuccessResponse == null || (phoneNumberField = identityAddPhoneFormSuccessResponse.getPhoneNumberField()) == null) ? null : phoneNumberField.getLoginPhoneNumberField(), c59705c, tracking, interfaceC3048aMo12172C, (i15 >> 6) & 112);
            int i17 = i15 >> 3;
            int i18 = i17 & 896;
            int i19 = i15;
            m178071J0(identityAddPhoneFormSuccessResponse, modifier2, c59705c, interfaceC29132d, hk1Var2, tracking, interfaceC3048aMo12172C, (i17 & 7168) | (i17 & 14) | ((i15 << 3) & 112) | i18 | (57344 & (i15 << 6)), 0);
            C9300p0.m36454D0((identityAddPhoneFormSuccessResponse == null || (privacyStatement = identityAddPhoneFormSuccessResponse.getPrivacyStatement()) == null) ? null : privacyStatement.getIdentitySpannableTextField(), interfaceC29132d, interfaceC3048aMo12172C, (i19 >> 9) & 112);
            if (identityAddPhoneFormSuccessResponse != null && (deletePhoneNumberButton = identityAddPhoneFormSuccessResponse.getDeletePhoneNumberButton()) != null) {
                deletePhoneNumberButton2 = deletePhoneNumberButton.getDeletePhoneNumberButton();
            }
            DeletePhoneNumberButton deletePhoneNumberButton3 = deletePhoneNumberButton2;
            if (deletePhoneNumberButton3 != null) {
                m178078N(deletePhoneNumberButton3, tracking, c59705c, interfaceC3048aMo12172C, i18);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178124k0(modifier, identityAddPhoneFormSuccessResponse, hk1Var, c59705c, interfaceC29132d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m178124k0(Modifier modifier, IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, hk1 hk1Var, C59705c c59705c, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178122j0(modifier, identityAddPhoneFormSuccessResponse, hk1Var, c59705c, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0204  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178126l0(final p191dw.IdentityAddPhoneFormSuccessResponse r25, androidx.compose.p019ui.Modifier r26, final p82.C59705c r27, final g82.InterfaceC29132d r28, md0.hk1 r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o82.C57156p0.m178126l0(dw.f0, androidx.compose.ui.Modifier, p82.c, g82.d, md0.hk1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m0 */
    public static final Unit m178128m0(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, Modifier modifier, C59705c c59705c, InterfaceC29132d interfaceC29132d, hk1 hk1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178126l0(identityAddPhoneFormSuccessResponse, modifier, c59705c, interfaceC29132d, hk1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m178130n0(final LoginPhoneNumberField loginPhoneNumberField, final C59705c c59705c, @NotNull InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC74590v tracking = interfaceC74590v;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(658947154);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loginPhoneNumberField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(658947154, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.PhoneNumberField (InputPhoneNumber.kt:704)");
            }
            if (loginPhoneNumberField != null) {
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16));
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                int i17 = (i15 & WebSocketProtocol.PAYLOAD_SHORT) | 384;
                m178090T(loginPhoneNumberField, c59705c, c2038p1, interfaceC3048aMo12172C, i17);
                int i18 = i17 | ((i15 << 3) & 7168);
                tracking = interfaceC74590v;
                m178096W(loginPhoneNumberField, c59705c, c2038p1, tracking, interfaceC3048aMo12172C, i18);
                interfaceC3048aMo12172C.mo12244l();
                InterfaceC5625s0<CustomValidationMessage> interfaceC5625s0M186647F3 = c59705c != null ? c59705c.m186647F3() : null;
                interfaceC3048aMo12172C.mo12271u(1629401523);
                InterfaceC53426d3 interfaceC53426d3M242495c = interfaceC5625s0M186647F3 == null ? null : C77246a.m242495c(interfaceC5625s0M186647F3, null, null, null, interfaceC3048aMo12172C, 0, 7);
                interfaceC3048aMo12172C.mo12262r();
                CustomValidationMessage customValidationMessage = interfaceC53426d3M242495c != null ? (CustomValidationMessage) interfaceC53426d3M242495c.getValue() : null;
                interfaceC3048aMo12172C.mo12271u(1629403589);
                if (customValidationMessage != null) {
                    m178134p0(customValidationMessage, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178132o0(loginPhoneNumberField, c59705c, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m178132o0(LoginPhoneNumberField loginPhoneNumberField, C59705c c59705c, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178130n0(loginPhoneNumberField, c59705c, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final void m178134p0(final CustomValidationMessage customValidationMessage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-609312383);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(customValidationMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-609312383, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.PhoneNumberFieldMessage (InputPhoneNumber.kt:860)");
            }
            C18465v0.m46468a(customValidationMessage.getText(), new AbstractC52073a.b(EnumC52076d.f208148e, customValidationMessage.getTextTheme(), 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "InputPhoneNumberFieldMessage"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178136q0(customValidationMessage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q0 */
    public static final Unit m178136q0(CustomValidationMessage customValidationMessage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178134p0(customValidationMessage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m178138r0(final IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse, InterfaceC29132d interfaceC29132d, final C59705c c59705c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContextInput contextInput;
        Unit unit;
        final IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse2 = identityAddPhoneReAuthenticationResponse;
        final InterfaceC29132d interfaceC29132d2 = interfaceC29132d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1533209200);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityAddPhoneReAuthenticationResponse2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d2) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59705c) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1533209200, i16, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.ReAuthentication (InputPhoneNumber.kt:240)");
            }
            boolean z14 = false;
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Throwable value = c59705c.m186644C3().getValue();
            interfaceC3048aMo12172C.mo12271u(878827060);
            if (value == null) {
                contextInput = contextInputM209675E;
                unit = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1936627185);
                int i17 = i16 & 112;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59705c) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | (i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d2))) | interfaceC3048aMo12172C.mo12203Q(identityAddPhoneReAuthenticationResponse2) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: o82.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57156p0.m178142t0(c59705c, contextInputM209675E, interfaceC29132d2, identityAddPhoneReAuthenticationResponse, context);
                        }
                    };
                    contextInput = contextInputM209675E;
                    identityAddPhoneReAuthenticationResponse2 = identityAddPhoneReAuthenticationResponse;
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                } else {
                    contextInput = contextInputM209675E;
                }
                interfaceC3048aMo12172C.mo12262r();
                m178154z0(value, interfaceC29132d2, (Function0) objMo12199O, interfaceC3048aMo12172C, i17);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(878826217);
            if (unit == null) {
                C20488n0.m59765b(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(878852210);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c59705c) | interfaceC3048aMo12172C.mo12203Q(identityAddPhoneReAuthenticationResponse2) | interfaceC3048aMo12172C.mo12203Q(contextInput);
            if ((i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d2))) {
                z14 = true;
            }
            boolean zMo12203Q3 = zMo12203Q2 | z14 | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                g gVar = new g(c59705c, identityAddPhoneReAuthenticationResponse2, contextInput, interfaceC29132d2, context, null);
                interfaceC29132d2 = interfaceC29132d2;
                interfaceC3048aMo12172C.mo12187I(gVar);
                objMo12199O2 = gVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(identityAddPhoneReAuthenticationResponse2, (Function2) objMo12199O2, interfaceC3048aMo12172C, i16 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178140s0(identityAddPhoneReAuthenticationResponse2, interfaceC29132d2, c59705c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s0 */
    public static final Unit m178140s0(IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse, InterfaceC29132d interfaceC29132d, C59705c c59705c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178138r0(identityAddPhoneReAuthenticationResponse, interfaceC29132d, c59705c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m178142t0(C59705c c59705c, ContextInput contextInput, InterfaceC29132d interfaceC29132d, IdentityAddPhoneReAuthenticationResponse identityAddPhoneReAuthenticationResponse, Context context) {
        c59705c.m186644C3().setValue(null);
        m178097W0(contextInput, interfaceC29132d, identityAddPhoneReAuthenticationResponse, c59705c, context);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178144u0(final p191dw.IdentityAddPhoneFormSuccessResponse r34, final p251fw.IdentitySendCodeAction.Analytic r35, final tz2.InterfaceC74590v r36, final p82.C59705c r37, final g82.InterfaceC29132d r38, final md0.IdentityClientInfoInput r39, final md0.ContextInput r40, final androidx.compose.p019ui.Modifier r41, md0.hk1 r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o82.C57156p0.m178144u0(dw.f0, fw.s5$b, tz2.v, p82.c, g82.d, md0.sj1, md0.u40, androidx.compose.ui.Modifier, md0.hk1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v0 */
    public static final Unit m178146v0(final C59705c c59705c, IdentitySendCodeAction.Analytic analytic, final InterfaceC74590v interfaceC74590v, IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, Context context, final IdentityClientInfoInput identityClientInfoInput, final ContextInput contextInput, final InterfaceC74589u interfaceC74589u, final hk1 hk1Var, final InterfaceC29132d interfaceC29132d) {
        String strM186670z3;
        IdentityAddPhoneFormSuccessResponse.PhoneNumberField phoneNumberField;
        LoginPhoneNumberField loginPhoneNumberField;
        LoginPhoneNumberField.PhoneNumber phoneNumber;
        LoginNumberInputField loginNumberInputField;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        if (c59705c != null) {
            c59705c.m186650I3();
        }
        if (analytic != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74590v);
        }
        List<LoginNumberInputField.Validation> listM84267d = (identityAddPhoneFormSuccessResponse == null || (phoneNumberField = identityAddPhoneFormSuccessResponse.getPhoneNumberField()) == null || (loginPhoneNumberField = phoneNumberField.getLoginPhoneNumberField()) == null || (phoneNumber = loginPhoneNumberField.getPhoneNumber()) == null || (loginNumberInputField = phoneNumber.getLoginNumberInputField()) == null) ? null : loginNumberInputField.m84267d();
        String strM186669y3 = c59705c != null ? c59705c.getContactNumber() : null;
        if (strM186669y3 == null) {
            strM186669y3 = "";
        }
        boolean z14 = false;
        if (c59705c != null && (strM186670z3 = c59705c.getCountryCode()) != null && strM186670z3.length() == 0) {
            z14 = true;
        }
        String strM198687a = C63877f.m198687a(listM84267d, strM186669y3, z14);
        if (strM198687a.length() <= 0) {
            if (c59705c != null) {
                c59705c.m186665Z3("");
            }
            if (c59705c != null) {
                AbstractC29130b.m86703r3(c59705c, c59705c.m186667w3(), context, new Function1() { // from class: o82.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57156p0.m178148w0(c59705c, identityClientInfoInput, contextInput, interfaceC74590v, interfaceC74589u, hk1Var, interfaceC29132d, (List) obj);
                    }
                }, null, 8, null);
            }
        } else if (c59705c != null) {
            c59705c.m186665Z3(strM198687a);
        }
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m178148w0(C59705c c59705c, IdentityClientInfoInput identityClientInfoInput, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, final hk1 hk1Var, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c59705c.m186662W3(it);
        c59705c.m186655O3(identityClientInfoInput, contextInput, interfaceC74590v, interfaceC74589u, new Function1() { // from class: o82.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C57156p0.m178150x0(hk1Var, interfaceC29132d, (IdentityAddPhoneSendOTPSubmitSuccessResponse) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m178150x0(hk1 hk1Var, InterfaceC29132d interfaceC29132d, IdentityAddPhoneSendOTPSubmitSuccessResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (hk1Var == hk1.f192321g) {
            InterfaceC29132d.a.m86710a(interfaceC29132d, it.getSendOTPContext(), EnumC29133e.f108133e, null, null, null, null, null, 112, null);
        } else {
            InterfaceC29132d.a.m86711b(interfaceC29132d, it.getSendOTPContext(), null, null, null, null, null, null, EnumC29133e.f108133e, 96, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m178152y0(IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse, IdentitySendCodeAction.Analytic analytic, InterfaceC74590v interfaceC74590v, C59705c c59705c, InterfaceC29132d interfaceC29132d, IdentityClientInfoInput identityClientInfoInput, ContextInput contextInput, Modifier modifier, hk1 hk1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178144u0(identityAddPhoneFormSuccessResponse, analytic, interfaceC74590v, c59705c, interfaceC29132d, identityClientInfoInput, contextInput, modifier, hk1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final void m178154z0(@NotNull final Throwable error, @NotNull final InterfaceC29132d smsOTPNavigationActionHandler, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(smsOTPNavigationActionHandler, "smsOTPNavigationActionHandler");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-882992358);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(error) ? 4 : 2) | i14;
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
                C3049b.m12472S(-882992358, i15, -1, "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.ShowErrorPage (InputPhoneNumber.kt:284)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(854322234);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C68779c(context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(854324559);
            boolean zM214976e = ((C68779c) objMo12199O).m214976e();
            boolean z14 = true;
            if (!zM214976e || (error instanceof ApolloNetworkException)) {
                interfaceC3048aMo12172C.mo12271u(854327782);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                if (m178053A0(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(854336867);
                    boolean z15 = (i15 & 896) == 256;
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: o82.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C57156p0.m178057C0(retry, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function0 function0 = (Function0) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(854331906);
                    boolean z16 = (i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler));
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: o82.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C57156p0.m178059D0(smsOTPNavigationActionHandler, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90425m.m168771b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(854342235);
            if ((i15 & 112) != 32 && ((i15 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler))) {
                z14 = false;
            }
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: o82.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57156p0.m178061E0(smsOTPNavigationActionHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90424k.m168765e(retry, (Function0) objMo12199O5, interfaceC3048aMo12172C, (i15 >> 6) & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o82.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57156p0.m178063F0(error, smsOTPNavigationActionHandler, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

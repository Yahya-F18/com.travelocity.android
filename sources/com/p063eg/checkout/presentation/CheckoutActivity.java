package com.p063eg.checkout.presentation;

import android.content.ContentResolver;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1991b2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.C1514l;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import androidx.view.ComponentActivity;
import androidx.view.result.ActivityResult;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.app.AppState;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.cars.utils.Navigation;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.packages.data.PackagesConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.checkout.C8905a;
import com.p063eg.checkout.presentation.CheckoutActivity;
import com.p063eg.shareduicomponents.insurtech.C9323R;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import du3.C23268a;
import eb3.C24469a;
import hz2.C33416e;
import jk0.C37017b;
import jm1.AbstractC37224f;
import jm1.C37210b1;
import jm1.C37212c;
import jm1.C37214c1;
import jm1.C37230g1;
import jm1.C37248l;
import jm1.C37263p0;
import jm1.C37266q0;
import jm1.C37269r0;
import jm1.C37281v0;
import jm1.C37287x0;
import jm1.C37290y0;
import jm1.C37293z0;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.pa0;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import p338j7.C36208j;
import p423m3.C46079q1;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import pk0.AbstractC60450x;
import pk0.C60449w;
import qk0.C62525f;
import qk0.C62527h;
import rz2.C66903q;
import tk0.C72889v;
import tk0.C72891x;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85668h;
import yk0.C85670j;

/* compiled from: CheckoutActivity.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\b\u0010\tJ1\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0003¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0014¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0007H\u0014¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0007H\u0014¢\u0006\u0004\b.\u0010\u0003R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR.\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010\u0003\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001f\u0010\u0083\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0086\u0001²\u0006\u0010\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/eg/checkout/presentation/CheckoutActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "startScreen", PackagesConstants.PACKAGES_CHECKOUT_URL, "", "Content", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "toolbarTitle", "Lnd3/t;", "navigationIcon", "CheckoutRootComponent", "(Ljava/lang/String;Lnd3/t;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "isCheckoutScreenRoute", "()Z", "orderId", "screenshotSharing", "(Ljava/lang/String;)V", "handleBackPress", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", Navigation.CAR_SEARCH_PARAMS, "showShareBanner", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "url", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "openCreditCardApplicationWebView", "(Ljava/lang/String;Lmd0/pa0;)V", "registerForActivityResult", "SignalLogger", "(Landroidx/compose/runtime/a;I)V", "Ljm1/f;", "signal", "Lxv3/o0;", "scope", "logSignalReceived", "(Ljm1/f;Lxv3/o0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "onPause", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lyk0/f;", "telemetryProvider", "Lyk0/f;", "getTelemetryProvider", "()Lyk0/f;", "setTelemetryProvider", "(Lyk0/f;)V", "Lcom/eg/checkout/a;", "checkoutNavigator", "Lcom/eg/checkout/a;", "getCheckoutNavigator", "()Lcom/eg/checkout/a;", "setCheckoutNavigator", "(Lcom/eg/checkout/a;)V", "Lf/b;", "Landroid/content/Intent;", "resultLauncher", "Lf/b;", "getResultLauncher", "()Lf/b;", "setResultLauncher", "(Lf/b;)V", "getResultLauncher$annotations", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "screenshotSharingProviderConfirmation", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "getScreenshotSharingProviderConfirmation", "()Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "setScreenshotSharingProviderConfirmation", "(Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;)V", "Lqk0/h;", "networkStatusProvider", "Lqk0/h;", "getNetworkStatusProvider", "()Lqk0/h;", "setNetworkStatusProvider", "(Lqk0/h;)V", "Lqk0/f;", "checkoutContextProvider", "Lqk0/f;", "getCheckoutContextProvider", "()Lqk0/f;", "setCheckoutContextProvider", "(Lqk0/f;)V", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager;", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "setConnectivityManager", "(Landroid/net/ConnectivityManager;)V", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "getNetworkCallback", "()Landroid/net/ConnectivityManager$NetworkCallback;", "setNetworkCallback", "(Landroid/net/ConnectivityManager$NetworkCallback;)V", "Ltk0/v;", "checkoutTnlEvaluator", "Ltk0/v;", "getCheckoutTnlEvaluator", "()Ltk0/v;", "setCheckoutTnlEvaluator", "(Ltk0/v;)V", "Lvj0/d;", "signalProvider", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "setSignalProvider", "(Lvj0/d;)V", "Lcom/eg/checkout/presentation/p;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/eg/checkout/presentation/p;", "viewModel", "Li7/n;", "navBackStackEntry", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes17.dex */
public final class CheckoutActivity extends Hilt_CheckoutActivity {
    public static final int $stable = 8;
    public C62525f checkoutContextProvider;
    public C8905a checkoutNavigator;
    public C72889v checkoutTnlEvaluator;
    public ConnectivityManager connectivityManager;
    public C33721b0 navController;
    public ConnectivityManager.NetworkCallback networkCallback;
    public C62527h networkStatusProvider;
    public AbstractC26144b<Intent> resultLauncher;
    public ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation;
    public InterfaceC77835d signalProvider;
    public C85666f telemetryProvider;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = new C4092f1(Reflection.m123839c(C8940p.class), new C8920o(this), new C8919n(this), new C8921p(null, this));

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a */
    public static final class C8906a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f44430d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f44431e;

        /* renamed from: f */
        public final /* synthetic */ CheckoutActivity f44432f;

        /* renamed from: g */
        public final /* synthetic */ String f44433g;

        /* renamed from: h */
        public final /* synthetic */ String f44434h;

        /* compiled from: CheckoutActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f44435d;

            /* renamed from: e */
            public final /* synthetic */ EnumC54971t f44436e;

            /* renamed from: f */
            public final /* synthetic */ CheckoutActivity f44437f;

            /* renamed from: g */
            public final /* synthetic */ String f44438g;

            /* renamed from: h */
            public final /* synthetic */ String f44439h;

            /* compiled from: CheckoutActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$a, reason: collision with other inner class name */
            public static final class C89367a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f44440d;

                /* renamed from: e */
                public final /* synthetic */ EnumC54971t f44441e;

                /* renamed from: f */
                public final /* synthetic */ CheckoutActivity f44442f;

                public C89367a(String str, EnumC54971t enumC54971t, CheckoutActivity checkoutActivity) {
                    this.f44440d = str;
                    this.f44441e = enumC54971t;
                    this.f44442f = checkoutActivity;
                }

                /* renamed from: h */
                public static final Unit m35605h(CheckoutActivity checkoutActivity) {
                    checkoutActivity.getOnBackPressedDispatcher().m4808l();
                    return Unit.f159932a;
                }

                /* renamed from: g */
                public final void m35606g(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-806309245, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous>.<anonymous>.<anonymous> (CheckoutActivity.kt:270)");
                    }
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CheckoutToolbar");
                    String str = this.f44440d;
                    EnumC54971t enumC54971t = this.f44441e;
                    interfaceC3048a.mo12271u(-1570900277);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f44442f);
                    final CheckoutActivity checkoutActivity = this.f44442f;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.eg.checkout.presentation.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CheckoutActivity.C8906a.a.C89367a.m35605h(checkoutActivity);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C8952z.m35688b(modifierM15206a, str, enumC54971t, (Function0) objMo12199O, interfaceC3048a, 6, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m35606g(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* compiled from: CheckoutActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$b */
            public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ CheckoutActivity f44443d;

                /* renamed from: e */
                public final /* synthetic */ String f44444e;

                /* renamed from: f */
                public final /* synthetic */ String f44445f;

                /* compiled from: CheckoutActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$b$a, reason: collision with other inner class name */
                public static final class C89368a implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ CheckoutActivity f44446d;

                    /* renamed from: e */
                    public final /* synthetic */ String f44447e;

                    /* renamed from: f */
                    public final /* synthetic */ String f44448f;

                    /* compiled from: CheckoutActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$b$a$a, reason: collision with other inner class name */
                    public static final class C89369a implements Function2<InterfaceC3048a, Integer, Unit> {

                        /* renamed from: d */
                        public final /* synthetic */ CheckoutActivity f44449d;

                        /* renamed from: e */
                        public final /* synthetic */ String f44450e;

                        /* renamed from: f */
                        public final /* synthetic */ String f44451f;

                        /* compiled from: CheckoutActivity.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$b$a$a$a, reason: collision with other inner class name */
                        public static final class C89370a implements Function2<InterfaceC3048a, Integer, Unit> {

                            /* renamed from: d */
                            public final /* synthetic */ CheckoutActivity f44452d;

                            /* renamed from: e */
                            public final /* synthetic */ String f44453e;

                            /* renamed from: f */
                            public final /* synthetic */ String f44454f;

                            /* compiled from: CheckoutActivity.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$b$a$a$a$a, reason: collision with other inner class name */
                            public /* synthetic */ class C89371a extends FunctionReferenceImpl implements Function2<String, pa0, Unit> {
                                public C89371a(Object obj) {
                                    super(2, obj, CheckoutActivity.class, "openCreditCardApplicationWebView", "openCreditCardApplicationWebView(Ljava/lang/String;Lcom/bex/graphqlmodels/type/CreditCardType;)V", 0);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(String str, pa0 pa0Var) {
                                    invoke2(str, pa0Var);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(String p04, pa0 p14) {
                                    Intrinsics.checkNotNullParameter(p04, "p0");
                                    Intrinsics.checkNotNullParameter(p14, "p1");
                                    ((CheckoutActivity) this.receiver).openCreditCardApplicationWebView(p04, p14);
                                }
                            }

                            /* compiled from: CheckoutActivity.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            /* renamed from: com.eg.checkout.presentation.CheckoutActivity$a$a$b$a$a$a$b, reason: collision with other inner class name */
                            public /* synthetic */ class C89372b extends FunctionReferenceImpl implements Function0<Unit> {
                                public C89372b(Object obj) {
                                    super(0, obj, CheckoutActivity.class, "handleBackPress", "handleBackPress()V", 0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    ((CheckoutActivity) this.receiver).handleBackPress();
                                }
                            }

                            public C89370a(CheckoutActivity checkoutActivity, String str, String str2) {
                                this.f44452d = checkoutActivity;
                                this.f44453e = str;
                                this.f44454f = str2;
                            }

                            /* renamed from: a */
                            public final void m35610a(InterfaceC3048a interfaceC3048a, int i14) {
                                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(783169862, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutActivity.kt:295)");
                                }
                                this.f44452d.SignalLogger(interfaceC3048a, 0);
                                C33721b0 navController = this.f44452d.getNavController();
                                CheckoutActivity checkoutActivity = this.f44452d;
                                interfaceC3048a.mo12271u(-903985693);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(checkoutActivity);
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new C89371a(checkoutActivity);
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                Function2 function2 = (Function2) ((KFunction) objMo12199O);
                                String str = this.f44453e;
                                String str2 = this.f44454f;
                                CheckoutActivity checkoutActivity2 = this.f44452d;
                                interfaceC3048a.mo12271u(-903978830);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(checkoutActivity2);
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new C89372b(checkoutActivity2);
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a.mo12262r();
                                C60449w.m188848q(navController, function2, str, str2, (Function0) ((KFunction) objMo12199O2), interfaceC3048a, 0, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                m35610a(interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }
                        }

                        public C89369a(CheckoutActivity checkoutActivity, String str, String str2) {
                            this.f44449d = checkoutActivity;
                            this.f44450e = str;
                            this.f44451f = str2;
                        }

                        /* renamed from: a */
                        public final void m35609a(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1624058746, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutActivity.kt:287)");
                            }
                            C53482q.m167586b(new C53504v1[]{C66903q.m209721T().m167645d(this.f44449d.getTelemetryProvider()), C85668h.m269101f().m167645d(this.f44449d.getTelemetryProvider()), C37017b.m110585c().m167645d(this.f44449d.getCheckoutNavigator()), C37230g1.m111383c().m167645d(this.f44449d.getNetworkStatusProvider()), C37248l.m111398c().m167645d(this.f44449d.getCheckoutContextProvider()), C72891x.m229551c().m167645d(this.f44449d.getCheckoutTnlEvaluator())}, C76975c.m241308e(783169862, true, new C89370a(this.f44449d, this.f44450e, this.f44451f), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            m35609a(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }
                    }

                    public C89368a(CheckoutActivity checkoutActivity, String str, String str2) {
                        this.f44446d = checkoutActivity;
                        this.f44447e = str;
                        this.f44448f = str2;
                    }

                    /* renamed from: a */
                    public final void m35608a(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1465728210, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutActivity.kt:286)");
                        }
                        C33416e.f126056a.m99020b(C76975c.m241308e(-1624058746, true, new C89369a(this.f44446d, this.f44447e, this.f44448f), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        m35608a(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }
                }

                public b(CheckoutActivity checkoutActivity, String str, String str2) {
                    this.f44443d = checkoutActivity;
                    this.f44444e = str;
                    this.f44445f = str2;
                }

                /* renamed from: a */
                public final void m35607a(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
                    int i15;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i14 & 6) == 0) {
                        i15 = (interfaceC3048a.mo12268t(padding) ? 4 : 2) | i14;
                    } else {
                        i15 = i14;
                    }
                    if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(778287338, i15, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous>.<anonymous>.<anonymous> (CheckoutActivity.kt:281)");
                    }
                    C2774l3.m10993a(C1998d1.m7347j(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), padding), null, 0L, 0L, null, 0.0f, C76975c.m241308e(-1465728210, true, new C89368a(this.f44443d, this.f44444e, this.f44445f), interfaceC3048a, 54), interfaceC3048a, 1572864, 62);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                    m35607a(interfaceC2006f1, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public a(String str, EnumC54971t enumC54971t, CheckoutActivity checkoutActivity, String str2, String str3) {
                this.f44435d = str;
                this.f44436e = enumC54971t;
                this.f44437f = checkoutActivity;
                this.f44438g = str2;
                this.f44439h = str3;
            }

            /* renamed from: a */
            public final void m35603a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-967578520, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous>.<anonymous> (CheckoutActivity.kt:265)");
                }
                C2821u2.m11207a(C1991b2.m7287d(Modifier.INSTANCE, C2007f2.m7418f(InterfaceC2064y1.INSTANCE, interfaceC3048a, 6)), null, C76975c.m241308e(-806309245, true, new C89367a(this.f44435d, this.f44436e, this.f44437f), interfaceC3048a, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(778287338, true, new b(this.f44437f, this.f44438g, this.f44439h), interfaceC3048a, 54), interfaceC3048a, 384, 12582912, 131066);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m35603a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public C8906a(String str, EnumC54971t enumC54971t, CheckoutActivity checkoutActivity, String str2, String str3) {
            this.f44430d = str;
            this.f44431e = enumC54971t;
            this.f44432f = checkoutActivity;
            this.f44433g = str2;
            this.f44434h = str3;
        }

        /* renamed from: a */
        public final void m35602a(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSColorTheme eGDSColorThemeM63419a;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2096761983, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent.<anonymous> (CheckoutActivity.kt:262)");
            }
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(498876119);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a, 0);
            } else {
                interfaceC3048a.mo12271u(498876856);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C24469a.m72288b(eGDSColorThemeM63419a, null, false, C76975c.m241308e(-967578520, true, new a(this.f44430d, this.f44431e, this.f44432f, this.f44433g, this.f44434h), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m35602a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$Content$2$1", m123675f = "CheckoutActivity.kt", m123676l = {232}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$b */
    public static final class C8907b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44455d;

        /* renamed from: e */
        public final /* synthetic */ String f44456e;

        /* renamed from: f */
        public final /* synthetic */ CheckoutActivity f44457f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8907b(String str, CheckoutActivity checkoutActivity, Continuation<? super C8907b> continuation) {
            super(2, continuation);
            this.f44456e = str;
            this.f44457f = checkoutActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C8907b(this.f44456e, this.f44457f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44455d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f44456e.length() > 0) {
                    C85666f telemetryProvider = this.f44457f.getTelemetryProvider();
                    Log.Level level = Log.Level.INFO;
                    String sessionId = this.f44457f.getViewModel().m35645r3().getValue().getSessionId();
                    if (sessionId == null) {
                        sessionId = "";
                    }
                    CheckoutLoggingEvent.CheckoutNavigationEvent checkoutNavigationEvent = new CheckoutLoggingEvent.CheckoutNavigationEvent(sessionId, this.f44456e, true, false, this.f44457f.getViewModel().m35645r3().getValue().getLineOfBusiness().name());
                    this.f44455d = 1;
                    if (telemetryProvider.m269095e(level, checkoutNavigationEvent, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8907b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$SignalLogger$1$1", m123675f = "CheckoutActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$c */
    public static final class C8908c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44458d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f44459e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f44460f;

        /* renamed from: g */
        public final /* synthetic */ CheckoutActivity f44461g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8908c(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, CheckoutActivity checkoutActivity, Continuation<? super C8908c> continuation) {
            super(2, continuation);
            this.f44459e = interfaceC77835d;
            this.f44460f = interfaceC84103o0;
            this.f44461g = checkoutActivity;
        }

        /* renamed from: H */
        public static final Unit m35615H(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37266q0 c37266q0) {
            checkoutActivity.logSignalReceived(c37266q0, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: I */
        public static final Unit m35616I(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37269r0 c37269r0) {
            checkoutActivity.logSignalReceived(c37269r0, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: J */
        public static final Unit m35617J(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37263p0 c37263p0) {
            checkoutActivity.logSignalReceived(c37263p0, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: K */
        public static final Unit m35618K(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37287x0 c37287x0) {
            checkoutActivity.logSignalReceived(c37287x0, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: N */
        public static final Unit m35619N(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37214c1 c37214c1) {
            checkoutActivity.logSignalReceived(c37214c1, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: P */
        public static final Unit m35620P(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37281v0 c37281v0) {
            checkoutActivity.logSignalReceived(c37281v0, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: Q */
        public static final Unit m35621Q(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37293z0 c37293z0) {
            checkoutActivity.logSignalReceived(c37293z0, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: R */
        public static final Unit m35622R(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37210b1 c37210b1) {
            checkoutActivity.logSignalReceived(c37210b1, interfaceC84103o0);
            return Unit.f159932a;
        }

        /* renamed from: S */
        public static final Unit m35623S(CheckoutActivity checkoutActivity, InterfaceC84103o0 interfaceC84103o0, C37290y0 c37290y0) {
            checkoutActivity.logSignalReceived(c37290y0, interfaceC84103o0);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C8908c(this.f44459e, this.f44460f, this.f44461g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44458d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f44460f;
            final CheckoutActivity checkoutActivity = this.f44461g;
            Function1 function1 = new Function1() { // from class: com.eg.checkout.presentation.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35615H(checkoutActivity, interfaceC84103o0, (C37266q0) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37266q0.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o02 = this.f44460f;
            final CheckoutActivity checkoutActivity2 = this.f44461g;
            Function1 function12 = new Function1() { // from class: com.eg.checkout.presentation.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35616I(checkoutActivity2, interfaceC84103o02, (C37269r0) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37269r0.class), interfaceC84103o02, C84060e1.m264496c(), null, function12);
            InterfaceC77835d interfaceC77835d3 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o03 = this.f44460f;
            final CheckoutActivity checkoutActivity3 = this.f44461g;
            Function1 function13 = new Function1() { // from class: com.eg.checkout.presentation.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35617J(checkoutActivity3, interfaceC84103o03, (C37263p0) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(C37263p0.class), interfaceC84103o03, C84060e1.m264496c(), null, function13);
            InterfaceC77835d interfaceC77835d4 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o04 = this.f44460f;
            final CheckoutActivity checkoutActivity4 = this.f44461g;
            Function1 function14 = new Function1() { // from class: com.eg.checkout.presentation.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35618K(checkoutActivity4, interfaceC84103o04, (C37287x0) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(C37287x0.class), interfaceC84103o04, C84060e1.m264496c(), null, function14);
            InterfaceC77835d interfaceC77835d5 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o05 = this.f44460f;
            final CheckoutActivity checkoutActivity5 = this.f44461g;
            Function1 function15 = new Function1() { // from class: com.eg.checkout.presentation.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35619N(checkoutActivity5, interfaceC84103o05, (C37214c1) obj2);
                }
            };
            interfaceC77835d5.subscribe(Reflection.m123839c(C37214c1.class), interfaceC84103o05, C84060e1.m264496c(), null, function15);
            InterfaceC77835d interfaceC77835d6 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o06 = this.f44460f;
            final CheckoutActivity checkoutActivity6 = this.f44461g;
            Function1 function16 = new Function1() { // from class: com.eg.checkout.presentation.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35620P(checkoutActivity6, interfaceC84103o06, (C37281v0) obj2);
                }
            };
            interfaceC77835d6.subscribe(Reflection.m123839c(C37281v0.class), interfaceC84103o06, C84060e1.m264496c(), null, function16);
            InterfaceC77835d interfaceC77835d7 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o07 = this.f44460f;
            final CheckoutActivity checkoutActivity7 = this.f44461g;
            Function1 function17 = new Function1() { // from class: com.eg.checkout.presentation.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35621Q(checkoutActivity7, interfaceC84103o07, (C37293z0) obj2);
                }
            };
            interfaceC77835d7.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o07, C84060e1.m264496c(), null, function17);
            InterfaceC77835d interfaceC77835d8 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o08 = this.f44460f;
            final CheckoutActivity checkoutActivity8 = this.f44461g;
            Function1 function18 = new Function1() { // from class: com.eg.checkout.presentation.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35622R(checkoutActivity8, interfaceC84103o08, (C37210b1) obj2);
                }
            };
            interfaceC77835d8.subscribe(Reflection.m123839c(C37210b1.class), interfaceC84103o08, C84060e1.m264496c(), null, function18);
            InterfaceC77835d interfaceC77835d9 = this.f44459e;
            final InterfaceC84103o0 interfaceC84103o09 = this.f44460f;
            final CheckoutActivity checkoutActivity9 = this.f44461g;
            Function1 function19 = new Function1() { // from class: com.eg.checkout.presentation.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CheckoutActivity.C8908c.m35623S(checkoutActivity9, interfaceC84103o09, (C37290y0) obj2);
                }
            };
            interfaceC77835d9.subscribe(Reflection.m123839c(C37290y0.class), interfaceC84103o09, C84060e1.m264496c(), null, function19);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8908c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$handleBackPress$1", m123675f = "CheckoutActivity.kt", m123676l = {363}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$d */
    public static final class C8909d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44462d;

        public C8909d(Continuation<? super C8909d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8909d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44462d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f telemetryProvider = CheckoutActivity.this.getTelemetryProvider();
                Log.Level level = Log.Level.INFO;
                String sessionId = CheckoutActivity.this.getViewModel().m35645r3().getValue().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                CheckoutLoggingEvent.CheckoutNavigationEvent checkoutNavigationEvent = new CheckoutLoggingEvent.CheckoutNavigationEvent(sessionId, "onBackPressed", true, false, CheckoutActivity.this.getViewModel().m35645r3().getValue().getLineOfBusiness().name());
                this.f44462d = 1;
                if (telemetryProvider.m269095e(level, checkoutNavigationEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8909d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$logSignalReceived$1", m123675f = "CheckoutActivity.kt", m123676l = {479}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$e */
    public static final class C8910e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44464d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC37224f f44466f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8910e(AbstractC37224f abstractC37224f, Continuation<? super C8910e> continuation) {
            super(2, continuation);
            this.f44466f = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8910e(this.f44466f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44464d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f telemetryProvider = CheckoutActivity.this.getTelemetryProvider();
                Log.Level level = Log.Level.DEBUG;
                String sessionId = CheckoutActivity.this.getViewModel().m35645r3().getValue().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                String strName = CheckoutActivity.this.getViewModel().m35645r3().getValue().getLineOfBusiness().name();
                String topic = this.f44466f.getTopic();
                String simpleName = this.f44466f.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                CheckoutLoggingEvent.SignalReceivedEvent signalReceivedEvent = new CheckoutLoggingEvent.SignalReceivedEvent(sessionId, simpleName, this.f44466f.getPayload(), topic, false, false, strName, 48, null);
                this.f44464d = 1;
                if (telemetryProvider.m269095e(level, signalReceivedEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8910e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$onCreate$1", m123675f = "CheckoutActivity.kt", m123676l = {WebSocketProtocol.PAYLOAD_SHORT}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$f */
    public static final class C8911f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44467d;

        public C8911f(Continuation<? super C8911f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8911f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44467d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f telemetryProvider = CheckoutActivity.this.getTelemetryProvider();
                Log.Level level = Log.Level.INFO;
                AppState appState = AppState.CREATED;
                String sessionId = CheckoutActivity.this.getViewModel().m35645r3().getValue().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                CheckoutLoggingEvent.AppStateChangedEvent appStateChangedEvent = new CheckoutLoggingEvent.AppStateChangedEvent(sessionId, true, false, CheckoutActivity.this.getViewModel().m35645r3().getValue().getLineOfBusiness().name(), appState);
                this.f44467d = 1;
                if (telemetryProvider.m269095e(level, appStateChangedEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8911f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$onCreate$2", m123675f = "CheckoutActivity.kt", m123676l = {155}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$g */
    public static final class C8912g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44469d;

        /* renamed from: f */
        public final /* synthetic */ String f44471f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8912g(String str, Continuation<? super C8912g> continuation) {
            super(2, continuation);
            this.f44471f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8912g(this.f44471f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44469d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f telemetryProvider = CheckoutActivity.this.getTelemetryProvider();
                Log.Level level = Log.Level.INFO;
                String sessionId = CheckoutActivity.this.getViewModel().m35645r3().getValue().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                CheckoutLoggingEvent.ActivityOnCreateEvent activityOnCreateEvent = new CheckoutLoggingEvent.ActivityOnCreateEvent(true, false, sessionId, CheckoutActivity.this.getViewModel().m35645r3().getValue().getLineOfBusiness().name(), CheckoutActivity.this.getViewModel().m35643p3(), this.f44471f);
                this.f44469d = 1;
                if (telemetryProvider.m269095e(level, activityOnCreateEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8912g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$h */
    public static final class C8913h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ String f44473e;

        /* renamed from: f */
        public final /* synthetic */ String f44474f;

        public C8913h(String str, String str2) {
            this.f44473e = str;
            this.f44474f = str2;
        }

        /* renamed from: a */
        public final void m35629a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1152047391, i14, -1, "com.eg.checkout.presentation.CheckoutActivity.onCreate.<anonymous> (CheckoutActivity.kt:168)");
            }
            CheckoutActivity.this.Content(this.f44473e, this.f44474f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m35629a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/checkout/presentation/CheckoutActivity$i", "Landroidx/activity/s;", "", "handleOnBackPressed", "()V", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$i */
    public static final class C8914i extends AbstractC1524s {

        /* renamed from: a */
        public final /* synthetic */ boolean f44475a;

        /* renamed from: b */
        public final /* synthetic */ CheckoutActivity f44476b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8914i(boolean z14, CheckoutActivity checkoutActivity) {
            super(true);
            this.f44475a = z14;
            this.f44476b = checkoutActivity;
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackPressed() {
            if (this.f44475a && this.f44476b.isCheckoutScreenRoute()) {
                this.f44476b.getSignalProvider().publish(new C37212c("checkout", null, 2, null));
            } else {
                this.f44476b.handleBackPress();
            }
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$onPause$1", m123675f = "CheckoutActivity.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$j */
    public static final class C8915j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44477d;

        public C8915j(Continuation<? super C8915j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8915j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44477d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f telemetryProvider = CheckoutActivity.this.getTelemetryProvider();
                Log.Level level = Log.Level.INFO;
                AppState appState = AppState.PAUSED;
                String sessionId = CheckoutActivity.this.getViewModel().m35645r3().getValue().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                CheckoutLoggingEvent.AppStateChangedEvent appStateChangedEvent = new CheckoutLoggingEvent.AppStateChangedEvent(sessionId, true, false, CheckoutActivity.this.getViewModel().m35645r3().getValue().getLineOfBusiness().name(), appState);
                this.f44477d = 1;
                if (telemetryProvider.m269095e(level, appStateChangedEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8915j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$onResume$1", m123675f = "CheckoutActivity.kt", m123676l = {176}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$k */
    public static final class C8916k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44479d;

        public C8916k(Continuation<? super C8916k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8916k(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44479d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f telemetryProvider = CheckoutActivity.this.getTelemetryProvider();
                Log.Level level = Log.Level.INFO;
                AppState appState = AppState.RESUMED;
                String sessionId = CheckoutActivity.this.getViewModel().m35645r3().getValue().getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                CheckoutLoggingEvent.AppStateChangedEvent appStateChangedEvent = new CheckoutLoggingEvent.AppStateChangedEvent(sessionId, true, false, CheckoutActivity.this.getViewModel().m35645r3().getValue().getLineOfBusiness().name(), appState);
                this.f44479d = 1;
                if (telemetryProvider.m269095e(level, appStateChangedEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8916k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$screenshotSharing$1", m123675f = "CheckoutActivity.kt", m123676l = {320}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$l */
    public static final class C8917l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44481d;

        /* renamed from: f */
        public final /* synthetic */ String f44483f;

        /* compiled from: CheckoutActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.checkout.presentation.CheckoutActivity$l$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ CheckoutActivity f44484d;

            /* renamed from: e */
            public final /* synthetic */ String f44485e;

            public a(CheckoutActivity checkoutActivity, String str) {
                this.f44484d = checkoutActivity;
                this.f44485e = str;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                if (uri != null) {
                    CheckoutActivity checkoutActivity = this.f44484d;
                    Object objCallServiceToGetShareParams = checkoutActivity.getScreenshotSharingProviderConfirmation().callServiceToGetShareParams(this.f44485e, checkoutActivity, Constants.PAGE_NAME_ITIN_CONFIRMATION, true, continuation);
                    if (objCallServiceToGetShareParams == C23268a.m68194g()) {
                        return objCallServiceToGetShareParams;
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8917l(String str, Continuation<? super C8917l> continuation) {
            super(2, continuation);
            this.f44483f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutActivity.this.new C8917l(this.f44483f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44481d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Uri> interfaceC5625s0 = CheckoutActivity.this.getScreenshotSharingProviderConfirmation().getflowUriDetected();
                a aVar = new a(CheckoutActivity.this, this.f44483f);
                this.f44481d = 1;
                if (interfaceC5625s0.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8917l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivity$screenshotSharing$2", m123675f = "CheckoutActivity.kt", m123676l = {335}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$m */
    public static final class C8918m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44486d;

        /* renamed from: e */
        public /* synthetic */ Object f44487e;

        /* compiled from: CheckoutActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.checkout.presentation.CheckoutActivity$m$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f44489d;

            /* renamed from: e */
            public final /* synthetic */ CheckoutActivity f44490e;

            public a(InterfaceC84103o0 interfaceC84103o0, CheckoutActivity checkoutActivity) {
                this.f44489d = interfaceC84103o0;
                this.f44490e = checkoutActivity;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                String string;
                ShareParams shareParams = stateShareParams.getShareParams();
                if (shareParams != null) {
                    CheckoutActivity checkoutActivity = this.f44490e;
                    if (checkoutActivity.getScreenshotSharingProviderConfirmation().isVariant1()) {
                        checkoutActivity.getScreenshotSharingProviderConfirmation().showIntentWithText(checkoutActivity, shareParams, checkoutActivity.getViewModel().m35646s3());
                    } else if (checkoutActivity.getScreenshotSharingProviderConfirmation().isVariant2()) {
                        checkoutActivity.showShareBanner(shareParams);
                    }
                } else {
                    CheckoutActivity checkoutActivity2 = this.f44490e;
                    Exception error = stateShareParams.getError();
                    if (error == null || (string = error.getMessage()) == null) {
                        string = checkoutActivity2.getString(C9323R.string.error_message);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    checkoutActivity2.getScreenshotSharingProviderConfirmation().showInfoSnackBar(string, checkoutActivity2);
                }
                return Unit.f159932a;
            }
        }

        public C8918m(Continuation<? super C8918m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C8918m c8918m = CheckoutActivity.this.new C8918m(continuation);
            c8918m.f44487e = obj;
            return c8918m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44486d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f44487e;
                InterfaceC5605i0<StateShareParams> stateShareParams = CheckoutActivity.this.getScreenshotSharingProviderConfirmation().getStateShareParams();
                a aVar = new a(interfaceC84103o0, CheckoutActivity.this);
                this.f44486d = 1;
                if (stateShareParams.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C8918m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1$c;", "invoke", "()Landroidx/lifecycle/g1$c;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$n */
    public static final class C8919n extends Lambda implements Function0<C4095g1.c> {

        /* renamed from: d */
        public final /* synthetic */ ComponentActivity f44491d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8919n(ComponentActivity componentActivity) {
            super(0);
            this.f44491d = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4095g1.c invoke() {
            return this.f44491d.getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$o */
    public static final class C8920o extends Lambda implements Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ ComponentActivity f44492d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8920o(ComponentActivity componentActivity) {
            super(0);
            this.f44492d = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4098h1 invoke() {
            return this.f44492d.getViewModelStore();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.eg.checkout.presentation.CheckoutActivity$p */
    public static final class C8921p extends Lambda implements Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f44493d;

        /* renamed from: e */
        public final /* synthetic */ ComponentActivity f44494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8921p(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f44493d = function0;
            this.f44494e = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AbstractC78835a invoke() {
            AbstractC78835a abstractC78835a;
            Function0 function0 = this.f44493d;
            return (function0 == null || (abstractC78835a = (AbstractC78835a) function0.invoke()) == null) ? this.f44494e.getDefaultViewModelCreationExtras() : abstractC78835a;
        }
    }

    private final void CheckoutRootComponent(final String str, final EnumC54971t enumC54971t, final String str2, final String str3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(886181334);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC54971t) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(886181334, i15, -1, "com.eg.checkout.presentation.CheckoutActivity.CheckoutRootComponent (CheckoutActivity.kt:258)");
            }
            C46079q1.m145380b(getWindow(), false);
            AppThemeKt.AppTheme(C76975c.m241308e(-2096761983, true, new C8906a(str, enumC54971t, this, str2, str3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.checkout.presentation.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckoutActivity.CheckoutRootComponent$lambda$4(this.f44507d, str, enumC54971t, str2, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckoutRootComponent$lambda$4(CheckoutActivity checkoutActivity, String str, EnumC54971t enumC54971t, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        checkoutActivity.CheckoutRootComponent(str, enumC54971t, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Content(String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        final CheckoutActivity checkoutActivity;
        final String str4;
        final String str5;
        Bundle arguments;
        C33752u destination;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2007065608);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            checkoutActivity = this;
            str4 = str;
            str5 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2007065608, i15, -1, "com.eg.checkout.presentation.CheckoutActivity.Content (CheckoutActivity.kt:221)");
            }
            setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0));
            InterfaceC53426d3<C33744n> interfaceC53426d3M108294d = C36208j.m108294d(getNavController(), interfaceC3048aMo12172C, 0);
            C33744n c33744nContent$lambda$0 = Content$lambda$0(interfaceC53426d3M108294d);
            if (c33744nContent$lambda$0 == null || (destination = c33744nContent$lambda$0.getDestination()) == null || (str3 = destination.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String()) == null) {
                str3 = "";
            }
            C33744n c33744nContent$lambda$02 = Content$lambda$0(interfaceC53426d3M108294d);
            String string = (c33744nContent$lambda$02 == null || (arguments = c33744nContent$lambda$02.getArguments()) == null) ? null : arguments.getString("orderId");
            if (string != null) {
                screenshotSharing(string);
            }
            interfaceC3048aMo12172C.mo12271u(-1781045710);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str3) | interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C8907b(str3, this, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(str3, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            String str6 = str3;
            checkoutActivity = this;
            str4 = str;
            str5 = str2;
            checkoutActivity.CheckoutRootComponent(C85670j.m269106b(str6, interfaceC3048aMo12172C, 0), C85670j.m269105a(str6, interfaceC3048aMo12172C, 0), str4, str5, interfaceC3048aMo12172C, (i15 << 6) & 65408);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.checkout.presentation.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckoutActivity.Content$lambda$3(this.f44498d, str4, str5, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final C33744n Content$lambda$0(InterfaceC53426d3<C33744n> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$3(CheckoutActivity checkoutActivity, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        checkoutActivity.Content(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SignalLogger(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1845810437);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1845810437, i15, -1, "com.eg.checkout.presentation.CheckoutActivity.SignalLogger (CheckoutActivity.kt:404)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(325937247);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C8908c(interfaceC77835d, coroutineScope, this, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.checkout.presentation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckoutActivity.SignalLogger$lambda$7(this.f44496d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SignalLogger$lambda$7(CheckoutActivity checkoutActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        checkoutActivity.SignalLogger(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C8940p getViewModel() {
        return (C8940p) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPress() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C8909d(null), 3, null);
        getNavController().m100304w().clear();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCheckoutScreenRoute() {
        C33752u c33752uM100252C = getNavController().m100252C();
        return Intrinsics.m123810e(c33752uM100252C != null ? c33752uM100252C.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String() : null, AbstractC60450x.a.f240376c.getRoute());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logSignalReceived(AbstractC37224f signal, InterfaceC84103o0 scope) {
        C84086k.m264625d(scope, null, null, new C8910e(signal, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openCreditCardApplicationWebView(String url, pa0 creditCardType) {
        getResultLauncher().m77483a(getCheckoutNavigator().m35594d(this, url, creditCardType));
    }

    private final void registerForActivityResult() {
        setResultLauncher(registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.eg.checkout.presentation.c
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                CheckoutActivity.registerForActivityResult$lambda$5(this.f44502a, (ActivityResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForActivityResult$lambda$5(CheckoutActivity checkoutActivity, ActivityResult activityResult) {
        if (activityResult.m4785b() == -1) {
            checkoutActivity.getViewModel().m35636A3();
        }
    }

    private final void screenshotSharing(String orderId) {
        if (getScreenshotSharingProviderConfirmation().isEnableScreenshotSharing()) {
            ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = getScreenshotSharingProviderConfirmation();
            ContentResolver contentResolver = getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            screenshotSharingProviderConfirmation.startScreenshotDetector(contentResolver);
            C84086k.m264625d(C4151y.m18797a(this), null, null, new C8917l(orderId, null), 3, null);
            C84086k.m264625d(C4151y.m18797a(this), null, null, new C8918m(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareBanner(ShareParams params) {
        getViewModel().m35638C3(params);
        getViewModel().m35640E3(true);
    }

    @NotNull
    public final C62525f getCheckoutContextProvider() {
        C62525f c62525f = this.checkoutContextProvider;
        if (c62525f != null) {
            return c62525f;
        }
        Intrinsics.m123828w("checkoutContextProvider");
        return null;
    }

    @NotNull
    public final C8905a getCheckoutNavigator() {
        C8905a c8905a = this.checkoutNavigator;
        if (c8905a != null) {
            return c8905a;
        }
        Intrinsics.m123828w("checkoutNavigator");
        return null;
    }

    @NotNull
    public final C72889v getCheckoutTnlEvaluator() {
        C72889v c72889v = this.checkoutTnlEvaluator;
        if (c72889v != null) {
            return c72889v;
        }
        Intrinsics.m123828w("checkoutTnlEvaluator");
        return null;
    }

    @NotNull
    public final ConnectivityManager getConnectivityManager() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        Intrinsics.m123828w("connectivityManager");
        return null;
    }

    @NotNull
    public final C33721b0 getNavController() {
        C33721b0 c33721b0 = this.navController;
        if (c33721b0 != null) {
            return c33721b0;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final ConnectivityManager.NetworkCallback getNetworkCallback() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback != null) {
            return networkCallback;
        }
        Intrinsics.m123828w("networkCallback");
        return null;
    }

    @NotNull
    public final C62527h getNetworkStatusProvider() {
        C62527h c62527h = this.networkStatusProvider;
        if (c62527h != null) {
            return c62527h;
        }
        Intrinsics.m123828w("networkStatusProvider");
        return null;
    }

    @NotNull
    public final AbstractC26144b<Intent> getResultLauncher() {
        AbstractC26144b<Intent> abstractC26144b = this.resultLauncher;
        if (abstractC26144b != null) {
            return abstractC26144b;
        }
        Intrinsics.m123828w("resultLauncher");
        return null;
    }

    @NotNull
    public final ScreenshotSharingProviderConfirmation getScreenshotSharingProviderConfirmation() {
        ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = this.screenshotSharingProviderConfirmation;
        if (screenshotSharingProviderConfirmation != null) {
            return screenshotSharingProviderConfirmation;
        }
        Intrinsics.m123828w("screenshotSharingProviderConfirmation");
        return null;
    }

    @NotNull
    public final InterfaceC77835d getSignalProvider() {
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        if (interfaceC77835d != null) {
            return interfaceC77835d;
        }
        Intrinsics.m123828w("signalProvider");
        return null;
    }

    @NotNull
    public final C85666f getTelemetryProvider() {
        C85666f c85666f = this.telemetryProvider;
        if (c85666f != null) {
            return c85666f;
        }
        Intrinsics.m123828w("telemetryProvider");
        return null;
    }

    @Override // com.p063eg.checkout.presentation.Hilt_CheckoutActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        C1514l.m4777b(this, null, null, 3, null);
        super.onCreate(savedInstanceState);
        boolean zM35652y3 = getViewModel().m35652y3();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C8911f(null), 3, null);
        registerForActivityResult();
        getOnBackPressedDispatcher().m4804h(new C8914i(zM35652y3, this));
        getConnectivityManager().registerDefaultNetworkCallback(getNetworkCallback());
        String strM35651x3 = getViewModel().m35651x3();
        String checkoutUrl = getViewModel().m35645r3().getValue().getCheckoutUrl();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C8912g(strM35651x3, null), 3, null);
        getWindow().addFlags(Segment.SIZE);
        C21021e.m61612b(this, null, C76975c.m241306c(1152047391, true, new C8913h(strM35651x3, checkoutUrl)), 1, null);
    }

    @Override // com.p063eg.checkout.presentation.Hilt_CheckoutActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getResultLauncher().mo18043c();
        try {
            getConnectivityManager().unregisterNetworkCallback(getNetworkCallback());
        } catch (Exception unused) {
        }
        if (getScreenshotSharingProviderConfirmation().isEnableScreenshotSharing()) {
            getScreenshotSharingProviderConfirmation().clearObservers();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C8915j(null), 3, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C8916k(null), 3, null);
    }

    public final void setCheckoutContextProvider(@NotNull C62525f c62525f) {
        Intrinsics.checkNotNullParameter(c62525f, "<set-?>");
        this.checkoutContextProvider = c62525f;
    }

    public final void setCheckoutNavigator(@NotNull C8905a c8905a) {
        Intrinsics.checkNotNullParameter(c8905a, "<set-?>");
        this.checkoutNavigator = c8905a;
    }

    public final void setCheckoutTnlEvaluator(@NotNull C72889v c72889v) {
        Intrinsics.checkNotNullParameter(c72889v, "<set-?>");
        this.checkoutTnlEvaluator = c72889v;
    }

    public final void setConnectivityManager(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<set-?>");
        this.connectivityManager = connectivityManager;
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    public final void setNetworkCallback(@NotNull ConnectivityManager.NetworkCallback networkCallback) {
        Intrinsics.checkNotNullParameter(networkCallback, "<set-?>");
        this.networkCallback = networkCallback;
    }

    public final void setNetworkStatusProvider(@NotNull C62527h c62527h) {
        Intrinsics.checkNotNullParameter(c62527h, "<set-?>");
        this.networkStatusProvider = c62527h;
    }

    public final void setResultLauncher(@NotNull AbstractC26144b<Intent> abstractC26144b) {
        Intrinsics.checkNotNullParameter(abstractC26144b, "<set-?>");
        this.resultLauncher = abstractC26144b;
    }

    public final void setScreenshotSharingProviderConfirmation(@NotNull ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation) {
        Intrinsics.checkNotNullParameter(screenshotSharingProviderConfirmation, "<set-?>");
        this.screenshotSharingProviderConfirmation = screenshotSharingProviderConfirmation;
    }

    public final void setSignalProvider(@NotNull InterfaceC77835d interfaceC77835d) {
        Intrinsics.checkNotNullParameter(interfaceC77835d, "<set-?>");
        this.signalProvider = interfaceC77835d;
    }

    public final void setTelemetryProvider(@NotNull C85666f c85666f) {
        Intrinsics.checkNotNullParameter(c85666f, "<set-?>");
        this.telemetryProvider = c85666f;
    }

    public static /* synthetic */ void getResultLauncher$annotations() {
    }
}

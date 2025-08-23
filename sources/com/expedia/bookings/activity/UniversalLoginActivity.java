package com.expedia.bookings.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.result.ActivityResult;
import aw3.C5608k;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import b03.InterfaceC5835a;
import b23.C5899g;
import b23.C5924s0;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.data.user.UserStateManager;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.SharedUIProviderImplKt;
import com.expedia.bookings.universallogin.arkose.ArkoseService;
import com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.p148vm.UniversalLoginViewModel;
import com.expedia.profile.C17494R;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.expedia.universalloginv2.navigation.LoginNavigationGraphKt;
import com.expedia.universalloginv2.navigation.NavigationActions;
import com.expedia.universalloginv2.navigation.ULScreens;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationState;
import com.expedia.util.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.shareduicomponents.identity.common.C9308t0;
import com.p063eg.universal_login.p068ui.C9492R;
import d23.InterfaceC21207i;
import du3.C23268a;
import g03.C28687b;
import g23.MigrationParams;
import hz2.C33416e;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import p255g.C28658m;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import t03.EnumC71302d;
import t82.AbstractC71892i;
import t82.C71886c;
import t82.C71890g;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalLoginActivity.kt */
@Metadata(m122959d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u0090\u0001\b\u0007\u0018\u0000 ±\u00012\u00020\u0001:\u0002±\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0003J\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\u0011J\u000f\u0010\"\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010\u0003J)\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\b\u0010\u0013\u001a\u0004\u0018\u00010&H\u0017¢\u0006\u0004\b'\u0010(R(\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u007f\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001f\u0010\u000e\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R7\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u0093\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u0012\u0005\b\u009a\u0001\u0010\u0003\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R=\u0010\u009c\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u009b\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u0012\u0005\b¢\u0001\u0010\u0003\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R3\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u009b\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b£\u0001\u0010\u009d\u0001\u0012\u0005\b¥\u0001\u0010\u0003\u001a\u0006\b¤\u0001\u0010\u009f\u0001R3\u0010¦\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u009b\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¦\u0001\u0010\u009d\u0001\u0012\u0005\b¨\u0001\u0010\u0003\u001a\u0006\b§\u0001\u0010\u009f\u0001R'\u0010«\u0001\u001a\u0012\u0012\r\u0012\u000b ª\u0001*\u0004\u0018\u00010&0&0©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R6\u0010°\u0001\u001a!\u0012\u0016\u0012\u00140\u0004¢\u0006\u000f\b\u00ad\u0001\u0012\n\b®\u0001\u0012\u0005\b\b(¯\u0001\u0012\u0004\u0012\u00020\u00060\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010\u009d\u0001¨\u0006²\u0001"}, m122960d2 = {"Lcom/expedia/bookings/activity/UniversalLoginActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "pageLocation", "", "navigateToUniversalLoginV2", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "shouldShowUniversalLoginV2", "()Z", "showErrorDialogue", "Lcom/expedia/vm/UniversalLoginViewModel;", "viewModel", "redirectUrl", "setRedirectUrl", "(Lcom/expedia/vm/UniversalLoginViewModel;Ljava/lang/String;)V", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState$AuthenticateUser;", "data", "performLogin", "(Lcom/expedia/universalloginv2/provider/UserAuthenticationState$AuthenticateUser;)V", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "action", "navigateBasedOnULActions", "(Lcom/expedia/universalloginv2/navigation/NavigationActions;)V", "onResume", "showHybridLoginWithInitialAuthSDUI", "closeButtonClicked", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setPageLocation", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "getDeepLinkActionHandler", "()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "setDeepLinkActionHandler", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "getWebviewBuilderSource", "()Lcom/expedia/profile/webview/WebviewBuilderSource;", "setWebviewBuilderSource", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getBexApiContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setBexApiContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;", "ulNavigationActionHandler", "Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;", "getUlNavigationActionHandler", "()Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;", "setUlNavigationActionHandler", "(Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;)V", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "navigationProvider", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "getNavigationProvider", "()Lcom/expedia/universalloginv2/provider/NavigationProvider;", "setNavigationProvider", "(Lcom/expedia/universalloginv2/provider/NavigationProvider;)V", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onboardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "getOnboardingController", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "setOnboardingController", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;)V", "Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "arkoseService", "Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "getArkoseService", "()Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "setArkoseService", "(Lcom/expedia/bookings/universallogin/arkose/ArkoseService;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "setSystemEventLogger", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "userAuthenticationProvider", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "getUserAuthenticationProvider", "()Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "setUserAuthenticationProvider", "(Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;)V", "Ld23/i;", "uLPerformanceTrackerProvider", "Ld23/i;", "getULPerformanceTrackerProvider", "()Ld23/i;", "setULPerformanceTrackerProvider", "(Ld23/i;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "getCoroutineHelper", "()Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "setCoroutineHelper", "(Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;)V", "Lt82/g;", "oDPSAuthProvider", "Lt82/g;", "getODPSAuthProvider", "()Lt82/g;", "setODPSAuthProvider", "(Lt82/g;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/vm/UniversalLoginViewModel;", "com/expedia/bookings/activity/UniversalLoginActivity$onFinishListener$1", "onFinishListener", "Lcom/expedia/bookings/activity/UniversalLoginActivity$onFinishListener$1;", "Lkotlin/Function0;", "getShouldShowUniversalLoginV2", "Lkotlin/jvm/functions/Function0;", "getGetShouldShowUniversalLoginV2", "()Lkotlin/jvm/functions/Function0;", "setGetShouldShowUniversalLoginV2", "(Lkotlin/jvm/functions/Function0;)V", "getGetShouldShowUniversalLoginV2$annotations", "Lkotlin/Function1;", "openDeeplink", "Lkotlin/jvm/functions/Function1;", "getOpenDeeplink", "()Lkotlin/jvm/functions/Function1;", "setOpenDeeplink", "(Lkotlin/jvm/functions/Function1;)V", "getOpenDeeplink$annotations", "launchCoordinator", "getLaunchCoordinator", "getLaunchCoordinator$annotations", "terminateOnboarding", "getTerminateOnboarding", "getTerminateOnboarding$annotations", "Lf/b;", "kotlin.jvm.PlatformType", "webViewLauncher", "Lf/b;", "Lkotlin/ParameterName;", "name", "url", "launchWebView", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UniversalLoginActivity extends Hilt_UniversalLoginActivity {

    @NotNull
    public static final String BUNDLE_ARGS_KEY = "bundle-extra";

    @NotNull
    public static final String DEFAULT_VIEW_KEY = "ul-default-view";

    @NotNull
    public static final String HYBRID_LOGIN_FULLSCREEN_VIEW = "hybrid-login-full-screen";

    @NotNull
    public static final String PAGE_LOCATION_KEY = "source";

    @NotNull
    public static final String REDIRECT_URL = "redirect-url";

    @NotNull
    public static final String SET_PASSWORD_SCREEN = "set-password-screen";

    @NotNull
    public static final String SIGN_IN_VIEW = "sign-in";

    @NotNull
    public static final String SIGN_UP_VIEW = "sign-up";
    public ArkoseService arkoseService;
    public BexApiContextInputProvider bexApiContextInputProvider;
    public CoroutineHelper coroutineHelper;
    public DeepLinkActionHandler deepLinkActionHandler;

    @NotNull
    private final Function1<String, Unit> launchWebView;
    public NavigationProvider navigationProvider;
    public C71890g oDPSAuthProvider;
    public OnboardingController onboardingController;
    public SystemEventLogger systemEventLogger;
    public TnLEvaluator tnLEvaluator;
    public InterfaceC21207i uLPerformanceTrackerProvider;
    public ULNavigationActionHandler ulNavigationActionHandler;
    public UserAuthenticationProvider userAuthenticationProvider;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    @NotNull
    private final AbstractC26144b<Intent> webViewLauncher;
    public WebviewBuilderSource webviewBuilderSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private UniversalLoginActivity$onFinishListener$1 onFinishListener = new Function0<Unit>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity$onFinishListener$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public void invoke2() {
            this.this$0.finish();
        }
    };

    @NotNull
    private Function0<Boolean> getShouldShowUniversalLoginV2 = new Function0<Boolean>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity$getShouldShowUniversalLoginV2$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            return Boolean.valueOf(this.this$0.shouldShowUniversalLoginV2());
        }
    };

    @NotNull
    private Function1<? super String, Unit> openDeeplink = new Function1<String, Unit>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity$openDeeplink$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public void invoke2(String destinationUri) {
            Intrinsics.checkNotNullParameter(destinationUri, "destinationUri");
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.this$0.getDeepLinkActionHandler(), destinationUri, this.this$0, false, 4, null);
        }
    };

    @NotNull
    private final Function1<Boolean, Unit> launchCoordinator = new Function1() { // from class: com.expedia.bookings.activity.w
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return UniversalLoginActivity.launchCoordinator$lambda$1(this.f47333d, ((Boolean) obj).booleanValue());
        }
    };

    @NotNull
    private final Function1<Boolean, Unit> terminateOnboarding = new Function1() { // from class: com.expedia.bookings.activity.x
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return UniversalLoginActivity.terminateOnboarding$lambda$2(this.f47334d, ((Boolean) obj).booleanValue());
        }
    };

    /* compiled from: UniversalLoginActivity.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0011\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/activity/UniversalLoginActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "mContext", "Landroid/content/Context;", "bundle", "Landroid/os/Bundle;", "createArgumentsBundle", Element.JSON_PROPERTY_KEY, "", "value", "getDefaultView", CancelUrlParams.intent, "getBundle", "BUNDLE_ARGS_KEY", "DEFAULT_VIEW_KEY", "SIGN_IN_VIEW", "SIGN_UP_VIEW", "PAGE_LOCATION_KEY", "REDIRECT_URL", "HYBRID_LOGIN_FULLSCREEN_VIEW", "SET_PASSWORD_SCREEN", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Bundle getBundle(Intent intent) {
            return intent.getBundleExtra(UniversalLoginActivity.BUNDLE_ARGS_KEY);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getDefaultView(Intent intent) {
            String string;
            Bundle bundle = getBundle(intent);
            return (bundle == null || (string = bundle.getString(UniversalLoginActivity.DEFAULT_VIEW_KEY, UniversalLoginActivity.SIGN_IN_VIEW)) == null) ? UniversalLoginActivity.SIGN_IN_VIEW : string;
        }

        @JvmStatic
        @NotNull
        public final Bundle createArgumentsBundle(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Bundle bundle = new Bundle();
            bundle.putString(key, value);
            return bundle;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context mContext, Bundle bundle) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intent intent = new Intent(mContext, (Class<?>) UniversalLoginActivity.class);
            if (bundle != null) {
                intent.putExtra(UniversalLoginActivity.BUNDLE_ARGS_KEY, bundle);
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* compiled from: UniversalLoginActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$2", m123675f = "UniversalLoginActivity.kt", m123676l = {248}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$2 */
    public static final class C99342 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: UniversalLoginActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$2$1", m123675f = "UniversalLoginActivity.kt", m123676l = {249}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ UniversalLoginActivity this$0;

            /* compiled from: UniversalLoginActivity.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$2$1$1", m123675f = "UniversalLoginActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$2$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C893851 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ UniversalLoginActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C893851(UniversalLoginActivity universalLoginActivity, Continuation<? super C893851> continuation) {
                    super(2, continuation);
                    this.this$0 = universalLoginActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C893851 c893851 = new C893851(this.this$0, continuation);
                    c893851.Z$0 = ((Boolean) obj).booleanValue();
                    return c893851;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                    return invoke(bool.booleanValue(), continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    if (this.Z$0) {
                        this.this$0.showErrorDialogue();
                    }
                    return Unit.f159932a;
                }

                public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                    return ((C893851) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UniversalLoginActivity universalLoginActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = universalLoginActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i<Boolean> showFailureDialogue = this.this$0.getViewModel().getShowFailureDialogue();
                    C893851 c893851 = new C893851(this.this$0, null);
                    this.label = 1;
                    if (C5608k.m25696k(showFailureDialogue, c893851, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C99342(Continuation<? super C99342> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginActivity.this.new C99342(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                UniversalLoginActivity universalLoginActivity = UniversalLoginActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(universalLoginActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(universalLoginActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C99342) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalLoginActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$3", m123675f = "UniversalLoginActivity.kt", m123676l = {257}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$3 */
    public static final class C99353 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: UniversalLoginActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$3$1", m123675f = "UniversalLoginActivity.kt", m123676l = {258}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ UniversalLoginActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UniversalLoginActivity universalLoginActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = universalLoginActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<C5924s0> verifyWithArkoseCaptcha = this.this$0.getViewModel().getVerifyWithArkoseCaptcha();
                    final UniversalLoginActivity universalLoginActivity = this.this$0;
                    InterfaceC5606j<? super C5924s0> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.onCreate.3.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((C5924s0) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(C5924s0 c5924s0, Continuation<? super Unit> continuation) {
                            if (c5924s0 != null) {
                                UniversalLoginActivity universalLoginActivity2 = universalLoginActivity;
                                universalLoginActivity2.getArkoseService().verifyWithCaptcha(universalLoginActivity2, c5924s0.getSiteKey(), c5924s0.m26547b(), c5924s0.m26546a());
                                universalLoginActivity2.getViewModel().arkoseCaptchaShown();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (verifyWithArkoseCaptcha.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C99353(Continuation<? super C99353> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginActivity.this.new C99353(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                UniversalLoginActivity universalLoginActivity = UniversalLoginActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(universalLoginActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(universalLoginActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C99353) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalLoginActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$4", m123675f = "UniversalLoginActivity.kt", m123676l = {272}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$4 */
    public static final class C99364 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C99364(Continuation<? super C99364> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginActivity.this.new C99364(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<NavigationActions> ulActionsFlow = UniversalLoginActivity.this.getViewModel().getUlActionsFlow();
                final UniversalLoginActivity universalLoginActivity = UniversalLoginActivity.this;
                InterfaceC5606j<? super NavigationActions> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.onCreate.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((NavigationActions) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(NavigationActions navigationActions, Continuation<? super Unit> continuation) {
                        universalLoginActivity.navigateBasedOnULActions(navigationActions);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (ulActionsFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C99364) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalLoginActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.activity.UniversalLoginActivity$onCreate$5", m123675f = "UniversalLoginActivity.kt", m123676l = {279}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.activity.UniversalLoginActivity$onCreate$5 */
    public static final class C99375 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C99375(Continuation<? super C99375> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginActivity.this.new C99375(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<UserAuthenticationState> interfaceC5625s0AuthenticationState = UniversalLoginActivity.this.getUserAuthenticationProvider().authenticationState();
                final UniversalLoginActivity universalLoginActivity = UniversalLoginActivity.this;
                InterfaceC5606j<? super UserAuthenticationState> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.onCreate.5.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((UserAuthenticationState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(UserAuthenticationState userAuthenticationState, Continuation<? super Unit> continuation) {
                        if (userAuthenticationState instanceof UserAuthenticationState.AuthenticateUser) {
                            universalLoginActivity.performLogin((UserAuthenticationState.AuthenticateUser) userAuthenticationState);
                        } else {
                            if (Intrinsics.m123810e(userAuthenticationState, UserAuthenticationState.SignOut.INSTANCE)) {
                                Object objM224391e = universalLoginActivity.getODPSAuthProvider().m224391e(universalLoginActivity, continuation);
                                return objM224391e == C23268a.m68194g() ? objM224391e : Unit.f159932a;
                            }
                            if (userAuthenticationState != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0AuthenticationState.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C99375) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.expedia.bookings.activity.UniversalLoginActivity$onFinishListener$1] */
    public UniversalLoginActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(UniversalLoginViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.activity.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f47332d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        AbstractC26144b<Intent> abstractC26144bRegisterForActivityResult = registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.bookings.activity.y
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                UniversalLoginActivity.webViewLauncher$lambda$3(this.f47335a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(...)");
        this.webViewLauncher = abstractC26144bRegisterForActivityResult;
        this.launchWebView = new Function1() { // from class: com.expedia.bookings.activity.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UniversalLoginActivity.launchWebView$lambda$4(this.f47336d, (String) obj);
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final Bundle createArgumentsBundle(@NotNull String str, @NotNull String str2) {
        return INSTANCE.createArgumentsBundle(str, str2);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, Bundle bundle) {
        return INSTANCE.createIntent(context, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchCoordinator$lambda$1(UniversalLoginActivity universalLoginActivity, boolean z14) {
        universalLoginActivity.getOnboardingController().setShouldOpenHomeScreenOnFinish(z14);
        if (z14) {
            universalLoginActivity.getOnboardingController().onSectionEnd(universalLoginActivity);
        } else {
            universalLoginActivity.getOnboardingController().launchOnboarding(universalLoginActivity);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchWebView$lambda$4(UniversalLoginActivity universalLoginActivity, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        universalLoginActivity.webViewLauncher.m77483a(WebviewBuilderSource.DefaultImpls.provide$default(universalLoginActivity.getWebviewBuilderSource(), url, false, false, Constants.LOGIN_TOOLBAR_HIDE_JS, "UniversalLogin", 6, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBasedOnULActions(NavigationActions action) {
        if (action instanceof NavigationActions.OpenWebView) {
            this.launchWebView.invoke(((NavigationActions.OpenWebView) action).getUrl());
            return;
        }
        if (action instanceof NavigationActions.InitialAuthCloseClick) {
            closeButtonClicked();
        } else if (action instanceof NavigationActions.ScreenStartForPerformanceTracking) {
            getULPerformanceTrackerProvider().screenStart("app_account_signin_ul_shared_ui");
        } else if (action instanceof NavigationActions.ScreenStartForInteraction) {
            getULPerformanceTrackerProvider().componentReadyForInteraction("app_account_signin_ul_shared_ui", "universal_login");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToUniversalLoginV2(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(899366483);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(899366483, i15, -1, "com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2 (UniversalLoginActivity.kt:190)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(-2053913093, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2053913093, i16, -1, "com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2.<anonymous> (UniversalLoginActivity.kt:192)");
                    }
                    AbstractC53500u1<AbstractC71892i.GoogleConfig> abstractC53500u1M36561e = C9308t0.m36561e();
                    String string = UniversalLoginActivity.this.getString(C9869R.string.google_client_id);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C53504v1<AbstractC71892i.GoogleConfig> c53504v1M167645d = abstractC53500u1M36561e.m167645d(new AbstractC71892i.GoogleConfig(string));
                    AbstractC53500u1<AbstractC71892i.NaverConfig> abstractC53500u1M36562f = C9308t0.m36562f();
                    String string2 = UniversalLoginActivity.this.getString(C9869R.string.naver_client_id);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = UniversalLoginActivity.this.getString(C9869R.string.naver_idp_id);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    C53504v1[] c53504v1Arr = {c53504v1M167645d, abstractC53500u1M36562f.m167645d(new AbstractC71892i.NaverConfig(string2, string3, UniversalLoginActivity.this.getViewModel().getULInfoConfig().getBaseEndpointURL()))};
                    final String str2 = str;
                    final UniversalLoginActivity universalLoginActivity = UniversalLoginActivity.this;
                    C53482q.m167586b(c53504v1Arr, C76975c.m241308e(211347771, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(211347771, i17, -1, "com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2.<anonymous>.<anonymous> (UniversalLoginActivity.kt:201)");
                            }
                            String route = ULScreens.InitialAuth.INSTANCE.getRoute();
                            String str3 = str2;
                            ULNavigationActionHandler ulNavigationActionHandler = universalLoginActivity.getUlNavigationActionHandler();
                            BexApiContextInputProvider bexApiContextInputProvider = universalLoginActivity.getBexApiContextInputProvider();
                            NavigationProvider navigationProvider = universalLoginActivity.getNavigationProvider();
                            InterfaceC5597e0<NavigationActions> ulActionsFlow = universalLoginActivity.getViewModel().getUlActionsFlow();
                            UserAuthenticationProvider userAuthenticationProvider = universalLoginActivity.getUserAuthenticationProvider();
                            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(universalLoginActivity.getViewModel().getWebViewResultState(), null, interfaceC3048a3, 0, 1);
                            final UniversalLoginActivity universalLoginActivity2 = universalLoginActivity;
                            LoginNavigationGraphKt.LoginNavigationGraph(route, str3, ulNavigationActionHandler, bexApiContextInputProvider, navigationProvider, ulActionsFlow, userAuthenticationProvider, interfaceC53426d3M167615b, C76975c.m241308e(1914170795, true, new Function4<String, String, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2.1.1.1
                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(String str4, String str5, InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(str4, str5, interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(String migrationContext, String migrationStepIdentifier, InterfaceC3048a interfaceC3048a4, int i18) {
                                    int i19;
                                    Intrinsics.checkNotNullParameter(migrationContext, "migrationContext");
                                    Intrinsics.checkNotNullParameter(migrationStepIdentifier, "migrationStepIdentifier");
                                    if ((i18 & 6) == 0) {
                                        i19 = (interfaceC3048a4.mo12268t(migrationContext) ? 4 : 2) | i18;
                                    } else {
                                        i19 = i18;
                                    }
                                    if ((i18 & 48) == 0) {
                                        i19 |= interfaceC3048a4.mo12268t(migrationStepIdentifier) ? 32 : 16;
                                    }
                                    if ((i19 & 147) == 146 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(1914170795, i19, -1, "com.expedia.bookings.activity.UniversalLoginActivity.navigateToUniversalLoginV2.<anonymous>.<anonymous>.<anonymous> (UniversalLoginActivity.kt:211)");
                                    }
                                    UniversalLoginActivity universalLoginActivity3 = universalLoginActivity2;
                                    InterfaceC5835a universalLogin = universalLoginActivity3.getViewModel().getUniversalLogin();
                                    UniversalLoginViewModel viewModel = universalLoginActivity2.getViewModel();
                                    interfaceC3048a4.mo12271u(-238541288);
                                    boolean zMo12268t = interfaceC3048a4.mo12268t(viewModel);
                                    Object objMo12199O = interfaceC3048a4.mo12199O();
                                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new UniversalLoginActivity$navigateToUniversalLoginV2$1$1$1$1$1(viewModel);
                                        interfaceC3048a4.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a4.mo12262r();
                                    ComposablesKt.ContentView(universalLoginActivity3, UniversalLoginActivity.SET_PASSWORD_SCREEN, universalLogin, (Function1) ((KFunction) objMo12199O), new MigrationParams(migrationStepIdentifier, migrationContext), interfaceC3048a4, (MigrationParams.f106963c << 12) | 48, 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a3, 54), interfaceC3048a3, 100663296);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.activity.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UniversalLoginActivity.navigateToUniversalLoginV2$lambda$5(this.f47329d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToUniversalLoginV2$lambda$5(UniversalLoginActivity universalLoginActivity, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        universalLoginActivity.navigateToUniversalLoginV2(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performLogin(UserAuthenticationState.AuthenticateUser data) {
        C28687b c28687b = C28687b.f106446a;
        String successType = data.getSuccessType();
        if (successType == null) {
            successType = "";
        }
        c28687b.m85445j(EnumC71302d.valueOf(successType));
        c28687b.m85442g(data.getLoginScenarioType());
        c28687b.m85441f(data.getDestinationUri());
        IdentityProfile profile = data.getProfile();
        c28687b.m85444i(profile != null ? SharedUIProviderImplKt.toULProfile(profile) : null);
        IdentityLoyaltyMembershipInfo membershipInfo = data.getMembershipInfo();
        c28687b.m85443h(membershipInfo != null ? SharedUIProviderImplKt.toULLoyaltyMembershipInfo(membershipInfo) : null);
        getViewModel().authenticateUser(c28687b);
        getUserAuthenticationProvider().updateAuthenticationState(null);
        getNavigationProvider().resetOneKeyOriginNavigationFlag();
    }

    private final void setRedirectUrl(UniversalLoginViewModel viewModel, String redirectUrl) {
        if (redirectUrl != null) {
            viewModel.setRedirectUrl(redirectUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowUniversalLoginV2() {
        return TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.SHARED_UI_LOGIN_MIGRATION_FLOW_INITIAL_AUTH_ANDROID, false, 2, null) && !showHybridLoginWithInitialAuthSDUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorDialogue() {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(this);
        uDSAlertDialogBuilder.setTitle(C9492R.string.ul_error_page_title);
        uDSAlertDialogBuilder.setMessage(C9492R.string.ul_error_page_subtitle);
        uDSAlertDialogBuilder.setPositiveButton(C17494R.string.client_error_try_again_button_text, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.activity.a0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                UniversalLoginActivity.showErrorDialogue$lambda$7$lambda$6(this.f47300d, dialogInterface, i14);
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "with(...)");
        dialogInterfaceC1561cCreate.setCanceledOnTouchOutside(false);
        dialogInterfaceC1561cCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showErrorDialogue$lambda$7$lambda$6(UniversalLoginActivity universalLoginActivity, DialogInterface dialogInterface, int i14) {
        universalLoginActivity.getViewModel().universalLoginActionHandler(C5899g.f31077a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit terminateOnboarding$lambda$2(UniversalLoginActivity universalLoginActivity, boolean z14) {
        universalLoginActivity.getOnboardingController().setShouldOpenHomeScreenOnFinish(z14);
        universalLoginActivity.getOnboardingController().onOnboardingTerminated(universalLoginActivity);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void webViewLauncher$lambda$3(UniversalLoginActivity universalLoginActivity, ActivityResult activityResult) {
        universalLoginActivity.getViewModel().onWebViewActivityResult(activityResult.m4785b(), activityResult.m4784a());
    }

    public final void closeButtonClicked() {
        getViewModel().universalLoginActionHandler(C5899g.f31077a);
    }

    @NotNull
    public final ArkoseService getArkoseService() {
        ArkoseService arkoseService = this.arkoseService;
        if (arkoseService != null) {
            return arkoseService;
        }
        Intrinsics.m123828w("arkoseService");
        return null;
    }

    @NotNull
    public final BexApiContextInputProvider getBexApiContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.bexApiContextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("bexApiContextInputProvider");
        return null;
    }

    @NotNull
    public final CoroutineHelper getCoroutineHelper() {
        CoroutineHelper coroutineHelper = this.coroutineHelper;
        if (coroutineHelper != null) {
            return coroutineHelper;
        }
        Intrinsics.m123828w("coroutineHelper");
        return null;
    }

    @NotNull
    public final DeepLinkActionHandler getDeepLinkActionHandler() {
        DeepLinkActionHandler deepLinkActionHandler = this.deepLinkActionHandler;
        if (deepLinkActionHandler != null) {
            return deepLinkActionHandler;
        }
        Intrinsics.m123828w("deepLinkActionHandler");
        return null;
    }

    @NotNull
    public final Function0<Boolean> getGetShouldShowUniversalLoginV2() {
        return this.getShouldShowUniversalLoginV2;
    }

    @NotNull
    public final Function1<Boolean, Unit> getLaunchCoordinator() {
        return this.launchCoordinator;
    }

    @NotNull
    public final NavigationProvider getNavigationProvider() {
        NavigationProvider navigationProvider = this.navigationProvider;
        if (navigationProvider != null) {
            return navigationProvider;
        }
        Intrinsics.m123828w("navigationProvider");
        return null;
    }

    @NotNull
    public final C71890g getODPSAuthProvider() {
        C71890g c71890g = this.oDPSAuthProvider;
        if (c71890g != null) {
            return c71890g;
        }
        Intrinsics.m123828w("oDPSAuthProvider");
        return null;
    }

    @NotNull
    public final OnboardingController getOnboardingController() {
        OnboardingController onboardingController = this.onboardingController;
        if (onboardingController != null) {
            return onboardingController;
        }
        Intrinsics.m123828w("onboardingController");
        return null;
    }

    @NotNull
    public final Function1<String, Unit> getOpenDeeplink() {
        return this.openDeeplink;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        if (systemEventLogger != null) {
            return systemEventLogger;
        }
        Intrinsics.m123828w("systemEventLogger");
        return null;
    }

    @NotNull
    public final Function1<Boolean, Unit> getTerminateOnboarding() {
        return this.terminateOnboarding;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final InterfaceC21207i getULPerformanceTrackerProvider() {
        InterfaceC21207i interfaceC21207i = this.uLPerformanceTrackerProvider;
        if (interfaceC21207i != null) {
            return interfaceC21207i;
        }
        Intrinsics.m123828w("uLPerformanceTrackerProvider");
        return null;
    }

    @NotNull
    public final ULNavigationActionHandler getUlNavigationActionHandler() {
        ULNavigationActionHandler uLNavigationActionHandler = this.ulNavigationActionHandler;
        if (uLNavigationActionHandler != null) {
            return uLNavigationActionHandler;
        }
        Intrinsics.m123828w("ulNavigationActionHandler");
        return null;
    }

    @NotNull
    public final UserAuthenticationProvider getUserAuthenticationProvider() {
        UserAuthenticationProvider userAuthenticationProvider = this.userAuthenticationProvider;
        if (userAuthenticationProvider != null) {
            return userAuthenticationProvider;
        }
        Intrinsics.m123828w("userAuthenticationProvider");
        return null;
    }

    @NotNull
    public final UniversalLoginViewModel getViewModel() {
        return (UniversalLoginViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @NotNull
    public final WebviewBuilderSource getWebviewBuilderSource() {
        WebviewBuilderSource webviewBuilderSource = this.webviewBuilderSource;
        if (webviewBuilderSource != null) {
            return webviewBuilderSource;
        }
        Intrinsics.m123828w("webviewBuilderSource");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.SHARED_UI_LOGIN_MIGRATION_FLOW_INITIAL_AUTH_ANDROID, false, 2, null)) {
            C71886c.INSTANCE.m224369a().mo48942a(requestCode, resultCode, data);
        } else {
            getViewModel().onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.expedia.bookings.activity.Hilt_UniversalLoginActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().m4805i(this, new AbstractC1524s() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.onCreate.1
            {
                super(true);
            }

            @Override // androidx.view.AbstractC1524s
            public void handleOnBackPressed() {
                UniversalLoginActivity.this.getTerminateOnboarding().invoke(Boolean.valueOf(UniversalLoginActivity.this.getViewModel().isPageLocationOnboardingV2()));
                UniversalLoginActivity.this.finish();
            }
        });
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C99342(null), 3, null);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C99353(null), 3, null);
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C99364(null), 3, null);
        getNavigationProvider().resetState();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C99375(null), 3, null);
        getViewModel().onCreate(this.onFinishListener, this.launchWebView, this.openDeeplink, this.launchCoordinator, this.terminateOnboarding, this.getShouldShowUniversalLoginV2).invoke(this);
        SystemEventLogger.DefaultImpls.log$default(getSystemEventLogger(), new UserStateManager.UserStateManagerEvent(), C41076s.m123584f(TuplesKt.m122991a("EGEvent", "UniversalLoginActivity started")), null, 4, null);
    }

    @Override // com.expedia.bookings.activity.Hilt_UniversalLoginActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getViewModel().onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Bundle bundle;
        Bundle bundle2;
        super.onResume();
        Bundle extras = getIntent().getExtras();
        final String string = (extras == null || (bundle2 = extras.getBundle(BUNDLE_ARGS_KEY)) == null) ? null : bundle2.getString("source");
        setPageLocation(getViewModel(), string);
        UniversalLoginViewModel viewModel = getViewModel();
        Bundle extras2 = getIntent().getExtras();
        setRedirectUrl(viewModel, (extras2 == null || (bundle = extras2.getBundle(BUNDLE_ARGS_KEY)) == null) ? null : bundle.getString(REDIRECT_URL));
        AppThemeKt.setAppContent$default(this, null, C76975c.m241306c(1414221308, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.UniversalLoginActivity.onResume.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                String defaultView;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1414221308, i14, -1, "com.expedia.bookings.activity.UniversalLoginActivity.onResume.<anonymous> (UniversalLoginActivity.kt:175)");
                }
                if (UniversalLoginActivity.this.shouldShowUniversalLoginV2()) {
                    interfaceC3048a.mo12271u(-1232981281);
                    UniversalLoginActivity.this.navigateToUniversalLoginV2(string, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1232895845);
                    UniversalLoginActivity universalLoginActivity = UniversalLoginActivity.this;
                    Bundle extras3 = universalLoginActivity.getIntent().getExtras();
                    if (extras3 == null || (defaultView = extras3.getString(UniversalLoginActivity.DEFAULT_VIEW_KEY)) == null) {
                        Companion companion = UniversalLoginActivity.INSTANCE;
                        Intent intent = UniversalLoginActivity.this.getIntent();
                        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                        defaultView = companion.getDefaultView(intent);
                    }
                    String str = defaultView;
                    InterfaceC5835a universalLogin = UniversalLoginActivity.this.getViewModel().getUniversalLogin();
                    UniversalLoginViewModel viewModel2 = UniversalLoginActivity.this.getViewModel();
                    interfaceC3048a.mo12271u(791518880);
                    boolean zMo12268t = interfaceC3048a.mo12268t(viewModel2);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new UniversalLoginActivity$onResume$1$1$1(viewModel2);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    ComposablesKt.ContentView(universalLoginActivity, str, universalLogin, (Function1) ((KFunction) objMo12199O), null, interfaceC3048a, 24576, 0);
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setArkoseService(@NotNull ArkoseService arkoseService) {
        Intrinsics.checkNotNullParameter(arkoseService, "<set-?>");
        this.arkoseService = arkoseService;
    }

    public final void setBexApiContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    public final void setCoroutineHelper(@NotNull CoroutineHelper coroutineHelper) {
        Intrinsics.checkNotNullParameter(coroutineHelper, "<set-?>");
        this.coroutineHelper = coroutineHelper;
    }

    public final void setDeepLinkActionHandler(@NotNull DeepLinkActionHandler deepLinkActionHandler) {
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "<set-?>");
        this.deepLinkActionHandler = deepLinkActionHandler;
    }

    public final void setGetShouldShowUniversalLoginV2(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.getShouldShowUniversalLoginV2 = function0;
    }

    public final void setNavigationProvider(@NotNull NavigationProvider navigationProvider) {
        Intrinsics.checkNotNullParameter(navigationProvider, "<set-?>");
        this.navigationProvider = navigationProvider;
    }

    public final void setODPSAuthProvider(@NotNull C71890g c71890g) {
        Intrinsics.checkNotNullParameter(c71890g, "<set-?>");
        this.oDPSAuthProvider = c71890g;
    }

    public final void setOnboardingController(@NotNull OnboardingController onboardingController) {
        Intrinsics.checkNotNullParameter(onboardingController, "<set-?>");
        this.onboardingController = onboardingController;
    }

    public final void setOpenDeeplink(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.openDeeplink = function1;
    }

    public final void setPageLocation(@NotNull UniversalLoginViewModel viewModel, String pageLocation) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (pageLocation != null) {
            viewModel.setPageLocation(pageLocation);
        } else {
            viewModel.setPageLocation("");
        }
    }

    public final void setSystemEventLogger(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "<set-?>");
        this.systemEventLogger = systemEventLogger;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setULPerformanceTrackerProvider(@NotNull InterfaceC21207i interfaceC21207i) {
        Intrinsics.checkNotNullParameter(interfaceC21207i, "<set-?>");
        this.uLPerformanceTrackerProvider = interfaceC21207i;
    }

    public final void setUlNavigationActionHandler(@NotNull ULNavigationActionHandler uLNavigationActionHandler) {
        Intrinsics.checkNotNullParameter(uLNavigationActionHandler, "<set-?>");
        this.ulNavigationActionHandler = uLNavigationActionHandler;
    }

    public final void setUserAuthenticationProvider(@NotNull UserAuthenticationProvider userAuthenticationProvider) {
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "<set-?>");
        this.userAuthenticationProvider = userAuthenticationProvider;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setWebviewBuilderSource(@NotNull WebviewBuilderSource webviewBuilderSource) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "<set-?>");
        this.webviewBuilderSource = webviewBuilderSource;
    }

    public final boolean showHybridLoginWithInitialAuthSDUI() {
        String defaultView;
        Bundle extras = getIntent().getExtras();
        if (extras == null || (defaultView = extras.getString(DEFAULT_VIEW_KEY)) == null) {
            Companion companion = INSTANCE;
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            defaultView = companion.getDefaultView(intent);
        }
        return Intrinsics.m123810e(defaultView, HYBRID_LOGIN_FULLSCREEN_VIEW) && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.ENABLE_CONTEXTUAL_LOGIN_WITH_SHARED_UI_INITIAL_AUTH, false, 2, null);
    }

    public static /* synthetic */ void getGetShouldShowUniversalLoginV2$annotations() {
    }

    public static /* synthetic */ void getLaunchCoordinator$annotations() {
    }

    public static /* synthetic */ void getOpenDeeplink$annotations() {
    }

    public static /* synthetic */ void getTerminateOnboarding$annotations() {
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}

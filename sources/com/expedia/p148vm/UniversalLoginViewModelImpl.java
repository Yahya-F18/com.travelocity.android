package com.expedia.p148vm;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import b03.InterfaceC5835a;
import b23.AbstractC5920q0;
import b23.C5899g;
import b23.C5914n0;
import b23.C5916o0;
import b23.C5924s0;
import b23.LaunchWebViewAction;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.account.UserLoginClosedNotifier;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessFlags;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.LoggedInStateChangeHandler;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationSource;
import com.expedia.bookings.universallogin.UniversalLoginTelemetryProvider;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.p148vm.UniversalLoginViewModelImpl;
import com.expedia.universalloginv2.navigation.NavigationActions;
import com.expedia.util.ClearDataOnSignInFailureEvent;
import com.expedia.util.EmptyUserCookie;
import com.expedia.util.LoginProcessSystemEvent;
import du3.C23268a;
import g03.C28687b;
import g03.InterfaceC28686a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;
import t03.EnumC71302d;
import t03.InterfaceC71307i;
import t82.WebViewResult;
import v03.InterfaceC77010p;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalLoginViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0092\u0001By\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010.\u001a\u00020\"2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\"2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u001b\u00106\u001a\u00020\"2\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\"2\u0006\u00108\u001a\u00020,H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020*H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020*2\u0006\u00108\u001a\u00020,H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\"2\u0006\u0010B\u001a\u000204H\u0016¢\u0006\u0004\bC\u00107J\u0087\u0001\u0010L\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\"0F2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0D2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\"0F2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\"0F2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\"0F2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\"0F2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020*0DH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\"2\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\"H\u0016¢\u0006\u0004\bR\u0010&J\u0017\u0010U\u001a\u00020\"2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\"2\u0006\u0010-\u001a\u00020SH\u0016¢\u0006\u0004\bW\u0010VJ)\u0010]\u001a\u00020\"2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J!\u0010_\u001a\u00020\"2\u0006\u0010Z\u001a\u00020X2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\"H\u0016¢\u0006\u0004\ba\u0010&J\u000f\u0010b\u001a\u00020*H\u0016¢\u0006\u0004\bb\u0010<R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010c\u001a\u0004\bd\u0010eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010gR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010hR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010iR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010jR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010kR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010lR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010mR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010nR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010oR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010pR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010qR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010rR\u001c\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\"\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0w8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R \u0010}\u001a\b\u0012\u0004\u0012\u00020|0s8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b}\u0010v\u001a\u0004\b~\u0010\u007fR\u001f\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\"0D8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R#\u0010G\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\"0F8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bG\u0010\u0082\u0001R#\u0010H\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\"0F8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bH\u0010\u0082\u0001R#\u0010I\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\"0F8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bI\u0010\u0082\u0001R#\u0010J\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\"0F8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bJ\u0010\u0082\u0001R\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020*0D8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bK\u0010\u0081\u0001R\u0019\u0010\u0083\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0085\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0005\b\u008a\u0001\u00107R\u001c\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020*0s8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010vR#\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020*0s8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010v\u001a\u0005\b\u008d\u0001\u0010\u007fR\u001f\u0010\u008f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010s8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010vR&\u0010\u0090\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u00010s8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010v\u001a\u0005\b\u0091\u0001\u0010\u007f¨\u0006\u0093\u0001"}, m122960d2 = {"Lcom/expedia/vm/UniversalLoginViewModelImpl;", "Lcom/expedia/vm/UniversalLoginViewModel;", "Lb03/a;", "universalLogin", "Lcom/expedia/bookings/universallogin/LoggedInStateChangeHandler;", "loggedInStateChangeHandler", "Lv03/p;", "pageLocationProvider", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "oneKeyUser", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;", "telemetryProvider", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "privateDataUtil", "Lcom/expedia/bookings/account/UserLoginClosedNotifier;", "userLoginClosedNotifier", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "onboardingSplunkLogger", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessFlags;", "profileCompletenessFlags", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "ulConfigurationProvider", "<init>", "(Lb03/a;Lcom/expedia/bookings/universallogin/LoggedInStateChangeHandler;Lv03/p;Lcom/expedia/bookings/loyalty/OneKeyUser;Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Landroid/content/SharedPreferences;Lcom/expedia/bookings/itin/utils/PrivateDataUtil;Lcom/expedia/bookings/account/UserLoginClosedNotifier;Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessFlags;Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;)V", "Landroidx/appcompat/app/AppCompatActivity;", "context", "", "setUpOneTap", "(Landroidx/appcompat/app/AppCompatActivity;)V", "observeAuthenticationState", "()V", "", "Lokhttp3/Cookie;", "sessionCookies", "", "success", "Lg03/b;", "authState", "logEvent", "(Ljava/util/List;ZLg03/b;)V", "Lt03/v;", "event", "log", "(Lt03/v;)V", "", "destinationUri", "finish", "(Ljava/lang/String;)V", "state", "launchOneKeyUniversalOnboardingIfEligibleAndFinish", "(Lg03/b;)V", "shouldClearDataOnSignInFail", "()Z", "doesStateIndicateToShowOneKeyUniversalOnboarding", "(Lg03/b;)Z", "Lt03/i;", "getULInfoConfig", "()Lt03/i;", "pageLocation", "setPageLocation", "Lkotlin/Function0;", "onFinishListener", "Lkotlin/Function1;", "launchWebView", "openDeeplink", "launchCoordinator", "terminateOnboarding", "getShouldShowUniversalLoginV2", "onCreate", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;", "Lb23/q0;", "action", "universalLoginActionHandler", "(Lb23/q0;)V", "arkoseCaptchaShown", "Lg03/a;", "value", "onChanged", "(Lg03/a;)V", "authenticateUser", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onWebViewActivityResult", "(ILandroid/content/Intent;)V", "onDestroy", "isPageLocationOnboardingV2", "Lb03/a;", "getUniversalLogin", "()Lb03/a;", "Lcom/expedia/bookings/universallogin/LoggedInStateChangeHandler;", "Lv03/p;", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "Lcom/expedia/bookings/account/UserLoginClosedNotifier;", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessFlags;", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "Law3/e0;", "Lb23/s0;", "_verifyWithArkoseCaptcha", "Law3/e0;", "Law3/s0;", "verifyWithArkoseCaptcha", "Law3/s0;", "getVerifyWithArkoseCaptcha", "()Law3/s0;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "ulActionsFlow", "getUlActionsFlow", "()Law3/e0;", "onFinish", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "userDataFetched", "Z", "waitForSDKTimeout", "redirectUrl", "Ljava/lang/String;", "getRedirectUrl", "()Ljava/lang/String;", "setRedirectUrl", "_showFailureDialogue", "showFailureDialogue", "getShowFailureDialogue", "Lt82/o;", "_webViewResultState", "webViewResultState", "getWebViewResultState", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class UniversalLoginViewModelImpl extends UniversalLoginViewModel {

    @NotNull
    private static final String LIST_STATE = "LIST_NULL";

    @NotNull
    public static final String PAGE_IDENTIFIER_DEFAULT = "";

    @NotNull
    public static final String PAGE_IDENTIFIER_ONBOARDING_V2 = "SYSTEM";

    @NotNull
    private final InterfaceC5597e0<Boolean> _showFailureDialogue;

    @NotNull
    private final InterfaceC5597e0<C5924s0> _verifyWithArkoseCaptcha;

    @NotNull
    private final InterfaceC5597e0<WebViewResult> _webViewResultState;

    @NotNull
    private final CoroutineNetworkErrorHandler coroutineErrorHandler;
    private Function0<Boolean> getShouldShowUniversalLoginV2;
    private Function1<? super Boolean, Unit> launchCoordinator;
    private Function1<? super String, Unit> launchWebView;

    @NotNull
    private final LoggedInStateChangeHandler loggedInStateChangeHandler;
    private Function0<Unit> onFinish;

    @NotNull
    private final OnboardingSplunkLogger onboardingSplunkLogger;

    @NotNull
    private final OneKeyUser oneKeyUser;
    private Function1<? super String, Unit> openDeeplink;

    @NotNull
    private final InterfaceC77010p pageLocationProvider;

    @NotNull
    private final PrivateDataUtil privateDataUtil;

    @NotNull
    private final ProfileCompletenessFlags profileCompletenessFlags;
    private String redirectUrl;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final InterfaceC5597e0<Boolean> showFailureDialogue;

    @NotNull
    private final UniversalLoginTelemetryProvider telemetryProvider;
    private Function1<? super Boolean, Unit> terminateOnboarding;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC5597e0<NavigationActions> ulActionsFlow;

    @NotNull
    private final UniversalLoginConfigurationSource ulConfigurationProvider;

    @NotNull
    private final InterfaceC5835a universalLogin;
    private boolean userDataFetched;

    @NotNull
    private final UserLoginClosedNotifier userLoginClosedNotifier;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final InterfaceC5625s0<C5924s0> verifyWithArkoseCaptcha;
    private boolean waitForSDKTimeout;

    @NotNull
    private final InterfaceC5597e0<WebViewResult> webViewResultState;
    public static final int $stable = 8;

    /* compiled from: UniversalLoginViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.UniversalLoginViewModelImpl$launchOneKeyUniversalOnboardingIfEligibleAndFinish$1", m123675f = "UniversalLoginViewModelImpl.kt", m123676l = {290, 296}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.UniversalLoginViewModelImpl$launchOneKeyUniversalOnboardingIfEligibleAndFinish$1 */
    public static final class C183401 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C28687b $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183401(C28687b c28687b, Continuation<? super C183401> continuation) {
            super(2, continuation);
            this.$state = c28687b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginViewModelImpl.this.new C183401(this.$state, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b5, code lost:
        
            if (r13.mo279880fetchOneKeyUserDataIoAF18A(r12) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00e3, code lost:
        
            if (r13.mo279880fetchOneKeyUserDataIoAF18A(r12) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.UniversalLoginViewModelImpl.C183401.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183401) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalLoginViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.UniversalLoginViewModelImpl$observeAuthenticationState$1", m123675f = "UniversalLoginViewModelImpl.kt", m123676l = {170}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.UniversalLoginViewModelImpl$observeAuthenticationState$1 */
    public static final class C183411 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: UniversalLoginViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lg03/a;", "authState", "", "<anonymous>", "(Lg03/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.vm.UniversalLoginViewModelImpl$observeAuthenticationState$1$1", m123675f = "UniversalLoginViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.vm.UniversalLoginViewModelImpl$observeAuthenticationState$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC28686a, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UniversalLoginViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UniversalLoginViewModelImpl universalLoginViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = universalLoginViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC28686a interfaceC28686a, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC28686a, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC28686a interfaceC28686a = (InterfaceC28686a) this.L$0;
                this.this$0.onChanged(interfaceC28686a);
                this.this$0.profileCompletenessFlags.onLoginStateChanged(interfaceC28686a, this.this$0.tnLEvaluator);
                return Unit.f159932a;
            }
        }

        public C183411(Continuation<? super C183411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginViewModelImpl.this.new C183411(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<InterfaceC28686a> interfaceC5625s0Mo30882a = UniversalLoginViewModelImpl.this.getUniversalLogin().getAuthenticationMonitor().mo30882a();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(UniversalLoginViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5625s0Mo30882a, anonymousClass1, this) == objM68194g) {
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
            return ((C183411) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalLoginViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.UniversalLoginViewModelImpl$onChanged$2", m123675f = "UniversalLoginViewModelImpl.kt", m123676l = {191}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.UniversalLoginViewModelImpl$onChanged$2 */
    public static final class C183422 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Cookie> $sessionCookies;
        final /* synthetic */ InterfaceC28686a $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183422(InterfaceC28686a interfaceC28686a, List<Cookie> list, Continuation<? super C183422> continuation) {
            super(2, continuation);
            this.$value = interfaceC28686a;
            this.$sessionCookies = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(UniversalLoginViewModelImpl universalLoginViewModelImpl, InterfaceC28686a interfaceC28686a, List list) {
            universalLoginViewModelImpl.userDataFetched = true;
            C28687b c28687b = (C28687b) interfaceC28686a;
            universalLoginViewModelImpl.launchOneKeyUniversalOnboardingIfEligibleAndFinish(c28687b);
            SharedPreferences.Editor editorEdit = universalLoginViewModelImpl.sharedPreferences.edit();
            String strM85437b = c28687b.m85437b();
            editorEdit.putString(ShortJourneyConstants.SHORT_JOURNEY_UL_SCENARIO, strM85437b != null ? ULViewModelExtensionsKt.toLoginScenarioType(strM85437b) : null).apply();
            universalLoginViewModelImpl.logEvent(list, true, c28687b);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(UniversalLoginViewModelImpl universalLoginViewModelImpl, List list, InterfaceC28686a interfaceC28686a) {
            universalLoginViewModelImpl.logEvent(list, false, (C28687b) interfaceC28686a);
            universalLoginViewModelImpl.userStateManager.signOut("UniversalLoginViewModelImpl completionForUnAuthenticatedUser");
            if (universalLoginViewModelImpl.shouldClearDataOnSignInFail()) {
                universalLoginViewModelImpl.log(new ClearDataOnSignInFailureEvent());
                universalLoginViewModelImpl.privateDataUtil.clear();
            }
            universalLoginViewModelImpl.userDataFetched = true;
            C84086k.m264625d(C4089e1.m18680a(universalLoginViewModelImpl), null, null, new UniversalLoginViewModelImpl$onChanged$2$2$1(universalLoginViewModelImpl, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalLoginViewModelImpl.this.new C183422(this.$value, this.$sessionCookies, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LoggedInStateChangeHandler loggedInStateChangeHandler = UniversalLoginViewModelImpl.this.loggedInStateChangeHandler;
                final InterfaceC28686a interfaceC28686a = this.$value;
                C28687b c28687b = (C28687b) interfaceC28686a;
                final UniversalLoginViewModelImpl universalLoginViewModelImpl = UniversalLoginViewModelImpl.this;
                final List<Cookie> list = this.$sessionCookies;
                Function0<Unit> function0 = new Function0() { // from class: com.expedia.vm.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UniversalLoginViewModelImpl.C183422.invokeSuspend$lambda$0(universalLoginViewModelImpl, interfaceC28686a, list);
                    }
                };
                final UniversalLoginViewModelImpl universalLoginViewModelImpl2 = UniversalLoginViewModelImpl.this;
                final List<Cookie> list2 = this.$sessionCookies;
                final InterfaceC28686a interfaceC28686a2 = this.$value;
                Function0<Unit> function02 = new Function0() { // from class: com.expedia.vm.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UniversalLoginViewModelImpl.C183422.invokeSuspend$lambda$1(universalLoginViewModelImpl2, list2, interfaceC28686a2);
                    }
                };
                this.label = 1;
                if (loggedInStateChangeHandler.handleLoggedInState(c28687b, function0, function02, this) == objM68194g) {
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
            return ((C183422) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalLoginViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.vm.UniversalLoginViewModelImpl$onCreate$2 */
    public /* synthetic */ class C183432 extends FunctionReferenceImpl implements Function1<AppCompatActivity, Unit> {
        public C183432(Object obj) {
            super(1, obj, UniversalLoginViewModelImpl.class, "setUpOneTap", "setUpOneTap(Landroidx/appcompat/app/AppCompatActivity;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppCompatActivity appCompatActivity) {
            invoke2(appCompatActivity);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AppCompatActivity p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((UniversalLoginViewModelImpl) this.receiver).setUpOneTap(p04);
        }
    }

    public UniversalLoginViewModelImpl(@NotNull InterfaceC5835a universalLogin, @NotNull LoggedInStateChangeHandler loggedInStateChangeHandler, @NotNull InterfaceC77010p pageLocationProvider, @NotNull OneKeyUser oneKeyUser, @NotNull CoroutineNetworkErrorHandler coroutineErrorHandler, @NotNull UniversalLoginTelemetryProvider telemetryProvider, @NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull SharedPreferences sharedPreferences, @NotNull PrivateDataUtil privateDataUtil, @NotNull UserLoginClosedNotifier userLoginClosedNotifier, @NotNull OnboardingSplunkLogger onboardingSplunkLogger, @NotNull ProfileCompletenessFlags profileCompletenessFlags, @NotNull UniversalLoginConfigurationSource ulConfigurationProvider) {
        Intrinsics.checkNotNullParameter(universalLogin, "universalLogin");
        Intrinsics.checkNotNullParameter(loggedInStateChangeHandler, "loggedInStateChangeHandler");
        Intrinsics.checkNotNullParameter(pageLocationProvider, "pageLocationProvider");
        Intrinsics.checkNotNullParameter(oneKeyUser, "oneKeyUser");
        Intrinsics.checkNotNullParameter(coroutineErrorHandler, "coroutineErrorHandler");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(privateDataUtil, "privateDataUtil");
        Intrinsics.checkNotNullParameter(userLoginClosedNotifier, "userLoginClosedNotifier");
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "onboardingSplunkLogger");
        Intrinsics.checkNotNullParameter(profileCompletenessFlags, "profileCompletenessFlags");
        Intrinsics.checkNotNullParameter(ulConfigurationProvider, "ulConfigurationProvider");
        this.universalLogin = universalLogin;
        this.loggedInStateChangeHandler = loggedInStateChangeHandler;
        this.pageLocationProvider = pageLocationProvider;
        this.oneKeyUser = oneKeyUser;
        this.coroutineErrorHandler = coroutineErrorHandler;
        this.telemetryProvider = telemetryProvider;
        this.userStateManager = userStateManager;
        this.tnLEvaluator = tnLEvaluator;
        this.sharedPreferences = sharedPreferences;
        this.privateDataUtil = privateDataUtil;
        this.userLoginClosedNotifier = userLoginClosedNotifier;
        this.onboardingSplunkLogger = onboardingSplunkLogger;
        this.profileCompletenessFlags = profileCompletenessFlags;
        this.ulConfigurationProvider = ulConfigurationProvider;
        InterfaceC5597e0<C5924s0> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._verifyWithArkoseCaptcha = interfaceC5597e0M25784a;
        this.verifyWithArkoseCaptcha = interfaceC5597e0M25784a;
        this.ulActionsFlow = C5629u0.m25784a(NavigationActions.Default.INSTANCE);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.FALSE);
        this._showFailureDialogue = interfaceC5597e0M25784a2;
        this.showFailureDialogue = interfaceC5597e0M25784a2;
        InterfaceC5597e0<WebViewResult> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._webViewResultState = interfaceC5597e0M25784a3;
        this.webViewResultState = interfaceC5597e0M25784a3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean doesStateIndicateToShowOneKeyUniversalOnboarding(C28687b state) {
        return state.m85440e() == EnumC71302d.f285689d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish(String destinationUri) {
        if (!this.userDataFetched || this.waitForSDKTimeout) {
            return;
        }
        if (destinationUri == null) {
            destinationUri = getRedirectUrl();
        }
        Function0<Unit> function0 = null;
        if (destinationUri != null) {
            Function1<? super String, Unit> function1 = this.openDeeplink;
            if (function1 == null) {
                Intrinsics.m123828w("openDeeplink");
                function1 = null;
            }
            function1.invoke(destinationUri);
        }
        LoginProcessSystemEvent loginProcessSystemEvent = new LoginProcessSystemEvent();
        loginProcessSystemEvent.getData().put("event", "CLOSE_LOGIN");
        log(loginProcessSystemEvent);
        Function0<Unit> function02 = this.onFinish;
        if (function02 == null) {
            Intrinsics.m123828w("onFinish");
        } else {
            function0 = function02;
        }
        function0.invoke();
    }

    public static /* synthetic */ void finish$default(UniversalLoginViewModelImpl universalLoginViewModelImpl, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        universalLoginViewModelImpl.finish(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchOneKeyUniversalOnboardingIfEligibleAndFinish(C28687b state) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183401(state, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(C71320v event) {
        this.telemetryProvider.log(event, event.getData(), event.getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEvent(List<Cookie> sessionCookies, boolean success, C28687b authState) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("AUTHENTICATION");
        sb4.append(success ? "_SUCCESS" : "_FAILURE");
        LoginProcessSystemEvent loginProcessSystemEvent = new LoginProcessSystemEvent();
        loginProcessSystemEvent.getData().put("event", sb4.toString());
        loginProcessSystemEvent.getData().put("cookies", sessionCookies == null ? "NULL" : "NOTNULL");
        loginProcessSystemEvent.getData().put("method", authState.m85439d() != null ? "EXP_API" : "EXP_WEB");
        loginProcessSystemEvent.getData().put("memberInfo", authState.m85438c() != null ? "MEMBER_INFO_AVAILABLE" : "MEMBER_INFO_NOT_AVAILABLE");
        log(loginProcessSystemEvent);
    }

    private final void observeAuthenticationState() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183411(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpOneTap(AppCompatActivity context) {
        getUniversalLogin().mo26369b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldClearDataOnSignInFail() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.CLEAR_DATA_ON_SIGN_IN_FAIL, false, 2, null);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void arkoseCaptchaShown() {
        this._verifyWithArkoseCaptcha.setValue(null);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void authenticateUser(@NotNull InterfaceC28686a authState) {
        Intrinsics.checkNotNullParameter(authState, "authState");
        onChanged(authState);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public InterfaceC71307i getULInfoConfig() {
        return this.ulConfigurationProvider.get();
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public InterfaceC5597e0<NavigationActions> getUlActionsFlow() {
        return this.ulActionsFlow;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public InterfaceC5835a getUniversalLogin() {
        return this.universalLogin;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public InterfaceC5625s0<C5924s0> getVerifyWithArkoseCaptcha() {
        return this.verifyWithArkoseCaptcha;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public boolean isPageLocationOnboardingV2() {
        return Intrinsics.m123810e(this.pageLocationProvider.getCurrentPageLocation().name(), PAGE_IDENTIFIER_ONBOARDING_V2);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        getUniversalLogin().mo26368a(requestCode, resultCode, data);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public Function1<AppCompatActivity, Unit> onCreate(@NotNull Function0<Unit> onFinishListener, @NotNull Function1<? super String, Unit> launchWebView, @NotNull Function1<? super String, Unit> openDeeplink, @NotNull Function1<? super Boolean, Unit> launchCoordinator, @NotNull Function1<? super Boolean, Unit> terminateOnboarding, @NotNull Function0<Boolean> getShouldShowUniversalLoginV2) {
        Intrinsics.checkNotNullParameter(onFinishListener, "onFinishListener");
        Intrinsics.checkNotNullParameter(launchWebView, "launchWebView");
        Intrinsics.checkNotNullParameter(openDeeplink, "openDeeplink");
        Intrinsics.checkNotNullParameter(launchCoordinator, "launchCoordinator");
        Intrinsics.checkNotNullParameter(terminateOnboarding, "terminateOnboarding");
        Intrinsics.checkNotNullParameter(getShouldShowUniversalLoginV2, "getShouldShowUniversalLoginV2");
        this.onFinish = onFinishListener;
        this.launchWebView = launchWebView;
        this.openDeeplink = openDeeplink;
        this.launchCoordinator = launchCoordinator;
        this.terminateOnboarding = terminateOnboarding;
        this.getShouldShowUniversalLoginV2 = getShouldShowUniversalLoginV2;
        observeAuthenticationState();
        LoginProcessSystemEvent loginProcessSystemEvent = new LoginProcessSystemEvent();
        loginProcessSystemEvent.getData().put("event", "START_LOGIN");
        log(loginProcessSystemEvent);
        return new C183432(this);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void onDestroy() {
        onCleared();
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void onWebViewActivityResult(int resultCode, Intent data) {
        Function0<Boolean> function0 = this.getShouldShowUniversalLoginV2;
        if (function0 == null) {
            Intrinsics.m123828w("getShouldShowUniversalLoginV2");
            function0 = null;
        }
        if (function0.invoke().booleanValue()) {
            this._webViewResultState.setValue(new WebViewResult(data != null ? data.getStringExtra(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE) : null, data != null ? data.getStringExtra("state") : null, data != null ? data.getStringExtra(UniversalLoginWebViewClientViewModel.PARAM_KEY_LOGIN_TYPE) : null, data != null ? data.getStringExtra("error") : null, data != null ? data.getStringExtra("error_description") : null, null, resultCode, 32, null));
        } else {
            getUniversalLogin().mo26370c(resultCode, data);
        }
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void setPageLocation(@NotNull String pageLocation) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.pageLocationProvider.mo241395a(pageLocation);
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    public void universalLoginActionHandler(@NotNull AbstractC5920q0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Function1 function1 = null;
        if (action instanceof C5899g) {
            if (this.waitForSDKTimeout) {
                this.waitForSDKTimeout = false;
                finish$default(this, null, 1, null);
            } else {
                Function0<Unit> function0 = this.onFinish;
                if (function0 == null) {
                    Intrinsics.m123828w("onFinish");
                    function0 = null;
                }
                function0.invoke();
            }
            this.userLoginClosedNotifier.notifyClosed();
            Function1<? super Boolean, Unit> function12 = this.terminateOnboarding;
            if (function12 == null) {
                Intrinsics.m123828w("terminateOnboarding");
            } else {
                function1 = function12;
            }
            function1.invoke(Boolean.valueOf(isPageLocationOnboardingV2()));
            return;
        }
        if (action instanceof C5916o0) {
            this.waitForSDKTimeout = true;
            return;
        }
        if (action instanceof C5914n0) {
            this.waitForSDKTimeout = false;
            finish$default(this, null, 1, null);
            return;
        }
        if (!(action instanceof LaunchWebViewAction)) {
            if (action instanceof C5924s0) {
                this._verifyWithArkoseCaptcha.setValue(action);
                return;
            }
            return;
        }
        String url = ((LaunchWebViewAction) action).getUrl();
        if (url != null) {
            Function1<? super String, Unit> function13 = this.launchWebView;
            if (function13 == null) {
                Intrinsics.m123828w("launchWebView");
            } else {
                function1 = function13;
            }
            function1.invoke(url);
        }
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public InterfaceC5597e0<Boolean> getShowFailureDialogue() {
        return this.showFailureDialogue;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel
    @NotNull
    public InterfaceC5597e0<WebViewResult> getWebViewResultState() {
        return this.webViewResultState;
    }

    @Override // com.expedia.p148vm.UniversalLoginViewModel, androidx.view.InterfaceC4106k0
    public void onChanged(@NotNull InterfaceC28686a value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LoginProcessSystemEvent loginProcessSystemEvent = new LoginProcessSystemEvent();
        loginProcessSystemEvent.getData().put("event", "AUTHENTICATION_STATE_CHANGED");
        boolean z14 = value instanceof C28687b;
        loginProcessSystemEvent.getData().put("authState", z14 ? "LoggedIn" : "LoggedOut");
        log(loginProcessSystemEvent);
        if (z14) {
            List<Cookie> listMo26375h = getUniversalLogin().mo26375h();
            List<Cookie> list = listMo26375h;
            if (list == null || list.isEmpty()) {
                EmptyUserCookie emptyUserCookie = new EmptyUserCookie();
                emptyUserCookie.getData().put(LIST_STATE, String.valueOf(listMo26375h == null));
                log(emptyUserCookie);
            }
            C84086k.m264625d(C4089e1.m18680a(this), this.coroutineErrorHandler, null, new C183422(value, listMo26375h, null), 2, null);
        }
    }
}

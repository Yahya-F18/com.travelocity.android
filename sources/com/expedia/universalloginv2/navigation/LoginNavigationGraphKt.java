package com.expedia.universalloginv2.navigation;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.universalloginv2.navigation.LoginNavigationGraphKt;
import com.expedia.universalloginv2.navigation.NavigationActions;
import com.expedia.universalloginv2.navigation.ULScreens;
import com.expedia.universalloginv2.navigation.extentions.GenericExtesionKt;
import com.expedia.universalloginv2.navigation.extentions.NavigationExtensionKt;
import com.expedia.universalloginv2.provider.AccountMergeScreen;
import com.expedia.universalloginv2.provider.BackPress;
import com.expedia.universalloginv2.provider.ConfirmEmailScreen;
import com.expedia.universalloginv2.provider.ConfirmPasswordScreen;
import com.expedia.universalloginv2.provider.ConfirmPhoneScreen;
import com.expedia.universalloginv2.provider.Event;
import com.expedia.universalloginv2.provider.InputPhoneScreen;
import com.expedia.universalloginv2.provider.NavigationData;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.SetPasswordScreen;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationState;
import com.expedia.universalloginv2.provider.UserDetailScreen;
import com.expedia.universalloginv2.provider.VerifyOtpScreen;
import com.expedia.universalloginv2.provider.WebViewScreen;
import com.google.android.libraries.places.api.model.PlaceTypes;
import g82.InterfaceC29132d;
import h82.MigrationIdentifiers;
import i82.C33863f0;
import j82.C36259s;
import j82.IdentityUserAuthenticatorsListQueryParams;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import kotlin.AbstractC33731g0;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C33756y;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l82.C43271t;
import ma.AbstractC46506w0;
import md0.AccountMergeRequestContextInput;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.EnumC47821fm;
import md0.IdentityAddPhoneFormRequestInput;
import md0.IdentityAuthenticateByOTPFormRequestInput;
import md0.IdentityAuthenticateByPasswordFormRequestInput;
import md0.IdentityClientContext;
import md0.IdentityClientContextInput;
import md0.IdentityClientInfoInput;
import md0.IdentityUserDetailsFormRequestInput;
import md0.UserCommunicationConsentSectionRequestInput;
import md0.d73;
import md0.hk1;
import md0.ij1;
import md0.pj1;
import md0.y00;
import md0.zl2;
import nd3.EnumC54971t;
import o82.C57156p0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.UserDetailsAndConsentSubmitSuccessResponse;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import p251fw.IdentityRedirectionContext;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p658v0.C76975c;
import pw.IdentityMarkJourneyCompleteResponseFragment;
import s82.C68079x;
import t82.WebViewResult;
import w82.C79003n;
import w82.InterfaceC78995f;
import x72.C81773i0;
import y72.C84941q;
import y72.InterfaceC84932h;

/* compiled from: LoginNavigationGraph.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001a\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\u001f\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0017\u001a+\u0010 \u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b \u0010!\u001a+\u0010\"\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010!\u001a+\u0010$\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\u0005¢\u0006\u0004\b$\u0010!\u001a!\u0010%\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&\u001a)\u0010'\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010(\u001a+\u0010)\u001a\u00020\u0012*\u00020\u001c2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b)\u0010*\u001a!\u0010+\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b+\u0010,\u001a+\u0010-\u001a\u00020\u0012*\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b-\u0010.\u001a%\u00101\u001a\u00020\u00122\u0006\u00100\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b1\u00102\u001a%\u00104\u001a\u00020\u00122\u0006\u00100\u001a\u0002032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b4\u00105\u001a\u001b\u00106\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b6\u0010\u0017\u001a\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109\u001a\u0017\u0010;\u001a\u00020:2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b;\u0010<\u001a!\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020=2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010F\u001a\u00020E2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u0000H\u0007¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010J\u001a\u00020\u00002\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010K¨\u0006L"}, m122960d2 = {"", "startScreen", "pageLocation", "Lg82/d;", "actionHandler", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "navigationProvider", "Law3/e0;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "navigationActionsFlow", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "userAuthenticationProvider", "Ln0/d3;", "Lt82/o;", "webViewResultState", "Lkotlin/Function2;", "", "navigateToSDUI", "LoginNavigationGraph", "(Ljava/lang/String;Ljava/lang/String;Lg82/d;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/universalloginv2/provider/NavigationProvider;Law3/e0;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;Ln0/d3;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "initialAuthCloseClicked", "(Law3/e0;)V", "Lcom/expedia/universalloginv2/provider/WebViewScreen;", "result", "navigateToWebView", "(Law3/e0;Lcom/expedia/universalloginv2/provider/WebViewScreen;)V", "Li7/y;", "initialAuthScreen", "(Li7/y;Lg82/d;Law3/e0;Ln0/d3;)V", "startInitialAuthTracking", "confirmEmailScreen", "(Li7/y;Lg82/d;Ljava/lang/String;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "confirmPasswordScreen", "contextInputProvider", "verifyOtp", "accountMergeScreen", "(Li7/y;Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;)V", "userDetailScreen", "(Li7/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;)V", "setPasswordScreen", "(Li7/y;Lkotlin/jvm/functions/Function4;)V", "confirmPhoneNumber", "(Li7/y;Lg82/d;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "inputPhoneNumber", "(Li7/y;Lg82/d;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Ljava/lang/String;)V", "Lw82/f;", "action", "onUserDetailsAction", "(Lw82/f;Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;)V", "Ly72/h;", "onActionMergeScreen", "(Ly72/h;Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;)V", "resetNavigation", "Lmd0/qj1;", "getIdentityClientContext", "()Lmd0/qj1;", "Lmd0/zl2;", "getPageLocation", "(Ljava/lang/String;)Lmd0/zl2;", "Lmd0/u40;", "contextInput", "Lmd0/sj1;", "getIdentityClientInfoInput", "(Lmd0/u40;Ljava/lang/String;)Lmd0/sj1;", "Li7/p;", "navController", PlaceTypes.ROUTE, "", "checkBackStack", "(Li7/p;Ljava/lang/String;Landroidx/compose/runtime/a;I)Z", "Lmd0/fm;", "authStepIdentifier", "getSuccessType", "(Lmd0/fm;)Ljava/lang/String;", "universalloginv2_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LoginNavigationGraphKt {

    /* compiled from: LoginNavigationGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47821fm.values().length];
            try {
                iArr[EnumC47821fm.f191166i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47821fm.f191167j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47821fm.f191168k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC47821fm.f191169l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: LoginNavigationGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt$accountMergeScreen$1 */
    public static final class C182921 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ NavigationProvider $navigationProvider;
        final /* synthetic */ UserAuthenticationProvider $userAuthenticationProvider;

        public C182921(NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider) {
            this.$navigationProvider = navigationProvider;
            this.$userAuthenticationProvider = userAuthenticationProvider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider, InterfaceC84932h action) {
            Intrinsics.checkNotNullParameter(action, "action");
            LoginNavigationGraphKt.onActionMergeScreen(action, navigationProvider, userAuthenticationProvider);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1704398141, i14, -1, "com.expedia.universalloginv2.navigation.accountMergeScreen.<anonymous> (LoginNavigationGraph.kt:363)");
            }
            Bundle arguments = backStackEntry.getArguments();
            String string = arguments != null ? arguments.getString(ULScreensKt.SCENARIO) : null;
            Bundle arguments2 = backStackEntry.getArguments();
            String string2 = arguments2 != null ? arguments2.getString(ULScreensKt.CMS_TOKEN) : null;
            Bundle arguments3 = backStackEntry.getArguments();
            String string3 = arguments3 != null ? arguments3.getString(ULScreensKt.AUTH_STEP_VARIANT) : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion2.m146518b(string2);
            AbstractC46506w0.Present presentM146518b2 = companion2.m146518b(string3);
            AbstractC46506w0.Present presentM146518b3 = companion2.m146518b(LoginNavigationGraphKt.getIdentityClientContext());
            AbstractC46506w0.Present presentM146518b4 = companion2.m146518b(null);
            ij1.Companion companion3 = ij1.INSTANCE;
            if (string == null) {
                string = "";
            }
            AbstractC46506w0.Present presentM146518b5 = companion2.m146518b(new AccountMergeRequestContextInput(presentM146518b, presentM146518b2, presentM146518b3, presentM146518b4, companion2.m146518b(companion3.m151646a(string))));
            interfaceC3048a.mo12271u(590145496);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navigationProvider) | interfaceC3048a.mo12203Q(this.$userAuthenticationProvider);
            final NavigationProvider navigationProvider = this.$navigationProvider;
            final UserAuthenticationProvider userAuthenticationProvider = this.$userAuthenticationProvider;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.universalloginv2.navigation.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginNavigationGraphKt.C182921.invoke$lambda$1$lambda$0(navigationProvider, userAuthenticationProvider, (InterfaceC84932h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C84941q.m267187b(presentM146518b5, null, null, null, null, false, null, null, null, companion, true, (Function1) objMo12199O, interfaceC3048a, 805306368, 6, 510);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LoginNavigationGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt$initialAuthScreen$1 */
    public static final class C182961 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC29132d $actionHandler;
        final /* synthetic */ InterfaceC5597e0<NavigationActions> $navigationActionsFlow;
        final /* synthetic */ InterfaceC53426d3<WebViewResult> $webViewResultState;

        public C182961(InterfaceC5597e0<NavigationActions> interfaceC5597e0, InterfaceC29132d interfaceC29132d, InterfaceC53426d3<WebViewResult> interfaceC53426d3) {
            this.$navigationActionsFlow = interfaceC5597e0;
            this.$actionHandler = interfaceC29132d;
            this.$webViewResultState = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC5597e0 interfaceC5597e0) {
            interfaceC5597e0.setValue(NavigationActions.ScreenStartForInteraction.INSTANCE);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1611460609, i14, -1, "com.expedia.universalloginv2.navigation.initialAuthScreen.<anonymous> (LoginNavigationGraph.kt:239)");
            }
            LoginNavigationGraphKt.startInitialAuthTracking(this.$navigationActionsFlow);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(zl2.f207724t)));
            InterfaceC29132d interfaceC29132d = this.$actionHandler;
            interfaceC3048a.mo12271u(-1462838221);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navigationActionsFlow);
            final InterfaceC5597e0<NavigationActions> interfaceC5597e0 = this.$navigationActionsFlow;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.universalloginv2.navigation.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginNavigationGraphKt.C182961.invoke$lambda$1$lambda$0(interfaceC5597e0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C81773i0.m258972b(null, presentM146518b, null, null, null, false, null, null, null, interfaceC29132d, (Function0) objMo12199O, this.$webViewResultState, interfaceC3048a, 0, 0, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LoginNavigationGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt$userDetailScreen$1 */
    public static final class C182991 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ BexApiContextInputProvider $bexApiContextInputProvider;
        final /* synthetic */ NavigationProvider $navigationProvider;
        final /* synthetic */ C33756y $this_userDetailScreen;
        final /* synthetic */ UserAuthenticationProvider $userAuthenticationProvider;

        public C182991(BexApiContextInputProvider bexApiContextInputProvider, NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider, C33756y c33756y) {
            this.$bexApiContextInputProvider = bexApiContextInputProvider;
            this.$navigationProvider = navigationProvider;
            this.$userAuthenticationProvider = userAuthenticationProvider;
            this.$this_userDetailScreen = c33756y;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider, InterfaceC78995f action) {
            Intrinsics.checkNotNullParameter(action, "action");
            LoginNavigationGraphKt.onUserDetailsAction(action, navigationProvider, userAuthenticationProvider);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
            Object objM122974b;
            d73 d73Var;
            Object objM122974b2;
            EnumC47821fm enumC47821fm;
            Object objM122974b3;
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-763498055, i14, -1, "com.expedia.universalloginv2.navigation.userDetailScreen.<anonymous> (LoginNavigationGraph.kt:405)");
            }
            Bundle arguments = backStackEntry.getArguments();
            d73 d73Var2 = null;
            String string = arguments != null ? arguments.getString(ULScreensKt.SCENARIO) : null;
            Bundle arguments2 = backStackEntry.getArguments();
            String string2 = arguments2 != null ? arguments2.getString(ULScreensKt.CMS_TOKEN) : null;
            Bundle arguments3 = backStackEntry.getArguments();
            String string3 = arguments3 != null ? arguments3.getString(ULScreensKt.AUTH_STEP_VARIANT) : null;
            Bundle arguments4 = backStackEntry.getArguments();
            String string4 = arguments4 != null ? arguments4.getString(ULScreensKt.AUTH_STEP_IDENTIFIER) : null;
            ContextInput contextInput = this.$bexApiContextInputProvider.getContextInput();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(string2 == null ? "" : string2);
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(string3 == null ? "" : string3);
            if (string != null) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM122974b = Result.m122974b(d73.valueOf(string));
                } catch (Throwable th4) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM122974b = Result.m122974b(ResultKt.m122983a(th4));
                }
                d73 d73Var3 = d73.f189687o;
                if (Result.m122979g(objM122974b)) {
                    objM122974b = d73Var3;
                }
                d73Var = (d73) objM122974b;
            } else {
                d73Var = null;
            }
            AbstractC46506w0.Present presentM146518b3 = companion.m146518b(new IdentityUserDetailsFormRequestInput(presentM146518b, presentM146518b2, companion.m146518b(d73Var)));
            AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b4 = companion4.m146518b(new UserCommunicationConsentSectionRequestInput(companion4.m146518b(string3), companion4.m146518b(LoginNavigationGraphKt.getIdentityClientContext())));
            if (string2 == null) {
                string2 = "";
            }
            if (string4 != null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM122974b2 = Result.m122974b(EnumC47821fm.valueOf(string4));
                } catch (Throwable th5) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM122974b2 = Result.m122974b(ResultKt.m122983a(th5));
                }
                EnumC47821fm enumC47821fm2 = EnumC47821fm.f191170m;
                if (Result.m122979g(objM122974b2)) {
                    objM122974b2 = enumC47821fm2;
                }
                enumC47821fm = (EnumC47821fm) objM122974b2;
            } else {
                enumC47821fm = null;
            }
            if (string != null) {
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    objM122974b3 = Result.m122974b(d73.valueOf(string));
                } catch (Throwable th6) {
                    Result.Companion companion8 = Result.INSTANCE;
                    objM122974b3 = Result.m122974b(ResultKt.m122983a(th6));
                }
                Object obj = d73.f189687o;
                boolean zM122979g = Result.m122979g(objM122974b3);
                Object obj2 = objM122974b3;
                if (zM122979g) {
                    obj2 = obj;
                }
                d73Var2 = (d73) obj2;
            }
            MigrationIdentifiers migrationIdentifiers = new MigrationIdentifiers(enumC47821fm, string3, string2, d73Var2);
            interfaceC3048a.mo12271u(1884165513);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navigationProvider) | interfaceC3048a.mo12203Q(this.$userAuthenticationProvider);
            final NavigationProvider navigationProvider = this.$navigationProvider;
            final UserAuthenticationProvider userAuthenticationProvider = this.$userAuthenticationProvider;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.universalloginv2.navigation.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginNavigationGraphKt.C182991.invoke$lambda$7$lambda$6(navigationProvider, userAuthenticationProvider, (InterfaceC78995f) obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C79003n.m247963j(contextInput, presentM146518b3, presentM146518b4, migrationIdentifiers, null, null, null, (Function1) objMo12199O, interfaceC3048a, MigrationIdentifiers.f118498e << 9, 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void LoginNavigationGraph(@NotNull final String startScreen, final String str, @NotNull final InterfaceC29132d actionHandler, @NotNull final BexApiContextInputProvider bexApiContextInputProvider, @NotNull final NavigationProvider navigationProvider, @NotNull final InterfaceC5597e0<NavigationActions> navigationActionsFlow, @NotNull final UserAuthenticationProvider userAuthenticationProvider, @NotNull final InterfaceC53426d3<WebViewResult> webViewResultState, @NotNull final Function4<? super String, ? super String, ? super InterfaceC3048a, ? super Integer, Unit> navigateToSDUI, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        Object obj;
        CoroutineContext coroutineContext;
        InterfaceC5597e0<NavigationActions> interfaceC5597e0;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(startScreen, "startScreen");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(navigationActionsFlow, "navigationActionsFlow");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        Intrinsics.checkNotNullParameter(webViewResultState, "webViewResultState");
        Intrinsics.checkNotNullParameter(navigateToSDUI, "navigateToSDUI");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1713851840);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(startScreen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bexApiContextInputProvider) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(navigationProvider) : interfaceC3048aMo12172C.mo12203Q(navigationProvider) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigationActionsFlow) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= (i14 & 2097152) == 0 ? interfaceC3048aMo12172C.mo12268t(userAuthenticationProvider) : interfaceC3048aMo12172C.mo12203Q(userAuthenticationProvider) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(webViewResultState) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToSDUI) ? 67108864 : 33554432;
        }
        int i16 = i15;
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC5597e0 = navigationActionsFlow;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1713851840, i16, -1, "com.expedia.universalloginv2.navigation.LoginNavigationGraph (LoginNavigationGraph.kt:89)");
            }
            C33721b0 c33721b0M108295e = C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0);
            c33721b0M108295e.m100296r0(null);
            interfaceC3048aMo12172C.mo12271u(-1497384530);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(actionHandler) | interfaceC3048aMo12172C.mo12203Q(navigationActionsFlow) | ((i16 & 29360128) == 8388608) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(bexApiContextInputProvider) | ((57344 & i16) == 16384 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(navigationProvider))) | ((3670016 & i16) == 1048576 || ((i16 & 2097152) != 0 && interfaceC3048aMo12172C.mo12203Q(userAuthenticationProvider))) | ((234881024 & i16) == 67108864);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str3 = str2;
                coroutineContext = null;
                obj = new Function1() { // from class: com.expedia.universalloginv2.navigation.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LoginNavigationGraphKt.LoginNavigationGraph$lambda$1$lambda$0(actionHandler, navigationActionsFlow, webViewResultState, str3, bexApiContextInputProvider, navigationProvider, userAuthenticationProvider, navigateToSDUI, (C33756y) obj2);
                    }
                };
                interfaceC5597e0 = navigationActionsFlow;
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                interfaceC5597e0 = navigationActionsFlow;
                obj = objMo12199O;
                coroutineContext = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = (i16 << 3) & 112;
            C36209k.m108300b(c33721b0M108295e, startScreen, null, null, (Function1) obj, interfaceC3048aMo12172C, i17, 12);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            NavigationData navigationData = (NavigationData) ((Event) C53493s2.m167615b(navigationProvider.navigationState(), coroutineContext, interfaceC3048a2, 0, 1).getValue()).getData();
            if (navigationData instanceof ConfirmEmailScreen) {
                ConfirmEmailScreen confirmEmailScreen = (ConfirmEmailScreen) navigationData;
                C33747p.m100233b0(c33721b0M108295e, ULScreens.ConfirmEmail.INSTANCE.withStringArgument(C41077t.m123594n(TuplesKt.m122991a(ULScreensKt.SCENARIO, confirmEmailScreen.getScenario()), TuplesKt.m122991a("email", URLEncoder.encode(confirmEmailScreen.getEmail(), StandardCharsets.UTF_8.toString())), TuplesKt.m122991a(ULScreensKt.FORM_CONTEXT, confirmEmailScreen.getFormContext()))), null, null, 6, null);
            } else if (navigationData instanceof AccountMergeScreen) {
                AccountMergeScreen accountMergeScreen = (AccountMergeScreen) navigationData;
                C33747p.m100233b0(c33721b0M108295e, ULScreens.AccountMerge.INSTANCE.withStringArgument(C41077t.m123594n(TuplesKt.m122991a(ULScreensKt.SCENARIO, accountMergeScreen.getScenario()), TuplesKt.m122991a(ULScreensKt.CMS_TOKEN, accountMergeScreen.getCmsToken()), TuplesKt.m122991a(ULScreensKt.AUTH_STEP_VARIANT, accountMergeScreen.getAuthStepVariant()))), null, null, 6, null);
            } else if (navigationData instanceof UserDetailScreen) {
                UserDetailScreen userDetailScreen = (UserDetailScreen) navigationData;
                C33747p.m100233b0(c33721b0M108295e, ULScreens.UserDetail.INSTANCE.withStringArgument(C41077t.m123594n(TuplesKt.m122991a(ULScreensKt.SCENARIO, userDetailScreen.getScenario()), TuplesKt.m122991a(ULScreensKt.CMS_TOKEN, userDetailScreen.getCmsToken()), TuplesKt.m122991a(ULScreensKt.AUTH_STEP_VARIANT, userDetailScreen.getAuthStepVariant()), TuplesKt.m122991a(ULScreensKt.AUTH_STEP_IDENTIFIER, userDetailScreen.getAuthStepIdentifier()))), null, null, 6, null);
            } else if (navigationData instanceof SetPasswordScreen) {
                SetPasswordScreen setPasswordScreen = (SetPasswordScreen) navigationData;
                C33747p.m100233b0(c33721b0M108295e, ULScreens.SetPassword.INSTANCE.withStringArgument(C41077t.m123594n(TuplesKt.m122991a(ULScreensKt.MIGRATION_CONTEXT, setPasswordScreen.getMigrationContext()), TuplesKt.m122991a(ULScreensKt.MIGRATION_STEP_IDENTIFIER, setPasswordScreen.getMigrationStepIdentifier()))), null, null, 6, null);
            } else if (navigationData instanceof ConfirmPasswordScreen) {
                ConfirmPasswordScreen confirmPasswordScreen = (ConfirmPasswordScreen) navigationData;
                C33747p.m100233b0(c33721b0M108295e, ULScreens.ConfirmPassword.INSTANCE.withStringArgument(C41077t.m123594n(TuplesKt.m122991a(ULScreensKt.FORM_CONTEXT, confirmPasswordScreen.getFormContext()), TuplesKt.m122991a("email", URLEncoder.encode(confirmPasswordScreen.getEmail(), StandardCharsets.UTF_8.toString())))), null, null, 6, null);
            } else if (navigationData instanceof VerifyOtpScreen) {
                C33747p.m100233b0(c33721b0M108295e, ULScreens.VerifyOtp.INSTANCE.withStringArgument(C41076s.m123584f(TuplesKt.m122991a(ULScreensKt.FORM_CONTEXT, ((VerifyOtpScreen) navigationData).getFormContext()))), null, null, 6, null);
            } else if (navigationData instanceof ConfirmPhoneScreen) {
                ConfirmPhoneScreen confirmPhoneScreen = (ConfirmPhoneScreen) navigationData;
                C33747p.m100233b0(c33721b0M108295e, ULScreens.ConfirmPhone.INSTANCE.withStringArgument(C41077t.m123594n(TuplesKt.m122991a("email", URLEncoder.encode(confirmPhoneScreen.getEmail(), StandardCharsets.UTF_8.toString())), TuplesKt.m122991a(ULScreensKt.PHONE, confirmPhoneScreen.getPhone()))), null, null, 6, null);
            } else if (navigationData instanceof InputPhoneScreen) {
                C33747p.m100233b0(c33721b0M108295e, ULScreens.InputPhone.INSTANCE.withStringArgument(C41076s.m123584f(TuplesKt.m122991a(ULScreensKt.LOGIN_SCENARIO_TYPE, ((InputPhoneScreen) navigationData).getLoginScenarioType()))), null, null, 6, null);
            } else if (navigationData instanceof WebViewScreen) {
                navigateToWebView(interfaceC5597e0, (WebViewScreen) navigationData);
                resetNavigation(interfaceC5597e0);
            } else if (navigationData instanceof BackPress) {
                if (checkBackStack(c33721b0M108295e, startScreen, interfaceC3048a2, i17)) {
                    initialAuthCloseClicked(interfaceC5597e0);
                } else {
                    c33721b0M108295e.m100283f0();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC5597e0<NavigationActions> interfaceC5597e02 = interfaceC5597e0;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.universalloginv2.navigation.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LoginNavigationGraphKt.LoginNavigationGraph$lambda$2(startScreen, str, actionHandler, bexApiContextInputProvider, navigationProvider, interfaceC5597e02, userAuthenticationProvider, webViewResultState, navigateToSDUI, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginNavigationGraph$lambda$1$lambda$0(InterfaceC29132d interfaceC29132d, InterfaceC5597e0 interfaceC5597e0, InterfaceC53426d3 interfaceC53426d3, String str, BexApiContextInputProvider bexApiContextInputProvider, NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider, Function4 function4, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        initialAuthScreen(NavHost, interfaceC29132d, interfaceC5597e0, interfaceC53426d3);
        confirmEmailScreen(NavHost, interfaceC29132d, str, bexApiContextInputProvider);
        accountMergeScreen(NavHost, navigationProvider, userAuthenticationProvider);
        userDetailScreen(NavHost, bexApiContextInputProvider, navigationProvider, userAuthenticationProvider);
        setPasswordScreen(NavHost, function4);
        confirmPasswordScreen(NavHost, interfaceC29132d, str, bexApiContextInputProvider);
        verifyOtp(NavHost, interfaceC29132d, str, bexApiContextInputProvider);
        confirmPhoneNumber(NavHost, interfaceC29132d, bexApiContextInputProvider);
        inputPhoneNumber(NavHost, interfaceC29132d, bexApiContextInputProvider, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoginNavigationGraph$lambda$2(String str, String str2, InterfaceC29132d interfaceC29132d, BexApiContextInputProvider bexApiContextInputProvider, NavigationProvider navigationProvider, InterfaceC5597e0 interfaceC5597e0, UserAuthenticationProvider userAuthenticationProvider, InterfaceC53426d3 interfaceC53426d3, Function4 function4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LoginNavigationGraph(str, str2, interfaceC29132d, bexApiContextInputProvider, navigationProvider, interfaceC5597e0, userAuthenticationProvider, interfaceC53426d3, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void accountMergeScreen(@NotNull C33756y c33756y, @NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        String route = ULScreens.AccountMerge.INSTANCE.getRoute();
        AbstractC33731g0<String> abstractC33731g0 = AbstractC33731g0.f127391m;
        C36207i.m108290b(c33756y, route, NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.SCENARIO, abstractC33731g0), TuplesKt.m122991a(ULScreensKt.CMS_TOKEN, abstractC33731g0), TuplesKt.m122991a(ULScreensKt.AUTH_STEP_VARIANT, abstractC33731g0)), null, C76975c.m241306c(1704398141, true, new C182921(navigationProvider, userAuthenticationProvider)), 4, null);
    }

    public static final boolean checkBackStack(@NotNull C33747p navController, @NotNull String route, InterfaceC3048a interfaceC3048a, int i14) {
        C33752u destination;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(route, "route");
        interfaceC3048a.mo12271u(-2127713163);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2127713163, i14, -1, "com.expedia.universalloginv2.navigation.checkBackStack (LoginNavigationGraph.kt:649)");
        }
        C33744n c33744nM100249A = navController.m100249A();
        boolean zM123810e = Intrinsics.m123810e((c33744nM100249A == null || (destination = c33744nM100249A.getDestination()) == null) ? null : destination.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String(), route);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM123810e;
    }

    public static final void confirmEmailScreen(@NotNull C33756y c33756y, @NotNull final InterfaceC29132d actionHandler, final String str, @NotNull final BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        String route = ULScreens.ConfirmEmail.INSTANCE.getRoute();
        AbstractC33731g0<String> abstractC33731g0 = AbstractC33731g0.f127391m;
        C36207i.m108290b(c33756y, route, NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.SCENARIO, abstractC33731g0), TuplesKt.m122991a("email", abstractC33731g0), TuplesKt.m122991a(ULScreensKt.FORM_CONTEXT, abstractC33731g0)), null, C76975c.m241306c(-2065560671, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt.confirmEmailScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2065560671, i14, -1, "com.expedia.universalloginv2.navigation.confirmEmailScreen.<anonymous> (LoginNavigationGraph.kt:273)");
                }
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString("email") : null;
                Bundle arguments2 = backStackEntry.getArguments();
                String string2 = arguments2 != null ? arguments2.getString(ULScreensKt.SCENARIO) : null;
                if (string2 == null) {
                    string2 = "";
                }
                Bundle arguments3 = backStackEntry.getArguments();
                String string3 = arguments3 != null ? arguments3.getString(ULScreensKt.FORM_CONTEXT) : null;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                IdentityAuthenticateByOTPFormRequestInput identityAuthenticateByOTPFormRequestInput = new IdentityAuthenticateByOTPFormRequestInput(null, companion.m146519c(string != null ? GenericExtesionKt.getNullIfEmpty(string) : null), null, null, companion.m146518b(string3), 13, null);
                interfaceC3048a.mo12271u(-2028918080);
                String str2 = str;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(LoginNavigationGraphKt.getPageLocation(str2)));
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                IdentityClientContextInput identityClientContextInput = (IdentityClientContextInput) objMo12199O;
                interfaceC3048a.mo12262r();
                ContextInput contextInput = bexApiContextInputProvider.getContextInput();
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                if (string2.length() == 0) {
                    string2 = null;
                }
                C33863f0.m100614H(contextInput, identityClientContextInput, identityAuthenticateByOTPFormRequestInput, actionHandler, string2, enumC54971t, null, null, null, interfaceC3048a, 196608, 448);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static final void confirmPasswordScreen(@NotNull C33756y c33756y, @NotNull final InterfaceC29132d actionHandler, final String str, @NotNull final BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        String route = ULScreens.ConfirmPassword.INSTANCE.getRoute();
        AbstractC33731g0<String> abstractC33731g0 = AbstractC33731g0.f127391m;
        C36207i.m108290b(c33756y, route, NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.FORM_CONTEXT, abstractC33731g0), TuplesKt.m122991a("email", abstractC33731g0)), null, C76975c.m241306c(159482086, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt.confirmPasswordScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(159482086, i14, -1, "com.expedia.universalloginv2.navigation.confirmPasswordScreen.<anonymous> (LoginNavigationGraph.kt:309)");
                }
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString("email") : null;
                Bundle arguments2 = backStackEntry.getArguments();
                String string2 = arguments2 != null ? arguments2.getString(ULScreensKt.FORM_CONTEXT) : null;
                ContextInput contextInput = bexApiContextInputProvider.getContextInput();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                C43271t.m136544s(contextInput, new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(LoginNavigationGraphKt.getPageLocation(str))), new IdentityAuthenticateByPasswordFormRequestInput(null, companion.m146519c(string != null ? GenericExtesionKt.getNullIfEmpty(string) : null), companion.m146518b(string2), 1, null), null, null, actionHandler, null, null, interfaceC3048a, 0, 216);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static final void confirmPhoneNumber(@NotNull C33756y c33756y, @NotNull final InterfaceC29132d actionHandler, @NotNull final BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        String route = ULScreens.ConfirmPhone.INSTANCE.getRoute();
        AbstractC33731g0<String> abstractC33731g0 = AbstractC33731g0.f127391m;
        C36207i.m108290b(c33756y, route, NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.PHONE, abstractC33731g0), TuplesKt.m122991a("email", abstractC33731g0)), null, C76975c.m241306c(-707701319, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt.confirmPhoneNumber.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-707701319, i14, -1, "com.expedia.universalloginv2.navigation.confirmPhoneNumber.<anonymous> (LoginNavigationGraph.kt:483)");
                }
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString("email") : null;
                Bundle arguments2 = backStackEntry.getArguments();
                C36259s.m108441r(new IdentityUserAuthenticatorsListQueryParams(bexApiContextInputProvider.getContextInput(), string, arguments2 != null ? arguments2.getString(ULScreensKt.PHONE) : null), null, actionHandler, null, null, null, null, interfaceC3048a, IdentityUserAuthenticatorsListQueryParams.f139190d, 122);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdentityClientContext getIdentityClientContext() {
        return new IdentityClientContext(AbstractC46506w0.INSTANCE.m146518b(y00.f206477g), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdentityClientInfoInput getIdentityClientInfoInput(ContextInput contextInput, String str) {
        AbstractC46506w0<String> abstractC46506w0M163145b;
        ClientInfoInput clientInfoInputM146515a = contextInput.m158959c().m146515a();
        String strM146515a = null;
        String name = clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null;
        if (name == null) {
            name = "";
        }
        ClientInfoInput clientInfoInputM146515a2 = contextInput.m158959c().m146515a();
        if (clientInfoInputM146515a2 != null && (abstractC46506w0M163145b = clientInfoInputM146515a2.m163145b()) != null) {
            strM146515a = abstractC46506w0M163145b.m146515a();
        }
        if (strM146515a == null) {
            strM146515a = "";
        }
        return new IdentityClientInfoInput(name, strM146515a, pj1.f197784g, contextInput.getDevice().getType().name(), contextInput.getDevice().getType(), AbstractC46506w0.INSTANCE.m146518b(getPageLocation(str)));
    }

    @NotNull
    public static final zl2 getPageLocation(String str) {
        Object objM122974b;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM122974b = Result.m122974b(zl2.valueOf(str));
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            zl2 zl2Var = zl2.f207716l;
            if (Result.m122979g(objM122974b)) {
                objM122974b = zl2Var;
            }
            zl2 zl2Var2 = (zl2) objM122974b;
            if (zl2Var2 != null) {
                return zl2Var2;
            }
        }
        return zl2.f207716l;
    }

    @NotNull
    public static final String getSuccessType(EnumC47821fm enumC47821fm) {
        return enumC47821fm == EnumC47821fm.f191167j ? "ONE_KEY_ONBOARDING" : "ORIGIN";
    }

    private static final void initialAuthCloseClicked(InterfaceC5597e0<NavigationActions> interfaceC5597e0) {
        interfaceC5597e0.setValue(NavigationActions.InitialAuthCloseClick.INSTANCE);
    }

    @SuppressLint({"UnrememberedMutableState"})
    public static final void initialAuthScreen(@NotNull C33756y c33756y, @NotNull InterfaceC29132d actionHandler, @NotNull InterfaceC5597e0<NavigationActions> navigationActionsFlow, @NotNull InterfaceC53426d3<WebViewResult> webViewResultState) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(navigationActionsFlow, "navigationActionsFlow");
        Intrinsics.checkNotNullParameter(webViewResultState, "webViewResultState");
        C36207i.m108290b(c33756y, ULScreens.InitialAuth.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1611460609, true, new C182961(navigationActionsFlow, actionHandler, webViewResultState)), 6, null);
    }

    public static final void inputPhoneNumber(@NotNull C33756y c33756y, @NotNull final InterfaceC29132d actionHandler, @NotNull final BexApiContextInputProvider contextInputProvider, final String str) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        C36207i.m108290b(c33756y, ULScreens.InputPhone.INSTANCE.getRoute(), NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.LOGIN_SCENARIO_TYPE, AbstractC33731g0.f127391m)), null, C76975c.m241306c(478932742, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt.inputPhoneNumber.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(478932742, i14, -1, "com.expedia.universalloginv2.navigation.inputPhoneNumber.<anonymous> (LoginNavigationGraph.kt:507)");
                }
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString(ULScreensKt.LOGIN_SCENARIO_TYPE) : null;
                ContextInput contextInput = contextInputProvider.getContextInput();
                IdentityClientInfoInput identityClientInfoInput = LoginNavigationGraphKt.getIdentityClientInfoInput(contextInputProvider.getContextInput(), str);
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                IdentityClientContextInput identityClientContextInput = new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(LoginNavigationGraphKt.getPageLocation(str)));
                hk1.Companion companion2 = hk1.INSTANCE;
                if (string == null) {
                    string = "";
                }
                C57156p0.m178112e0(contextInput, identityClientInfoInput, identityClientContextInput, new IdentityAddPhoneFormRequestInput(null, companion.m146518b(companion2.m151104b(string)), null, null, 13, null), null, null, true, actionHandler, null, interfaceC3048a, 1572864, 304);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    private static final void navigateToWebView(InterfaceC5597e0<NavigationActions> interfaceC5597e0, WebViewScreen webViewScreen) {
        interfaceC5597e0.setValue(new NavigationActions.OpenWebView(webViewScreen.getUrl()));
    }

    public static final void onActionMergeScreen(@NotNull InterfaceC84932h action, @NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider) {
        IdentityRedirectionContext identityRedirectionContext;
        IdentityRedirectionContext identityRedirectionContext2;
        IdentityRedirectionContext identityRedirectionContext3;
        IdentityRedirectionContext identityRedirectionContext4;
        IdentityRedirectionContext identityRedirectionContext5;
        IdentityRedirectionContext identityRedirectionContext6;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        if (action instanceof InterfaceC84932h.HandleRedirection) {
            InterfaceC84932h.HandleRedirection handleRedirection = (InterfaceC84932h.HandleRedirection) action;
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext = handleRedirection.getRedirectionContext();
            EnumC47821fm authStepIdentifier = (redirectionContext == null || (identityRedirectionContext6 = redirectionContext.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext6.getAuthStepIdentifier();
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext2 = handleRedirection.getRedirectionContext();
            String cmsToken = (redirectionContext2 == null || (identityRedirectionContext5 = redirectionContext2.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext5.getCmsToken();
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext3 = handleRedirection.getRedirectionContext();
            d73 flowScenario = (redirectionContext3 == null || (identityRedirectionContext4 = redirectionContext3.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext4.getFlowScenario();
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext4 = handleRedirection.getRedirectionContext();
            String authStepVariant = (redirectionContext4 == null || (identityRedirectionContext3 = redirectionContext4.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext3.getAuthStepVariant();
            IdentityMarkJourneyCompleteResponseFragment.Profile profile = handleRedirection.getProfile();
            IdentityProfile identityProfile = profile != null ? profile.getIdentityProfile() : null;
            IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo loyaltyMembershipInfo = handleRedirection.getLoyaltyMembershipInfo();
            IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo = loyaltyMembershipInfo != null ? loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo() : null;
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext5 = handleRedirection.getRedirectionContext();
            EnumC47821fm authStepIdentifier2 = (redirectionContext5 == null || (identityRedirectionContext2 = redirectionContext5.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext2.getAuthStepIdentifier();
            int i14 = authStepIdentifier2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[authStepIdentifier2.ordinal()];
            if (i14 == 2 || i14 == 3) {
                IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext6 = handleRedirection.getRedirectionContext();
                userAuthenticationProvider.updateAuthenticationState(new UserAuthenticationState.AuthenticateUser(getSuccessType((redirectionContext6 == null || (identityRedirectionContext = redirectionContext6.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext.getAuthStepIdentifier()), flowScenario != null ? flowScenario.getRawValue() : null, null, identityProfile, identityLoyaltyMembershipInfo));
                return;
            }
            if (i14 != 4) {
                return;
            }
            if (cmsToken == null) {
                cmsToken = "";
            }
            if (authStepVariant == null) {
                authStepVariant = "";
            }
            String strName = flowScenario != null ? flowScenario.name() : null;
            if (strName == null) {
                strName = "";
            }
            String strName2 = authStepIdentifier != null ? authStepIdentifier.name() : null;
            navigationProvider.updateNavigationState(new UserDetailScreen(cmsToken, authStepVariant, strName, strName2 != null ? strName2 : ""));
        }
    }

    public static final void onUserDetailsAction(@NotNull InterfaceC78995f action, @NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        if (Intrinsics.m123810e(action, InterfaceC78995f.a.f324185a)) {
            navigationProvider.updateNavigationState(BackPress.INSTANCE);
            return;
        }
        if (!(action instanceof InterfaceC78995f.Redirection)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC78995f.Redirection redirection = (InterfaceC78995f.Redirection) action;
        UserDetailsAndConsentSubmitSuccessResponse.Profile profile = redirection.getProfile();
        IdentityProfile identityProfile = profile != null ? profile.getIdentityProfile() : null;
        UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = redirection.getLoyaltyMembershipInfo();
        IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo = loyaltyMembershipInfo != null ? loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo() : null;
        d73 scenario = redirection.getRedirectionContext().getScenario();
        EnumC47821fm authStepIdentifier = redirection.getRedirectionContext().getAuthStepIdentifier();
        int i14 = authStepIdentifier == null ? -1 : WhenMappings.$EnumSwitchMapping$0[authStepIdentifier.ordinal()];
        if (i14 != 1) {
            if (i14 == 2 || i14 == 3) {
                userAuthenticationProvider.updateAuthenticationState(new UserAuthenticationState.AuthenticateUser(getSuccessType(redirection.getRedirectionContext().getAuthStepIdentifier()), scenario != null ? scenario.getRawValue() : null, null, identityProfile, identityLoyaltyMembershipInfo));
                return;
            }
            return;
        }
        String migrationContext = redirection.getMigrationContext();
        if (migrationContext == null) {
            migrationContext = "";
        }
        String migrationStepIdentifier = redirection.getMigrationStepIdentifier();
        navigationProvider.updateNavigationState(new SetPasswordScreen(migrationContext, migrationStepIdentifier != null ? migrationStepIdentifier : ""));
    }

    public static final void resetNavigation(@NotNull InterfaceC5597e0<NavigationActions> navigationActionsFlow) {
        Intrinsics.checkNotNullParameter(navigationActionsFlow, "navigationActionsFlow");
        navigationActionsFlow.setValue(NavigationActions.Default.INSTANCE);
    }

    public static final void setPasswordScreen(@NotNull C33756y c33756y, @NotNull final Function4<? super String, ? super String, ? super InterfaceC3048a, ? super Integer, Unit> navigateToSDUI) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navigateToSDUI, "navigateToSDUI");
        String route = ULScreens.SetPassword.INSTANCE.getRoute();
        AbstractC33731g0<String> abstractC33731g0 = AbstractC33731g0.f127391m;
        C36207i.m108290b(c33756y, route, NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.MIGRATION_CONTEXT, abstractC33731g0), TuplesKt.m122991a(ULScreensKt.MIGRATION_STEP_IDENTIFIER, abstractC33731g0)), null, C76975c.m241306c(540404455, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt.setPasswordScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(540404455, i14, -1, "com.expedia.universalloginv2.navigation.setPasswordScreen.<anonymous> (LoginNavigationGraph.kt:465)");
                }
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString(ULScreensKt.MIGRATION_CONTEXT) : null;
                Bundle arguments2 = backStackEntry.getArguments();
                String string2 = arguments2 != null ? arguments2.getString(ULScreensKt.MIGRATION_STEP_IDENTIFIER) : null;
                Function4<String, String, InterfaceC3048a, Integer, Unit> function4 = navigateToSDUI;
                if (string == null) {
                    string = "";
                }
                if (string2 == null) {
                    string2 = "";
                }
                function4.invoke(string, string2, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInitialAuthTracking(InterfaceC5597e0<NavigationActions> interfaceC5597e0) {
        interfaceC5597e0.setValue(NavigationActions.ScreenStartForPerformanceTracking.INSTANCE);
    }

    public static final void userDetailScreen(@NotNull C33756y c33756y, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        String route = ULScreens.UserDetail.INSTANCE.getRoute();
        AbstractC33731g0<String> abstractC33731g0 = AbstractC33731g0.f127391m;
        C36207i.m108290b(c33756y, route, NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.SCENARIO, abstractC33731g0), TuplesKt.m122991a(ULScreensKt.CMS_TOKEN, abstractC33731g0), TuplesKt.m122991a(ULScreensKt.AUTH_STEP_VARIANT, abstractC33731g0), TuplesKt.m122991a(ULScreensKt.AUTH_STEP_IDENTIFIER, abstractC33731g0)), null, C76975c.m241306c(-763498055, true, new C182991(bexApiContextInputProvider, navigationProvider, userAuthenticationProvider, c33756y)), 4, null);
    }

    public static final void verifyOtp(@NotNull C33756y c33756y, @NotNull final InterfaceC29132d actionHandler, final String str, @NotNull final BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        C36207i.m108290b(c33756y, ULScreens.VerifyOtp.INSTANCE.getRoute(), NavigationExtensionKt.navArgs(TuplesKt.m122991a(ULScreensKt.FORM_CONTEXT, AbstractC33731g0.f127391m)), null, C76975c.m241306c(1895334993, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.universalloginv2.navigation.LoginNavigationGraphKt.verifyOtp.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1895334993, i14, -1, "com.expedia.universalloginv2.navigation.verifyOtp.<anonymous> (LoginNavigationGraph.kt:337)");
                }
                Bundle arguments = backStackEntry.getArguments();
                C68079x.m213693x(contextInputProvider.getContextInput(), LoginNavigationGraphKt.getIdentityClientInfoInput(contextInputProvider.getContextInput(), str), new IdentityClientContextInput(AbstractC46506w0.INSTANCE.m146518b(y00.f206477g), null, 2, null), null, null, arguments != null ? arguments.getString(ULScreensKt.FORM_CONTEXT) : null, actionHandler, null, interfaceC3048a, 0, 152);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }
}

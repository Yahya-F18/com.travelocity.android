package com.expedia.bookings.launch.incentives;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.activity.RouterActivity;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.theme.AppThemeKt;
import hz2.C33416e;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import md0.IncentiveContextInput;
import md0.gk1;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import uv1.C76613v0;
import zs3.InterfaceC88517g;

/* compiled from: IncentivesActivity.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/launch/incentives/IncentivesActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "buttonClick", "Landroid/net/Uri;", "uri", "handleCanonicalUrl", "(Landroid/net/Uri;)V", "handleError", "navigateNextScreen", "navigateToHome", "", "url", "handleExternalUrl", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "getNavUtilsWrapper", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "setNavUtilsWrapper", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "getNavUtilsWrapper$annotations", "Lcom/expedia/bookings/launch/incentives/IncentivesViewModel;", "incentivesViewModel$delegate", "Lkotlin/Lazy;", "getIncentivesViewModel", "()Lcom/expedia/bookings/launch/incentives/IncentivesViewModel;", "incentivesViewModel", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Ljava/lang/String;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginClosedListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "getUserLoginClosedListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "setUserLoginClosedListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class IncentivesActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;

    /* renamed from: incentivesViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy incentivesViewModel;
    public INavUtilsWrapper navUtilsWrapper;
    private String page;
    public UserLoginClosedListener userLoginClosedListener;
    public C4095g1.c viewModelFactory;

    public IncentivesActivity() {
        final Function0 function0 = null;
        this.incentivesViewModel = new C4092f1(Reflection.m123839c(IncentivesViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.incentives.IncentivesActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.incentives.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48615d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.incentives.IncentivesActivity$special$$inlined$viewModels$default$3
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buttonClick() {
        String str = this.page;
        if (str == null) {
            Intrinsics.m123828w(ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE);
            str = null;
        }
        if (Intrinsics.m123810e(str, IncentivesConstants.INCENTIVES_PAGE_LANDING)) {
            getIncentivesViewModel().signInLauncher(this);
        } else {
            getIncentivesViewModel().clearCustomerPlacementId();
            navigateNextScreen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IncentivesViewModel getIncentivesViewModel() {
        return (IncentivesViewModel) this.incentivesViewModel.getValue();
    }

    private final void handleCanonicalUrl(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra(RouterActivity.IS_ONBOARDING_V2_DEEPLINK_HANDLED, true);
        intent.setComponent(new ComponentName(BuildConfig.APPLICATION_ID, DeepLinkRouterActivity.class.getName()));
        intent.addFlags(268468224);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError() {
        getIncentivesViewModel().clearCustomerPlacementId();
        IncentivesViewModel incentivesViewModel = getIncentivesViewModel();
        String str = this.page;
        if (str == null) {
            Intrinsics.m123828w(ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE);
            str = null;
        }
        incentivesViewModel.logErrorEvent(str);
        navigateNextScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleExternalUrl(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.chrome");
        intent.setData(Uri.parse(url));
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e14) {
            Log.m40555e(e14.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateNextScreen() {
        getIncentivesViewModel().clearCustomerPlacementId();
        Intent intent = getIntent();
        if ((intent != null ? intent.getData() : null) != null) {
            handleCanonicalUrl(getIntent().getData());
        } else {
            navigateToHome();
        }
    }

    private final void navigateToHome() {
        getNavUtilsWrapper().goToLaunchScreen(this, false);
        finish();
    }

    @NotNull
    public final INavUtilsWrapper getNavUtilsWrapper() {
        INavUtilsWrapper iNavUtilsWrapper = this.navUtilsWrapper;
        if (iNavUtilsWrapper != null) {
            return iNavUtilsWrapper;
        }
        Intrinsics.m123828w("navUtilsWrapper");
        return null;
    }

    @NotNull
    public final UserLoginClosedListener getUserLoginClosedListener() {
        UserLoginClosedListener userLoginClosedListener = this.userLoginClosedListener;
        if (userLoginClosedListener != null) {
            return userLoginClosedListener;
        }
        Intrinsics.m123828w("userLoginClosedListener");
        return null;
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

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras != null && (string = extras.getString(IncentivesConstants.INCENTIVES_PAGE_TYPE)) != null) {
            this.page = string;
        }
        getUserLoginClosedListener().getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IncentivesActivity.this.navigateNextScreen();
            }
        });
        IncentivesViewModel incentivesViewModel = getIncentivesViewModel();
        String str = this.page;
        if (str == null) {
            Intrinsics.m123828w(ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE);
            str = null;
        }
        incentivesViewModel.logEvent(str);
        getIncentivesViewModel().startPerformanceTracker();
        C21021e.m61612b(this, null, C76975c.m241306c(-491249204, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-491249204, i14, -1, "com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.<anonymous> (IncentivesActivity.kt:60)");
                }
                final IncentivesActivity incentivesActivity = IncentivesActivity.this;
                AppThemeKt.AppTheme(C76975c.m241308e(1710755585, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.3.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1710755585, i15, -1, "com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.<anonymous>.<anonymous> (IncentivesActivity.kt:61)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final IncentivesActivity incentivesActivity2 = incentivesActivity;
                        c33416e.m99020b(C76975c.m241308e(-1221373863, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.3.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1221373863, i16, -1, "com.expedia.bookings.launch.incentives.IncentivesActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (IncentivesActivity.kt:62)");
                                }
                                String customerPlacementId = incentivesActivity2.getIncentivesViewModel().getCustomerPlacementId();
                                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                String scenario = incentivesActivity2.getIncentivesViewModel().getScenario();
                                IncentiveContextInput incentiveContextInput = new IncentiveContextInput(customerPlacementId, companion.m146518b(scenario != null ? gk1.valueOf(scenario) : null));
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                IncentivesActivity incentivesActivity3 = incentivesActivity2;
                                interfaceC3048a3.mo12271u(2146627428);
                                boolean zMo12203Q = interfaceC3048a3.mo12203Q(incentivesActivity3);
                                Object objMo12199O = interfaceC3048a3.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new IncentivesActivity$onCreate$3$1$1$2$1(incentivesActivity3);
                                    interfaceC3048a3.mo12187I(objMo12199O);
                                }
                                interfaceC3048a3.mo12262r();
                                Function0 function0 = (Function0) ((KFunction) objMo12199O);
                                IncentivesActivity incentivesActivity4 = incentivesActivity2;
                                interfaceC3048a3.mo12271u(2146629098);
                                boolean zMo12203Q2 = interfaceC3048a3.mo12203Q(incentivesActivity4);
                                Object objMo12199O2 = interfaceC3048a3.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new IncentivesActivity$onCreate$3$1$1$3$1(incentivesActivity4);
                                    interfaceC3048a3.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a3.mo12262r();
                                Function1 function1 = (Function1) ((KFunction) objMo12199O2);
                                IncentivesActivity incentivesActivity5 = incentivesActivity2;
                                interfaceC3048a3.mo12271u(2146631012);
                                boolean zMo12203Q3 = interfaceC3048a3.mo12203Q(incentivesActivity5);
                                Object objMo12199O3 = interfaceC3048a3.mo12199O();
                                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O3 = new IncentivesActivity$onCreate$3$1$1$4$1(incentivesActivity5);
                                    interfaceC3048a3.mo12187I(objMo12199O3);
                                }
                                interfaceC3048a3.mo12262r();
                                C76613v0.m240015b(null, null, incentiveContextInput, null, null, null, false, null, null, null, companion2, function0, function1, (Function0) ((KFunction) objMo12199O3), interfaceC3048a3, 0, 6, 1019);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setNavUtilsWrapper(@NotNull INavUtilsWrapper iNavUtilsWrapper) {
        Intrinsics.checkNotNullParameter(iNavUtilsWrapper, "<set-?>");
        this.navUtilsWrapper = iNavUtilsWrapper;
    }

    public final void setUserLoginClosedListener(@NotNull UserLoginClosedListener userLoginClosedListener) {
        Intrinsics.checkNotNullParameter(userLoginClosedListener, "<set-?>");
        this.userLoginClosedListener = userLoginClosedListener;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getNavUtilsWrapper$annotations() {
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}

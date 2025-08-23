package com.expedia.creditcard.application.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewActivity;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.creditcard.application.data.model.CreditCardApplicationEvent;
import cu1.InterfaceC20688b;
import java.util.Map;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import p338j7.C36208j;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import qt1.InterfaceC63068a;

/* compiled from: CreditCardApplicationActivity.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010 \u001a\u00020\nH\u0001¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010$\u001a\u00020!H\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\nH\u0014¢\u0006\u0004\b&\u0010\u0003R!\u0010-\u001a\u00020'8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u0003\u001a\u0004\b*\u0010+R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006C²\u0006\u000e\u0010=\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u00020>8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020@8\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/creditcard/application/presentation/CreditCardApplicationActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Lcu1/b$g;", "event", "", "", "", "extras", "", "navigateToWebView", "(Lcu1/b$g;Ljava/util/Map;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Content", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent$Navigate;", "handleNavigateEvent$credit_card_release", "(Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent$Navigate;)V", "handleNavigateEvent", "Lcu1/b$b;", "navigateToConfirmYourIdentity$credit_card_release", "(Lcu1/b$b;)V", "navigateToConfirmYourIdentity", "Lcu1/b$a;", "navigateToApplicationForm$credit_card_release", "(Lcu1/b$a;)V", "navigateToApplicationForm", "navigateBack$credit_card_release", "navigateBack", "", "isNavHostControllerInitialized$credit_card_release", "()Z", "isNavHostControllerInitialized", "onUserInteraction", "onDestroy", "Lcom/expedia/creditcard/application/presentation/CreditCardApplicationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/creditcard/application/presentation/CreditCardApplicationViewModel;", "getViewModel$annotations", "viewModel", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "getWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "setWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "Li7/b0;", "navHostController", "Li7/b0;", "getNavHostController", "()Li7/b0;", "setNavHostController", "(Li7/b0;)V", "Companion", CreditCardApplicationActivity.LANDING_URL, "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Lmd0/pa0;", "cardType", "acquisitionId", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CreditCardApplicationActivity extends Hilt_CreditCardApplicationActivity {

    @NotNull
    public static final String CREDIT_CARD_TYPE = "creditCardType";

    @NotNull
    public static final String LANDING_URL = "landingUrl";

    @NotNull
    public static final String SOURCE_PAGE = "sourcePage";
    public C33721b0 navHostController;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public EGWebViewLauncher webViewLauncher;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CreditCardApplicationActivity.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/creditcard/application/presentation/CreditCardApplicationActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CreditCardApplicationActivity.LANDING_URL, "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;)Landroid/content/Intent;", "LANDING_URL", "Ljava/lang/String;", "CREDIT_CARD_TYPE", CreditCardApplicationWebViewActivity.SOURCE_PAGE, "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, String landingUrl, pa0 creditCardType, @NotNull la0 sourcePage) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
            Intent intent = new Intent(context, (Class<?>) CreditCardApplicationActivity.class);
            intent.putExtra(CreditCardApplicationActivity.LANDING_URL, landingUrl);
            intent.putExtra(CreditCardApplicationActivity.CREDIT_CARD_TYPE, creditCardType);
            intent.putExtra(CreditCardApplicationActivity.SOURCE_PAGE, sourcePage);
            return intent;
        }

        private Companion() {
        }
    }

    public CreditCardApplicationActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(CreditCardApplicationViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationActivity$special$$inlined$viewModels$default$3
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

    private static final String Content$lambda$0(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final la0 Content$lambda$1(InterfaceC53426d3<? extends la0> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final pa0 Content$lambda$2(InterfaceC53426d3<? extends pa0> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final String Content$lambda$3(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$7(CreditCardApplicationActivity creditCardApplicationActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        creditCardApplicationActivity.Content(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void navigateToWebView(InterfaceC20688b.NavigateToWebView event, Map<String, ? extends Object> extras) {
        Object obj = extras.get(CreditCardApplicationEvent.Navigate.WEB_VIEW_TITLE);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(getWebViewLauncher(), this, str, event.getLink().getResource().getUri().getValue(), null, true, false, false, false, false, false, 992, null);
    }

    public final void Content(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1000008555);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1000008555, i15, -1, "com.expedia.creditcard.application.presentation.CreditCardApplicationActivity.Content (CreditCardApplicationActivity.kt:45)");
            }
            setNavHostController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0));
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(getViewModel().getLandingUrl(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(getViewModel().getSourcePage(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(getViewModel().getCardType(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b4 = C53493s2.m167615b(getViewModel().getAcquisitionId(), null, interfaceC3048aMo12172C, 0, 1);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(426318798);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new CreditCardApplicationActivity$Content$1$1(this, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C33721b0 navHostController = getNavHostController();
            String strContent$lambda$3 = Content$lambda$3(interfaceC53426d3M167615b4);
            String strContent$lambda$0 = Content$lambda$0(interfaceC53426d3M167615b);
            pa0 pa0VarContent$lambda$2 = Content$lambda$2(interfaceC53426d3M167615b3);
            la0 la0VarContent$lambda$1 = Content$lambda$1(interfaceC53426d3M167615b2);
            InterfaceC63068a sessionTimeoutHandler = getViewModel().getSessionTimeoutHandler();
            CreditCardApplicationViewModel viewModel = getViewModel();
            interfaceC3048aMo12172C.mo12271u(426335877);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new CreditCardApplicationActivity$Content$2$1(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function1 function1 = (Function1) ((KFunction) objMo12199O2);
            CreditCardApplicationViewModel viewModel2 = getViewModel();
            interfaceC3048aMo12172C.mo12271u(426337894);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new CreditCardApplicationActivity$Content$3$1(viewModel2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            CreditCardApplicationNavHostKt.CreditCardApplicationNavHost(navHostController, strContent$lambda$3, strContent$lambda$0, pa0VarContent$lambda$2, la0VarContent$lambda$1, sessionTimeoutHandler, function1, (Function1) ((KFunction) objMo12199O3), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.creditcard.application.presentation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreditCardApplicationActivity.Content$lambda$7(this.f51530d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final C33721b0 getNavHostController() {
        C33721b0 c33721b0 = this.navHostController;
        if (c33721b0 != null) {
            return c33721b0;
        }
        Intrinsics.m123828w("navHostController");
        return null;
    }

    @NotNull
    public final CreditCardApplicationViewModel getViewModel() {
        return (CreditCardApplicationViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final EGWebViewLauncher getWebViewLauncher() {
        EGWebViewLauncher eGWebViewLauncher = this.webViewLauncher;
        if (eGWebViewLauncher != null) {
            return eGWebViewLauncher;
        }
        Intrinsics.m123828w("webViewLauncher");
        return null;
    }

    public final void handleNavigateEvent$credit_card_release(@NotNull CreditCardApplicationEvent.Navigate event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20688b navEvent = event.getNavEvent();
        if (navEvent instanceof InterfaceC20688b.NavigateToConfirmIdentityScreen) {
            navigateToConfirmYourIdentity$credit_card_release((InterfaceC20688b.NavigateToConfirmIdentityScreen) navEvent);
            return;
        }
        if (navEvent instanceof InterfaceC20688b.NavigateToApplicationFormScreen) {
            navigateToApplicationForm$credit_card_release((InterfaceC20688b.NavigateToApplicationFormScreen) navEvent);
        } else if (navEvent instanceof InterfaceC20688b.NavigateToWebView) {
            navigateToWebView((InterfaceC20688b.NavigateToWebView) navEvent, event.getNavExtras());
        } else if (navEvent instanceof InterfaceC20688b.f) {
            navigateBack$credit_card_release();
        }
    }

    public final boolean isNavHostControllerInitialized$credit_card_release() {
        return this.navHostController != null;
    }

    public final void navigateBack$credit_card_release() {
        finish();
    }

    public final void navigateToApplicationForm$credit_card_release(@NotNull InterfaceC20688b.NavigateToApplicationFormScreen event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreditCardApplicationNavHostKt.navigateToApplicationForm(getNavHostController(), event.m60618a());
    }

    public final void navigateToConfirmYourIdentity$credit_card_release(@NotNull InterfaceC20688b.NavigateToConfirmIdentityScreen event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreditCardApplicationNavHostKt.navigateToConfirmYourIdentity(getNavHostController(), event.getPhoneNumber());
    }

    @Override // com.expedia.creditcard.application.presentation.Hilt_CreditCardApplicationActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppThemeKt.setAppContent$default(this, null, C76975c.m241306c(983138521, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationActivity.onCreate.1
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
                    C3049b.m12472S(983138521, i14, -1, "com.expedia.creditcard.application.presentation.CreditCardApplicationActivity.onCreate.<anonymous> (CreditCardApplicationActivity.kt:40)");
                }
                CreditCardApplicationActivity.this.Content(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    @Override // com.expedia.creditcard.application.presentation.Hilt_CreditCardApplicationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getViewModel().onUserInteractionStop$credit_card_release();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        getViewModel().onUserInteraction$credit_card_release();
    }

    public final void setNavHostController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navHostController = c33721b0;
    }

    public final void setWebViewLauncher(@NotNull EGWebViewLauncher eGWebViewLauncher) {
        Intrinsics.checkNotNullParameter(eGWebViewLauncher, "<set-?>");
        this.webViewLauncher = eGWebViewLauncher;
    }

    public static /* synthetic */ void getViewModel$annotations() {
    }
}

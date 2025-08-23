package com.expedia.bookings.loyalty.onboarding.oneidentityonboarding;

import android.os.Bundle;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityAccountMergeActivity;
import com.expedia.bookings.utils.IntentLauncher;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.profile.webview.WebviewBuilderSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p163d.C21021e;
import p658v0.C76975c;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import y72.C84941q;
import y72.InterfaceC84932h;

/* compiled from: OneIdentityAccountMergeActivity.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityAccountMergeActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "closeActivity", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Ly72/h;", "action", "onAction", "(Ly72/h;)V", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onboardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "getOnboardingController", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "setOnboardingController", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webViewBuilder", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "getWebViewBuilder", "()Lcom/expedia/profile/webview/WebviewBuilderSource;", "setWebViewBuilder", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "Ltj0/c0;", "rumTrackerProvider", "Ltj0/c0;", "getRumTrackerProvider", "()Ltj0/c0;", "setRumTrackerProvider", "(Ltj0/c0;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneIdentityAccountMergeActivity extends Hilt_OneIdentityAccountMergeActivity {
    public static final int $stable = 8;
    public OnboardingController onboardingController;
    public InterfaceC72640c0 rumTrackerProvider;
    public WebviewBuilderSource webViewBuilder;

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeActivity() {
        getOnboardingController().onSectionEnd(this);
        finish();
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
    public final InterfaceC72640c0 getRumTrackerProvider() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        if (interfaceC72640c0 != null) {
            return interfaceC72640c0;
        }
        Intrinsics.m123828w("rumTrackerProvider");
        return null;
    }

    @NotNull
    public final WebviewBuilderSource getWebViewBuilder() {
        WebviewBuilderSource webviewBuilderSource = this.webViewBuilder;
        if (webviewBuilderSource != null) {
            return webviewBuilderSource;
        }
        Intrinsics.m123828w("webViewBuilder");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAction(@NotNull InterfaceC84932h action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC84932h.a) {
            closeActivity();
            return;
        }
        if (action instanceof InterfaceC84932h.HandleInternalLink) {
            IntentLauncher.INSTANCE.openInternalUrl(this, ((InterfaceC84932h.HandleInternalLink) action).getLink());
        } else if (action instanceof InterfaceC84932h.d) {
            getRumTrackerProvider().trackEvent(new ViewUsable(ScreenId.ONE_IDENTITY_ONBOARDING_SCREEN_ID.getId(), null, 2, 0 == true ? 1 : 0));
        }
    }

    @Override // com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.Hilt_OneIdentityAccountMergeActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InterfaceC72640c0 rumTrackerProvider = getRumTrackerProvider();
        ScreenId screenId = ScreenId.ONE_IDENTITY_ONBOARDING_SCREEN_ID;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), C41063f.m123527n(), null, 8, null));
        C21021e.m61612b(this, null, C76975c.m241306c(-2036710003, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityAccountMergeActivity.onCreate.1

            /* compiled from: OneIdentityAccountMergeActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityAccountMergeActivity$onCreate$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ OneIdentityAccountMergeActivity this$0;

                public AnonymousClass1(OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity) {
                    this.this$0 = oneIdentityAccountMergeActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity) {
                    oneIdentityAccountMergeActivity.closeActivity();
                    return Unit.f159932a;
                }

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
                        C3049b.m12472S(1669305651, i14, -1, "com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityAccountMergeActivity.onCreate.<anonymous>.<anonymous> (OneIdentityAccountMergeActivity.kt:44)");
                    }
                    interfaceC3048a.mo12271u(1345520141);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                    final OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OneIdentityAccountMergeActivity.C119411.AnonymousClass1.invoke$lambda$1$lambda$0(oneIdentityAccountMergeActivity);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048a, 0, 1);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity2 = this.this$0;
                    interfaceC3048a.mo12271u(1345524864);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(oneIdentityAccountMergeActivity2);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new OneIdentityAccountMergeActivity$onCreate$1$1$2$1(oneIdentityAccountMergeActivity2);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C84941q.m267187b(null, null, null, null, null, false, null, null, null, companion, false, (Function1) ((KFunction) objMo12199O2), interfaceC3048a, 805306368, 6, 511);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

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
                    C3049b.m12472S(-2036710003, i14, -1, "com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityAccountMergeActivity.onCreate.<anonymous> (OneIdentityAccountMergeActivity.kt:43)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(1669305651, true, new AnonymousClass1(OneIdentityAccountMergeActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setOnboardingController(@NotNull OnboardingController onboardingController) {
        Intrinsics.checkNotNullParameter(onboardingController, "<set-?>");
        this.onboardingController = onboardingController;
    }

    public final void setRumTrackerProvider(@NotNull InterfaceC72640c0 interfaceC72640c0) {
        Intrinsics.checkNotNullParameter(interfaceC72640c0, "<set-?>");
        this.rumTrackerProvider = interfaceC72640c0;
    }

    public final void setWebViewBuilder(@NotNull WebviewBuilderSource webviewBuilderSource) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "<set-?>");
        this.webViewBuilder = webviewBuilderSource;
    }
}

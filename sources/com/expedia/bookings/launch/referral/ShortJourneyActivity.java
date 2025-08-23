package com.expedia.bookings.launch.referral;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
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
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18515R;
import hz2.C33416e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import md0.NotificationOptionalContextInput;
import md0.NotificationRafInfoInput;
import md0.af2;
import md0.gk1;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p607t1.C71327f;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sb3.AbstractC68185j;
import uv1.C76542b1;
import uv1.C76589n0;
import uv1.C76607t0;
import uv1.C76625z0;

/* compiled from: ShortJourneyActivity.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0010\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0019\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b!\u0010\u0018J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0003\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006D"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/ShortJourneyActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "showLoadingIndicator", "(Landroidx/compose/runtime/a;I)V", "showInvalidPOSErrorPage", "", "amt", "errorAlreadyMember", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "rafCode", "setLandingPage", "Lmd0/gk1;", ULScreensKt.SCENARIO, "setConfirmationPage", "(Ljava/lang/String;Lmd0/gk1;Landroidx/compose/runtime/a;I)V", "url", "handleExternalUrl", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "deepLinkUri", "setDeepLinkToOnBoarding", "(Landroid/net/Uri;)V", "startOnboarding", "startInviteFriendActivity", "Lcom/expedia/bookings/launch/referral/NextPageType;", "nextPage", "handleNextPageNavigation", "(Lcom/expedia/bookings/launch/referral/NextPageType;)V", "goToLaunchScreen", "deepLinkData", "startNextScreenUsingDeeplink", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Ljava/lang/String;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onBoardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "getOnBoardingController", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "setOnBoardingController", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;)V", "Lcom/expedia/bookings/launch/referral/ShortJourneyViewModel;", "shortJourneyViewModel$delegate", "Lkotlin/Lazy;", "getShortJourneyViewModel", "()Lcom/expedia/bookings/launch/referral/ShortJourneyViewModel;", "shortJourneyViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ShortJourneyActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;
    public OnboardingController onBoardingController;
    private String page;
    public SharedPreferences sharedPreferences;

    /* renamed from: shortJourneyViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shortJourneyViewModel;
    public C4095g1.c viewModelFactory;

    /* compiled from: ShortJourneyActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NextPageType.values().length];
            try {
                iArr[NextPageType.INVITE_FRIEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NextPageType.SIGN_IN_LAUNCHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NextPageType.ONBOARDING_FLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ShortJourneyActivity() {
        final Function0 function0 = null;
        this.shortJourneyViewModel = new C4092f1(Reflection.m123839c(ShortJourneyViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.referral.ShortJourneyActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.launch.referral.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48751d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.referral.ShortJourneyActivity$special$$inlined$viewModels$default$3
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
    public final void errorAlreadyMember(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(469242258);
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
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(469242258, i15, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.errorAlreadyMember (ShortJourneyActivity.kt:141)");
            }
            if (getShortJourneyViewModel().isTripInviteFlow(getIntent().getData())) {
                interfaceC3048aMo12172C.mo12271u(-1587157612);
                interfaceC3048aMo12172C.mo12271u(-1436642443);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new ShortJourneyActivity$errorAlreadyMember$1$1(this);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Function1 function1 = (Function1) ((KFunction) objMo12199O);
                interfaceC3048aMo12172C.mo12271u(-1436669415);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShortJourneyActivity.errorAlreadyMember$lambda$11$lambda$10(this.f48801d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1436658306);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.launch.referral.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShortJourneyActivity.errorAlreadyMember$lambda$13$lambda$12(this.f48728d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function02 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1436653095);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.bookings.launch.referral.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShortJourneyActivity.errorAlreadyMember$lambda$15$lambda$14(this.f48729d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str2 = str;
                C76589n0.m239946j(null, str2, function1, function0, function02, (Function0) objMo12199O4, interfaceC3048a2, (i15 << 3) & 112, 1);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1586134116);
                interfaceC3048aMo12172C.mo12271u(-1436636802);
                boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: com.expedia.bookings.launch.referral.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShortJourneyActivity.errorAlreadyMember$lambda$17$lambda$16(this.f48730d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function0 function03 = (Function0) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1436631591);
                boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: com.expedia.bookings.launch.referral.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ShortJourneyActivity.errorAlreadyMember$lambda$19$lambda$18(this.f48731d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                Function0 function04 = (Function0) objMo12199O6;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1436620897);
                boolean zMo12203Q7 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: com.expedia.bookings.launch.referral.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ShortJourneyActivity.errorAlreadyMember$lambda$21$lambda$20(this.f48732d, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                C76589n0.m239944h(null, function03, function04, (Function1) objMo12199O7, str, interfaceC3048aMo12172C, (i15 << 12) & 57344, 1);
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortJourneyActivity.errorAlreadyMember$lambda$22(this.f48733d, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$11$lambda$10(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onExistingMemberCloseClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$errorAlreadyMember$2$1$1(shortJourneyActivity), new ShortJourneyActivity$errorAlreadyMember$2$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$13$lambda$12(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().clearRAFData();
        shortJourneyActivity.startInviteFriendActivity();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$15$lambda$14(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onExistingMemberCloseClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$errorAlreadyMember$4$1$1(shortJourneyActivity), new ShortJourneyActivity$errorAlreadyMember$4$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$17$lambda$16(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().clearRAFData();
        shortJourneyActivity.startInviteFriendActivity();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$19$lambda$18(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onExistingMemberCloseClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$errorAlreadyMember$6$1$1(shortJourneyActivity), new ShortJourneyActivity$errorAlreadyMember$6$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$21$lambda$20(ShortJourneyActivity shortJourneyActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shortJourneyActivity.handleExternalUrl(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorAlreadyMember$lambda$22(ShortJourneyActivity shortJourneyActivity, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        shortJourneyActivity.errorAlreadyMember(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToLaunchScreen() {
        NavUtils.goToLaunchScreen(this);
        finish();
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
    public final void handleNextPageNavigation(NextPageType nextPage) {
        getShortJourneyViewModel().removeRafDataWhenUserClosesSignInFlow();
        int i14 = nextPage == null ? -1 : WhenMappings.$EnumSwitchMapping$0[nextPage.ordinal()];
        if (i14 == 1) {
            startInviteFriendActivity();
            return;
        }
        if (i14 == 2) {
            getShortJourneyViewModel().signInLauncher(this);
        } else if (i14 != 3) {
            startOnboarding();
        } else {
            startOnboarding();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfirmationPage(final String str, final gk1 gk1Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(738146337);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(gk1Var) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(738146337, i15, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.setConfirmationPage (ShortJourneyActivity.kt:225)");
            }
            zl2 zl2Var = zl2.f207717m;
            xx1 xx1Var = xx1.f206411o;
            af2 af2Var = af2.f187798k;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(ShortJourneyConstants.SHORT_JOURNEY_PAGE_ID_CONFIRMATION);
            NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, null, companion.m146518b(str != null ? new NotificationRafInfoInput(companion.m146518b(gk1Var), null, str, 2, null) : null), null, null, null, null, null, null, 8127, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0)), "ConfirmationPage");
            interfaceC3048aMo12172C.mo12271u(1514269679);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.referral.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.setConfirmationPage$lambda$32$lambda$31(this.f48727d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1514281835);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.setConfirmationPage$lambda$34$lambda$33(this.f48786d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function02 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1514294561);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.launch.referral.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.setConfirmationPage$lambda$36$lambda$35(this.f48789d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function03 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1514291587);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookings.launch.referral.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShortJourneyActivity.setConfirmationPage$lambda$38$lambda$37(this.f48790d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function1 function1 = (Function1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1514299401);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.bookings.launch.referral.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.setConfirmationPage$lambda$40$lambda$39(this.f48791d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C76625z0.m240078b(null, zl2Var, xx1Var, af2Var, notificationOptionalContextInput, presentM146518b, null, null, null, false, null, null, null, modifierM15206a, function0, function02, function03, function1, (Function0) objMo12199O5, interfaceC3048a2, 3504, 0, 8129);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortJourneyActivity.setConfirmationPage$lambda$41(this.f48792d, str, gk1Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfirmationPage$lambda$32$lambda$31(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().trackConfirmationGetStarted();
        shortJourneyActivity.getShortJourneyViewModel().onConfirmationPageClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$setConfirmationPage$2$1$1(shortJourneyActivity), new ShortJourneyActivity$setConfirmationPage$2$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfirmationPage$lambda$34$lambda$33(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onConfirmationPageClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$setConfirmationPage$3$1$1(shortJourneyActivity), new ShortJourneyActivity$setConfirmationPage$3$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfirmationPage$lambda$36$lambda$35(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().trackTechnicalErrorClose();
        shortJourneyActivity.goToLaunchScreen();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfirmationPage$lambda$38$lambda$37(ShortJourneyActivity shortJourneyActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shortJourneyActivity.handleExternalUrl(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfirmationPage$lambda$40$lambda$39(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.startInviteFriendActivity();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConfirmationPage$lambda$41(ShortJourneyActivity shortJourneyActivity, String str, gk1 gk1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        shortJourneyActivity.setConfirmationPage(str, gk1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDeepLinkToOnBoarding(Uri deepLinkUri) {
        getOnBoardingController().setDeeplinkParameter(deepLinkUri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLandingPage(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2127078712);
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2127078712, i15, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.setLandingPage (ShortJourneyActivity.kt:187)");
            }
            zl2 zl2Var = zl2.f207717m;
            xx1 xx1Var = xx1.f206411o;
            af2 af2Var = af2.f187798k;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(ShortJourneyConstants.SHORT_JOURNEY_PAGE_ID_LANDING);
            NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, null, companion.m146518b(str != null ? new NotificationRafInfoInput(null, null, str, 3, null) : null), null, null, null, null, null, null, 8127, null);
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12271u(-1245071281);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new ShortJourneyActivity$setLandingPage$2$1(this);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            KFunction kFunction = (KFunction) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1245090817);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.setLandingPage$lambda$26$lambda$25(this.f48796d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1245080596);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.launch.referral.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.setLandingPage$lambda$28$lambda$27(this.f48797d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C76542b1.m239841b(null, zl2Var, xx1Var, af2Var, notificationOptionalContextInput, presentM146518b, null, null, null, false, null, null, null, modifierM7348k, function0, (Function0) objMo12199O3, (Function1) kFunction, interfaceC3048a2, 3504, 0, 8129);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortJourneyActivity.setLandingPage$lambda$29(this.f48798d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLandingPage$lambda$26$lambda$25(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onLandingPageButtonClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$setLandingPage$3$1$1(shortJourneyActivity), new ShortJourneyActivity$setLandingPage$3$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLandingPage$lambda$28$lambda$27(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onLandingPageCloseClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$setLandingPage$4$1$1(shortJourneyActivity), new ShortJourneyActivity$setLandingPage$4$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLandingPage$lambda$29(ShortJourneyActivity shortJourneyActivity, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        shortJourneyActivity.setLandingPage(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInvalidPOSErrorPage(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1191934614);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1191934614, i15, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.showInvalidPOSErrorPage (ShortJourneyActivity.kt:122)");
            }
            setDeepLinkToOnBoarding(getIntent().getData());
            interfaceC3048aMo12172C.mo12271u(-1201885610);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.referral.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.showInvalidPOSErrorPage$lambda$5$lambda$4(this.f48752d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1201882906);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShortJourneyActivity.showInvalidPOSErrorPage$lambda$7$lambda$6(this.f48753d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C76607t0.m240011c(null, function0, (Function0) objMo12199O2, getShortJourneyViewModel().isAuthenticated(), interfaceC3048aMo12172C, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortJourneyActivity.showInvalidPOSErrorPage$lambda$8(this.f48787d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInvalidPOSErrorPage$lambda$5$lambda$4(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.startOnboarding();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInvalidPOSErrorPage$lambda$7$lambda$6(ShortJourneyActivity shortJourneyActivity) {
        shortJourneyActivity.getShortJourneyViewModel().onInvalidPosCloseClick(shortJourneyActivity.getIntent().getData(), new ShortJourneyActivity$showInvalidPOSErrorPage$2$1$1(shortJourneyActivity), new ShortJourneyActivity$showInvalidPOSErrorPage$2$1$2(shortJourneyActivity));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInvalidPOSErrorPage$lambda$8(ShortJourneyActivity shortJourneyActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        shortJourneyActivity.showInvalidPOSErrorPage(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoadingIndicator(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(702131579);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(702131579, i14, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.showLoadingIndicator (ShortJourneyActivity.kt:110)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C2024l.f10204a.mo7508d(companion, companion2.m12802e()), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 4);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortJourneyActivity.showLoadingIndicator$lambda$3(this.f48736d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLoadingIndicator$lambda$3(ShortJourneyActivity shortJourneyActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        shortJourneyActivity.showLoadingIndicator(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void startInviteFriendActivity() {
        NavUtils.goToInviteFriendActivity(this, Boolean.TRUE);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startNextScreenUsingDeeplink(Uri deepLinkData) {
        Intent intent = new Intent("android.intent.action.VIEW", deepLinkData);
        intent.setComponent(new ComponentName(BuildConfig.APPLICATION_ID, DeepLinkRouterActivity.class.getName()));
        intent.putExtra(RouterActivity.IS_ONBOARDING_V2_DEEPLINK_HANDLED, true);
        intent.addFlags(268468224);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startOnboarding() {
        if (getShortJourneyViewModel().isBucketedToV2Onboarding()) {
            getOnBoardingController().launchOnboarding(this);
        } else {
            startActivity(new Intent(this, (Class<?>) RouterActivity.class));
        }
        finish();
    }

    @NotNull
    public final OnboardingController getOnBoardingController() {
        OnboardingController onboardingController = this.onBoardingController;
        if (onboardingController != null) {
            return onboardingController;
        }
        Intrinsics.m123828w("onBoardingController");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.m123828w("sharedPreferences");
        return null;
    }

    @NotNull
    public final ShortJourneyViewModel getShortJourneyViewModel() {
        return (ShortJourneyViewModel) this.shortJourneyViewModel.getValue();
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
        super.onCreate(savedInstanceState);
        if (getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            this.page = String.valueOf(extras != null ? extras.getString(ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE) : null);
        }
        final String rafCode = getShortJourneyViewModel().getRafCode();
        getShortJourneyViewModel().initNextPage();
        C21021e.m61612b(this, null, C76975c.m241306c(2074232695, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.ShortJourneyActivity.onCreate.1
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
                    C3049b.m12472S(2074232695, i14, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.onCreate.<anonymous> (ShortJourneyActivity.kt:80)");
                }
                final ShortJourneyActivity shortJourneyActivity = ShortJourneyActivity.this;
                final String str = rafCode;
                AppThemeKt.AppTheme(C76975c.m241308e(781957996, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.ShortJourneyActivity.onCreate.1.1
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
                            C3049b.m12472S(781957996, i15, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.onCreate.<anonymous>.<anonymous> (ShortJourneyActivity.kt:81)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final ShortJourneyActivity shortJourneyActivity2 = shortJourneyActivity;
                        final String str2 = str;
                        c33416e.m99020b(C76975c.m241308e(504104644, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.ShortJourneyActivity.onCreate.1.1.1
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
                                    C3049b.m12472S(504104644, i16, -1, "com.expedia.bookings.launch.referral.ShortJourneyActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ShortJourneyActivity.kt:82)");
                                }
                                ShortJourneyViewModel shortJourneyViewModel = shortJourneyActivity2.getShortJourneyViewModel();
                                String str3 = shortJourneyActivity2.page;
                                if (str3 == null) {
                                    Intrinsics.m123828w(ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE);
                                    str3 = null;
                                }
                                shortJourneyViewModel.setContentBasedOnType(str3);
                                ShortJourneyData shortJourneyData = (ShortJourneyData) C53493s2.m167615b(shortJourneyActivity2.getShortJourneyViewModel().listenContentType(), null, interfaceC3048a3, 0, 1).getValue();
                                if (shortJourneyData == null) {
                                    interfaceC3048a3.mo12271u(1596530438);
                                    shortJourneyActivity2.showLoadingIndicator(interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                } else if (shortJourneyData.getType() == ShortJourneyContentType.LANDING) {
                                    interfaceC3048a3.mo12271u(1596533521);
                                    shortJourneyActivity2.setLandingPage(str2, interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                } else if (shortJourneyData.getType() == ShortJourneyContentType.CONFIRMATION) {
                                    interfaceC3048a3.mo12271u(-2046948522);
                                    ShortJourneyActivity shortJourneyActivity3 = shortJourneyActivity2;
                                    String str4 = str2;
                                    String scenario = shortJourneyActivity3.getShortJourneyViewModel().getScenario();
                                    shortJourneyActivity3.setConfirmationPage(str4, scenario != null ? gk1.valueOf(scenario) : null, interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                } else if (shortJourneyData.getType() == ShortJourneyContentType.ERROR_EXISTING_MEMBER) {
                                    interfaceC3048a3.mo12271u(-2046553551);
                                    ShortJourneyActivity shortJourneyActivity4 = shortJourneyActivity2;
                                    String amount = shortJourneyData.getAmount();
                                    if (amount == null) {
                                        amount = ShortJourneyConstants.SHORT_JOURNEY_ERROR_DEFAULT_AMT;
                                    }
                                    shortJourneyActivity4.errorAlreadyMember(amount, interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                } else if (shortJourneyData.getType() == ShortJourneyContentType.ERROR_INVALID_POS) {
                                    interfaceC3048a3.mo12271u(-2046343743);
                                    shortJourneyActivity2.showInvalidPOSErrorPage(interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                } else if (shortJourneyData.getType() == ShortJourneyContentType.HOME) {
                                    interfaceC3048a3.mo12271u(-2046192773);
                                    interfaceC3048a3.mo12262r();
                                    NavUtils.goToLaunchScreen(shortJourneyActivity2);
                                } else {
                                    interfaceC3048a3.mo12271u(-2046087342);
                                    interfaceC3048a3.mo12262r();
                                }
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

    public final void setOnBoardingController(@NotNull OnboardingController onboardingController) {
        Intrinsics.checkNotNullParameter(onboardingController, "<set-?>");
        this.onBoardingController = onboardingController;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}

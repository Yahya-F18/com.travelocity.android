package com.expedia.profile.rewards;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.profile.rewards.emailcompletenessexperiment.EmailPromptPosition;
import com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory;
import com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel;
import com.expedia.profile.rewards.hub.composables.RewardsHubScreenKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactory;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.af2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74591w;

/* compiled from: RewardsFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/profile/rewards/RewardsFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "", "shouldShowCloseIcon", "Lmd0/af2;", "inlineNotificationPosition", "", "RewardsFragmentContent", "(ZLmd0/af2;Landroidx/compose/runtime/a;I)V", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;", "trackingProvider", "Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;", "getTrackingProvider", "()Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;", "setTrackingProvider", "(Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsCompletenessModuleFactory;", "rewardsCompletenessModuleFactory", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsCompletenessModuleFactory;", "getRewardsCompletenessModuleFactory", "()Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsCompletenessModuleFactory;", "setRewardsCompletenessModuleFactory", "(Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsCompletenessModuleFactory;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;", "emailPromptPosition$delegate", "Lkotlin/Lazy;", "getEmailPromptPosition", "()Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;", "emailPromptPosition", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RewardsFragment extends Hilt_RewardsFragment {
    public static final int $stable = 8;
    public BuildConfigProvider buildConfigProvider;

    /* renamed from: emailPromptPosition$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy emailPromptPosition = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.profile.rewards.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RewardsFragment.emailPromptPosition_delegate$lambda$0(this.f54800d);
        }
    });
    public RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory;
    public TnLEvaluator tnLEvaluator;
    public RewardsTrackingProviderFactory trackingProvider;

    /* JADX INFO: Access modifiers changed from: private */
    public final void RewardsFragmentContent(boolean z14, af2 af2Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        final af2 af2Var2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(540625923);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(af2Var) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            af2Var2 = af2Var;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(540625923, i15, -1, "com.expedia.profile.rewards.RewardsFragment.RewardsFragmentContent (RewardsFragment.kt:86)");
            }
            final RewardsEmailPromptViewModel rewardsEmailPromptViewModel = getRewardsCompletenessModuleFactory().getRewardsEmailPromptViewModel();
            z15 = z14;
            af2Var2 = af2Var;
            RewardsHubScreenKt.RewardsHubScreen(z15, af2Var2, null, null, rewardsEmailPromptViewModel, C76975c.m241308e(1686613780, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.rewards.RewardsFragment.RewardsFragmentContent.1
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
                        C3049b.m12472S(1686613780, i16, -1, "com.expedia.profile.rewards.RewardsFragment.RewardsFragmentContent.<anonymous> (RewardsFragment.kt:95)");
                    }
                    if (rewardsEmailPromptViewModel != null) {
                        this.getRewardsCompletenessModuleFactory().CompletenessModule(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b), 7, null), interfaceC3048a2, 0, 0);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 196608 | (i15 & 112), 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.rewards.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardsFragment.RewardsFragmentContent$lambda$2(this.f54796d, z15, af2Var2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RewardsFragmentContent$lambda$2(RewardsFragment rewardsFragment, boolean z14, af2 af2Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        rewardsFragment.RewardsFragmentContent(z14, af2Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EmailPromptPosition emailPromptPosition_delegate$lambda$0(RewardsFragment rewardsFragment) {
        EvaluationData evaluationDataEvaluateAndLog = rewardsFragment.getTnLEvaluator().evaluateAndLog(TnLMVTValue.EMAIL_OPT_IN_ON_REWARDS_HUB.getExperimentId());
        return EvaluationDataExtensionsKt.isVariantOne(evaluationDataEvaluateAndLog) ? EmailPromptPosition.ABOVE_BENEFITS_DROPDOWN : EvaluationDataExtensionsKt.isVariantTwo(evaluationDataEvaluateAndLog) ? EmailPromptPosition.BELOW_TIER_PROGRESSION : EmailPromptPosition.ABOVE_BENEFITS_DROPDOWN;
    }

    private final EmailPromptPosition getEmailPromptPosition() {
        return (EmailPromptPosition) this.emailPromptPosition.getValue();
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(713147669);
        if (C3049b.m12463J()) {
            C3049b.m12472S(713147669, i14, -1, "com.expedia.profile.rewards.RewardsFragment.View (RewardsFragment.kt:52)");
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return;
        }
        final boolean booleanExtra = activity.getIntent().getBooleanExtra(Constants.SHOW_CLOSE_BUTTON, false);
        final af2 af2Var = Intrinsics.m123810e(getBuildConfigProvider().getFlavor(), "vrbo") ? af2.f187794g : af2.f187801n;
        interfaceC3048a.mo12271u(-105752870);
        getRewardsCompletenessModuleFactory().Init(getEmailPromptPosition(), interfaceC3048a, 0);
        interfaceC3048a.mo12262r();
        getUiWrapper().Display(C76975c.m241308e(-1850613026, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.rewards.RewardsFragment.View.2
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
                    C3049b.m12472S(-1850613026, i15, -1, "com.expedia.profile.rewards.RewardsFragment.View.<anonymous> (RewardsFragment.kt:68)");
                }
                C33416e c33416e = C33416e.f126056a;
                final RewardsFragment rewardsFragment = RewardsFragment.this;
                final boolean z14 = booleanExtra;
                final af2 af2Var2 = af2Var;
                c33416e.m99020b(C76975c.m241308e(-1811497930, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.rewards.RewardsFragment.View.2.1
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
                            C3049b.m12472S(-1811497930, i16, -1, "com.expedia.profile.rewards.RewardsFragment.View.<anonymous>.<anonymous> (RewardsFragment.kt:69)");
                        }
                        C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(rewardsFragment.getTrackingProvider().createRewardsProvider());
                        final RewardsFragment rewardsFragment2 = rewardsFragment;
                        final boolean z15 = z14;
                        final af2 af2Var3 = af2Var2;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-1283038986, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.rewards.RewardsFragment.View.2.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                invoke(interfaceC3048a4, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                    interfaceC3048a4.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1283038986, i17, -1, "com.expedia.profile.rewards.RewardsFragment.View.<anonymous>.<anonymous>.<anonymous> (RewardsFragment.kt:72)");
                                }
                                rewardsFragment2.RewardsFragmentContent(z15, af2Var3, interfaceC3048a4, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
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
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider != null) {
            return buildConfigProvider;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final RewardsCompletenessModuleFactory getRewardsCompletenessModuleFactory() {
        RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory = this.rewardsCompletenessModuleFactory;
        if (rewardsCompletenessModuleFactory != null) {
            return rewardsCompletenessModuleFactory;
        }
        Intrinsics.m123828w("rewardsCompletenessModuleFactory");
        return null;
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
    public final RewardsTrackingProviderFactory getTrackingProvider() {
        RewardsTrackingProviderFactory rewardsTrackingProviderFactory = this.trackingProvider;
        if (rewardsTrackingProviderFactory != null) {
            return rewardsTrackingProviderFactory;
        }
        Intrinsics.m123828w("trackingProvider");
        return null;
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setRewardsCompletenessModuleFactory(@NotNull RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory) {
        Intrinsics.checkNotNullParameter(rewardsCompletenessModuleFactory, "<set-?>");
        this.rewardsCompletenessModuleFactory = rewardsCompletenessModuleFactory;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setTrackingProvider(@NotNull RewardsTrackingProviderFactory rewardsTrackingProviderFactory) {
        Intrinsics.checkNotNullParameter(rewardsTrackingProviderFactory, "<set-?>");
        this.trackingProvider = rewardsTrackingProviderFactory;
    }
}

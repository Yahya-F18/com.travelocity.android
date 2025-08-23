package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingContextualScreenStarted;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingErrorSystemEvent;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.theme.AppThemeKt;
import du3.C23268a;
import hz2.C33416e;
import kotlin.C37714x0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import q30.UILinkActionFragment;
import re.LoyaltyEgdsStandardLinkFragment;
import re.OneKeyUniversalOnboardingContextualScreenFragment;
import re.OneKeyUniversalOnboardingLinkFragment;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalContextualOnboardingScreenActivity.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingScreenActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Lre/p60;", "data", "", "showContextualOnboardingScreen", "(Lre/p60;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModel;", "viewModelProvider", "Lxt3/a;", "getViewModelProvider", "()Lxt3/a;", "setViewModelProvider", "(Lxt3/a;)V", "viewModel", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModel;", "getViewModel", "()Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModel;", "setViewModel", "(Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModel;)V", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "onboardingSplunkLogger", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "getOnboardingSplunkLogger", "()Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "setOnboardingSplunkLogger", "(Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalContextualOnboardingScreenActivity extends Hilt_UniversalContextualOnboardingScreenActivity {
    public static final int $stable = 8;
    public OnboardingSplunkLogger onboardingSplunkLogger;
    public UniversalContextualOnboardingViewModel viewModel;
    public ViewModelFactory viewModelFactory;
    public InterfaceC83974a<UniversalContextualOnboardingViewModel> viewModelProvider;

    /* compiled from: UniversalContextualOnboardingScreenActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity$onCreate$1", m123675f = "UniversalContextualOnboardingScreenActivity.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity$onCreate$1 */
    public static final class C119561 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: UniversalContextualOnboardingScreenActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity$onCreate$1$1", m123675f = "UniversalContextualOnboardingScreenActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ UniversalContextualOnboardingScreenActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = universalContextualOnboardingScreenActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                EGResult<OneKeyUniversalOnboardingContextualScreenFragment> contextualOnboardingScreenData = this.this$0.getViewModel().getContextualOnboardingScreenData();
                if (!(contextualOnboardingScreenData instanceof EGResult.Loading)) {
                    if (contextualOnboardingScreenData instanceof EGResult.Error) {
                        this.this$0.getOnboardingSplunkLogger().log(new OnboardingErrorSystemEvent(), this.this$0.getClass().getSimpleName(), ((EGResult.Error) contextualOnboardingScreenData).getThrowable());
                        this.this$0.getViewModel().onError(this.this$0);
                        this.this$0.finish();
                    } else {
                        if (!(contextualOnboardingScreenData instanceof EGResult.Success)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.showContextualOnboardingScreen((OneKeyUniversalOnboardingContextualScreenFragment) ((EGResult.Success) contextualOnboardingScreenData).getData());
                        this.this$0.getViewModel().endContextualScreenPerformanceTracking();
                        OnboardingLogger.DefaultImpls.log$default(this.this$0.getOnboardingSplunkLogger(), new OnboardingContextualScreenStarted(), null, null, 6, null);
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C119561(Continuation<? super C119561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalContextualOnboardingScreenActivity.this.new C119561(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity = UniversalContextualOnboardingScreenActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(universalContextualOnboardingScreenActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(universalContextualOnboardingScreenActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C119561) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showContextualOnboardingScreen(final OneKeyUniversalOnboardingContextualScreenFragment data) {
        final String value;
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;
        OneKeyUniversalOnboardingLinkFragment.Link link;
        LoyaltyEgdsStandardLinkFragment loyaltyEgdsStandardLinkFragment;
        LoyaltyEgdsStandardLinkFragment.Action action;
        UILinkActionFragment uILinkActionFragment;
        UILinkActionFragment.Resource resource;
        OneKeyUniversalOnboardingContextualScreenFragment.PrimaryLink primaryLink = data.getPrimaryLink();
        if (primaryLink == null || (oneKeyUniversalOnboardingLinkFragment = primaryLink.getOneKeyUniversalOnboardingLinkFragment()) == null || (link = oneKeyUniversalOnboardingLinkFragment.getLink()) == null || (loyaltyEgdsStandardLinkFragment = link.getLoyaltyEgdsStandardLinkFragment()) == null || (action = loyaltyEgdsStandardLinkFragment.getAction()) == null || (uILinkActionFragment = action.getUILinkActionFragment()) == null || (resource = uILinkActionFragment.getResource()) == null || (value = resource.getValue()) == null) {
            value = "";
        }
        C21021e.m61612b(this, null, C76975c.m241306c(-1857747798, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity.showContextualOnboardingScreen.1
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
                    C3049b.m12472S(-1857747798, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity.showContextualOnboardingScreen.<anonymous> (UniversalContextualOnboardingScreenActivity.kt:68)");
                }
                C33416e c33416e = C33416e.f126056a;
                final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment = data;
                final UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity = this;
                final String str = value;
                c33416e.m99020b(C76975c.m241308e(-1615422462, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity.showContextualOnboardingScreen.1.1

                    /* compiled from: UniversalContextualOnboardingScreenActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity$showContextualOnboardingScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894061 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ OneKeyUniversalOnboardingContextualScreenFragment $data;
                        final /* synthetic */ String $url;
                        final /* synthetic */ UniversalContextualOnboardingScreenActivity this$0;

                        public C894061(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity, String str) {
                            this.$data = oneKeyUniversalOnboardingContextualScreenFragment;
                            this.this$0 = universalContextualOnboardingScreenActivity;
                            this.$url = str;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity) {
                            universalContextualOnboardingScreenActivity.getViewModel().onPrimaryButtonClicked(universalContextualOnboardingScreenActivity);
                            universalContextualOnboardingScreenActivity.finish();
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity, String str) {
                            universalContextualOnboardingScreenActivity.getViewModel().onPrimaryLinkClicked(universalContextualOnboardingScreenActivity, str);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity) {
                            universalContextualOnboardingScreenActivity.getViewModel().onDismissButtonClicked(universalContextualOnboardingScreenActivity);
                            universalContextualOnboardingScreenActivity.finish();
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
                                C3049b.m12472S(-1607150857, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity.showContextualOnboardingScreen.<anonymous>.<anonymous>.<anonymous> (UniversalContextualOnboardingScreenActivity.kt:70)");
                            }
                            OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment = this.$data;
                            interfaceC3048a.mo12271u(1412106295);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UniversalContextualOnboardingScreenActivity.C119571.AnonymousClass1.C894061.invoke$lambda$1$lambda$0(universalContextualOnboardingScreenActivity);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            Function0 function0 = (Function0) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(1412112021);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$url);
                            final UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity2 = this.this$0;
                            final String str = this.$url;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.b
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UniversalContextualOnboardingScreenActivity.C119571.AnonymousClass1.C894061.invoke$lambda$3$lambda$2(universalContextualOnboardingScreenActivity2, str);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            Function0 function02 = (Function0) objMo12199O2;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(1412116727);
                            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                            final UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity3 = this.this$0;
                            Object objMo12199O3 = interfaceC3048a.mo12199O();
                            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.c
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UniversalContextualOnboardingScreenActivity.C119571.AnonymousClass1.C894061.invoke$lambda$5$lambda$4(universalContextualOnboardingScreenActivity3);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O3);
                            }
                            interfaceC3048a.mo12262r();
                            C37714x0.m112799X(oneKeyUniversalOnboardingContextualScreenFragment, function0, function02, (Function0) objMo12199O3, interfaceC3048a, OneKeyUniversalOnboardingContextualScreenFragment.f259126m, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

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
                            C3049b.m12472S(-1615422462, i15, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingScreenActivity.showContextualOnboardingScreen.<anonymous>.<anonymous> (UniversalContextualOnboardingScreenActivity.kt:69)");
                        }
                        AppThemeKt.AppTheme(C76975c.m241308e(-1607150857, true, new C894061(oneKeyUniversalOnboardingContextualScreenFragment, universalContextualOnboardingScreenActivity, str), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    @NotNull
    public final OnboardingSplunkLogger getOnboardingSplunkLogger() {
        OnboardingSplunkLogger onboardingSplunkLogger = this.onboardingSplunkLogger;
        if (onboardingSplunkLogger != null) {
            return onboardingSplunkLogger;
        }
        Intrinsics.m123828w("onboardingSplunkLogger");
        return null;
    }

    @NotNull
    public final UniversalContextualOnboardingViewModel getViewModel() {
        UniversalContextualOnboardingViewModel universalContextualOnboardingViewModel = this.viewModel;
        if (universalContextualOnboardingViewModel != null) {
            return universalContextualOnboardingViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @NotNull
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<UniversalContextualOnboardingViewModel> getViewModelProvider() {
        InterfaceC83974a<UniversalContextualOnboardingViewModel> interfaceC83974a = this.viewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.Hilt_UniversalContextualOnboardingScreenActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setViewModel((UniversalContextualOnboardingViewModel) getViewModelFactory().newViewModel((FragmentActivity) this, (InterfaceC83974a) getViewModelProvider()));
        getViewModel().startContextualScreenPerformanceTracking();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C119561(null), 3, null);
    }

    public final void setOnboardingSplunkLogger(@NotNull OnboardingSplunkLogger onboardingSplunkLogger) {
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "<set-?>");
        this.onboardingSplunkLogger = onboardingSplunkLogger;
    }

    public final void setViewModel(@NotNull UniversalContextualOnboardingViewModel universalContextualOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(universalContextualOnboardingViewModel, "<set-?>");
        this.viewModel = universalContextualOnboardingViewModel;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void setViewModelProvider(@NotNull InterfaceC83974a<UniversalContextualOnboardingViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.viewModelProvider = interfaceC83974a;
    }
}

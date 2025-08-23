package com.expedia.bookings.loyalty.onboarding.presignin;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.onboarding.OnboardingClickstreamTrackingProvider;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingErrorSystemEvent;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingPreSignInScreenStarted;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.util.NotNullObservableProperty;
import du3.C23268a;
import hz2.C33416e;
import kotlin.C37683n;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import re.LoyaltyAnonymousOnboardingScreenFragment;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PreSignInActivityV2.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR+\u0010I\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\u001f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInActivityV2;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Lre/kz;", "data", "Lkotlin/Function0;", "", "onPrimaryButtonClicked", "onDismissIconClicked", "showPreSignInScreen", "(Lre/kz;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;", "viewModelProvider", "Lxt3/a;", "getViewModelProvider", "()Lxt3/a;", "setViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "preSignInRepository", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "getPreSignInRepository", "()Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "setPreSignInRepository", "(Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;)V", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onboardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "getOnboardingController", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "setOnboardingController", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;)V", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "onboardingSplunkLogger", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "getOnboardingSplunkLogger", "()Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "setOnboardingSplunkLogger", "(Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;)V", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;", "clickstreamTrackingProvider", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;", "getClickstreamTrackingProvider", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;", "setClickstreamTrackingProvider", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;)V", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;", "setViewModel", "(Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;)V", "viewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PreSignInActivityV2 extends Hilt_PreSignInActivityV2 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(PreSignInActivityV2.class, "viewModel", "getViewModel()Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;", 0))};
    public static final int $stable = 8;
    public OnboardingClickstreamTrackingProvider clickstreamTrackingProvider;
    public OnboardingController onboardingController;
    public OnboardingSplunkLogger onboardingSplunkLogger;
    public PreSignInRepository preSignInRepository;
    public SignInLauncher signInLauncher;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel = new NotNullObservableProperty<PreSignInViewModel>() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.util.NotNullObservableProperty
        public void afterChange(PreSignInViewModel newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };
    public ViewModelFactory viewModelFactory;
    public InterfaceC83974a<PreSignInViewModel> viewModelProvider;

    /* compiled from: PreSignInActivityV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2$onCreate$1", m123675f = "PreSignInActivityV2.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2$onCreate$1 */
    public static final class C119441 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PreSignInActivityV2.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2$onCreate$1$1", m123675f = "PreSignInActivityV2.kt", m123676l = {60}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PreSignInActivityV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PreSignInActivityV2 preSignInActivityV2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = preSignInActivityV2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(PreSignInActivityV2 preSignInActivityV2) {
                OnboardingClickstreamTrackingProvider.reportAppOnboardingSignInSelected$default(preSignInActivityV2.getClickstreamTrackingProvider(), null, 1, null);
                preSignInActivityV2.getOnboardingController().onSectionEnd(preSignInActivityV2);
                preSignInActivityV2.finish();
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(PreSignInActivityV2 preSignInActivityV2) {
                OnboardingClickstreamTrackingProvider.reportAppOnboardingDismissSelected$default(preSignInActivityV2.getClickstreamTrackingProvider(), null, 1, null);
                preSignInActivityV2.getOnboardingController().onOnboardingTerminated(preSignInActivityV2);
                preSignInActivityV2.finish();
                return Unit.f159932a;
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
                    if (this.this$0.getViewModel().isPrefetchDisabled()) {
                        PreSignInRepository preSignInRepository = this.this$0.getPreSignInRepository();
                        this.label = 1;
                        if (preSignInRepository.fetchPreSignInData(this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                EGResult<LoyaltyAnonymousOnboardingScreenFragment> value = this.this$0.getViewModel().getPreSignInData().getValue();
                if (value instanceof EGResult.Error) {
                    this.this$0.getOnboardingSplunkLogger().log(new OnboardingErrorSystemEvent(), this.this$0.getClass().getSimpleName(), ((EGResult.Error) value).getThrowable());
                    this.this$0.getOnboardingController().onOnboardingTerminated(this.this$0);
                } else if (!(value instanceof EGResult.Loading)) {
                    if (!(value instanceof EGResult.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OnboardingClickstreamTrackingProvider.reportAppOnboardingViewedEvent$default(this.this$0.getClickstreamTrackingProvider(), null, 1, null);
                    PreSignInActivityV2 preSignInActivityV2 = this.this$0;
                    LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment = (LoyaltyAnonymousOnboardingScreenFragment) ((EGResult.Success) value).getData();
                    final PreSignInActivityV2 preSignInActivityV22 = this.this$0;
                    Function0 function0 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PreSignInActivityV2.C119441.AnonymousClass1.invokeSuspend$lambda$0(preSignInActivityV22);
                        }
                    };
                    final PreSignInActivityV2 preSignInActivityV23 = this.this$0;
                    preSignInActivityV2.showPreSignInScreen(loyaltyAnonymousOnboardingScreenFragment, function0, new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PreSignInActivityV2.C119441.AnonymousClass1.invokeSuspend$lambda$1(preSignInActivityV23);
                        }
                    });
                    this.this$0.getViewModel().endPreSignInScreenPerformanceTracking();
                    this.this$0.getViewModel().saveUserHasSeenPreSignInScreen();
                    OnboardingLogger.DefaultImpls.log$default(this.this$0.getOnboardingSplunkLogger(), new OnboardingPreSignInScreenStarted(), null, null, 6, null);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C119441(Continuation<? super C119441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreSignInActivityV2.this.new C119441(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PreSignInActivityV2 preSignInActivityV2 = PreSignInActivityV2.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(preSignInActivityV2, null);
                this.label = 1;
                if (C4124p0.m18742b(preSignInActivityV2, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C119441) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPreSignInScreen(final LoyaltyAnonymousOnboardingScreenFragment data, final Function0<Unit> onPrimaryButtonClicked, final Function0<Unit> onDismissIconClicked) {
        C21021e.m61612b(this, null, C76975c.m241306c(-1257297306, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2.showPreSignInScreen.3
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
                    C3049b.m12472S(-1257297306, i14, -1, "com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2.showPreSignInScreen.<anonymous> (PreSignInActivityV2.kt:98)");
                }
                C33416e c33416e = C33416e.f126056a;
                final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment = data;
                final Function0<Unit> function0 = onPrimaryButtonClicked;
                final Function0<Unit> function02 = onDismissIconClicked;
                c33416e.m99020b(C76975c.m241308e(-1557225538, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2.showPreSignInScreen.3.1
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
                            C3049b.m12472S(-1557225538, i15, -1, "com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2.showPreSignInScreen.<anonymous>.<anonymous> (PreSignInActivityV2.kt:99)");
                        }
                        final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment2 = loyaltyAnonymousOnboardingScreenFragment;
                        final Function0<Unit> function03 = function0;
                        final Function0<Unit> function04 = function02;
                        AppThemeKt.AppTheme(C76975c.m241308e(863449843, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2.showPreSignInScreen.3.1.1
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
                                    C3049b.m12472S(863449843, i16, -1, "com.expedia.bookings.loyalty.onboarding.presignin.PreSignInActivityV2.showPreSignInScreen.<anonymous>.<anonymous>.<anonymous> (PreSignInActivityV2.kt:100)");
                                }
                                C37683n.m112736x(loyaltyAnonymousOnboardingScreenFragment2, function03, function04, interfaceC3048a3, LoyaltyAnonymousOnboardingScreenFragment.f258073j, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showPreSignInScreen$default(PreSignInActivityV2 preSignInActivityV2, LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, Function0 function0, Function0 function02, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function0 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        if ((i14 & 4) != 0) {
            function02 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.presignin.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        preSignInActivityV2.showPreSignInScreen(loyaltyAnonymousOnboardingScreenFragment, function0, function02);
    }

    @NotNull
    public final OnboardingClickstreamTrackingProvider getClickstreamTrackingProvider() {
        OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider = this.clickstreamTrackingProvider;
        if (onboardingClickstreamTrackingProvider != null) {
            return onboardingClickstreamTrackingProvider;
        }
        Intrinsics.m123828w("clickstreamTrackingProvider");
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
    public final OnboardingSplunkLogger getOnboardingSplunkLogger() {
        OnboardingSplunkLogger onboardingSplunkLogger = this.onboardingSplunkLogger;
        if (onboardingSplunkLogger != null) {
            return onboardingSplunkLogger;
        }
        Intrinsics.m123828w("onboardingSplunkLogger");
        return null;
    }

    @NotNull
    public final PreSignInRepository getPreSignInRepository() {
        PreSignInRepository preSignInRepository = this.preSignInRepository;
        if (preSignInRepository != null) {
            return preSignInRepository;
        }
        Intrinsics.m123828w("preSignInRepository");
        return null;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final PreSignInViewModel getViewModel() {
        return (PreSignInViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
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
    public final InterfaceC83974a<PreSignInViewModel> getViewModelProvider() {
        InterfaceC83974a<PreSignInViewModel> interfaceC83974a = this.viewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.Hilt_PreSignInActivityV2, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setViewModel((PreSignInViewModel) getViewModelFactory().newViewModel((FragmentActivity) this, (InterfaceC83974a) getViewModelProvider()));
        getViewModel().startPreSignInScreenPerformanceTracking();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C119441(null), 3, null);
    }

    public final void setClickstreamTrackingProvider(@NotNull OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider) {
        Intrinsics.checkNotNullParameter(onboardingClickstreamTrackingProvider, "<set-?>");
        this.clickstreamTrackingProvider = onboardingClickstreamTrackingProvider;
    }

    public final void setOnboardingController(@NotNull OnboardingController onboardingController) {
        Intrinsics.checkNotNullParameter(onboardingController, "<set-?>");
        this.onboardingController = onboardingController;
    }

    public final void setOnboardingSplunkLogger(@NotNull OnboardingSplunkLogger onboardingSplunkLogger) {
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "<set-?>");
        this.onboardingSplunkLogger = onboardingSplunkLogger;
    }

    public final void setPreSignInRepository(@NotNull PreSignInRepository preSignInRepository) {
        Intrinsics.checkNotNullParameter(preSignInRepository, "<set-?>");
        this.preSignInRepository = preSignInRepository;
    }

    public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
        this.signInLauncher = signInLauncher;
    }

    public final void setViewModel(@NotNull PreSignInViewModel preSignInViewModel) {
        Intrinsics.checkNotNullParameter(preSignInViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], preSignInViewModel);
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void setViewModelProvider(@NotNull InterfaceC83974a<PreSignInViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.viewModelProvider = interfaceC83974a;
    }
}

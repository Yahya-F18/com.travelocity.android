package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingEmptyResponse;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingErrorSystemEvent;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingMutationErrorSystemEvent;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingWelcomeScreenStarted;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.theme.AppThemeKt;
import du3.C23268a;
import hz2.C33416e;
import kotlin.C37717z;
import kotlin.C90416d1;
import kotlin.KotlinNothingValueException;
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
import p163d.C21020d;
import p163d.C21021e;
import p658v0.C76975c;
import re.OneKeyUniversalOnboardingLinkFragment;
import re.OneKeyUniversalOnboardingWelcomeScreen;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "onLoading", "showErrorScreen", "Lre/o70;", "data", "showMutationErrorScreen", "(Lre/o70;)V", "showUniversalOnboardingScreen", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;", "universalOnboardingActivityViewModelProvider", "Lxt3/a;", "getUniversalOnboardingActivityViewModelProvider", "()Lxt3/a;", "setUniversalOnboardingActivityViewModelProvider", "(Lxt3/a;)V", "viewModel", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;", "getViewModel", "()Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;", "setViewModel", "(Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;)V", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "onboardingSplunkLogger", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "getOnboardingSplunkLogger", "()Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "setOnboardingSplunkLogger", "(Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingWelcomeScreenActivity extends Hilt_UniversalOnboardingWelcomeScreenActivity {
    public static final int $stable = 8;
    public OnboardingSplunkLogger onboardingSplunkLogger;
    public InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> universalOnboardingActivityViewModelProvider;
    public UniversalOnboardingWelcomeScreenViewModel viewModel;
    public ViewModelFactory viewModelFactory;

    /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$onCreate$1", m123675f = "UniversalOnboardingWelcomeScreenActivity.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$onCreate$1 */
    public static final class C119581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$onCreate$1$1", m123675f = "UniversalOnboardingWelcomeScreenActivity.kt", m123676l = {59}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$onCreate$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ UniversalOnboardingWelcomeScreenActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = universalOnboardingWelcomeScreenActivity;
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
                    InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> universalOnboardingObservable = this.this$0.getViewModel().getUniversalOnboardingObservable();
                    final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = this.this$0;
                    InterfaceC5606j<? super EGResult<OneKeyUniversalOnboardingWelcomeScreen>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.onCreate.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((EGResult<OneKeyUniversalOnboardingWelcomeScreen>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(EGResult<OneKeyUniversalOnboardingWelcomeScreen> eGResult, Continuation<? super Unit> continuation) {
                            if (eGResult instanceof EGResult.Error) {
                                EGResult.Error error = (EGResult.Error) eGResult;
                                if (Intrinsics.m123810e(error.getThrowable().getMessage(), UniversalOnboardingRepositoryKt.ERROR_MESSAGE)) {
                                    universalOnboardingWelcomeScreenActivity.getOnboardingSplunkLogger().log(new OnboardingEmptyResponse(), universalOnboardingWelcomeScreenActivity.getClass().getSimpleName(), error.getThrowable());
                                    universalOnboardingWelcomeScreenActivity.getViewModel().endSection(universalOnboardingWelcomeScreenActivity);
                                    universalOnboardingWelcomeScreenActivity.finish();
                                } else {
                                    universalOnboardingWelcomeScreenActivity.getOnboardingSplunkLogger().log(new OnboardingErrorSystemEvent(), universalOnboardingWelcomeScreenActivity.getClass().getSimpleName(), error.getThrowable());
                                    universalOnboardingWelcomeScreenActivity.showErrorScreen();
                                }
                            } else if (eGResult instanceof EGResult.Success) {
                                Object data = ((EGResult.Success) eGResult).getData();
                                UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity2 = universalOnboardingWelcomeScreenActivity;
                                universalOnboardingWelcomeScreenActivity2.showUniversalOnboardingScreen((OneKeyUniversalOnboardingWelcomeScreen) data);
                                universalOnboardingWelcomeScreenActivity2.getViewModel().endWelcomeScreenPerformanceTracking();
                                OnboardingLogger.DefaultImpls.log$default(universalOnboardingWelcomeScreenActivity2.getOnboardingSplunkLogger(), new OnboardingWelcomeScreenStarted(), null, null, 6, null);
                            } else {
                                if (!(eGResult instanceof EGResult.Loading)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                universalOnboardingWelcomeScreenActivity.onLoading();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (universalOnboardingObservable.collect(interfaceC5606j, this) == objM68194g) {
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

        public C119581(Continuation<? super C119581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalOnboardingWelcomeScreenActivity.this.new C119581(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = UniversalOnboardingWelcomeScreenActivity.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(universalOnboardingWelcomeScreenActivity, null);
                this.label = 1;
                if (C4124p0.m18742b(universalOnboardingWelcomeScreenActivity, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C119581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$showErrorScreen$1 */
    public static final class C119591 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C119591() {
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
                C3049b.m12472S(-1238305506, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showErrorScreen.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:114)");
            }
            C33416e c33416e = C33416e.f126056a;
            final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = UniversalOnboardingWelcomeScreenActivity.this;
            c33416e.m99020b(C76975c.m241308e(2056498806, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showErrorScreen.1.1

                /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$showErrorScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C894081 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ UniversalOnboardingWelcomeScreenActivity this$0;

                    public C894081(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity) {
                        this.this$0 = universalOnboardingWelcomeScreenActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onPrimaryButtonClicked(universalOnboardingWelcomeScreenActivity);
                        universalOnboardingWelcomeScreenActivity.finish();
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onDismissIconClicked(universalOnboardingWelcomeScreenActivity);
                        universalOnboardingWelcomeScreenActivity.finish();
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-866146005, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showErrorScreen.<anonymous>.<anonymous>.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:116)");
                        }
                        interfaceC3048a.mo12271u(598433734);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.e
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119591.AnonymousClass1.C894081.invoke$lambda$1$lambda$0(universalOnboardingWelcomeScreenActivity);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(598439492);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.f
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119591.AnonymousClass1.C894081.invoke$lambda$3$lambda$2(universalOnboardingWelcomeScreenActivity2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C90416d1.m112688j(function0, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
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
                        C3049b.m12472S(2056498806, i15, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showErrorScreen.<anonymous>.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:115)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(-866146005, true, new C894081(universalOnboardingWelcomeScreenActivity), interfaceC3048a2, 54), interfaceC3048a2, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            interfaceC3048a.mo12271u(-683519660);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$showMutationErrorScreen$1 */
    public static final class C119601 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen $data;

        public C119601(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen) {
            this.$data = oneKeyUniversalOnboardingWelcomeScreen;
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
                C3049b.m12472S(1205885620, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showMutationErrorScreen.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:135)");
            }
            C33416e c33416e = C33416e.f126056a;
            final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = UniversalOnboardingWelcomeScreenActivity.this;
            final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = this.$data;
            c33416e.m99020b(C76975c.m241308e(1482979852, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showMutationErrorScreen.1.1

                /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$showMutationErrorScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C894091 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen $data;
                    final /* synthetic */ UniversalOnboardingWelcomeScreenActivity this$0;

                    public C894091(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen) {
                        this.this$0 = universalOnboardingWelcomeScreenActivity;
                        this.$data = oneKeyUniversalOnboardingWelcomeScreen;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen) {
                        universalOnboardingWelcomeScreenActivity.showUniversalOnboardingScreen(oneKeyUniversalOnboardingWelcomeScreen);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen) {
                        universalOnboardingWelcomeScreenActivity.showUniversalOnboardingScreen(oneKeyUniversalOnboardingWelcomeScreen);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1750597631, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showMutationErrorScreen.<anonymous>.<anonymous>.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:137)");
                        }
                        interfaceC3048a.mo12271u(1997013217);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$data);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = this.this$0;
                        final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = this.$data;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.h
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119601.AnonymousClass1.C894091.invoke$lambda$1$lambda$0(universalOnboardingWelcomeScreenActivity, oneKeyUniversalOnboardingWelcomeScreen);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(1997016033);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$data);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity2 = this.this$0;
                        final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen2 = this.$data;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119601.AnonymousClass1.C894091.invoke$lambda$3$lambda$2(universalOnboardingWelcomeScreenActivity2, oneKeyUniversalOnboardingWelcomeScreen2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C90416d1.m112688j(function0, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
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
                        C3049b.m12472S(1482979852, i15, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showMutationErrorScreen.<anonymous>.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:136)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(-1750597631, true, new C894091(universalOnboardingWelcomeScreenActivity, oneKeyUniversalOnboardingWelcomeScreen), interfaceC3048a2, 54), interfaceC3048a2, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            interfaceC3048a.mo12271u(-1357532917);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$showUniversalOnboardingScreen$1 */
    public static final class C119611 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen $data;
        final /* synthetic */ String $learnMoreLink;
        final /* synthetic */ String $privacyStatementLink;
        final /* synthetic */ String $termsAndConditionsLink;
        final /* synthetic */ UniversalOnboardingWelcomeScreenActivity this$0;

        public C119611(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, String str, String str2, String str3) {
            this.$data = oneKeyUniversalOnboardingWelcomeScreen;
            this.this$0 = universalOnboardingWelcomeScreenActivity;
            this.$learnMoreLink = str;
            this.$termsAndConditionsLink = str2;
            this.$privacyStatementLink = str3;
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
                C3049b.m12472S(-712554149, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showUniversalOnboardingScreen.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:159)");
            }
            C33416e c33416e = C33416e.f126056a;
            final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = this.$data;
            final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = this.this$0;
            final String str = this.$learnMoreLink;
            final String str2 = this.$termsAndConditionsLink;
            final String str3 = this.$privacyStatementLink;
            c33416e.m99020b(C76975c.m241308e(-2091088205, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showUniversalOnboardingScreen.1.1

                /* compiled from: UniversalOnboardingWelcomeScreenActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity$showUniversalOnboardingScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C894101 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen $data;
                    final /* synthetic */ String $learnMoreLink;
                    final /* synthetic */ String $privacyStatementLink;
                    final /* synthetic */ String $termsAndConditionsLink;
                    final /* synthetic */ UniversalOnboardingWelcomeScreenActivity this$0;

                    public C894101(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, String str, String str2, String str3) {
                        this.$data = oneKeyUniversalOnboardingWelcomeScreen;
                        this.this$0 = universalOnboardingWelcomeScreenActivity;
                        this.$learnMoreLink = str;
                        this.$termsAndConditionsLink = str2;
                        this.$privacyStatementLink = str3;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, String str) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onLearnMoreLinkClicked(universalOnboardingWelcomeScreenActivity, str);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$11$lambda$10(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen) {
                        universalOnboardingWelcomeScreenActivity.showMutationErrorScreen(oneKeyUniversalOnboardingWelcomeScreen);
                        OnboardingLogger.DefaultImpls.log$default(universalOnboardingWelcomeScreenActivity.getOnboardingSplunkLogger(), new OnboardingMutationErrorSystemEvent(), null, null, 6, null);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, String str) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onTermsAndConditionsCLicked(universalOnboardingWelcomeScreenActivity, str);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, String str) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onPrivacyStatementClicked(universalOnboardingWelcomeScreenActivity, str);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$7$lambda$6(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onPrimaryButtonClicked(universalOnboardingWelcomeScreenActivity);
                        universalOnboardingWelcomeScreenActivity.finish();
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$9$lambda$8(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity) {
                        universalOnboardingWelcomeScreenActivity.getViewModel().onDismissIconClicked(universalOnboardingWelcomeScreenActivity);
                        universalOnboardingWelcomeScreenActivity.finish();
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
                            C3049b.m12472S(1098842344, i14, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showUniversalOnboardingScreen.<anonymous>.<anonymous>.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:161)");
                        }
                        OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = this.$data;
                        interfaceC3048a.mo12271u(-1822814612);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$learnMoreLink);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity = this.this$0;
                        final String str = this.$learnMoreLink;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119611.AnonymousClass1.C894101.invoke$lambda$1$lambda$0(universalOnboardingWelcomeScreenActivity, str);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1822806310);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$termsAndConditionsLink);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity2 = this.this$0;
                        final String str2 = this.$termsAndConditionsLink;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.l
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119611.AnonymousClass1.C894101.invoke$lambda$3$lambda$2(universalOnboardingWelcomeScreenActivity2, str2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        Function0 function02 = (Function0) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1822797736);
                        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$privacyStatementLink);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity3 = this.this$0;
                        final String str3 = this.$privacyStatementLink;
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.m
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119611.AnonymousClass1.C894101.invoke$lambda$5$lambda$4(universalOnboardingWelcomeScreenActivity3, str3);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        Function0 function03 = (Function0) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1822792284);
                        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.this$0);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity4 = this.this$0;
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.n
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119611.AnonymousClass1.C894101.invoke$lambda$7$lambda$6(universalOnboardingWelcomeScreenActivity4);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        Function0 function04 = (Function0) objMo12199O4;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1822786526);
                        boolean zMo12203Q5 = interfaceC3048a.mo12203Q(this.this$0);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity5 = this.this$0;
                        Object objMo12199O5 = interfaceC3048a.mo12199O();
                        if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O5 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.o
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119611.AnonymousClass1.C894101.invoke$lambda$9$lambda$8(universalOnboardingWelcomeScreenActivity5);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O5);
                        }
                        Function0 function05 = (Function0) objMo12199O5;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1822780941);
                        boolean zMo12203Q6 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$data);
                        final UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity6 = this.this$0;
                        final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen2 = this.$data;
                        Object objMo12199O6 = interfaceC3048a.mo12199O();
                        if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O6 = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.p
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UniversalOnboardingWelcomeScreenActivity.C119611.AnonymousClass1.C894101.invoke$lambda$11$lambda$10(universalOnboardingWelcomeScreenActivity6, oneKeyUniversalOnboardingWelcomeScreen2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O6);
                        }
                        interfaceC3048a.mo12262r();
                        C37717z.m112856k(oneKeyUniversalOnboardingWelcomeScreen, function0, function02, function03, function04, function05, (Function0) objMo12199O6, interfaceC3048a, OneKeyUniversalOnboardingWelcomeScreen.f258871o, 0);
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
                        C3049b.m12472S(-2091088205, i15, -1, "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenActivity.showUniversalOnboardingScreen.<anonymous>.<anonymous> (UniversalOnboardingWelcomeScreenActivity.kt:160)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(1098842344, true, new C894101(oneKeyUniversalOnboardingWelcomeScreen, universalOnboardingWelcomeScreenActivity, str, str2, str3), interfaceC3048a2, 54), interfaceC3048a2, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            interfaceC3048a.mo12271u(1463078130);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoading() {
        C21021e.m61612b(this, null, ComposableSingletons$UniversalOnboardingWelcomeScreenActivityKt.INSTANCE.m279885getLambda2$project_travelocityRelease(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorScreen() {
        C21021e.m61612b(this, null, C76975c.m241306c(-1238305506, true, new C119591()), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMutationErrorScreen(OneKeyUniversalOnboardingWelcomeScreen data) {
        C21021e.m61612b(this, null, C76975c.m241306c(1205885620, true, new C119601(data)), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUniversalOnboardingScreen(OneKeyUniversalOnboardingWelcomeScreen data) {
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment2;
        String strLinkValue = UniversalOnboardingWelcomeScreenActivityKt.linkValue(data.getLearnMoreLink().getOneKeyUniversalOnboardingLinkFragment());
        OneKeyUniversalOnboardingWelcomeScreen.PrivacyLink privacyLink = data.getPrivacyLink();
        String strLinkValue2 = (privacyLink == null || (oneKeyUniversalOnboardingLinkFragment2 = privacyLink.getOneKeyUniversalOnboardingLinkFragment()) == null) ? null : UniversalOnboardingWelcomeScreenActivityKt.linkValue(oneKeyUniversalOnboardingLinkFragment2);
        String str = strLinkValue2 == null ? "" : strLinkValue2;
        OneKeyUniversalOnboardingWelcomeScreen.TermsAndConditionsLink termsAndConditionsLink = data.getTermsAndConditionsLink();
        String strLinkValue3 = (termsAndConditionsLink == null || (oneKeyUniversalOnboardingLinkFragment = termsAndConditionsLink.getOneKeyUniversalOnboardingLinkFragment()) == null) ? null : UniversalOnboardingWelcomeScreenActivityKt.linkValue(oneKeyUniversalOnboardingLinkFragment);
        C21021e.m61612b(this, null, C76975c.m241306c(-712554149, true, new C119611(data, this, strLinkValue, strLinkValue3 == null ? "" : strLinkValue3, str)), 1, null);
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
    public final InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> getUniversalOnboardingActivityViewModelProvider() {
        InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> interfaceC83974a = this.universalOnboardingActivityViewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("universalOnboardingActivityViewModelProvider");
        return null;
    }

    @NotNull
    public final UniversalOnboardingWelcomeScreenViewModel getViewModel() {
        UniversalOnboardingWelcomeScreenViewModel universalOnboardingWelcomeScreenViewModel = this.viewModel;
        if (universalOnboardingWelcomeScreenViewModel != null) {
            return universalOnboardingWelcomeScreenViewModel;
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

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.Hilt_UniversalOnboardingWelcomeScreenActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setViewModel((UniversalOnboardingWelcomeScreenViewModel) getViewModelFactory().newViewModel((FragmentActivity) this, (InterfaceC83974a) getUniversalOnboardingActivityViewModelProvider()));
        getViewModel().startWelcomeScreenPerformanceTracking();
        getViewModel().subscribeUIToRepositoryState();
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C119581(null), 3, null);
    }

    public final void setOnboardingSplunkLogger(@NotNull OnboardingSplunkLogger onboardingSplunkLogger) {
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "<set-?>");
        this.onboardingSplunkLogger = onboardingSplunkLogger;
    }

    public final void setUniversalOnboardingActivityViewModelProvider(@NotNull InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.universalOnboardingActivityViewModelProvider = interfaceC83974a;
    }

    public final void setViewModel(@NotNull UniversalOnboardingWelcomeScreenViewModel universalOnboardingWelcomeScreenViewModel) {
        Intrinsics.checkNotNullParameter(universalOnboardingWelcomeScreenViewModel, "<set-?>");
        this.viewModel = universalOnboardingWelcomeScreenViewModel;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }
}

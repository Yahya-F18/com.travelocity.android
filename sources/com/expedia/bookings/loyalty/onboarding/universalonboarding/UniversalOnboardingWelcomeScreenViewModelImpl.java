package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.onboarding.OnboardingComponentId;
import com.expedia.bookings.loyalty.onboarding.OnboardingComponentsKt;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.RouterBucketingUtil;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import re.OneKeyUniversalOnboardingWelcomeScreen;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalOnboardingWelcomeScreenViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u001f\u0010!\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\u0019J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010'\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010.R&\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModelImpl;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "universalOnboaringRepository", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onboardingController", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "oneKeyUser", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "traceProvider", "Lcom/expedia/util/RouterBucketingUtil;", "bucketingUtil", "<init>", "(Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;Ltj0/c0;Lcom/expedia/bookings/loyalty/OneKeyUser;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;Lcom/expedia/util/RouterBucketingUtil;)V", "Landroid/content/Context;", "context", "", "url", "", "openOnboardingWebView", "(Landroid/content/Context;Ljava/lang/String;)V", "subscribeUIToRepositoryState", "()V", "learnMoreLink", "onLearnMoreLinkClicked", "termsAndConditionsLink", "onTermsAndConditionsCLicked", "privacyStatementLink", "onPrivacyStatementClicked", "onPrimaryButtonClicked", "(Landroid/content/Context;)V", "onDismissIconClicked", "startWelcomeScreenPerformanceTracking", "endWelcomeScreenPerformanceTracking", "endSection", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "Ltj0/c0;", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Lcom/expedia/util/RouterBucketingUtil;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/o70;", "universalOnboardingObservable", "Law3/e0;", "getUniversalOnboardingObservable", "()Law3/e0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingWelcomeScreenViewModelImpl extends AbstractC4086d1 implements UniversalOnboardingWelcomeScreenViewModel {
    public static final int $stable = 8;

    @NotNull
    private final RouterBucketingUtil bucketingUtil;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final OnboardingController onboardingController;

    @NotNull
    private final OneKeyUser oneKeyUser;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final BexTraceProvider traceProvider;

    @NotNull
    private final InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> universalOnboardingObservable;

    @NotNull
    private final UniversalOnboardingRepository universalOnboaringRepository;

    /* compiled from: UniversalOnboardingWelcomeScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$1", m123675f = "UniversalOnboardingWelcomeScreenViewModel.kt", m123676l = {68, 73}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$1 */
    public static final class C119621 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C119621(Continuation<? super C119621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalOnboardingWelcomeScreenViewModelImpl.this.new C119621(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
        
            if (r7.collect(r1, r6) == r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L1b
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L16:
                kotlin.ResultKt.m122984b(r7)
                goto L94
            L1b:
                java.lang.Object r1 = r6.L$1
                com.expedia.analytics.tracking.trace.BexTrace r1 = (com.expedia.analytics.tracking.trace.BexTrace) r1
                java.lang.Object r3 = r6.L$0
                com.expedia.analytics.tracking.trace.BexTrace r3 = (com.expedia.analytics.tracking.trace.BexTrace) r3
                kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L2d
                kotlin.Result r7 = (kotlin.Result) r7     // Catch: java.lang.Throwable -> L2d
                java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L2d
                goto L59
            L2d:
                r6 = move-exception
                goto L9c
            L2f:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl r7 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.this
                com.expedia.analytics.tracking.trace.BexTraceProvider r7 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.access$getTraceProvider$p(r7)
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl r1 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.this
                java.lang.String r4 = "AppStartupMeasurementEvent"
                java.lang.String r5 = "app_startup_onboarding_fetch"
                com.expedia.analytics.tracking.trace.BexTrace r7 = r7.newTrace(r4, r5)
                r7.start()
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository r1 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.access$getUniversalOnboaringRepository$p(r1)     // Catch: java.lang.Throwable -> L9a
                r6.L$0 = r7     // Catch: java.lang.Throwable -> L9a
                r6.L$1 = r7     // Catch: java.lang.Throwable -> L9a
                r6.label = r3     // Catch: java.lang.Throwable -> L9a
                java.lang.Object r1 = r1.mo279886fetchUniversalOnboardingDataIoAF18A(r6)     // Catch: java.lang.Throwable -> L9a
                if (r1 != r0) goto L56
                goto L93
            L56:
                r3 = r7
                r7 = r1
                r1 = r3
            L59:
                boolean r4 = kotlin.Result.m122979g(r7)     // Catch: java.lang.Throwable -> L2d
                if (r4 == 0) goto L70
                java.lang.Throwable r7 = kotlin.Result.m122977e(r7)     // Catch: java.lang.Throwable -> L2d
                if (r7 == 0) goto L6b
                java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L2d
                if (r7 != 0) goto L6d
            L6b:
                java.lang.String r7 = "Error fetching onboarding data"
            L6d:
                com.expedia.analytics.tracking.trace.BexTraceKt.addError(r1, r7)     // Catch: java.lang.Throwable -> L2d
            L70:
                kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L2d
                r3.stop()
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl r7 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.this
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository r7 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.access$getUniversalOnboaringRepository$p(r7)
                aw3.e0 r7 = r7.getWelcomeScreenFlow()
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$1$2 r1 = new com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$1$2
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl r3 = com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.this
                r1.<init>()
                r3 = 0
                r6.L$0 = r3
                r6.L$1 = r3
                r6.label = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L94
            L93:
                return r0
            L94:
                kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
                r6.<init>()
                throw r6
            L9a:
                r6 = move-exception
                r3 = r7
            L9c:
                r3.stop()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.C119621.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C119621) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalOnboardingWelcomeScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$endSection$1", m123675f = "UniversalOnboardingWelcomeScreenViewModel.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$endSection$1 */
    public static final class C119631 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C119631(Continuation<? super C119631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalOnboardingWelcomeScreenViewModelImpl.this.new C119631(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OneKeyUser oneKeyUser = UniversalOnboardingWelcomeScreenViewModelImpl.this.oneKeyUser;
                this.label = 1;
                if (oneKeyUser.mo279880fetchOneKeyUserDataIoAF18A(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((Result) obj).getValue();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C119631) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalOnboardingWelcomeScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$subscribeUIToRepositoryState$1", m123675f = "UniversalOnboardingWelcomeScreenViewModel.kt", m123676l = {83}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl$subscribeUIToRepositoryState$1 */
    public static final class C119641 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C119641(Continuation<? super C119641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UniversalOnboardingWelcomeScreenViewModelImpl.this.new C119641(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> welcomeScreenFlow = UniversalOnboardingWelcomeScreenViewModelImpl.this.universalOnboaringRepository.getWelcomeScreenFlow();
                final UniversalOnboardingWelcomeScreenViewModelImpl universalOnboardingWelcomeScreenViewModelImpl = UniversalOnboardingWelcomeScreenViewModelImpl.this;
                InterfaceC5606j<? super EGResult<OneKeyUniversalOnboardingWelcomeScreen>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl.subscribeUIToRepositoryState.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<OneKeyUniversalOnboardingWelcomeScreen>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<OneKeyUniversalOnboardingWelcomeScreen> eGResult, Continuation<? super Unit> continuation) {
                        Object objEmit = universalOnboardingWelcomeScreenViewModelImpl.getUniversalOnboardingObservable().emit(eGResult, continuation);
                        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (welcomeScreenFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C119641) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public UniversalOnboardingWelcomeScreenViewModelImpl(@NotNull UniversalOnboardingRepository universalOnboaringRepository, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull OnboardingController onboardingController, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull OneKeyUser oneKeyUser, @NotNull BexTraceProvider traceProvider, @NotNull RouterBucketingUtil bucketingUtil) {
        Intrinsics.checkNotNullParameter(universalOnboaringRepository, "universalOnboaringRepository");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(onboardingController, "onboardingController");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(oneKeyUser, "oneKeyUser");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.universalOnboaringRepository = universalOnboaringRepository;
        this.egWebViewLauncher = egWebViewLauncher;
        this.onboardingController = onboardingController;
        this.rumTrackerProvider = rumTrackerProvider;
        this.oneKeyUser = oneKeyUser;
        this.traceProvider = traceProvider;
        this.bucketingUtil = bucketingUtil;
        this.universalOnboardingObservable = C5629u0.m25784a(new EGResult.Loading(null));
        if (bucketingUtil.isOnboardingPrefetchPostSectionEnabled()) {
            return;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C119621(null), 3, null);
    }

    private final void openOnboardingWebView(Context context, String url) {
        EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
        String string = context.getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        eGWebViewLauncher.launchOnboardingStaticWebView(context, string, url);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void endSection(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C119631(null), 3, null);
        if (this.universalOnboaringRepository.getHasContextualData()) {
            this.onboardingController.onSectionEnd(context);
        } else {
            this.onboardingController.onOnboardingTerminated(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void endWelcomeScreenPerformanceTracking() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.UNIVERSAL_ONBOARDING_SCREEN_ID;
        interfaceC72640c0.trackEvent(new ViewUsable(screenId.getId(), null, 2, 0 == true ? 1 : 0));
        this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(screenId.getId(), OnboardingComponentId.UNIVERSAL_ONBOARDING_VIEW_ID.getId(), 0, null, 12, null));
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    @NotNull
    public InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> getUniversalOnboardingObservable() {
        return this.universalOnboardingObservable;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void onDismissIconClicked(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.onboardingController.onOnboardingTerminated(context);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void onLearnMoreLinkClicked(@NotNull Context context, @NotNull String learnMoreLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(learnMoreLink, "learnMoreLink");
        openOnboardingWebView(context, learnMoreLink);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void onPrimaryButtonClicked(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        endSection(context);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void onPrivacyStatementClicked(@NotNull Context context, @NotNull String privacyStatementLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(privacyStatementLink, "privacyStatementLink");
        openOnboardingWebView(context, privacyStatementLink);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void onTermsAndConditionsCLicked(@NotNull Context context, @NotNull String termsAndConditionsLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(termsAndConditionsLink, "termsAndConditionsLink");
        openOnboardingWebView(context, termsAndConditionsLink);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void startWelcomeScreenPerformanceTracking() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.UNIVERSAL_ONBOARDING_SCREEN_ID;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), OnboardingComponentsKt.getOnboardingKeyComponentsIds(), null, 8, null));
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel
    public void subscribeUIToRepositoryState() {
        if (this.bucketingUtil.isOnboardingPrefetchPostSectionEnabled()) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C119641(null), 3, null);
        }
    }
}

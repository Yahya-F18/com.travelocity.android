package com.expedia.bookings.engagement.google;

import android.annotation.SuppressLint;
import androidx.work.AbstractC4905h0;
import androidx.work.C4893b0;
import androidx.work.C4903g0;
import androidx.work.EnumC4941j;
import androidx.work.EnumC4943k;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.engagement.google.extensions.AppEngageTravelClientKt;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker;
import com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker;
import com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.InitializedState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationData;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.bookings.work.OneTimeWorkRequestBuilderProvider;
import com.expedia.bookings.work.PeriodicWorkRequestBuilderProvider;
import du3.C23268a;
import el3.C25046a;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: GoogleEngagePublishManager.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010&\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010\u001dJ'\u0010,\u001a\u00020\u0018*\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001bH\u0016¢\u0006\u0004\b2\u0010\u001dJ\r\u00103\u001a\u00020\u001b¢\u0006\u0004\b3\u0010\u001dJ\r\u00104\u001a\u00020\u001b¢\u0006\u0004\b4\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010:R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010;R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010<R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010=R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010>R\u0014\u0010?\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010B\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010C\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010@R\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngagePublishManager;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lel3/a;", "engageTravelClient", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "googleEngageTelemetry", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderProvider;", "oneTimeWorkRequestBuilder", "Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;", "periodicWorkRequestBuilder", "Landroidx/work/h0;", "workManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "tnLHelper", "Lxv3/o0;", "ioScope", "<init>", "(Lel3/a;Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderProvider;Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;Landroidx/work/h0;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lxv3/o0;)V", "", "isExperimentEnabled", "()Z", "", "startPublishingProcess", "()V", "observeLoginState", "publishSignInCard", "publishFeaturedCluster", "publishRecommendationCluster", "scheduleFeaturedClusterPeriodicUpdates", "scheduleRecommendationClusterPeriodicUpdates", "Landroidx/work/b0;", "periodicWorkRequest", "schedulePeriodicWork", "(Landroidx/work/b0;)V", "logPeriodicWork", "", "valueToCompareAgainst", "defaultIfNull", "isLessThan", "(Ljava/lang/Integer;II)Z", "", "componentName", "logUniqueWork", "(Ljava/lang/String;)V", "initialize", "validateSignOutAndPublishFeaturedCluster", "validateSignInAndPublishRecommendationCluster", "Lel3/a;", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderProvider;", "Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;", "Landroidx/work/h0;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "Lxv3/o0;", "featuredWorkerName", "Ljava/lang/String;", "featuredPeriodicWorkerName", "recommendationWorkerName", "signInWorkerName", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngagePublishManager implements Initializer {
    public static final int $stable = 8;

    @NotNull
    private C83961b compositeDisposable;

    @NotNull
    private final C25046a engageTravelClient;

    @NotNull
    private final String featuredPeriodicWorkerName;

    @NotNull
    private final String featuredWorkerName;

    @NotNull
    private final GoogleEngageTelemetry googleEngageTelemetry;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final OneTimeWorkRequestBuilderProvider oneTimeWorkRequestBuilder;

    @NotNull
    private final PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilder;

    @NotNull
    private final String recommendationWorkerName;

    @NotNull
    private final String signInWorkerName;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TnlSDKInitializationStateHolder tnLHelper;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final UserState userState;

    @NotNull
    private final AbstractC4905h0 workManager;

    /* compiled from: GoogleEngagePublishManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngagePublishManager$initialize$1", m123675f = "GoogleEngagePublishManager.kt", m123676l = {60}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngagePublishManager$initialize$1 */
    public static final class C111881 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C111881(Continuation<? super C111881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GoogleEngagePublishManager.this.new C111881(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<TnlSDKInitializationData> state = GoogleEngagePublishManager.this.tnLHelper.getState();
                final GoogleEngagePublishManager googleEngagePublishManager = GoogleEngagePublishManager.this;
                InterfaceC5606j<? super TnlSDKInitializationData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.engagement.google.GoogleEngagePublishManager.initialize.1.1

                    /* compiled from: GoogleEngagePublishManager.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngagePublishManager$initialize$1$1$WhenMappings */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[InitializedState.values().length];
                            try {
                                iArr[InitializedState.NETWORK_DATA_RECEIVED.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[InitializedState.NETWORK_DATA_FETCH_FAILED.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TnlSDKInitializationData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TnlSDKInitializationData tnlSDKInitializationData, Continuation<? super Unit> continuation) throws ExecutionException, InterruptedException {
                        int i15 = WhenMappings.$EnumSwitchMapping$0[tnlSDKInitializationData.getNetworkStatus().ordinal()];
                        if (i15 != 1) {
                            if (i15 == 2) {
                                AppEngageTravelClientKt.updateStatus(googleEngagePublishManager.engageTravelClient, 7);
                            }
                        } else if (googleEngagePublishManager.isExperimentEnabled()) {
                            googleEngagePublishManager.startPublishingProcess();
                        } else {
                            AppEngageTravelClientKt.updateStatus(googleEngagePublishManager.engageTravelClient, 9);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (state.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C111881) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public GoogleEngagePublishManager(@NotNull C25046a engageTravelClient, @NotNull GoogleEngageTelemetry googleEngageTelemetry, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserState userState, @NotNull OneTimeWorkRequestBuilderProvider oneTimeWorkRequestBuilder, @NotNull PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilder, @NotNull AbstractC4905h0 workManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull TnlSDKInitializationStateHolder tnLHelper, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(engageTravelClient, "engageTravelClient");
        Intrinsics.checkNotNullParameter(googleEngageTelemetry, "googleEngageTelemetry");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(oneTimeWorkRequestBuilder, "oneTimeWorkRequestBuilder");
        Intrinsics.checkNotNullParameter(periodicWorkRequestBuilder, "periodicWorkRequestBuilder");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(tnLHelper, "tnLHelper");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.engageTravelClient = engageTravelClient;
        this.googleEngageTelemetry = googleEngageTelemetry;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userState = userState;
        this.oneTimeWorkRequestBuilder = oneTimeWorkRequestBuilder;
        this.periodicWorkRequestBuilder = periodicWorkRequestBuilder;
        this.workManager = workManager;
        this.tnLEvaluator = tnLEvaluator;
        this.tnLHelper = tnLHelper;
        this.ioScope = ioScope;
        this.featuredWorkerName = "GoogleEngageFeaturedWorker";
        this.featuredPeriodicWorkerName = "GoogleEngageFeaturedPeriodicWorker";
        this.recommendationWorkerName = "GoogleEngageRecommendationWorker";
        this.signInWorkerName = "GoogleEngageSignInWorker";
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isExperimentEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENGAGE_SDK_GOOGLE_PLAY_STORE_COLLECTIONS, false, 2, null);
    }

    private final boolean isLessThan(Integer num, int i14, int i15) {
        if (num != null) {
            i15 = num.intValue();
        }
        return i15 < i14;
    }

    public static /* synthetic */ boolean isLessThan$default(GoogleEngagePublishManager googleEngagePublishManager, Integer num, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return googleEngagePublishManager.isLessThan(num, i14, i15);
    }

    private final void logPeriodicWork() throws ExecutionException, InterruptedException {
        List<C4903g0> list = this.workManager.mo23418l(this.featuredWorkerName).get();
        Intrinsics.checkNotNullExpressionValue(list, "get(...)");
        C4903g0 c4903g0 = (C4903g0) CollectionsKt.firstOrNull(list);
        if (isLessThan$default(this, c4903g0 != null ? Integer.valueOf(c4903g0.getGeneration()) : null, 2, 0, 2, null)) {
            GoogleEngageTelemetry.logFeatureFlaggedEvent$default(this.googleEngageTelemetry, this.userState.isUserAuthenticated() ? this.recommendationWorkerName : this.featuredWorkerName, GoogleEngageEventType.PERIODIC_WORK_SCHEDULED, null, null, 12, null);
        }
    }

    private final void logUniqueWork(String componentName) {
        GoogleEngageTelemetry.logFeatureFlaggedEvent$default(this.googleEngageTelemetry, componentName, GoogleEngageEventType.UNIQUE_WORK_SCHEDULED, null, null, 12, null);
    }

    @SuppressLint({"CheckResult"})
    private final void observeLoginState() {
        this.compositeDisposable.dispose();
        this.compositeDisposable = new C83961b();
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().takeWhile(new InterfaceC88527q() { // from class: com.expedia.bookings.engagement.google.GoogleEngagePublishManager.observeLoginState.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return GoogleEngagePublishManager.this.isExperimentEnabled();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.engagement.google.GoogleEngagePublishManager.observeLoginState.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isLoggedIn) throws ExecutionException, InterruptedException {
                Intrinsics.checkNotNullParameter(isLoggedIn, "isLoggedIn");
                if (isLoggedIn.booleanValue()) {
                    GoogleEngagePublishManager.this.publishRecommendationCluster();
                    GoogleEngagePublishManager.this.scheduleRecommendationClusterPeriodicUpdates();
                    GoogleEngagePublishManager.this.engageTravelClient.m74407d();
                    GoogleEngagePublishManager.this.engageTravelClient.m74405b();
                    return;
                }
                GoogleEngagePublishManager.this.publishSignInCard();
                GoogleEngagePublishManager.this.publishFeaturedCluster();
                GoogleEngagePublishManager.this.scheduleFeaturedClusterPeriodicUpdates();
                GoogleEngagePublishManager.this.engageTravelClient.m74406c();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishFeaturedCluster() {
        this.workManager.m23415h(this.featuredWorkerName, EnumC4943k.KEEP, this.oneTimeWorkRequestBuilder.builder(GoogleEngageFeaturedWorker.class).m23426b());
        logUniqueWork(this.featuredWorkerName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishRecommendationCluster() {
        this.workManager.m23415h(this.recommendationWorkerName, EnumC4943k.KEEP, this.oneTimeWorkRequestBuilder.builder(GoogleEngageRecommendationWorker.class).m23426b());
        logUniqueWork(this.recommendationWorkerName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishSignInCard() {
        this.workManager.m23415h(this.signInWorkerName, EnumC4943k.KEEP, this.oneTimeWorkRequestBuilder.builder(GoogleEngageSignInWorker.class).m23426b());
        logUniqueWork(this.signInWorkerName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleFeaturedClusterPeriodicUpdates() throws ExecutionException, InterruptedException {
        PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilderProvider = this.periodicWorkRequestBuilder;
        Duration durationOfDays = Duration.ofDays(1L);
        Intrinsics.checkNotNullExpressionValue(durationOfDays, "ofDays(...)");
        schedulePeriodicWork(periodicWorkRequestBuilderProvider.builder(GoogleEngageFeaturedWorker.class, durationOfDays).m23426b());
    }

    private final void schedulePeriodicWork(C4893b0 periodicWorkRequest) throws ExecutionException, InterruptedException {
        this.workManager.mo23414g(this.featuredPeriodicWorkerName, EnumC4941j.UPDATE, periodicWorkRequest);
        logPeriodicWork();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleRecommendationClusterPeriodicUpdates() throws ExecutionException, InterruptedException {
        PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilderProvider = this.periodicWorkRequestBuilder;
        Duration durationOfDays = Duration.ofDays(1L);
        Intrinsics.checkNotNullExpressionValue(durationOfDays, "ofDays(...)");
        schedulePeriodicWork(periodicWorkRequestBuilderProvider.builder(GoogleEngageRecommendationWorker.class, durationOfDays).m23426b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPublishingProcess() throws ExecutionException, InterruptedException {
        if (this.userState.isUserAuthenticated()) {
            scheduleRecommendationClusterPeriodicUpdates();
        } else {
            publishSignInCard();
            scheduleFeaturedClusterPeriodicUpdates();
        }
        observeLoginState();
    }

    @Override // com.expedia.bookings.androidcommon.util.Initializer
    public void initialize() {
        C84086k.m264625d(this.ioScope, null, null, new C111881(null), 3, null);
    }

    public final void validateSignInAndPublishRecommendationCluster() {
        if (this.userState.isUserAuthenticated()) {
            publishRecommendationCluster();
        } else {
            AppEngageTravelClientKt.updateStatus(this.engageTravelClient, 1);
        }
    }

    public final void validateSignOutAndPublishFeaturedCluster() {
        if (this.userState.isUserAuthenticated()) {
            AppEngageTravelClientKt.updateStatus(this.engageTravelClient, 4);
        } else {
            publishFeaturedCluster();
        }
    }
}

package com.expedia.analytics.appsflyer;

import android.content.Context;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.migration.AppsFlyerMigrationHelper;
import com.expedia.analytics.appsflyer.AppsFlyerInitializer;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchInitResult;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.p085di.AppKey;
import com.expedia.bookings.platformfeatures.p085di.AppKeys;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationData;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import io.branch.referral.C35129f0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AppsFlyerInitializer.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u008b\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010#J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020!H\u0016¢\u0006\u0004\b-\u0010#J\r\u0010.\u001a\u00020!¢\u0006\u0004\b.\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00108R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00109R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00109R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010;R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010A\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?¨\u0006B"}, m122960d2 = {"Lcom/expedia/analytics/appsflyer/AppsFlyerInitializer;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/appsflyer/AppsFlyerLib;", "appsFlyerLib", "Lcom/appsflyer/migration/AppsFlyerMigrationHelper;", "appsFlyerMigrationHelper", "Landroid/content/Context;", "context", "", Element.JSON_PROPERTY_KEY, "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkListener;", "appsFlyerDeepLinkListener", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "bexTraceProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "tnlStateHolder", "Lxv3/o0;", "initializeScope", "migrationScope", "Lkotlin/coroutines/CoroutineContext;", "mainCoroutineContext", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "branchEventSource", "Lio/branch/referral/c;", "branch", "<init>", "(Lcom/appsflyer/AppsFlyerLib;Lcom/appsflyer/migration/AppsFlyerMigrationHelper;Landroid/content/Context;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkListener;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lxv3/o0;Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/analytics/legacy/branch/BranchEventSource;Lio/branch/referral/c;)V", "", "initializeWhenExperimentIsReady", "()V", "initializeWithCachedExperiment", "initializeSdk", "Lxv3/b2;", "startBranchMigration", "()Lxv3/b2;", "startForBranchMigration", "", "isExperimentEnabled", "()Z", "initialize", "startForDeeplink", "Lcom/appsflyer/AppsFlyerLib;", "Lcom/appsflyer/migration/AppsFlyerMigrationHelper;", "Landroid/content/Context;", "Ljava/lang/String;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkListener;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "Lxv3/o0;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "Lio/branch/referral/c;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "shouldStartForBranchMigration", "isWaitingForDeferredDeeplink", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AppsFlyerInitializer implements Initializer {

    @NotNull
    private final AppsFlyerDeepLinkListener appsFlyerDeepLinkListener;

    @NotNull
    private final AppsFlyerLib appsFlyerLib;

    @NotNull
    private final AppsFlyerMigrationHelper appsFlyerMigrationHelper;

    @NotNull
    private final BexTraceProvider bexTraceProvider;

    @NotNull
    private final C35122c branch;

    @NotNull
    private final BranchEventSource branchEventSource;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final InterfaceC84103o0 initializeScope;

    @NotNull
    private final AtomicBoolean isInitialized;

    @NotNull
    private final AtomicBoolean isWaitingForDeferredDeeplink;

    @NotNull
    private final String key;

    @NotNull
    private final CoroutineContext mainCoroutineContext;

    @NotNull
    private final InterfaceC84103o0 migrationScope;

    @NotNull
    private final AtomicBoolean shouldStartForBranchMigration;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TnlSDKInitializationStateHolder tnlStateHolder;

    /* compiled from: AppsFlyerInitializer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.analytics.appsflyer.AppsFlyerInitializer$initializeWhenExperimentIsReady$1", m123675f = "AppsFlyerInitializer.kt", m123676l = {75}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.analytics.appsflyer.AppsFlyerInitializer$initializeWhenExperimentIsReady$1 */
    public static final class C96541 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C96541(Continuation<? super C96541> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppsFlyerInitializer.this.new C96541(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<TnlSDKInitializationData> state = AppsFlyerInitializer.this.tnlStateHolder.getState();
                final AppsFlyerInitializer appsFlyerInitializer = AppsFlyerInitializer.this;
                InterfaceC5606j<? super TnlSDKInitializationData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.analytics.appsflyer.AppsFlyerInitializer.initializeWhenExperimentIsReady.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TnlSDKInitializationData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TnlSDKInitializationData tnlSDKInitializationData, Continuation<? super Unit> continuation) {
                        if (tnlSDKInitializationData.isReady()) {
                            appsFlyerInitializer.initializeWithCachedExperiment();
                            C84107p0.m264717d(appsFlyerInitializer.initializeScope, null, 1, null);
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
            return ((C96541) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AppsFlyerInitializer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1", m123675f = "AppsFlyerInitializer.kt", m123676l = {108}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1 */
    public static final class C96551 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C96551(Continuation<? super C96551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppsFlyerInitializer.this.new C96551(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<BranchInitResult> branchInitResultFlow = AppsFlyerInitializer.this.branchEventSource.getBranchInitResultFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AppsFlyerInitializer.this);
                this.label = 1;
                if (branchInitResultFlow.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C96551) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: AppsFlyerInitializer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ AppsFlyerInitializer this$0;

            /* compiled from: AppsFlyerInitializer.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$1", m123675f = "AppsFlyerInitializer.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C893811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ AppsFlyerInitializer this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C893811(AppsFlyerInitializer appsFlyerInitializer, Continuation<? super C893811> continuation) {
                    super(2, continuation);
                    this.this$0 = appsFlyerInitializer;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$0(AppsFlyerInitializer appsFlyerInitializer, JSONObject jSONObject, C35128f c35128f) {
                    AppsFlyerMigrationHelper unused = appsFlyerInitializer.appsFlyerMigrationHelper;
                    AppsFlyerMigrationHelper.setAttributionData(jSONObject);
                    appsFlyerInitializer.startForBranchMigration();
                    appsFlyerInitializer.isWaitingForDeferredDeeplink.set(false);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C893811(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    C35122c c35122c = this.this$0.branch;
                    final AppsFlyerInitializer appsFlyerInitializer = this.this$0;
                    c35122c.m104920T(new C35129f0.a() { // from class: com.expedia.analytics.appsflyer.a
                        @Override // io.branch.referral.C35129f0.a
                        /* renamed from: a */
                        public final void mo37342a(JSONObject jSONObject, C35128f c35128f) {
                            AppsFlyerInitializer.C96551.AnonymousClass1.C893811.invokeSuspend$lambda$0(appsFlyerInitializer, jSONObject, c35128f);
                        }
                    }, 7);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C893811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: AppsFlyerInitializer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[BranchInitResult.values().length];
                    try {
                        iArr[BranchInitResult.DIRECT_DEEPLINK.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[BranchInitResult.DEFERRED_DEEPLINK.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[BranchInitResult.ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[BranchInitResult.OTHER.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public AnonymousClass1(AppsFlyerInitializer appsFlyerInitializer) {
                this.this$0 = appsFlyerInitializer;
            }

            /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
            
                if (xv3.C84078i.m264606g(r6, r7, r0) == r1) goto L34;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.expedia.analytics.legacy.branch.BranchInitResult r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$emit$1 r0 = (com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$emit$1 r0 = new com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$emit$1
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r7)
                    goto L99
                L2c:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L34:
                    java.lang.Object r5 = r0.L$0
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1 r5 = (com.expedia.analytics.appsflyer.AppsFlyerInitializer.C96551.AnonymousClass1) r5
                    kotlin.ResultKt.m122984b(r7)
                    goto L80
                L3c:
                    kotlin.ResultKt.m122984b(r7)
                    int[] r7 = com.expedia.analytics.appsflyer.AppsFlyerInitializer.C96551.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0
                    int r6 = r6.ordinal()
                    r6 = r7[r6]
                    if (r6 == r4) goto L9c
                    if (r6 == r3) goto L6a
                    r7 = 3
                    if (r6 == r7) goto L58
                    r7 = 4
                    if (r6 != r7) goto L52
                    goto L58
                L52:
                    kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                    r5.<init>()
                    throw r5
                L58:
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r6 = r5.this$0
                    java.util.concurrent.atomic.AtomicBoolean r6 = com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$isWaitingForDeferredDeeplink$p(r6)
                    boolean r6 = r6.get()
                    if (r6 != 0) goto Lb3
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r5 = r5.this$0
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$startForBranchMigration(r5)
                    goto Lb3
                L6a:
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r6 = r5.this$0
                    java.util.concurrent.atomic.AtomicBoolean r6 = com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$isWaitingForDeferredDeeplink$p(r6)
                    r6.set(r4)
                    r0.L$0 = r5
                    r0.label = r4
                    r6 = 3000(0xbb8, double:1.482E-320)
                    java.lang.Object r6 = xv3.C84143y0.m264760b(r6, r0)
                    if (r6 != r1) goto L80
                    goto L98
                L80:
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r6 = r5.this$0
                    kotlin.coroutines.CoroutineContext r6 = com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$getMainCoroutineContext$p(r6)
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$1 r7 = new com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1$1
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r5 = r5.this$0
                    r2 = 0
                    r7.<init>(r5, r2)
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r5 = xv3.C84078i.m264606g(r6, r7, r0)
                    if (r5 != r1) goto L99
                L98:
                    return r1
                L99:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                L9c:
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r6 = r5.this$0
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$getAppsFlyerMigrationHelper$p(r6)
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r6 = r5.this$0
                    io.branch.referral.c r6 = com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$getBranch$p(r6)
                    org.json.JSONObject r6 = r6.m104921U()
                    com.appsflyer.migration.AppsFlyerMigrationHelper.setDeepLinkingData(r6)
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer r5 = r5.this$0
                    com.expedia.analytics.appsflyer.AppsFlyerInitializer.access$startForBranchMigration(r5)
                Lb3:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.analytics.appsflyer.AppsFlyerInitializer.C96551.AnonymousClass1.emit(com.expedia.analytics.legacy.branch.BranchInitResult, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((BranchInitResult) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    public AppsFlyerInitializer(@NotNull AppsFlyerLib appsFlyerLib, @NotNull AppsFlyerMigrationHelper appsFlyerMigrationHelper, @NotNull Context context, @AppKey(AppKeys.APPSFLYER) @NotNull String key, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull BuildConfigProvider buildConfigProvider, @NotNull AppsFlyerDeepLinkListener appsFlyerDeepLinkListener, @NotNull BexTraceProvider bexTraceProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull TnlSDKInitializationStateHolder tnlStateHolder, @NotNull InterfaceC84103o0 initializeScope, @NotNull InterfaceC84103o0 migrationScope, @BexDispatcher(BexDispatchers.MAIN) @NotNull CoroutineContext mainCoroutineContext, @NotNull BranchEventSource branchEventSource, @NotNull C35122c branch) {
        Intrinsics.checkNotNullParameter(appsFlyerLib, "appsFlyerLib");
        Intrinsics.checkNotNullParameter(appsFlyerMigrationHelper, "appsFlyerMigrationHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(appsFlyerDeepLinkListener, "appsFlyerDeepLinkListener");
        Intrinsics.checkNotNullParameter(bexTraceProvider, "bexTraceProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(tnlStateHolder, "tnlStateHolder");
        Intrinsics.checkNotNullParameter(initializeScope, "initializeScope");
        Intrinsics.checkNotNullParameter(migrationScope, "migrationScope");
        Intrinsics.checkNotNullParameter(mainCoroutineContext, "mainCoroutineContext");
        Intrinsics.checkNotNullParameter(branchEventSource, "branchEventSource");
        Intrinsics.checkNotNullParameter(branch, "branch");
        this.appsFlyerLib = appsFlyerLib;
        this.appsFlyerMigrationHelper = appsFlyerMigrationHelper;
        this.context = context;
        this.key = key;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.buildConfigProvider = buildConfigProvider;
        this.appsFlyerDeepLinkListener = appsFlyerDeepLinkListener;
        this.bexTraceProvider = bexTraceProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.tnlStateHolder = tnlStateHolder;
        this.initializeScope = initializeScope;
        this.migrationScope = migrationScope;
        this.mainCoroutineContext = mainCoroutineContext;
        this.branchEventSource = branchEventSource;
        this.branch = branch;
        this.isInitialized = new AtomicBoolean(false);
        this.shouldStartForBranchMigration = new AtomicBoolean(true);
        this.isWaitingForDeferredDeeplink = new AtomicBoolean(false);
    }

    private final void initializeSdk() {
        AppsFlyerLib appsFlyerLib = this.appsFlyerLib;
        BexTrace bexTraceNewTrace = this.bexTraceProvider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_APPSFLYER_INIT);
        bexTraceNewTrace.start();
        try {
            appsFlyerLib.init(this.key, null, this.context);
            appsFlyerLib.setCustomerUserId(this.deviceUserAgentIdProvider.getDuaid());
            appsFlyerLib.subscribeForDeepLink(this.appsFlyerDeepLinkListener);
            Unit unit = Unit.f159932a;
            bexTraceNewTrace.stop();
            appsFlyerLib.setDebugLog(this.buildConfigProvider.getIsDebug());
            this.isInitialized.set(true);
        } catch (Throwable th4) {
            bexTraceNewTrace.stop();
            throw th4;
        }
    }

    private final void initializeWhenExperimentIsReady() {
        C84086k.m264625d(this.initializeScope, null, null, new C96541(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeWithCachedExperiment() {
        if (isExperimentEnabled()) {
            initializeSdk();
            startBranchMigration();
        }
    }

    private final boolean isExperimentEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.APPS_FLYER_POC, false, 2, null);
    }

    private final InterfaceC84046b2 startBranchMigration() {
        return C84086k.m264625d(this.migrationScope, null, null, new C96551(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startForBranchMigration() {
        if (this.shouldStartForBranchMigration.get()) {
            this.appsFlyerLib.start(this.context);
        }
        this.shouldStartForBranchMigration.set(true);
    }

    @Override // com.expedia.bookings.androidcommon.util.Initializer
    public void initialize() {
        initializeWithCachedExperiment();
        if (this.isInitialized.get()) {
            return;
        }
        initializeWhenExperimentIsReady();
    }

    public final void startForDeeplink() {
        if (isExperimentEnabled()) {
            this.appsFlyerLib.start(this.context);
            this.shouldStartForBranchMigration.set(false);
        }
    }
}

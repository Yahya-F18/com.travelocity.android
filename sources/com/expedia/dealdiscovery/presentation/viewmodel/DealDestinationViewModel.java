package com.expedia.dealdiscovery.presentation.viewmodel;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.dealdiscovery.analytics.DealDestinationTrackingProvider;
import com.expedia.dealdiscovery.navigation.ScreenKt;
import com.expedia.dealdiscovery.performance.DealDestinationComponents;
import com.expedia.dealdiscovery.util.DealDestinationParams;
import com.expedia.dealdiscovery.util.DealsChangeNotifierTriggers;
import com.expedia.dealdiscovery.util.DealsTrackingChangeListener;
import com.expedia.dealdiscovery.util.TrackingUtils;
import com.expedia.performance.tracker.model.ScreenId;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Tracker;
import du3.C23268a;
import dx1.AbstractC23619c0;
import dx1.C23616b;
import fw3.C28469j;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import my0.DealResultsViewed;
import my0.Event;
import my0.Identifiers;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealDestinationViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00020\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010-R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00105\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDestinationViewModel;", "Landroidx/lifecycle/d1;", "Lcom/google/gson/e;", "gson", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeListener;", "dealsTrackingChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/dealdiscovery/analytics/DealDestinationTrackingProvider;", "trackingProvider", "Ldx1/b$b;", "destinationViewModelFactory", "<init>", "(Lcom/google/gson/e;Lcom/eg/clickstream/Tracker;Ltj0/c0;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Landroidx/lifecycle/s0;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/dealdiscovery/util/DealsTrackingChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/dealdiscovery/analytics/DealDestinationTrackingProvider;Ldx1/b$b;)V", "Ldx1/c0;", "state", "", "trackPagePerformance", "(Ldx1/c0;)V", "Lkotlin/Pair;", "", "displayAnalytics", "trackPageViewEvent", "(Lkotlin/Pair;)V", "refreshToggle", "()V", "Lyw1/d;", "input", "fetch", "(Lyw1/d;)V", "Lcom/eg/clickstream/Tracker;", "Ltj0/c0;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/dealdiscovery/analytics/DealDestinationTrackingProvider;", "getTrackingProvider", "()Lcom/expedia/dealdiscovery/analytics/DealDestinationTrackingProvider;", "", "pagePerformanceMetricsFired", "Z", "Ldx1/b;", "dealDestinationUiModel", "Ldx1/b;", "getDealDestinationUiModel", "()Ldx1/b;", "", "Lmy0/a;", "eventMap", "Ljava/util/Map;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealDestinationViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickstreamTracker;

    @NotNull
    private final C23616b dealDestinationUiModel;

    @NotNull
    private final DealsTrackingChangeListener dealsTrackingChangeListener;

    @NotNull
    private final Map<String, DealResultsViewed> eventMap;
    private boolean pagePerformanceMetricsFired;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final DealDestinationTrackingProvider trackingProvider;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    /* compiled from: DealDestinationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1", m123675f = "DealDestinationViewModel.kt", m123676l = {83}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1 */
    public static final class C143121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C143121(Continuation<? super C143121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDestinationViewModel.this.new C143121(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(DealDestinationViewModel.this.userLoginStateChangeListener.getUserLoginStateChanged()));
                final DealDestinationViewModel dealDestinationViewModel = DealDestinationViewModel.this;
                InterfaceC5604i<Boolean> interfaceC5604i = new InterfaceC5604i<Boolean>() { // from class: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1$2 */
                    public static final class C143102<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                        final /* synthetic */ DealDestinationViewModel this$0;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1$2", m123675f = "DealDestinationViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C143102.this.emit(null, this);
                            }
                        }

                        public C143102(InterfaceC5606j interfaceC5606j, DealDestinationViewModel dealDestinationViewModel) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.this$0 = dealDestinationViewModel;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1.C143102.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1.C143102.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L54
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r6 = r4.$this_unsafeFlow
                                r2 = r5
                                java.lang.Boolean r2 = (java.lang.Boolean) r2
                                boolean r2 = r2.booleanValue()
                                if (r2 == 0) goto L54
                                com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel r4 = r4.this$0
                                com.expedia.bookings.platformfeatures.user.IBaseUserStateManager r4 = com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel.access$getUserStateManager$p(r4)
                                boolean r4 = r4.isUserAuthenticated()
                                if (r4 == 0) goto L54
                                r0.label = r3
                                java.lang.Object r4 = r6.emit(r5, r0)
                                if (r4 != r1) goto L54
                                return r1
                            L54:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$1$invokeSuspend$$inlined$filter$1.C143102.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                        Object objCollect = interfaceC5604iM25707t.collect(new C143102(interfaceC5606j, dealDestinationViewModel), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                final DealDestinationViewModel dealDestinationViewModel2 = DealDestinationViewModel.this;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Boolean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                        dealDestinationViewModel2.refreshToggle();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C143121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDestinationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2", m123675f = "DealDestinationViewModel.kt", m123676l = {92}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2 */
    public static final class C143132 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C143132(Continuation<? super C143132> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDestinationViewModel.this.new C143132(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(DealDestinationViewModel.this.dealsTrackingChangeListener.getNotifierState());
                InterfaceC5604i<DealsChangeNotifierTriggers> interfaceC5604i = new InterfaceC5604i<DealsChangeNotifierTriggers>() { // from class: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1$2 */
                    public static final class C143112<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1$2", m123675f = "DealDestinationViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C143112.this.emit(null, this);
                            }
                        }

                        public C143112(InterfaceC5606j interfaceC5606j) {
                            this.$this_unsafeFlow = interfaceC5606j;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1.C143112.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1.C143112.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L46
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r4 = r4.$this_unsafeFlow
                                r6 = r5
                                com.expedia.dealdiscovery.util.DealsChangeNotifierTriggers r6 = (com.expedia.dealdiscovery.util.DealsChangeNotifierTriggers) r6
                                com.expedia.dealdiscovery.util.DealsChangeNotifierTriggers r2 = com.expedia.dealdiscovery.util.DealsChangeNotifierTriggers.ACTION_ON_PERMISSION_GRANTED
                                if (r6 != r2) goto L46
                                r0.label = r3
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L46
                                return r1
                            L46:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$2$invokeSuspend$$inlined$filter$1.C143112.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super DealsChangeNotifierTriggers> interfaceC5606j, Continuation continuation) {
                        Object objCollect = interfaceC5604iM25707t.collect(new C143112(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                final DealDestinationViewModel dealDestinationViewModel = DealDestinationViewModel.this;
                InterfaceC5606j<? super DealsChangeNotifierTriggers> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel.2.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((DealsChangeNotifierTriggers) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(DealsChangeNotifierTriggers dealsChangeNotifierTriggers, Continuation<? super Unit> continuation) {
                        dealDestinationViewModel.refreshToggle();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C143132) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDestinationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$3", m123675f = "DealDestinationViewModel.kt", m123676l = {100}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel$3 */
    public static final class C143143 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C143143(Continuation<? super C143143> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDestinationViewModel.this.new C143143(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC23619c0> interfaceC5625s0Mo69442c = DealDestinationViewModel.this.getDealDestinationUiModel().mo69442c();
                final DealDestinationViewModel dealDestinationViewModel = DealDestinationViewModel.this;
                InterfaceC5606j<? super AbstractC23619c0> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel.3.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC23619c0) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC23619c0 abstractC23619c0, Continuation<? super Unit> continuation) {
                        if (abstractC23619c0 instanceof AbstractC23619c0.Success) {
                            dealDestinationViewModel.trackPagePerformance(abstractC23619c0);
                            Pair<String, String> pairM69433c = ((AbstractC23619c0.Success) abstractC23619c0).getListingResult().m69433c();
                            if (pairM69433c != null) {
                                dealDestinationViewModel.trackPageViewEvent(pairM69433c);
                            }
                        } else if ((abstractC23619c0 instanceof AbstractC23619c0.NoDealResult) || (abstractC23619c0 instanceof AbstractC23619c0.Error)) {
                            dealDestinationViewModel.trackPagePerformance(abstractC23619c0);
                        } else if (!(abstractC23619c0 instanceof AbstractC23619c0.b)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0Mo69442c.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C143143) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DealDestinationViewModel(@NotNull C19427e gson, @NotNull Tracker clickstreamTracker, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull RemoteLogger remoteLogger, @NotNull C4135s0 savedStateHandle, @NotNull IBaseUserStateManager userStateManager, @NotNull DealsTrackingChangeListener dealsTrackingChangeListener, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull DealDestinationTrackingProvider trackingProvider, @NotNull C23616b.b destinationViewModelFactory) {
        DealDestinationParams dealDestinationParams;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(dealsTrackingChangeListener, "dealsTrackingChangeListener");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(destinationViewModelFactory, "destinationViewModelFactory");
        this.clickstreamTracker = clickstreamTracker;
        this.rumTrackerProvider = rumTrackerProvider;
        this.remoteLogger = remoteLogger;
        this.userStateManager = userStateManager;
        this.dealsTrackingChangeListener = dealsTrackingChangeListener;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.trackingProvider = trackingProvider;
        this.dealDestinationUiModel = destinationViewModelFactory.create(C4089e1.m18680a(this));
        this.eventMap = C41076s.m123584f(TuplesKt.m122991a("deal_results.viewed", DealResultsViewed.INSTANCE.m167193a(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Identifiers(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0)).m167192a()));
        ScreenId screenId = ScreenId.DEAL_DESTINATION;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), DealDestinationComponents.INSTANCE.getComponentsIds(), 0 == true ? 1 : 0, 8, null));
        try {
            dealDestinationParams = (DealDestinationParams) gson.m53906l((String) savedStateHandle.m18773g(ScreenKt.DESTINATION_ARG), DealDestinationParams.class);
        } catch (Exception unused) {
        }
        DealDiscoveryResultInput dealDiscoveryResultInputConvertToQueryParams = dealDestinationParams != null ? dealDestinationParams.convertToQueryParams() : null;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143121(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143132(null), 3, null);
        fetch(dealDiscoveryResultInputConvertToQueryParams == null ? new DealDiscoveryResultInput(null, null, null, null, 15, null) : dealDiscoveryResultInputConvertToQueryParams);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143143(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshToggle() {
        C23616b.m69440p(this.dealDestinationUiModel, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void trackPagePerformance(AbstractC23619c0 state) {
        JSONObject jSONObjectCreateProperties = TrackingUtils.INSTANCE.createProperties(state);
        if (!this.pagePerformanceMetricsFired) {
            this.pagePerformanceMetricsFired = true;
            this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.DEAL_DESTINATION.getId(), null, 2, 0 == true ? 1 : 0));
        }
        this.remoteLogger.log(Log.Level.INFO, "deal_destination", jSONObjectCreateProperties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPageViewEvent(Pair<String, String> displayAnalytics) {
        DealResultsViewed c53344a = this.eventMap.get(displayAnalytics.m122970e());
        if (c53344a != null) {
            this.clickstreamTracker.track(c53344a, displayAnalytics.m122971f());
        }
    }

    public final void fetch(@NotNull DealDiscoveryResultInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.dealDestinationUiModel.m69444l(input);
    }

    @NotNull
    public final C23616b getDealDestinationUiModel() {
        return this.dealDestinationUiModel;
    }

    @NotNull
    public final DealDestinationTrackingProvider getTrackingProvider() {
        return this.trackingProvider;
    }
}

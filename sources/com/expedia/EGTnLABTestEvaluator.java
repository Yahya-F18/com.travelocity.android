package com.expedia;

import android.app.Activity;
import android.os.Bundle;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.survey.SurveyAdapter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationData;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGTnLABTestEvaluator.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/EGTnLABTestEvaluator;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "stateHolder", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "evaluator", "Lmr3/a;", "Lcom/expedia/bookings/survey/SurveyAdapter;", "surveyAdapter", "Lxv3/o0;", "ioScope", "<init>", "(Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lcom/expedia/bookings/tnl/TnLEvaluator;Lmr3/a;Lxv3/o0;)V", "", "initSurveyAdapter", "()V", "", "shouldInitializeSurveyAdapter", "()Z", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lmr3/a;", "Lxv3/o0;", "surveyAdapterInitialized", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGTnLABTestEvaluator extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator evaluator;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final TnlSDKInitializationStateHolder stateHolder;

    @NotNull
    private final InterfaceC53109a<SurveyAdapter> surveyAdapter;
    private boolean surveyAdapterInitialized;

    /* compiled from: EGTnLABTestEvaluator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.EGTnLABTestEvaluator$onActivityCreated$1", m123675f = "EGTnLABTestEvaluator.kt", m123676l = {31}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.EGTnLABTestEvaluator$onActivityCreated$1 */
    public static final class C95071 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C95071(Continuation<? super C95071> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EGTnLABTestEvaluator.this.new C95071(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5625s0<TnlSDKInitializationData> state = EGTnLABTestEvaluator.this.stateHolder.getState();
                InterfaceC5604i<TnlSDKInitializationData> interfaceC5604i = new InterfaceC5604i<TnlSDKInitializationData>() { // from class: com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1$2", m123675f = "EGTnLABTestEvaluator.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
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
                                boolean r0 = r6 instanceof com.expedia.C9506x24cd858d.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.expedia.C9506x24cd858d.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.expedia.EGTnLABTestEvaluator$onActivityCreated$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L48
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r4 = r4.$this_unsafeFlow
                                r6 = r5
                                com.expedia.bookings.tnl.TnlSDKInitializationData r6 = (com.expedia.bookings.tnl.TnlSDKInitializationData) r6
                                boolean r6 = r6.isReady()
                                if (r6 == 0) goto L48
                                r0.label = r3
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L48
                                return r1
                            L48:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.C9506x24cd858d.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super TnlSDKInitializationData> interfaceC5606j, Continuation continuation) {
                        Object objCollect = state.collect(new AnonymousClass2(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                final EGTnLABTestEvaluator eGTnLABTestEvaluator = EGTnLABTestEvaluator.this;
                InterfaceC5606j<? super TnlSDKInitializationData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.EGTnLABTestEvaluator.onActivityCreated.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TnlSDKInitializationData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TnlSDKInitializationData tnlSDKInitializationData, Continuation<? super Unit> continuation) {
                        if (eGTnLABTestEvaluator.shouldInitializeSurveyAdapter()) {
                            eGTnLABTestEvaluator.initSurveyAdapter();
                        }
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
            return ((C95071) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public EGTnLABTestEvaluator(@NotNull TnlSDKInitializationStateHolder stateHolder, @NotNull TnLEvaluator evaluator, @NotNull InterfaceC53109a<SurveyAdapter> surveyAdapter, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Intrinsics.checkNotNullParameter(surveyAdapter, "surveyAdapter");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.stateHolder = stateHolder;
        this.evaluator = evaluator;
        this.surveyAdapter = surveyAdapter;
        this.ioScope = ioScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSurveyAdapter() {
        this.surveyAdapterInitialized = true;
        this.surveyAdapter.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldInitializeSurveyAdapter() {
        return !this.surveyAdapterInitialized && this.evaluator.isVariantOne(TnLMVTValue.QUALTRICS_SDK_INIT, true);
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityCreated(activity, savedInstanceState);
        C84086k.m264625d(this.ioScope, null, null, new C95071(null), 3, null);
    }
}

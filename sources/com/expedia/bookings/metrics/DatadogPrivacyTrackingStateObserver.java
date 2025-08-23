package com.expedia.bookings.metrics;

import af0.C0755b;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.mw2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DatadogPrivacyTrackingStateObserver.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/metrics/DatadogPrivacyTrackingStateObserver;", "", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "privacyTrackingConfig", "Lxv3/o0;", "customCoroutineScope", "<init>", "(Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;Lxv3/o0;)V", "", "observePrivacyTrackingState", "()V", "Lmd0/mw2;", "getPrivacyTrackingState", "()Lmd0/mw2;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "Lxv3/o0;", "privacyTrackingState", "Lmd0/mw2;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DatadogPrivacyTrackingStateObserver {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 customCoroutineScope;

    @NotNull
    private final PrivacyTrackingConfig privacyTrackingConfig;
    private mw2 privacyTrackingState;

    /* compiled from: DatadogPrivacyTrackingStateObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.metrics.DatadogPrivacyTrackingStateObserver$observePrivacyTrackingState$1", m123675f = "DatadogPrivacyTrackingStateObserver.kt", m123676l = {24}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.metrics.DatadogPrivacyTrackingStateObserver$observePrivacyTrackingState$1 */
    public static final class C119991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C119991(Continuation<? super C119991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DatadogPrivacyTrackingStateObserver.this.new C119991(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<mw2> privacyTrackingStateFlow = DatadogPrivacyTrackingStateObserver.this.privacyTrackingConfig.getPrivacyTrackingStateFlow();
                final DatadogPrivacyTrackingStateObserver datadogPrivacyTrackingStateObserver = DatadogPrivacyTrackingStateObserver.this;
                InterfaceC5606j<? super mw2> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.metrics.DatadogPrivacyTrackingStateObserver.observePrivacyTrackingState.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((mw2) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(mw2 mw2Var, Continuation<? super Unit> continuation) {
                        C0755b.m2488b(null, 1, null).mo28034w(DatadogPrivacyTrackingStateObserverKt.convertPrivacyTrackingStateToTrackingConsent(mw2Var));
                        datadogPrivacyTrackingStateObserver.privacyTrackingState = mw2Var;
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (privacyTrackingStateFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C119991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DatadogPrivacyTrackingStateObserver(@NotNull PrivacyTrackingConfig privacyTrackingConfig, @NotNull InterfaceC84103o0 customCoroutineScope) {
        Intrinsics.checkNotNullParameter(privacyTrackingConfig, "privacyTrackingConfig");
        Intrinsics.checkNotNullParameter(customCoroutineScope, "customCoroutineScope");
        this.privacyTrackingConfig = privacyTrackingConfig;
        this.customCoroutineScope = customCoroutineScope;
        observePrivacyTrackingState();
    }

    private final void observePrivacyTrackingState() {
        C84086k.m264625d(this.customCoroutineScope, null, null, new C119991(null), 3, null);
    }

    public final mw2 getPrivacyTrackingState() {
        return this.privacyTrackingState;
    }
}

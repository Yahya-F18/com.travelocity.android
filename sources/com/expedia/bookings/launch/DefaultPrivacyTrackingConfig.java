package com.expedia.bookings.launch;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.apollographql.type.PrivacyTrackingState;
import com.expedia.bookings.server.OipCookieManager;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.mw2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DefaultPrivacyTrackingConfig.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/launch/DefaultPrivacyTrackingConfig;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "Lcom/expedia/bookings/server/OipCookieManager;", "oipCookieManager", "Lxv3/o0;", "privacyTrackingScope", "<init>", "(Lcom/expedia/bookings/server/OipCookieManager;Lxv3/o0;)V", "", "updatePrivacyTrackingState", "()V", "observeGdprChanges", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/mw2;", "privacyTrackingState", "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "convertBexToExpediaTrackingState", "(Lmd0/mw2;)Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "Lcom/expedia/bookings/server/OipCookieManager;", "Lxv3/o0;", "Law3/e0;", "_privacyTrackingStateFlow", "Law3/e0;", "Law3/s0;", "privacyTrackingStateFlow", "Law3/s0;", "getPrivacyTrackingStateFlow", "()Law3/s0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DefaultPrivacyTrackingConfig implements PrivacyTrackingConfig {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<mw2> _privacyTrackingStateFlow;

    @NotNull
    private final OipCookieManager oipCookieManager;

    @NotNull
    private final InterfaceC84103o0 privacyTrackingScope;

    @NotNull
    private final InterfaceC5625s0<mw2> privacyTrackingStateFlow;

    /* compiled from: DefaultPrivacyTrackingConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[mw2.values().length];
            try {
                iArr[mw2.f196037h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mw2.f196036g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: DefaultPrivacyTrackingConfig.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.DefaultPrivacyTrackingConfig$updatePrivacyTrackingState$1", m123675f = "DefaultPrivacyTrackingConfig.kt", m123676l = {30}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.DefaultPrivacyTrackingConfig$updatePrivacyTrackingState$1 */
    public static final class C116051 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116051(Continuation<? super C116051> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultPrivacyTrackingConfig.this.new C116051(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Boolean gdpr = DefaultPrivacyTrackingConfig.this.oipCookieManager.getGdpr();
                DefaultPrivacyTrackingConfig.this._privacyTrackingStateFlow.setValue((gdpr == null || Intrinsics.m123810e(gdpr, Boxing.m123669a(true))) ? mw2.f196037h : mw2.f196036g);
                DefaultPrivacyTrackingConfig defaultPrivacyTrackingConfig = DefaultPrivacyTrackingConfig.this;
                this.label = 1;
                if (defaultPrivacyTrackingConfig.observeGdprChanges(this) == objM68194g) {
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
            return ((C116051) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DefaultPrivacyTrackingConfig(@NotNull OipCookieManager oipCookieManager, @NotNull InterfaceC84103o0 privacyTrackingScope) {
        Intrinsics.checkNotNullParameter(oipCookieManager, "oipCookieManager");
        Intrinsics.checkNotNullParameter(privacyTrackingScope, "privacyTrackingScope");
        this.oipCookieManager = oipCookieManager;
        this.privacyTrackingScope = privacyTrackingScope;
        InterfaceC5597e0<mw2> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._privacyTrackingStateFlow = interfaceC5597e0M25784a;
        this.privacyTrackingStateFlow = interfaceC5597e0M25784a;
        updatePrivacyTrackingState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeGdprChanges(Continuation<? super Unit> continuation) {
        Object objCollect = C5608k.m25652C(this.oipCookieManager.getGdprFlow()).collect(new InterfaceC5606j() { // from class: com.expedia.bookings.launch.DefaultPrivacyTrackingConfig.observeGdprChanges.2
            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(boolean z14, Continuation<? super Unit> continuation2) {
                Object objEmit = DefaultPrivacyTrackingConfig.this._privacyTrackingStateFlow.emit(z14 ? mw2.f196037h : mw2.f196036g, continuation2);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    private final void updatePrivacyTrackingState() {
        C84086k.m264625d(this.privacyTrackingScope, null, null, new C116051(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig
    @NotNull
    public PrivacyTrackingState convertBexToExpediaTrackingState(@NotNull mw2 privacyTrackingState) {
        Intrinsics.checkNotNullParameter(privacyTrackingState, "privacyTrackingState");
        int i14 = WhenMappings.$EnumSwitchMapping$0[privacyTrackingState.ordinal()];
        return i14 != 1 ? i14 != 2 ? PrivacyTrackingState.CAN_NOT_TRACK : PrivacyTrackingState.CAN_NOT_TRACK : PrivacyTrackingState.CAN_TRACK;
    }

    @Override // com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig
    @NotNull
    public InterfaceC5625s0<mw2> getPrivacyTrackingStateFlow() {
        return this.privacyTrackingStateFlow;
    }
}

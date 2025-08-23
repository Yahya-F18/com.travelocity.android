package com.expedia.bookings.utils;

import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGNetworkStatusSubject.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001e¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/utils/EGNetworkStatusSubjectImpl;", "Lcom/expedia/bookings/utils/EGNetworkStatusSubject;", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "networkConnectivity", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;)V", "", "onLost", "()V", "onUnavailable", "onAvailable", "", "isOnline", "setIsOnline", "(Z)V", "Lxv3/o0;", "Law3/e0;", "_isOnline", "Law3/e0;", "Law3/d0;", "_onNetworkAvailable", "Law3/d0;", "_onNetworkLost", "_onNetworkUnavailable", "Law3/s0;", "()Law3/s0;", "Law3/i0;", "getOnNetworkAvailable", "()Law3/i0;", "onNetworkAvailable", "getOnNetworkLost", "onNetworkLost", "getOnNetworkUnavailable", "onNetworkUnavailable", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EGNetworkStatusSubjectImpl implements EGNetworkStatusSubject {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isOnline;

    @NotNull
    private final InterfaceC5595d0<Unit> _onNetworkAvailable;

    @NotNull
    private final InterfaceC5595d0<Unit> _onNetworkLost;

    @NotNull
    private final InterfaceC5595d0<Unit> _onNetworkUnavailable;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: EGNetworkStatusSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.EGNetworkStatusSubjectImpl$onAvailable$1", m123675f = "EGNetworkStatusSubject.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.EGNetworkStatusSubjectImpl$onAvailable$1 */
    public static final class C128291 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C128291(Continuation<? super C128291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EGNetworkStatusSubjectImpl.this.new C128291(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = EGNetworkStatusSubjectImpl.this._onNetworkAvailable;
                Unit unit = Unit.f159932a;
                this.label = 1;
                if (interfaceC5595d0.emit(unit, this) == objM68194g) {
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
            return ((C128291) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGNetworkStatusSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.EGNetworkStatusSubjectImpl$onLost$1", m123675f = "EGNetworkStatusSubject.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.EGNetworkStatusSubjectImpl$onLost$1 */
    public static final class C128301 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C128301(Continuation<? super C128301> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EGNetworkStatusSubjectImpl.this.new C128301(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = EGNetworkStatusSubjectImpl.this._onNetworkLost;
                Unit unit = Unit.f159932a;
                this.label = 1;
                if (interfaceC5595d0.emit(unit, this) == objM68194g) {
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
            return ((C128301) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGNetworkStatusSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.EGNetworkStatusSubjectImpl$onUnavailable$1", m123675f = "EGNetworkStatusSubject.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.EGNetworkStatusSubjectImpl$onUnavailable$1 */
    public static final class C128311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C128311(Continuation<? super C128311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EGNetworkStatusSubjectImpl.this.new C128311(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = EGNetworkStatusSubjectImpl.this._onNetworkUnavailable;
                Unit unit = Unit.f159932a;
                this.label = 1;
                if (interfaceC5595d0.emit(unit, this) == objM68194g) {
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
            return ((C128311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public EGNetworkStatusSubjectImpl(@NotNull InterfaceC84103o0 scope, @NotNull NetworkConnectivity networkConnectivity) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        this.scope = scope;
        this._isOnline = C5629u0.m25784a(Boolean.valueOf(networkConnectivity.hasInternetCapability()));
        this._onNetworkAvailable = C5609k0.m25715b(0, 0, null, 7, null);
        this._onNetworkLost = C5609k0.m25715b(0, 0, null, 7, null);
        this._onNetworkUnavailable = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkAvailable() {
        return this._onNetworkAvailable;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkLost() {
        return this._onNetworkLost;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5605i0<Unit> getOnNetworkUnavailable() {
        return this._onNetworkUnavailable;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider
    @NotNull
    public InterfaceC5625s0<Boolean> isOnline() {
        return this._isOnline;
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver
    public void onAvailable() {
        C84086k.m264625d(this.scope, null, null, new C128291(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver
    public void onLost() {
        this._isOnline.setValue(Boolean.FALSE);
        C84086k.m264625d(this.scope, null, null, new C128301(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver
    public void onUnavailable() {
        this._isOnline.setValue(Boolean.FALSE);
        C84086k.m264625d(this.scope, null, null, new C128311(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver
    public void setIsOnline(boolean isOnline) {
        this._isOnline.setValue(Boolean.valueOf(isOnline));
    }
}

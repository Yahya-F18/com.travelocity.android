package com.expedia.cars.utils;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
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

/* compiled from: UserInactivityTracker.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/utils/UserInactivityTracker;", "", "<init>", "()V", "Lxv3/o0;", "externalScope", "", "updateInactivity", "(Lxv3/o0;)V", "Law3/d0;", "_userInactivitySharedFlow", "Law3/d0;", "Law3/i0;", "userInactivityFlow", "Law3/i0;", "getUserInactivityFlow", "()Law3/i0;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UserInactivityTracker {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Unit> _userInactivitySharedFlow;

    @NotNull
    private final InterfaceC5605i0<Unit> userInactivityFlow;

    /* compiled from: UserInactivityTracker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.utils.UserInactivityTracker$updateInactivity$1", m123675f = "UserInactivityTracker.kt", m123676l = {17}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.utils.UserInactivityTracker$updateInactivity$1 */
    public static final class C140851 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C140851(Continuation<? super C140851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserInactivityTracker.this.new C140851(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = UserInactivityTracker.this._userInactivitySharedFlow;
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
            return ((C140851) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public UserInactivityTracker() {
        InterfaceC5595d0<Unit> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._userInactivitySharedFlow = interfaceC5595d0M25715b;
        this.userInactivityFlow = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    @NotNull
    public final InterfaceC5605i0<Unit> getUserInactivityFlow() {
        return this.userInactivityFlow;
    }

    public final void updateInactivity(@NotNull InterfaceC84103o0 externalScope) {
        Intrinsics.checkNotNullParameter(externalScope, "externalScope");
        C84086k.m264625d(externalScope, null, null, new C140851(null), 3, null);
    }
}

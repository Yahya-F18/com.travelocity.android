package com.expedia.bookings.sdui.dialog;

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

/* compiled from: TripsDialogButtonActionSubject.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionSubjectImpl;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonActionSubject;", "Lxv3/o0;", "scope", "<init>", "(Lxv3/o0;)V", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "action", "", "onAction", "(Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;)V", "Lxv3/o0;", "Law3/d0;", "_action", "Law3/d0;", "Law3/i0;", "Law3/i0;", "getAction", "()Law3/i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsDialogButtonActionSubjectImpl implements TripsDialogButtonActionSubject {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<TripsDialogButtonAction> _action;

    @NotNull
    private final InterfaceC5605i0<TripsDialogButtonAction> action;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: TripsDialogButtonActionSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsDialogButtonActionSubjectImpl$onAction$1", m123675f = "TripsDialogButtonActionSubject.kt", m123676l = {21}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsDialogButtonActionSubjectImpl$onAction$1 */
    public static final class C122811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripsDialogButtonAction $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122811(TripsDialogButtonAction tripsDialogButtonAction, Continuation<? super C122811> continuation) {
            super(2, continuation);
            this.$action = tripsDialogButtonAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsDialogButtonActionSubjectImpl.this.new C122811(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = TripsDialogButtonActionSubjectImpl.this._action;
                TripsDialogButtonAction tripsDialogButtonAction = this.$action;
                this.label = 1;
                if (interfaceC5595d0.emit(tripsDialogButtonAction, this) == objM68194g) {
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
            return ((C122811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsDialogButtonActionSubjectImpl(@NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        InterfaceC5595d0<TripsDialogButtonAction> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._action = interfaceC5595d0M25715b;
        this.action = interfaceC5595d0M25715b;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogButtonActionProducer
    @NotNull
    public InterfaceC5605i0<TripsDialogButtonAction> getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogButtonActionObserver
    public void onAction(@NotNull TripsDialogButtonAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(this.scope, null, null, new C122811(action, null), 3, null);
    }
}

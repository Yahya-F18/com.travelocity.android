package com.expedia.trips.legacy;

import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyTripsView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyTripsViewKt$LegacyTripsView$1$1", m123675f = "LegacyTripsView.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class LegacyTripsViewKt$LegacyTripsView$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $containerId;
    final /* synthetic */ FragmentManager $fragmentManager;
    final /* synthetic */ boolean $refreshing;
    final /* synthetic */ TripsViewArgs $tripsViewArgs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyTripsViewKt$LegacyTripsView$1$1(boolean z14, FragmentManager fragmentManager, int i14, TripsViewArgs tripsViewArgs, Continuation<? super LegacyTripsViewKt$LegacyTripsView$1$1> continuation) {
        super(2, continuation);
        this.$refreshing = z14;
        this.$fragmentManager = fragmentManager;
        this.$containerId = i14;
        this.$tripsViewArgs = tripsViewArgs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LegacyTripsViewKt$LegacyTripsView$1$1(this.$refreshing, this.$fragmentManager, this.$containerId, this.$tripsViewArgs, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (this.$refreshing) {
            LegacyTripsViewKt.refreshFragment(this.$fragmentManager, this.$containerId, this.$tripsViewArgs);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((LegacyTripsViewKt$LegacyTripsView$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

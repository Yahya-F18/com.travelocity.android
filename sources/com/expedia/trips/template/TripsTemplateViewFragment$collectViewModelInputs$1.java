package com.expedia.trips.template;

import androidx.view.AbstractC4126q;
import androidx.view.C4105k;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgsKt;
import com.expedia.trips.common.navigation.TripsBottomNavigationBarVisibilityListener;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.TripsTemplateViewFragment$collectViewModelInputs$1", m123675f = "TripsTemplateViewFragment.kt", m123676l = {140}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripsTemplateViewFragment$collectViewModelInputs$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TripsTemplateViewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsTemplateViewFragment$collectViewModelInputs$1(TripsTemplateViewFragment tripsTemplateViewFragment, Continuation<? super TripsTemplateViewFragment$collectViewModelInputs$1> continuation) {
        super(2, continuation);
        this.this$0 = tripsTemplateViewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripsTemplateViewFragment$collectViewModelInputs$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5625s0<TripsViewArgs> inputs = this.this$0.getViewModel().getInputs();
            AbstractC4126q lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(C4105k.m18711a(inputs, lifecycle, AbstractC4126q.b.RESUMED));
            final TripsTemplateViewFragment tripsTemplateViewFragment = this.this$0;
            InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.template.TripsTemplateViewFragment$collectViewModelInputs$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TripsViewArgs) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(TripsViewArgs tripsViewArgs, Continuation<? super Unit> continuation) {
                    TripsBottomNavigationBarVisibilityListener tripsBottomNavigationBarVisibilityListener = tripsTemplateViewFragment.getTripsBottomNavigationBarVisibilityListener();
                    if (tripsBottomNavigationBarVisibilityListener != null) {
                        tripsBottomNavigationBarVisibilityListener.showBottomNavigationBar(TripsScreenKt.getScreen(tripsViewArgs) == TripsScreen.TRIP_LIST);
                    }
                    String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
                    if (tripId != null) {
                        tripsTemplateViewFragment.getParentViewModel().setTripsDataForMap(tripId, TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs));
                    }
                    if (TripsViewArgsKt.isMultipaneSupported(tripsViewArgs)) {
                        tripsTemplateViewFragment.getParentViewModel().supportSecondaryPane();
                    } else {
                        tripsTemplateViewFragment.getParentViewModel().closeSecondaryPane();
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604iM25652C.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((TripsTemplateViewFragment$collectViewModelInputs$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

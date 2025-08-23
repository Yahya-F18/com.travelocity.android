package com.expedia.destination.travelguide;

import androidx.compose.material.C2749h3;
import com.expedia.destination.viewmodel.DestinationViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyRecsTripSaveItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.destination.travelguide.PropertyRecsTripSaveItemKt$SnackBackCollector$1$1", m123675f = "PropertyRecsTripSaveItem.kt", m123676l = {60}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class PropertyRecsTripSaveItemKt$SnackBackCollector$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C2749h3 $snackBarEraseTrip;
    final /* synthetic */ C2749h3 $snackBarSaveTrip;
    final /* synthetic */ DestinationViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyRecsTripSaveItemKt$SnackBackCollector$1$1(DestinationViewModel destinationViewModel, C2749h3 c2749h3, C2749h3 c2749h32, Continuation<? super PropertyRecsTripSaveItemKt$SnackBackCollector$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = destinationViewModel;
        this.$snackBarSaveTrip = c2749h3;
        this.$snackBarEraseTrip = c2749h32;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PropertyRecsTripSaveItemKt$SnackBackCollector$1$1(this.$viewModel, this.$snackBarSaveTrip, this.$snackBarEraseTrip, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            DestinationViewModel destinationViewModel = this.$viewModel;
            C2749h3 c2749h3 = this.$snackBarSaveTrip;
            C2749h3 c2749h32 = this.$snackBarEraseTrip;
            this.label = 1;
            if (destinationViewModel.collectSnackBar(c2749h3, c2749h32, this) == objM68194g) {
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
        return ((PropertyRecsTripSaveItemKt$SnackBackCollector$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

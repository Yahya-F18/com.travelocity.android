package com.expedia.trips.template.block.catalog;

import com.expedia.bookings.androidcommon.takeover.TakeOverDataStore;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.quantummetric.instrument.BuildConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripTakeOverBottomSheetBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock$TripTakeOverBottomSheetBlockVM$registerTripID$1", m123675f = "TripTakeOverBottomSheetBlock.kt", m123676l = {BuildConfig.VERSION_CODE}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock$TripTakeOverBottomSheetBlockVM$registerTripID$1 */
/* loaded from: classes6.dex */
public final class C18147x39e9bf59 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $tripId;
    int label;
    final /* synthetic */ TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18147x39e9bf59(TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM tripTakeOverBottomSheetBlockVM, String str, Continuation<? super C18147x39e9bf59> continuation) {
        super(2, continuation);
        this.this$0 = tripTakeOverBottomSheetBlockVM;
        this.$tripId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18147x39e9bf59(this.this$0, this.$tripId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            TakeOverDataStore takeOverDataStore = this.this$0.getTakeOverDataStore();
            String str = this.$tripId;
            this.label = 1;
            if (takeOverDataStore.registerTrip(str, this) == objM68194g) {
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
        return ((C18147x39e9bf59) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

package com.expedia.offline;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.offline.models.OfflineTrip;
import com.expedia.offline.models.OfflineTripItem;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$2$1$1", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {184}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$2$1$1 */
/* loaded from: classes6.dex */
public final class C16377x86343aa5 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $essentialInfoItemId;
    final /* synthetic */ OfflineTripItem $item;
    final /* synthetic */ OfflineTrip $trip;
    int label;
    final /* synthetic */ TripsInitiateOfflineResultRefreshHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16377x86343aa5(TripsInitiateOfflineResultRefreshHandlerImpl tripsInitiateOfflineResultRefreshHandlerImpl, String str, OfflineTrip offlineTrip, OfflineTripItem offlineTripItem, Continuation<? super C16377x86343aa5> continuation) {
        super(2, continuation);
        this.this$0 = tripsInitiateOfflineResultRefreshHandlerImpl;
        this.$essentialInfoItemId = str;
        this.$trip = offlineTrip;
        this.$item = offlineTripItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C16377x86343aa5(this.this$0, this.$essentialInfoItemId, this.$trip, this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            TripsOfflineDataFetchHandler tripsOfflineDataFetchHandler = this.this$0.legacyTripsOfflineDataFetchHandler;
            TripsOfflineFetchAction tripsOfflineFetchAction = new TripsOfflineFetchAction(TripsOfflineActionType.TRIP_ITEM_ESSENTIAL_INFO, new TripsViewArgs.ItemEssentialInfo(this.$essentialInfoItemId, this.$trip.getTripViewId(), this.$item.getTripItemId()));
            this.label = 1;
            if (tripsOfflineDataFetchHandler.fetchViews(tripsOfflineFetchAction, this) == objM68194g) {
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
        return ((C16377x86343aa5) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

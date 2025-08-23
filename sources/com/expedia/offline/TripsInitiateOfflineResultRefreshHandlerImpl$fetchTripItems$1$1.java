package com.expedia.offline;

import com.expedia.offline.models.OfflineTrip;
import com.expedia.offline.models.OfflineTripItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {174, 175}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OfflineTrip $trip;
    final /* synthetic */ OfflineTripItem $tripItem;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ TripsInitiateOfflineResultRefreshHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1(TripsInitiateOfflineResultRefreshHandlerImpl tripsInitiateOfflineResultRefreshHandlerImpl, OfflineTripItem offlineTripItem, OfflineTrip offlineTrip, String str, Continuation<? super TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tripsInitiateOfflineResultRefreshHandlerImpl;
        this.$tripItem = offlineTripItem;
        this.$trip = offlineTrip;
        this.$userId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1(this.this$0, this.$tripItem, this.$trip, this.$userId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (r1.manageTemplate(r6, r3, r5) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r6)
            goto L5b
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.m122984b(r6)
            goto L3a
        L1e:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r6 = r5.this$0
            com.expedia.offline.models.OfflineTripItem r1 = r5.$tripItem
            com.expedia.offline.models.OfflineTrip r4 = r5.$trip
            java.lang.String r4 = r4.getTripViewId()
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs$ItemDetails r1 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerKt.access$toViewArgs(r1, r4)
            java.lang.String r4 = r5.$userId
            r5.label = r3
            java.lang.Object r6 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$fetchTemplateFromCoreRepo(r6, r1, r4, r5)
            if (r6 != r0) goto L3a
            goto L5a
        L3a:
            com.eg.android.core.template.models.TemplateResponse r6 = (com.p063eg.android.core.template.models.TemplateResponse) r6
            if (r6 == 0) goto L5b
            com.expedia.bookings.data.template.Template r6 = com.expedia.common.TripsTemplateExtensionsKt.toBexTemplate(r6)
            if (r6 == 0) goto L5b
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r1 = r5.this$0
            com.expedia.offline.models.OfflineTripItem r3 = r5.$tripItem
            com.expedia.offline.models.OfflineTrip r4 = r5.$trip
            java.lang.String r4 = r4.getTripViewId()
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs$ItemDetails r3 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerKt.access$toViewArgs(r3, r4)
            r5.label = r2
            java.lang.Object r5 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$manageTemplate(r1, r6, r3, r5)
            if (r5 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

package com.expedia.offline;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TripsViewArgs.Overview $args;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ TripsInitiateOfflineResultRefreshHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1(TripsInitiateOfflineResultRefreshHandlerImpl tripsInitiateOfflineResultRefreshHandlerImpl, TripsViewArgs.Overview overview, String str, Continuation<? super TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1> continuation) {
        super(2, continuation);
        this.this$0 = tripsInitiateOfflineResultRefreshHandlerImpl;
        this.$args = overview;
        this.$userId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1(this.this$0, this.$args, this.$userId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        if (r1.manageTemplate(r7, r3, r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r7)
            goto L43
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.m122984b(r7)
            goto L32
        L1e:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r7 = r6.this$0
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Overview r1 = r6.$args
            java.lang.String r4 = r6.$userId
            com.expedia.trips.template.TripsScreen r5 = com.expedia.trips.template.TripsScreen.TRIP_OVERVIEW
            r6.label = r3
            java.lang.Object r7 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$fetchTemplate(r7, r1, r4, r5, r6)
            if (r7 != r0) goto L32
            goto L42
        L32:
            com.expedia.bookings.data.template.Template r7 = (com.expedia.bookings.data.template.Template) r7
            if (r7 == 0) goto L43
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r1 = r6.this$0
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Overview r3 = r6.$args
            r6.label = r2
            java.lang.Object r6 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$manageTemplate(r1, r7, r3, r6)
            if (r6 != r0) goto L43
        L42:
            return r0
        L43:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

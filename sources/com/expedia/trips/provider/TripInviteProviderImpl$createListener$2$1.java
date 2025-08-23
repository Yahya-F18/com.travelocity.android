package com.expedia.trips.provider;

import com.expedia.bookings.itin.tripstore.InviteToTripResponse;
import io.branch.referral.C35128f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripInviteProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.provider.TripInviteProviderImpl$createListener$2$1", m123675f = "TripInviteProviderImpl.kt", m123676l = {91, 94}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripInviteProviderImpl$createListener$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C35128f $error;
    final /* synthetic */ String $pageName;
    final /* synthetic */ InviteToTripResponse $response;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ TripInviteProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripInviteProviderImpl$createListener$2$1(C35128f c35128f, String str, TripInviteProviderImpl tripInviteProviderImpl, InviteToTripResponse inviteToTripResponse, String str2, Continuation<? super TripInviteProviderImpl$createListener$2$1> continuation) {
        super(2, continuation);
        this.$error = c35128f;
        this.$url = str;
        this.this$0 = tripInviteProviderImpl;
        this.$response = inviteToTripResponse;
        this.$pageName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripInviteProviderImpl$createListener$2$1(this.$error, this.$url, this.this$0, this.$response, this.$pageName, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (r2.emit(r13, r19) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        if (r2.emit(r4, r19) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1e
            if (r2 == r4) goto L19
            if (r2 != r3) goto L11
            goto L19
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L19:
            kotlin.ResultKt.m122984b(r20)
            goto Lb7
        L1e:
            kotlin.ResultKt.m122984b(r20)
            io.branch.referral.f r2 = r0.$error
            if (r2 != 0) goto L7d
            java.lang.String r2 = r0.$url
            if (r2 == 0) goto L7d
            int r2 = r2.length()
            if (r2 != 0) goto L30
            goto L7d
        L30:
            com.expedia.trips.provider.TripInviteProviderImpl r2 = r0.this$0
            com.expedia.bookings.itin.tripstore.InviteToTripResponse r3 = r0.$response
            java.lang.String r3 = r3.getMessage()
            java.lang.String r5 = ""
            if (r3 != 0) goto L3d
            r3 = r5
        L3d:
            java.lang.String r6 = r0.$url
            com.expedia.bookings.itin.tripstore.InviteToTripResponse r7 = r0.$response
            java.lang.String r7 = r7.getExpirationMessage()
            if (r7 != 0) goto L48
            r7 = r5
        L48:
            java.lang.String r12 = com.expedia.trips.provider.TripInviteProviderImpl.access$shareText(r2, r3, r6, r7)
            com.expedia.bookings.itin.tripstore.InviteToTripResponse r2 = r0.$response
            java.lang.String r2 = r2.getTitle()
            if (r2 != 0) goto L56
            r10 = r5
            goto L57
        L56:
            r10 = r2
        L57:
            com.expedia.bookings.androidcommon.socialshare.ShareParams r14 = new com.expedia.bookings.androidcommon.socialshare.ShareParams
            java.lang.String r9 = r0.$url
            java.lang.String r11 = r0.$pageName
            r13 = 0
            r8 = r14
            r8.<init>(r9, r10, r11, r12, r13)
            com.expedia.trips.provider.TripInviteProviderImpl r2 = r0.this$0
            aw3.d0 r2 = com.expedia.trips.provider.TripInviteProviderImpl.access$get_tripsShareData$p(r2)
            com.expedia.bookings.androidcommon.socialshare.StateShareParams r13 = new com.expedia.bookings.androidcommon.socialshare.StateShareParams
            r17 = 6
            r18 = 0
            r15 = 0
            r16 = 0
            r13.<init>(r14, r15, r16, r17, r18)
            r0.label = r4
            java.lang.Object r0 = r2.emit(r13, r0)
            if (r0 != r1) goto Lb7
            goto Lb6
        L7d:
            com.expedia.trips.provider.TripInviteProviderImpl r2 = r0.this$0
            io.branch.referral.f r4 = r0.$error
            if (r4 == 0) goto L89
            java.lang.String r4 = r4.m105031b()
            if (r4 != 0) goto L8b
        L89:
            java.lang.String r4 = "TELEMETRY_GENERIC_ERROR"
        L8b:
            r2.logErrorToTelemetry(r4)
            com.expedia.trips.provider.TripInviteProviderImpl r2 = r0.this$0
            aw3.d0 r2 = com.expedia.trips.provider.TripInviteProviderImpl.access$get_tripsShareData$p(r2)
            com.expedia.bookings.androidcommon.socialshare.StateShareParams r4 = new com.expedia.bookings.androidcommon.socialshare.StateShareParams
            java.lang.Exception r6 = new java.lang.Exception
            io.branch.referral.f r5 = r0.$error
            if (r5 == 0) goto La2
            java.lang.String r5 = r5.m105031b()
            if (r5 != 0) goto La4
        La2:
            java.lang.String r5 = "Generic error"
        La4:
            r6.<init>(r5)
            r8 = 5
            r9 = 0
            r5 = 0
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r0.label = r3
            java.lang.Object r0 = r2.emit(r4, r0)
            if (r0 != r1) goto Lb7
        Lb6:
            return r1
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripInviteProviderImpl$createListener$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripInviteProviderImpl$createListener$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

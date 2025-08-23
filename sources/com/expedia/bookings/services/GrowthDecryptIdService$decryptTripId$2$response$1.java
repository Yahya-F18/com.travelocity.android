package com.expedia.bookings.services;

import com.expedia.bookings.data.DecryptIdResponse;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: GrowthDecryptIdService.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/data/DecryptIdResponse;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/data/DecryptIdResponse;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.GrowthDecryptIdService$decryptTripId$2$response$1", m123675f = "GrowthDecryptIdService.kt", m123676l = {22}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class GrowthDecryptIdService$decryptTripId$2$response$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super DecryptIdResponse>, Object> {
    final /* synthetic */ String $tripId;
    int label;
    final /* synthetic */ GrowthDecryptIdService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrowthDecryptIdService$decryptTripId$2$response$1(GrowthDecryptIdService growthDecryptIdService, String str, Continuation<? super GrowthDecryptIdService$decryptTripId$2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = growthDecryptIdService;
        this.$tripId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrowthDecryptIdService$decryptTripId$2$response$1(this.this$0, this.$tripId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return obj;
        }
        ResultKt.m122984b(obj);
        GrowthDecryptIdApi growthDecryptIdApi = this.this$0.api;
        Map<String, String> mapM123584f = C41076s.m123584f(TuplesKt.m122991a("confirmationId", String.valueOf(this.$tripId)));
        this.label = 1;
        Object objDecryptTripId = growthDecryptIdApi.decryptTripId(mapM123584f, this);
        return objDecryptTripId == objM68194g ? objM68194g : objDecryptTripId;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super DecryptIdResponse> continuation) {
        return ((GrowthDecryptIdService$decryptTripId$2$response$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

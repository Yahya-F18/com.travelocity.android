package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import o30.TripsAttachSavingsQuery;

/* compiled from: ItinConfirmationActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "", "oneKeyBanner", "Lo30/g$c;", "attachLodgingBanner", "", "<anonymous>", "(Ljava/util/List;Lo30/g$c;)Ljava/util/List;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity$confirmationBanners$2$1", m123675f = "ItinConfirmationActivity.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class ItinConfirmationActivity$confirmationBanners$2$1 extends SuspendLambda implements Function3<List<? extends Object>, TripsAttachSavingsQuery.Data, Continuation<? super List<Object>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public ItinConfirmationActivity$confirmationBanners$2$1(Continuation<? super ItinConfirmationActivity$confirmationBanners$2$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        List list = (List) this.L$0;
        TripsAttachSavingsQuery.Data cVar = (TripsAttachSavingsQuery.Data) this.L$1;
        ArrayList arrayList = new ArrayList();
        CollectionsExtKt.addIfNonNull(arrayList, cVar);
        arrayList.addAll(list);
        return arrayList;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(List<? extends Object> list, TripsAttachSavingsQuery.Data cVar, Continuation<? super List<Object>> continuation) {
        ItinConfirmationActivity$confirmationBanners$2$1 itinConfirmationActivity$confirmationBanners$2$1 = new ItinConfirmationActivity$confirmationBanners$2$1(continuation);
        itinConfirmationActivity$confirmationBanners$2$1.L$0 = list;
        itinConfirmationActivity$confirmationBanners$2$1.L$1 = cVar;
        return itinConfirmationActivity$confirmationBanners$2$1.invokeSuspend(Unit.f159932a);
    }
}

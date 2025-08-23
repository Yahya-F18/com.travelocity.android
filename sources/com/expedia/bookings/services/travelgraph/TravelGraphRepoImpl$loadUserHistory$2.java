package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: TravelGraphRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$2", m123675f = "TravelGraphRepo.kt", m123676l = {30}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TravelGraphRepoImpl$loadUserHistory$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends TravelGraphUserHistoryResponse>>, Object> {
    final /* synthetic */ List<TravelGraphLOBFilters> $lobFilters;
    int label;
    final /* synthetic */ TravelGraphRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TravelGraphRepoImpl$loadUserHistory$2(TravelGraphRepoImpl travelGraphRepoImpl, List<? extends TravelGraphLOBFilters> list, Continuation<? super TravelGraphRepoImpl$loadUserHistory$2> continuation) {
        super(2, continuation);
        this.this$0 = travelGraphRepoImpl;
        this.$lobFilters = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TravelGraphRepoImpl$loadUserHistory$2(this.this$0, this.$lobFilters, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends TravelGraphUserHistoryResponse>> continuation) {
        return invoke2(interfaceC84103o0, (Continuation<? super Result<TravelGraphUserHistoryResponse>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM122974b;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        try {
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TravelGraphApi travelGraphApi = this.this$0.remoteDataSource;
                String strValueOf = String.valueOf(this.this$0.posProvider.getSiteId());
                String localeIdentifier = this.this$0.posProvider.getLocaleIdentifier();
                String expediaUserId = this.this$0.userState.getExpediaUserId();
                if (expediaUserId == null) {
                    expediaUserId = "-1";
                }
                String str = expediaUserId;
                List<TravelGraphLOBFilters> list = this.$lobFilters;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((TravelGraphLOBFilters) it.next()).getStringValue());
                }
                String duaid = this.this$0.duaidProvider.getDuaid();
                this.label = 1;
                obj = travelGraphApi.fetchTravelGraphUserHistory(strValueOf, localeIdentifier, str, arrayList, duaid, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            objM122974b = Result.m122974b((TravelGraphUserHistoryResponse) obj);
        } catch (Exception e14) {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(e14));
        }
        return Result.m122973a(objM122974b);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<TravelGraphUserHistoryResponse>> continuation) {
        return ((TravelGraphRepoImpl$loadUserHistory$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

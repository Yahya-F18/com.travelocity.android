package com.expedia.search.p140ui.startsearch;

import aw3.InterfaceC5606j;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.utils.GuestsPickerUtils;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: StartSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.search.ui.startsearch.StartSearchViewModelImpl$recentSearches$2", m123675f = "StartSearchViewModel.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class StartSearchViewModelImpl$recentSearches$2 extends SuspendLambda implements Function2<InterfaceC5606j<? super SDUITripsRecentSearchesSuccess>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public StartSearchViewModelImpl$recentSearches$2(Continuation<? super StartSearchViewModelImpl$recentSearches$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StartSearchViewModelImpl$recentSearches$2 startSearchViewModelImpl$recentSearches$2 = new StartSearchViewModelImpl$recentSearches$2(continuation);
        startSearchViewModelImpl$recentSearches$2.L$0 = obj;
        return startSearchViewModelImpl$recentSearches$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC5606j<? super SDUITripsRecentSearchesSuccess> interfaceC5606j, Continuation<? super Unit> continuation) {
        return ((StartSearchViewModelImpl$recentSearches$2) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            this.label = 1;
            if (interfaceC5606j.emit(null, this) == objM68194g) {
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
}

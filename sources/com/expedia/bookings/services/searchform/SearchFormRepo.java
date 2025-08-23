package com.expedia.bookings.services.searchform;

import com.expedia.bookings.data.sdui.search.SDUISearchForm;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/services/searchform/SearchFormRepo;", "", "lodgingSearchForm", "Lkotlin/Result;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchForm;", "lodgingSearchForm-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SearchFormRepo {
    /* renamed from: lodgingSearchForm-IoAF18A, reason: not valid java name */
    Object mo279915lodgingSearchFormIoAF18A(@NotNull Continuation<? super Result<? extends SDUISearchForm>> continuation);
}

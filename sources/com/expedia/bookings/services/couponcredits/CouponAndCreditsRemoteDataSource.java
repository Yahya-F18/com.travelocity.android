package com.expedia.bookings.services.couponcredits;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import mm.CouponsAndCreditsQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponAndCreditsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSource;", "", "Lma/e;", "Lmm/a$d;", "fetchCouponAndCredits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CouponAndCreditsRemoteDataSource {
    Object fetchCouponAndCredits(@NotNull Continuation<? super C46469e<CouponsAndCreditsQuery.Data>> continuation);
}

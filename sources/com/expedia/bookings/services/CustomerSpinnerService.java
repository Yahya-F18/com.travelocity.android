package com.expedia.bookings.services;

import kotlin.Metadata;
import ma.C46469e;
import mm.CouponsAndCreditsQuery;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: CustomerSpinnerService.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/services/CustomerSpinnerService;", "", "Lws3/q;", "Lma/e;", "Lmm/a$d;", "getActiveState", "()Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CustomerSpinnerService {
    @NotNull
    AbstractC80849q<C46469e<CouponsAndCreditsQuery.Data>> getActiveState();
}

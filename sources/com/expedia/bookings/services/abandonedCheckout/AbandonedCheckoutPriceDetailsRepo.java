package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutPriceDetailsQuery;

/* compiled from: AbandonedCheckoutPriceDetailsRepo.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "", "Lss/a$c;", "id", "", "clearDetailPrice", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isSuccessful", "onResponse", "refreshData", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AbandonedCheckoutPriceDetailsRepo extends RefreshableEGResultRepo<String, AbandonedCheckoutPriceDetailsQuery.Data> {
    Object clearDetailPrice(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    void refreshData(@NotNull String id4, @NotNull Function1<? super Boolean, Unit> onResponse);
}

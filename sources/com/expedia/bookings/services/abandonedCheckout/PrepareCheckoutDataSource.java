package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.services.repo.GraphDataSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ss.HomePrepareCheckoutMutation;
import us.HomePrepareCheckoutAction;

/* compiled from: PrepareCheckoutDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;", "Lcom/expedia/bookings/services/repo/GraphDataSource;", "", "Lss/c$b;", "Lus/f0;", "homePrepareCheckoutAction", "Lma/e;", "prepareCheckout", "(Lus/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PrepareCheckoutDataSource extends GraphDataSource<String, HomePrepareCheckoutMutation.Data> {
    Object prepareCheckout(@NotNull HomePrepareCheckoutAction homePrepareCheckoutAction, @NotNull Continuation<? super C46469e<HomePrepareCheckoutMutation.Data>> continuation);
}

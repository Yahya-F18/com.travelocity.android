package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ss.HomePrepareCheckoutMutation;
import us.HomePrepareCheckoutAction;

/* compiled from: PrepareCheckoutRepo.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J$\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "", "Lss/c$b;", "Lus/f0;", "homePrepareCheckoutAction", "Lkotlin/Result;", "Lma/e;", "prepareCheckoutMutation-gIAlu-s", "(Lus/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareCheckoutMutation", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PrepareCheckoutRepo extends RefreshableEGResultRepo<String, HomePrepareCheckoutMutation.Data> {
    /* renamed from: prepareCheckoutMutation-gIAlu-s, reason: not valid java name */
    Object mo279912prepareCheckoutMutationgIAlus(@NotNull HomePrepareCheckoutAction homePrepareCheckoutAction, @NotNull Continuation<? super Result<C46469e<HomePrepareCheckoutMutation.Data>>> continuation);
}

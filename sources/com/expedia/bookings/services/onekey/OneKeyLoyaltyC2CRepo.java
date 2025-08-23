package com.expedia.bookings.services.onekey;

import com.expedia.bookings.apollographql.AndroidClickToClaimToastQuery;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyC2CRepo.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;", "", "load", "Lkotlin/Result;", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Data;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "load-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface OneKeyLoyaltyC2CRepo {
    /* renamed from: load-gIAlu-s, reason: not valid java name */
    Object mo279914loadgIAlus(@NotNull String str, @NotNull Continuation<? super Result<AndroidClickToClaimToastQuery.Data>> continuation);
}

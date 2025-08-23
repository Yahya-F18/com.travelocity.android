package com.expedia.bookings.affiliate.affiliateRepo;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/affiliateRepo/AffiliateRepo;", "", "getAffiliateToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAffiliateToken", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AffiliateRepo {
    Object deleteAffiliateToken(@NotNull Continuation<? super Unit> continuation);

    Object getAffiliateToken(@NotNull Continuation<? super Unit> continuation);
}

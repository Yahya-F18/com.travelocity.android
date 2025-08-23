package com.expedia.bookings.loyalty.nondismissiblebanner;

import aw3.InterfaceC5597e0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import re.LoyaltyHeritageBlockingScreenFragment;

/* compiled from: NonDismissibleBannerRepository.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepository;", "", "", "fetchNonDismissibleBannerData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/h00;", "getNonDismissibleBannerFlow", "()Law3/e0;", "nonDismissibleBannerFlow", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface NonDismissibleBannerRepository {
    Object fetchNonDismissibleBannerData(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5597e0<EGResult<LoyaltyHeritageBlockingScreenFragment>> getNonDismissibleBannerFlow();
}

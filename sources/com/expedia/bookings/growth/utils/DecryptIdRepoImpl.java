package com.expedia.bookings.growth.utils;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.DecryptIdResponse;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.IGrowthDecryptIdService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DecryptIdRepoImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/DecryptIdRepoImpl;", "Lcom/expedia/bookings/growth/utils/DecryptIdRepo;", "Lcom/expedia/bookings/services/IGrowthDecryptIdService;", "decryptIdService", "<init>", "(Lcom/expedia/bookings/services/IGrowthDecryptIdService;)V", "", "tripId", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/DecryptIdResponse;", "fetch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/IGrowthDecryptIdService;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DecryptIdRepoImpl implements DecryptIdRepo {
    public static final int $stable = 8;

    @NotNull
    private final IGrowthDecryptIdService decryptIdService;

    public DecryptIdRepoImpl(@NotNull IGrowthDecryptIdService decryptIdService) {
        Intrinsics.checkNotNullParameter(decryptIdService, "decryptIdService");
        this.decryptIdService = decryptIdService;
    }

    @Override // com.expedia.bookings.growth.utils.DecryptIdRepo
    public Object fetch(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<DecryptIdResponse>>> continuation) {
        return this.decryptIdService.decryptTripId(str, continuation);
    }
}

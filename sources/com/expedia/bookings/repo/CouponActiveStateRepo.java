package com.expedia.bookings.repo;

import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: CouponActiveStateRepo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u0007\u001a$\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/repo/CouponActiveStateRepo;", "", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lkotlin/Triple;", "", "", "loadCouponAndCreditsStatus", "()Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CouponActiveStateRepo {
    @NotNull
    AbstractC80849q<EGResult<Triple<Boolean, String, String>>> loadCouponAndCreditsStatus();
}

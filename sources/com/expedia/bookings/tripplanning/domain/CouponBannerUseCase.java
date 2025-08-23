package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.launch.coupon.CouponCardDataItemFactory;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.repo.CouponActiveStateRepo;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88525o;

/* compiled from: CouponBannerUseCase.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ*\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\nH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/domain/CouponBannerUseCase;", "", "Lcom/expedia/bookings/repo/CouponActiveStateRepo;", "couponActiveStateRepo", "Lws3/y;", "mainThread", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;", "couponCardDataItemFactory", "<init>", "(Lcom/expedia/bookings/repo/CouponActiveStateRepo;Lws3/y;Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;)V", "Lws3/x;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "observer", "", "invoke", "(Lws3/x;)V", "Lcom/expedia/bookings/repo/CouponActiveStateRepo;", "Lws3/y;", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CouponBannerUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CouponActiveStateRepo couponActiveStateRepo;

    @NotNull
    private final CouponCardDataItemFactory couponCardDataItemFactory;

    @NotNull
    private final AbstractC80857y mainThread;

    public CouponBannerUseCase(@NotNull CouponActiveStateRepo couponActiveStateRepo, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y mainThread, @NotNull CouponCardDataItemFactory couponCardDataItemFactory) {
        Intrinsics.checkNotNullParameter(couponActiveStateRepo, "couponActiveStateRepo");
        Intrinsics.checkNotNullParameter(mainThread, "mainThread");
        Intrinsics.checkNotNullParameter(couponCardDataItemFactory, "couponCardDataItemFactory");
        this.couponActiveStateRepo = couponActiveStateRepo;
        this.mainThread = mainThread;
        this.couponCardDataItemFactory = couponCardDataItemFactory;
    }

    public final void invoke(@NotNull InterfaceC80856x<EGResult<List<LaunchDataItem>>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.couponActiveStateRepo.loadCouponAndCreditsStatus().map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.domain.CouponBannerUseCase.invoke.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<List<LaunchDataItem>> apply(EGResult<Triple<Boolean, String, String>> it) {
                List listM123527n;
                Intrinsics.checkNotNullParameter(it, "it");
                Triple<Boolean, String, String> data = it.getData();
                if (data == null || !data.m122988d().booleanValue()) {
                    listM123527n = C41063f.m123527n();
                } else {
                    CouponCardDataItemFactory couponCardDataItemFactory = CouponBannerUseCase.this.couponCardDataItemFactory;
                    Triple<Boolean, String, String> data2 = it.getData();
                    String strM122989e = data2 != null ? data2.m122989e() : null;
                    Triple<Boolean, String, String> data3 = it.getData();
                    listM123527n = C41062e.m123518e(couponCardDataItemFactory.create(strM122989e, data3 != null ? data3.m122990f() : null));
                }
                return it.transferData(listM123527n);
            }
        }).observeOn(this.mainThread).subscribeOn(this.mainThread).subscribe(observer);
    }
}

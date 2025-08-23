package com.expedia.bookings.services.couponcredits;

import com.expedia.bookings.cache.OfflineDataSource;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.data.couponcredits.factory.SDUICouponAndCreditsFactory;
import com.expedia.bookings.services.AbstractEGRepo;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import mm.CouponsAndCreditsQuery;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: CouponAndCreditsRepo.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001BA\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u0011\u001a\u00020\u0002H\u0094@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010!J#\u0010%\u001a\u00020\u001f2\n\u0010$\u001a\u00060\"j\u0002`#2\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRepo;", "Lcom/expedia/bookings/services/AbstractEGRepo;", "", "Lmm/a$d;", "Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/cache/OfflineDataSource;", "offlineDataSource", "Lxv3/k0;", "dispatcher", "Lcom/expedia/bookings/cache/RateLimiter;", "rateLimiter", "Lcom/expedia/bookings/data/couponcredits/factory/SDUICouponAndCreditsFactory;", "couponAndCreditsFactory", "<init>", "(Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSource;Lcom/expedia/bookings/cache/OfflineDataSource;Lxv3/k0;Lcom/expedia/bookings/cache/RateLimiter;Lcom/expedia/bookings/data/couponcredits/factory/SDUICouponAndCreditsFactory;)V", Navigation.CAR_SEARCH_PARAMS, "cachedData", "", "shouldFetch", "(Ljava/lang/String;Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;)Z", "loadOfflineData", "(Ljava/lang/String;)Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "Lma/e;", "fetch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ReqResponseLog.KEY_RESPONSE, "parseResponse", "(Lma/e;)Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "data", "", "save", "(Ljava/lang/String;Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "(Ljava/lang/Exception;Ljava/lang/String;)V", "Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSource;", "Lcom/expedia/bookings/cache/OfflineDataSource;", "Lcom/expedia/bookings/cache/RateLimiter;", "Lcom/expedia/bookings/data/couponcredits/factory/SDUICouponAndCreditsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CouponAndCreditsRepo extends AbstractEGRepo<String, CouponsAndCreditsQuery.Data, SDUICouponAndCredits> {

    @NotNull
    private final SDUICouponAndCreditsFactory couponAndCreditsFactory;

    @NotNull
    private final OfflineDataSource<String, SDUICouponAndCredits> offlineDataSource;

    @NotNull
    private final RateLimiter<String> rateLimiter;

    @NotNull
    private final CouponAndCreditsRemoteDataSource remoteDataSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponAndCreditsRepo(@NotNull CouponAndCreditsRemoteDataSource remoteDataSource, @NotNull OfflineDataSource<String, SDUICouponAndCredits> offlineDataSource, @NotNull AbstractC84087k0 dispatcher, @NotNull RateLimiter<String> rateLimiter, @NotNull SDUICouponAndCreditsFactory couponAndCreditsFactory) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        Intrinsics.checkNotNullParameter(couponAndCreditsFactory, "couponAndCreditsFactory");
        this.remoteDataSource = remoteDataSource;
        this.offlineDataSource = offlineDataSource;
        this.rateLimiter = rateLimiter;
        this.couponAndCreditsFactory = couponAndCreditsFactory;
    }

    @Override // com.expedia.bookings.services.AbstractEGRepo
    public /* bridge */ /* synthetic */ Object fetch(String str, Continuation continuation) {
        return fetch2(str, (Continuation<? super C46469e<CouponsAndCreditsQuery.Data>>) continuation);
    }

    @Override // com.expedia.bookings.services.AbstractEGRepo
    public /* bridge */ /* synthetic */ SDUICouponAndCredits parseResponse(C46469e c46469e) {
        return parseResponse((C46469e<CouponsAndCreditsQuery.Data>) c46469e);
    }

    /* renamed from: fetch, reason: avoid collision after fix types in other method */
    public Object fetch2(@NotNull String str, @NotNull Continuation<? super C46469e<CouponsAndCreditsQuery.Data>> continuation) {
        return this.remoteDataSource.fetchCouponAndCredits(continuation);
    }

    @Override // com.expedia.bookings.services.AbstractEGRepo
    public SDUICouponAndCredits loadOfflineData(@NotNull String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.offlineDataSource.get(params);
    }

    @Override // com.expedia.bookings.services.AbstractEGRepo
    public void onError(@NotNull Exception e14, @NotNull String params) {
        Intrinsics.checkNotNullParameter(e14, "e");
        Intrinsics.checkNotNullParameter(params, "params");
        this.rateLimiter.reset(params);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.bookings.services.AbstractEGRepo
    @NotNull
    public SDUICouponAndCredits parseResponse(@NotNull C46469e<CouponsAndCreditsQuery.Data> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return this.couponAndCreditsFactory.createCouponAndCredits((CouponsAndCreditsQuery.Data) response.data);
    }

    @Override // com.expedia.bookings.services.AbstractEGRepo
    public void save(@NotNull String params, @NotNull SDUICouponAndCredits data) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(data, "data");
        this.offlineDataSource.save(params, data);
    }

    @Override // com.expedia.bookings.services.AbstractEGRepo
    public boolean shouldFetch(@NotNull String params, SDUICouponAndCredits cachedData) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.rateLimiter.shouldFetch(params);
    }
}

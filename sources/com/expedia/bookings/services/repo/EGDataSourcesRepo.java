package com.expedia.bookings.services.repo;

import aw3.InterfaceC5604i;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDataSourcesRepo.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004BI\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00028\u00022\u0006\u0010\u000f\u001a\u00028\u0000H\u0094@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001e\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00028\u0001H\u0094@¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/services/repo/EGDataSourcesRepo;", "P", "R", "T", "Lcom/expedia/bookings/services/repo/AbstractEGResultRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/services/repo/EGNetworkDataSource;", "networkDataSource", "Lcom/expedia/bookings/cache/RateLimiter;", "rateLimiter", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/repo/EGNetworkDataSource;Lcom/expedia/bookings/cache/RateLimiter;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "loadOfflineData", "(Ljava/lang/Object;)Law3/i;", "fetch", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "t", "", "onError", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "", "shouldFetch", "(Ljava/lang/Object;)Z", "result", "save", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "Lcom/expedia/bookings/services/repo/EGNetworkDataSource;", "Lcom/expedia/bookings/cache/RateLimiter;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class EGDataSourcesRepo<P, R, T> extends AbstractEGResultRepo<P, R, T> {

    @NotNull
    private final EGNetworkDataSource<P, T> networkDataSource;

    @NotNull
    private final EGOfflineDataSource<P, R> offlineDataSource;
    private final RateLimiter<P> rateLimiter;

    public /* synthetic */ EGDataSourcesRepo(CoroutineContext coroutineContext, EGOfflineDataSource eGOfflineDataSource, EGNetworkDataSource eGNetworkDataSource, RateLimiter rateLimiter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, eGOfflineDataSource, eGNetworkDataSource, (i14 & 8) != 0 ? null : rateLimiter);
    }

    public static /* synthetic */ <P, R, T> Object fetch$suspendImpl(EGDataSourcesRepo<? super P, R, T> eGDataSourcesRepo, P p14, Continuation<? super T> continuation) {
        return ((EGDataSourcesRepo) eGDataSourcesRepo).networkDataSource.fetch(p14, continuation);
    }

    public static /* synthetic */ <P, R, T> Object save$suspendImpl(EGDataSourcesRepo<? super P, R, T> eGDataSourcesRepo, P p14, R r14, Continuation<? super Unit> continuation) {
        Object objSave = ((EGDataSourcesRepo) eGDataSourcesRepo).offlineDataSource.save(p14, r14, continuation);
        return objSave == C23268a.m68194g() ? objSave : Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.repo.AbstractEGResultRepo
    public Object fetch(P p14, @NotNull Continuation<? super T> continuation) {
        return fetch$suspendImpl(this, p14, continuation);
    }

    @Override // com.expedia.bookings.services.repo.AbstractEGResultRepo
    @NotNull
    public InterfaceC5604i<R> loadOfflineData(P params) {
        return this.offlineDataSource.load(params);
    }

    @Override // com.expedia.bookings.services.repo.AbstractEGResultRepo
    public void onError(@NotNull Throwable t14, P params) {
        Intrinsics.checkNotNullParameter(t14, "t");
        RateLimiter<P> rateLimiter = this.rateLimiter;
        if (rateLimiter != null) {
            rateLimiter.reset(params);
        }
    }

    @Override // com.expedia.bookings.services.repo.AbstractEGResultRepo
    public Object save(P p14, R r14, @NotNull Continuation<? super Unit> continuation) {
        return save$suspendImpl(this, p14, r14, continuation);
    }

    @Override // com.expedia.bookings.services.repo.AbstractEGResultRepo
    public boolean shouldFetch(P params) {
        RateLimiter<P> rateLimiter = this.rateLimiter;
        if (rateLimiter != null) {
            return rateLimiter.shouldFetch(params);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDataSourcesRepo(@NotNull CoroutineContext coroutineContext, @NotNull EGOfflineDataSource<P, R> offlineDataSource, @NotNull EGNetworkDataSource<P, T> networkDataSource, RateLimiter<P> rateLimiter) {
        super(coroutineContext);
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.offlineDataSource = offlineDataSource;
        this.networkDataSource = networkDataSource;
        this.rateLimiter = rateLimiter;
    }
}

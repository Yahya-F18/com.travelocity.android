package com.expedia.bookings.repo;

import androidx.collection.C1738a0;
import com.expedia.bookings.apollographql.DestinationTravelGuideQuery;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.tripplanning.TravelGuideService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: TravelGuideRepo.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u00112\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/repo/TravelGuideRepoImpl;", "Lcom/expedia/bookings/repo/TravelGuideRepo;", "Lcom/expedia/bookings/services/tripplanning/TravelGuideService;", "travelGuideService", "Lcom/expedia/bookings/cache/RateLimiter;", "", "rateLimiter", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/tripplanning/TravelGuideService;Lcom/expedia/bookings/cache/RateLimiter;Lcom/expedia/bookings/services/graphql/IContextInputProvider;)V", "gaiaId", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery;", "query", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery;", "", "forceFetch", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "travelGuideUrl", "(Ljava/lang/String;Z)Lws3/q;", "Lcom/expedia/bookings/services/tripplanning/TravelGuideService;", "Lcom/expedia/bookings/cache/RateLimiter;", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Landroidx/collection/a0;", "cache", "Landroidx/collection/a0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGuideRepoImpl implements TravelGuideRepo {
    public static final int $stable = 8;

    @NotNull
    private final C1738a0<String, String> cache;

    @NotNull
    private final IContextInputProvider contextInputProvider;

    @NotNull
    private final RateLimiter<String> rateLimiter;

    @NotNull
    private final TravelGuideService travelGuideService;

    public TravelGuideRepoImpl(@NotNull TravelGuideService travelGuideService, @NotNull RateLimiter<String> rateLimiter, @NotNull IContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(travelGuideService, "travelGuideService");
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.travelGuideService = travelGuideService;
        this.rateLimiter = rateLimiter;
        this.contextInputProvider = contextInputProvider;
        this.cache = new C1738a0<>(10);
    }

    private final DestinationTravelGuideQuery query(String gaiaId) {
        return new DestinationTravelGuideQuery(this.contextInputProvider.getContextInput(), gaiaId);
    }

    @Override // com.expedia.bookings.repo.TravelGuideRepo
    @NotNull
    public AbstractC80849q<EGResult<String>> travelGuideUrl(@NotNull final String gaiaId, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        final String str = this.cache.get(gaiaId);
        if (forceFetch) {
            this.rateLimiter.reset(gaiaId);
        }
        if (this.rateLimiter.shouldFetch(gaiaId) || str == null) {
            AbstractC80849q<EGResult<String>> abstractC80849qStartWithItem = this.travelGuideService.travelGuideUrl(query(gaiaId)).doOnNext(new InterfaceC88517g() { // from class: com.expedia.bookings.repo.TravelGuideRepoImpl.travelGuideUrl.1
                @Override // zs3.InterfaceC88517g
                public final void accept(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (StringsKt.m130339n0(it)) {
                        TravelGuideRepoImpl.this.rateLimiter.reset(gaiaId);
                    } else {
                        TravelGuideRepoImpl.this.cache.put(gaiaId, it);
                    }
                }
            }).map(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.TravelGuideRepoImpl.travelGuideUrl.2
                @Override // zs3.InterfaceC88525o
                public final EGResult<String> apply(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new EGResult.Success(it);
                }
            }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.TravelGuideRepoImpl.travelGuideUrl.3
                @Override // zs3.InterfaceC88525o
                public final EGResult<String> apply(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new EGResult.Error(str, it);
                }
            }).doOnError(new InterfaceC88517g() { // from class: com.expedia.bookings.repo.TravelGuideRepoImpl.travelGuideUrl.4
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TravelGuideRepoImpl.this.rateLimiter.reset(gaiaId);
                }
            }).startWithItem(new EGResult.Loading(str));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
            return abstractC80849qStartWithItem;
        }
        AbstractC80849q<EGResult<String>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Success(str));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
        return abstractC80849qJust;
    }
}

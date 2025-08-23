package com.expedia.flights.network.details;

import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.util.ApolloResponseExtensionsKt;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadingQuery;
import vt3.AbstractC78335e;

/* compiled from: FlightsRateDetailsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00102\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\t0\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/network/details/FlightsRateDetailsRepositoryImpl;", "Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;", "Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource;)V", "Lrf/b;", "query", "Lvt3/e;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lma/e;", "Lrf/b$b;", "subject", "", "flightsRateDetailsLoaded", "(Lrf/b;Lvt3/e;)V", "Lrf/c;", "Lrf/c$b;", "flightsRateDetailsLoading", "(Lrf/c;Lvt3/e;)V", "Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsRepositoryImpl implements FlightsRateDetailsRepository {
    public static final int $stable = 8;

    @NotNull
    private final FlightsRateDetailsNetworkDataSource networkDataSource;

    public FlightsRateDetailsRepositoryImpl(@NotNull FlightsRateDetailsNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.flights.network.details.FlightsRateDetailsRepository
    public void flightsRateDetailsLoaded(@NotNull AndroidFlightsRateDetailFlightsDetailLoadedQuery query, @NotNull final AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>> subject) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.networkDataSource.flightsRateDetailsLoaded(query, new AbstractC35179c<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>() { // from class: com.expedia.flights.network.details.FlightsRateDetailsRepositoryImpl$flightsRateDetailsLoaded$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>> abstractC78335e = subject;
                String simpleName = e14.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                abstractC78335e.onNext(new Result.Error(simpleName, e14, null, 4, null));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> t14) {
                Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> success;
                Intrinsics.checkNotNullParameter(t14, "t");
                AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>> abstractC78335e = subject;
                if (ApolloResponseExtensionsKt.hasApolloException(t14)) {
                    ApolloException apolloException = t14.exception;
                    Intrinsics.m123812g(apolloException);
                    String simpleName = apolloException.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    ApolloException apolloException2 = t14.exception;
                    Intrinsics.m123812g(apolloException2);
                    success = new Result.Error(simpleName, apolloException2, null, 4, null);
                } else {
                    success = new Result.Success<>(t14);
                }
                abstractC78335e.onNext(success);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    @Override // com.expedia.flights.network.details.FlightsRateDetailsRepository
    public void flightsRateDetailsLoading(@NotNull AndroidFlightsRateDetailFlightsDetailLoadingQuery query, @NotNull final AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>> subject) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.networkDataSource.flightsRateDetailsLoading(query, new AbstractC35179c<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>() { // from class: com.expedia.flights.network.details.FlightsRateDetailsRepositoryImpl$flightsRateDetailsLoading$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>> abstractC78335e = subject;
                String simpleName = e14.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                abstractC78335e.onNext(new Result.Error(simpleName, e14, null, 4, null));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data> t14) {
                Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>> success;
                Intrinsics.checkNotNullParameter(t14, "t");
                AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>> abstractC78335e = subject;
                if (ApolloResponseExtensionsKt.hasApolloException(t14)) {
                    ApolloException apolloException = t14.exception;
                    Intrinsics.m123812g(apolloException);
                    String simpleName = apolloException.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    ApolloException apolloException2 = t14.exception;
                    Intrinsics.m123812g(apolloException2);
                    success = new Result.Error(simpleName, apolloException2, null, 4, null);
                } else {
                    success = new Result.Success<>(t14);
                }
                abstractC78335e.onNext(success);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }
}

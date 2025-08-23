package com.expedia.profile.dashboard;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileDashboardQuery;

/* compiled from: ProfileDashboardNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/profile/dashboard/ProfileDashboardNetworkDataSourceImpl;", "Lcom/expedia/profile/dashboard/ProfileDashboardNetworkDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "profileContextProvider", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;)V", "", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lrm/d$c;", "fetch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileDashboardNetworkDataSourceImpl implements ProfileDashboardNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final UniversalProfileContextProvider profileContextProvider;

    public ProfileDashboardNetworkDataSourceImpl(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull UniversalProfileContextProvider profileContextProvider, @NotNull GraphQLCoroutinesClient client) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(profileContextProvider, "profileContextProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        this.contextInputProvider = contextInputProvider;
        this.profileContextProvider = profileContextProvider;
        this.client = client;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public Object fetch(@NotNull String str, @NotNull Continuation<? super C46469e<UniversalProfileDashboardQuery.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new UniversalProfileDashboardQuery(this.contextInputProvider.getContextInput(), this.profileContextProvider.getClientInfoInput(), this.profileContextProvider.getContextInput()), null, null, continuation, 6, null);
    }
}

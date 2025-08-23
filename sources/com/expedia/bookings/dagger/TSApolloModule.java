package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.PageAwareGraphqlClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TSApolloModule.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TSApolloModule;", "", "<init>", "()V", "providePageAwareGraphqlClient", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "client", "Lcom/expedia/bookings/services/graphql/PageAwareGraphqlClient;", "providePageHeaderValue", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TSApolloModule {
    public static final int $stable = 0;

    @NotNull
    public final GraphqlClient providePageAwareGraphqlClient(@NotNull PageAwareGraphqlClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return client;
    }

    @NotNull
    public final String providePageHeaderValue() {
        return "App.Account.TSAInfo,U,90";
    }
}

package com.expedia.packages.network.primers;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import eg.AndroidPackagesShoppingPathPrimersQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: PackagesPrimersNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lmd0/u40;", "contextInput", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/Rx3ApolloSource;Lmd0/u40;)V", "", "sessionId", "priceToken", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "primers", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lmd0/u40;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPrimersNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final ContextInput contextInput;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public PackagesPrimersNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.rx3ApolloSource = rx3ApolloSource;
        this.contextInput = contextInput;
    }

    @NotNull
    public final AbstractC80849q<EGResult<ShoppingPathPrimers>> primers(@NotNull String sessionId, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        AbstractC80849q<EGResult<ShoppingPathPrimers>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from(this.apolloClient.m136657x(new AndroidPackagesShoppingPathPrimersQuery(this.contextInput, sessionId, priceToken))).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.primers.PackagesPrimersNetworkDataSource.primers.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<ShoppingPathPrimers> apply(C46469e<AndroidPackagesShoppingPathPrimersQuery.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                return new EGResult.Success(PackagesGraphQLExtensions.INSTANCE.toShoppingPathPrimers(responseData));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.primers.PackagesPrimersNetworkDataSource.primers.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<ShoppingPathPrimers> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}

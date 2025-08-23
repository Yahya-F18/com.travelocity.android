package com.expedia.packages.psr.network.details;

import aw3.InterfaceC5604i;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.utils.NetworkResult;
import eg.PackageDetailsQuery;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PSRDetailsPageRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/psr/network/details/PSRDetailsPageRepositoryImpl;", "Lcom/expedia/packages/psr/network/details/PSRDetailsPageRepository;", "Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;", "dataSource", "<init>", "(Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "", "priceToken", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Leg/d$b;", "packageDetails", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;", "getDataSource", "()Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PSRDetailsPageRepositoryImpl implements PSRDetailsPageRepository {
    public static final int $stable = 8;

    @NotNull
    private final PSRDetailsPageNetworkDataSource dataSource;

    public PSRDetailsPageRepositoryImpl(@NotNull PSRDetailsPageNetworkDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
    }

    @NotNull
    public final PSRDetailsPageNetworkDataSource getDataSource() {
        return this.dataSource;
    }

    @Override // com.expedia.packages.psr.network.details.PSRDetailsPageRepository
    public Object packageDetails(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String str, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackageDetailsQuery.Data>>> continuation) {
        return this.dataSource.packageDetails(shoppingPathPrimers, str, continuation);
    }
}

package com.expedia.packages.network.details;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import eg.PackageDetailsQuery;
import eg.PackagesPriceDetailsQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageDetailsOneKeyBannerQuery;
import ws3.AbstractC80849q;

/* compiled from: PackagesDetailRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/packages/network/details/PackagesDetailRepositoryImpl;", "Lcom/expedia/packages/network/details/PackagesDetailRepository;", "Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "", "priceToken", "", "isQuerySplitEnabled", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Leg/d$b;", "packagesDetail", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;Z)Lws3/q;", "Leg/e$b;", "packagesPriceDetails", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;)Lws3/q;", "Lwb/q0$b;", "packageDetailsOneKeyBanner", "Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesDetailRepositoryImpl implements PackagesDetailRepository {
    public static final int $stable = 8;

    @NotNull
    private final PackagesDetailNetworkDataSource networkDataSource;

    public PackagesDetailRepositoryImpl(@NotNull PackagesDetailNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.packages.network.details.PackagesDetailRepository
    @NotNull
    public AbstractC80849q<EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>>> packageDetailsOneKeyBanner(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        return this.networkDataSource.packageDetailsOneKeyBanner(shoppingPathPrimers, priceToken);
    }

    @Override // com.expedia.packages.network.details.PackagesDetailRepository
    @NotNull
    public AbstractC80849q<EGResult<C46469e<PackageDetailsQuery.Data>>> packagesDetail(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken, boolean isQuerySplitEnabled) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        return this.networkDataSource.packagesDetail(shoppingPathPrimers, priceToken, isQuerySplitEnabled);
    }

    @Override // com.expedia.packages.network.details.PackagesDetailRepository
    @NotNull
    public AbstractC80849q<EGResult<C46469e<PackagesPriceDetailsQuery.Data>>> packagesPriceDetails(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        return this.networkDataSource.packagesPriceDetails(shoppingPathPrimers, priceToken);
    }
}

package com.expedia.packages.network.details;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import eg.PackageDetailsQuery;
import eg.PackagesPriceDetailsQuery;
import kotlin.Metadata;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageDetailsOneKeyBannerQuery;
import ws3.AbstractC80849q;

/* compiled from: PackagesDetailRepository.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J9\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/network/details/PackagesDetailRepository;", "", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "", "priceToken", "", "isQuerySplitEnabled", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Leg/d$b;", "packagesDetail", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;Z)Lws3/q;", "Leg/e$b;", "packagesPriceDetails", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;)Lws3/q;", "Lwb/q0$b;", "packageDetailsOneKeyBanner", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesDetailRepository {
    @NotNull
    AbstractC80849q<EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>>> packageDetailsOneKeyBanner(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken);

    @NotNull
    AbstractC80849q<EGResult<C46469e<PackageDetailsQuery.Data>>> packagesDetail(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken, boolean isQuerySplitEnabled);

    @NotNull
    AbstractC80849q<EGResult<C46469e<PackagesPriceDetailsQuery.Data>>> packagesPriceDetails(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken);
}

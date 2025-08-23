package com.expedia.packages.network.details;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import eg.PackageDetailsQuery;
import eg.PackagesPriceDetailsQuery;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageDetailsOneKeyBannerQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: PackagesDetailNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0012J\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0013H\u0002¢\u0006\u0004\b\u000f\u0010\u0014J7\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001c0\u001b0\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001c0\u001b0\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J/\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001c0\u001b0\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b!\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Leg/d$b;", "", "isSuccessful", "(Leg/d$b;)Z", "Leg/e$b;", "(Leg/e$b;)Z", "Lwb/q0$b;", "(Lwb/q0$b;)Z", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "", "priceToken", "isQuerySplitEnabled", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "packagesDetail", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;Z)Lws3/q;", "packagesPriceDetails", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;)Lws3/q;", "packageDetailsOneKeyBanner", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesDetailNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public PackagesDetailNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInputProvider = contextInputProvider;
        this.rx3ApolloSource = rx3ApolloSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccessful(PackageDetailsQuery.Data data) {
        if (data.getFlightsDetail().getPackagesFlightsInformationResponse().m89239d() != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    @NotNull
    public final AbstractC80849q<EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>>> packageDetailsOneKeyBanner(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        PackageDetailsOneKeyBannerQuery androidPackageDetailsOneKeyBannerQuery = PackagesUdpExtensions.INSTANCE.toAndroidPackageDetailsOneKeyBannerQuery(shoppingPathPrimers, this.contextInputProvider.getContextInput(), priceToken);
        if (androidPackageDetailsOneKeyBannerQuery == null) {
            AbstractC80849q<EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Error(null, new Throwable("Incorrect Params")));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
            return abstractC80849qJust;
        }
        AbstractC80849q<EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(this.apolloClient.m136657x(androidPackageDetailsOneKeyBannerQuery).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", "App.Packages.FH.RateDetails,P,30"))), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.details.PackagesDetailNetworkDataSource.packageDetailsOneKeyBanner.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>> apply(C46469e<PackageDetailsOneKeyBannerQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                PackageDetailsOneKeyBannerQuery.Data bVar = (PackageDetailsOneKeyBannerQuery.Data) response.data;
                return (bVar == null || !PackagesDetailNetworkDataSource.this.isSuccessful(bVar)) ? new EGResult.Error(null, new Throwable("No data received")) : new EGResult.Success(response);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.details.PackagesDetailNetworkDataSource.packageDetailsOneKeyBanner.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    @NotNull
    public final AbstractC80849q<EGResult<C46469e<PackageDetailsQuery.Data>>> packagesDetail(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken, final boolean isQuerySplitEnabled) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        PackageDetailsQuery androidPackagesRateDetailPackagesDetailQuery = PackagesUdpExtensions.INSTANCE.toAndroidPackagesRateDetailPackagesDetailQuery(shoppingPathPrimers, this.contextInputProvider.getContextInput(), priceToken, isQuerySplitEnabled);
        if (androidPackagesRateDetailPackagesDetailQuery == null) {
            AbstractC80849q<EGResult<C46469e<PackageDetailsQuery.Data>>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Error(null, new Throwable("Incorrect Params")));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
            return abstractC80849qJust;
        }
        AbstractC80849q<EGResult<C46469e<PackageDetailsQuery.Data>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(this.apolloClient.m136657x(androidPackagesRateDetailPackagesDetailQuery).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", "App.Packages.FH.RateDetails,P,30"))), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.details.PackagesDetailNetworkDataSource.packagesDetail.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PackageDetailsQuery.Data>> apply(C46469e<PackageDetailsQuery.Data> response) {
                PackageDetailsQuery.Data data;
                Intrinsics.checkNotNullParameter(response, "response");
                return (isQuerySplitEnabled || ((data = (PackageDetailsQuery.Data) response.data) != null && this.isSuccessful(data))) ? new EGResult.Success(response) : new EGResult.Error(null, new Throwable("No data received"));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.details.PackagesDetailNetworkDataSource.packagesDetail.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PackageDetailsQuery.Data>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    @NotNull
    public final AbstractC80849q<EGResult<C46469e<PackagesPriceDetailsQuery.Data>>> packagesPriceDetails(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        PackagesPriceDetailsQuery androidPackagesPriceDetailsQuery = PackagesUdpExtensions.INSTANCE.toAndroidPackagesPriceDetailsQuery(shoppingPathPrimers, this.contextInputProvider.getContextInput(), priceToken);
        if (androidPackagesPriceDetailsQuery == null) {
            AbstractC80849q<EGResult<C46469e<PackagesPriceDetailsQuery.Data>>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Error(null, new Throwable("Incorrect Params")));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
            return abstractC80849qJust;
        }
        AbstractC80849q<EGResult<C46469e<PackagesPriceDetailsQuery.Data>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(this.apolloClient.m136657x(androidPackagesPriceDetailsQuery).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", "App.Packages.FH.RateDetails,P,30"))), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.details.PackagesDetailNetworkDataSource.packagesPriceDetails.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PackagesPriceDetailsQuery.Data>> apply(C46469e<PackagesPriceDetailsQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                PackagesPriceDetailsQuery.Data bVar = (PackagesPriceDetailsQuery.Data) response.data;
                return (bVar == null || !PackagesDetailNetworkDataSource.this.isSuccessful(bVar)) ? new EGResult.Error(null, new Throwable("No data received")) : new EGResult.Success(response);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.details.PackagesDetailNetworkDataSource.packagesPriceDetails.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PackagesPriceDetailsQuery.Data>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccessful(PackagesPriceDetailsQuery.Data bVar) {
        return (bVar.getPackageDetails().getPriceDetails().getMishopUIPriceDetailViewFragment().getOnMishopUIPriceDetailViewSuccess() == null && bVar.getPackageDetails().getPriceDetails().getMishopUIPriceDetailViewFragment().getOnMishopUIPriceDetailViewFailure() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccessful(PackageDetailsOneKeyBannerQuery.Data bVar) {
        return bVar.getPackageDetails().getOneKeyBanner() != null;
    }
}

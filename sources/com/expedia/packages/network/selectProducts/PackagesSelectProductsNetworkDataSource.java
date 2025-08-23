package com.expedia.packages.network.selectProducts;

import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import eg.AndroidPackagesSelectProductsMutation;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.CarNaturalKeyInput;
import md0.ContextInput;
import md0.ExposureInput;
import md0.FlightNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: PackagesSelectProductsNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJI\u0010\u0018\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JS\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "dealMarker", "sessionId", "priceToken", "Lmd0/t13;", "propertyNaturalKeyInput", "Lmd0/py0;", "flightsNaturalKeyInput", "Lmd0/pw;", "carsNaturalKeyInput", "Leg/a;", "createMutationQuery", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/t13;Lmd0/py0;Lmd0/pw;)Leg/a;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "selectProducts", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/t13;Lmd0/py0;Lmd0/pw;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSelectProductsNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public PackagesSelectProductsNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.rx3ApolloSource = rx3ApolloSource;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    private final AndroidPackagesSelectProductsMutation createMutationQuery(String dealMarker, String sessionId, String priceToken, PropertyNaturalKeyInput propertyNaturalKeyInput, FlightNaturalKeyInput flightsNaturalKeyInput, CarNaturalKeyInput carsNaturalKeyInput) {
        ContextInput contextInputCreateContextInput = this.bexApiContextInputProvider.createContextInput(C41062e.m123518e(new ExposureInput(1, Constants.APP_PACKAGES_BEX_INITIATE_SELECT_PRODUCTS_OVERRIDE_ID)));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new AndroidPackagesSelectProductsMutation(contextInputCreateContextInput, companion.m146519c(dealMarker), sessionId, companion.m146519c(priceToken), companion.m146519c(propertyNaturalKeyInput != null ? C41062e.m123518e(propertyNaturalKeyInput) : null), companion.m146519c(flightsNaturalKeyInput != null ? C41062e.m123518e(flightsNaturalKeyInput) : null), companion.m146519c(carsNaturalKeyInput != null ? C41062e.m123518e(carsNaturalKeyInput) : null));
    }

    @NotNull
    public final AbstractC80849q<EGResult<MultiItemSessionData>> selectProducts(String dealMarker, @NotNull final String sessionId, String priceToken, PropertyNaturalKeyInput propertyNaturalKeyInput, FlightNaturalKeyInput flightsNaturalKeyInput, CarNaturalKeyInput carsNaturalKeyInput) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC80849q<EGResult<MultiItemSessionData>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from(this.apolloClient.m136656v(createMutationQuery(dealMarker, sessionId, priceToken, propertyNaturalKeyInput, flightsNaturalKeyInput, carsNaturalKeyInput))).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.selectProducts.PackagesSelectProductsNetworkDataSource.selectProducts.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<MultiItemSessionData> apply(C46469e<AndroidPackagesSelectProductsMutation.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                MultiItemSessionData multiItemSessionData = PackagesGraphQLExtensions.INSTANCE.toMultiItemSessionData(responseData, responseData.extensions, sessionId);
                return multiItemSessionData != null ? new EGResult.Success(multiItemSessionData) : new EGResult.Error(null, new Throwable("No data received"));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.selectProducts.PackagesSelectProductsNetworkDataSource.selectProducts.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<MultiItemSessionData> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}

package com.expedia.packages.network.checkout;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.shared.data.ActivityProduct;
import com.expedia.packages.shared.data.CheckoutOption;
import com.expedia.packages.shared.data.FlightProduct;
import com.expedia.packages.shared.data.GTProduct;
import com.expedia.packages.shared.data.PackagesProduct;
import com.expedia.packages.shared.data.PropertyProduct;
import eg.PrepareCheckoutBySessionIdMutation;
import eg.PrepareCheckoutMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: PackagesPrepareCheckoutNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0087\u0001\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d0\u001c2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\r¢\u0006\u0004\b \u0010!J5\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001e0\u001d0\u001c2\u0006\u0010#\u001a\u00020\"2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\r¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lmd0/u40;", "contextInput", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/Rx3ApolloSource;Lmd0/u40;)V", "", "Lcom/expedia/packages/shared/data/FlightProduct;", "flightProduct", "Lcom/expedia/packages/shared/data/PropertyProduct;", "propertyProduct", "Lcom/expedia/packages/shared/data/GTProduct;", "gtProduct", "Lcom/expedia/packages/shared/data/PackagesProduct;", "packagesProduct", "Lcom/expedia/packages/shared/data/ActivityProduct;", "activitiesProduct", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "Lcom/expedia/packages/shared/data/CheckoutOption;", "checkoutOptions", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Leg/g$b;", "prepareCheckout", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/platformfeatures/Money;Ljava/util/List;)Lws3/q;", "", "sessionId", "Leg/f$b;", "prepareCheckoutBySessionId", "(Ljava/lang/String;Ljava/util/List;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lmd0/u40;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPrepareCheckoutNetworkDataSource {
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

    public PackagesPrepareCheckoutNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull ContextInput contextInput) {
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
    public final AbstractC80849q<EGResult<C46469e<PrepareCheckoutMutation.Data>>> prepareCheckout(List<FlightProduct> flightProduct, List<PropertyProduct> propertyProduct, List<GTProduct> gtProduct, List<PackagesProduct> packagesProduct, List<ActivityProduct> activitiesProduct, Money totalPrice, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        AbstractC80849q<EGResult<C46469e<PrepareCheckoutMutation.Data>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from(this.apolloClient.m136656v(PackagesUdpExtensions.INSTANCE.createMutation(this.contextInput, flightProduct, propertyProduct, gtProduct, packagesProduct, activitiesProduct, totalPrice, checkoutOptions))).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource.prepareCheckout.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PrepareCheckoutMutation.Data>> apply(C46469e<PrepareCheckoutMutation.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                return responseData.data != 0 ? new EGResult.Success(responseData) : new EGResult.Error(null, new Throwable("No data received"));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource.prepareCheckout.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PrepareCheckoutMutation.Data>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    @NotNull
    public final AbstractC80849q<EGResult<C46469e<PrepareCheckoutBySessionIdMutation.Data>>> prepareCheckoutBySessionId(@NotNull String sessionId, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        AbstractC80849q<EGResult<C46469e<PrepareCheckoutBySessionIdMutation.Data>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from(this.apolloClient.m136656v(PackagesUdpExtensions.INSTANCE.createCheckoutMutation(this.contextInput, sessionId, checkoutOptions))).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource.prepareCheckoutBySessionId.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PrepareCheckoutBySessionIdMutation.Data>> apply(C46469e<PrepareCheckoutBySessionIdMutation.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                return responseData.data != 0 ? new EGResult.Success(responseData) : new EGResult.Error(null, new Throwable("No data received"));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource.prepareCheckoutBySessionId.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<PrepareCheckoutBySessionIdMutation.Data>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}

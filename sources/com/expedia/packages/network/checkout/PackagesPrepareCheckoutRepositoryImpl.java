package com.expedia.packages.network.checkout;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.shared.data.CheckoutOption;
import com.expedia.packages.shared.data.CheckoutPrimerProducts;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import eg.PrepareCheckoutBySessionIdMutation;
import eg.PrepareCheckoutMutation;
import gg.PrepareCheckoutResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: PackagesPrepareCheckoutRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u0019\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepositoryImpl;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;)V", "Lgg/p0;", ReqResponseLog.KEY_RESPONSE, "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/packages/data/PrepareCheckoutData;", "processPrepareCheckoutResponse", "(Lgg/p0;Ljava/util/Map;)Lcom/expedia/packages/data/PrepareCheckoutData;", "Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;", "products", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "", "Lcom/expedia/packages/shared/data/CheckoutOption;", "checkoutOptions", "Lws3/q;", "prepareCheckout", "(Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;Lcom/expedia/bookings/platformfeatures/Money;Ljava/util/List;)Lws3/q;", "sessionId", "prepareCheckoutBySessionId", "(Ljava/lang/String;Ljava/util/List;)Lws3/q;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "getNetworkDataSource", "()Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPrepareCheckoutRepositoryImpl implements PackagesPrepareCheckoutRepository {
    public static final int $stable = 8;

    @NotNull
    private final PackagesPrepareCheckoutNetworkDataSource networkDataSource;

    public PackagesPrepareCheckoutRepositoryImpl(@NotNull PackagesPrepareCheckoutNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PrepareCheckoutData processPrepareCheckoutResponse(PrepareCheckoutResponse response, Map<String, ? extends Object> extensions) {
        PrepareCheckoutResponse.FailureReason failureReason;
        PrepareCheckoutResponse.OnCheckoutFailureReason onCheckoutFailureReason = (response == null || (failureReason = response.getFailureReason()) == null) ? null : failureReason.getOnCheckoutFailureReason();
        if (onCheckoutFailureReason != null) {
            return new PrepareCheckoutData(null, PackagesUdpExtensions.INSTANCE.toPrepareCheckoutFailureReason(onCheckoutFailureReason), null, extensions);
        }
        return new PrepareCheckoutData(response != null ? response.getCheckoutUrl() : null, null, response != null ? response.getTripId() : null, extensions);
    }

    @NotNull
    public final PackagesPrepareCheckoutNetworkDataSource getNetworkDataSource() {
        return this.networkDataSource;
    }

    @Override // com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository
    @NotNull
    public AbstractC80849q<PrepareCheckoutData> prepareCheckout(@NotNull CheckoutPrimerProducts products, Money totalPrice, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        AbstractC80849q map = this.networkDataSource.prepareCheckout(products.getFlight(), products.getProperty(), products.getGroundTransfers(), products.getPackages(), products.getActivities(), totalPrice, checkoutOptions).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepositoryImpl.prepareCheckout.1
            @Override // zs3.InterfaceC88525o
            public final PrepareCheckoutData apply(EGResult<C46469e<PrepareCheckoutMutation.Data>> it) {
                PrepareCheckoutMutation.Data bVar;
                PrepareCheckoutMutation.PrepareCheckout cVarM73361a;
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesPrepareCheckoutRepositoryImpl packagesPrepareCheckoutRepositoryImpl = PackagesPrepareCheckoutRepositoryImpl.this;
                C46469e<PrepareCheckoutMutation.Data> data = it.getData();
                PrepareCheckoutResponse prepareCheckoutResponseM73362a = (data == null || (bVar = (PrepareCheckoutMutation.Data) data.data) == null || (cVarM73361a = bVar.getPrepareCheckout()) == null) ? null : cVarM73361a.getPrepareCheckoutResponse();
                C46469e<PrepareCheckoutMutation.Data> data2 = it.getData();
                return packagesPrepareCheckoutRepositoryImpl.processPrepareCheckoutResponse(prepareCheckoutResponseM73362a, data2 != null ? data2.extensions : null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository
    @NotNull
    public AbstractC80849q<PrepareCheckoutData> prepareCheckoutBySessionId(@NotNull String sessionId, @NotNull List<CheckoutOption> checkoutOptions) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        AbstractC80849q map = this.networkDataSource.prepareCheckoutBySessionId(sessionId, checkoutOptions).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepositoryImpl.prepareCheckoutBySessionId.1
            @Override // zs3.InterfaceC88525o
            public final PrepareCheckoutData apply(EGResult<C46469e<PrepareCheckoutBySessionIdMutation.Data>> it) {
                PrepareCheckoutBySessionIdMutation.Data bVar;
                PrepareCheckoutBySessionIdMutation.PrepareCheckoutBySessionId cVarM73348a;
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesPrepareCheckoutRepositoryImpl packagesPrepareCheckoutRepositoryImpl = PackagesPrepareCheckoutRepositoryImpl.this;
                C46469e<PrepareCheckoutBySessionIdMutation.Data> data = it.getData();
                PrepareCheckoutResponse prepareCheckoutResponseM73349a = (data == null || (bVar = (PrepareCheckoutBySessionIdMutation.Data) data.data) == null || (cVarM73348a = bVar.getPrepareCheckoutBySessionId()) == null) ? null : cVarM73348a.getPrepareCheckoutResponse();
                C46469e<PrepareCheckoutBySessionIdMutation.Data> data2 = it.getData();
                return packagesPrepareCheckoutRepositoryImpl.processPrepareCheckoutResponse(prepareCheckoutResponseM73349a, data2 != null ? data2.extensions : null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}

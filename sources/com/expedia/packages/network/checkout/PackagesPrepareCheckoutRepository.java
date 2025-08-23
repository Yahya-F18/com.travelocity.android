package com.expedia.packages.network.checkout;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.shared.data.CheckoutOption;
import com.expedia.packages.shared.data.CheckoutPrimerProducts;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PackagesPrepareCheckoutRepository.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "", "Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;", "products", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "", "Lcom/expedia/packages/shared/data/CheckoutOption;", "checkoutOptions", "Lws3/q;", "Lcom/expedia/packages/data/PrepareCheckoutData;", "prepareCheckout", "(Lcom/expedia/packages/shared/data/CheckoutPrimerProducts;Lcom/expedia/bookings/platformfeatures/Money;Ljava/util/List;)Lws3/q;", "", "sessionId", "prepareCheckoutBySessionId", "(Ljava/lang/String;Ljava/util/List;)Lws3/q;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesPrepareCheckoutRepository {
    @NotNull
    AbstractC80849q<PrepareCheckoutData> prepareCheckout(@NotNull CheckoutPrimerProducts products, Money totalPrice, @NotNull List<CheckoutOption> checkoutOptions);

    @NotNull
    AbstractC80849q<PrepareCheckoutData> prepareCheckoutBySessionId(@NotNull String sessionId, @NotNull List<CheckoutOption> checkoutOptions);
}

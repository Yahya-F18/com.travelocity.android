package qk0;

import com.expedia.bookings.apollographql.Checkout.UpdateAndBookMutation;
import com.expedia.bookings.apollographql.type.CheckoutSessionIdentifierInput;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.PaymentMethodConfigInput;
import com.expedia.bookings.apollographql.type.PaypalPaymentConfigInput;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import ma.AbstractC46506w0;

/* compiled from: UpdateAndBookNetworkService.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "confirmationStatus", PackagesConstants.PACKAGES_CHECKOUT_URL, "sessionId", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "contextInput", "Lcom/expedia/bookings/apollographql/Checkout/UpdateAndBookMutation;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/ContextInput;)Lcom/expedia/bookings/apollographql/Checkout/UpdateAndBookMutation;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.n */
/* loaded from: classes17.dex */
public final class C62533n {
    /* renamed from: b */
    public static final UpdateAndBookMutation m194715b(String str, String str2, String str3, ContextInput contextInput) {
        if (str2 == null) {
            str2 = "";
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new UpdateAndBookMutation(contextInput, companion.m146518b(new CheckoutSessionIdentifierInput(companion.m146518b(str3))), str2, new PaymentMethodConfigInput(null, null, null, null, companion.m146518b(new PaypalPaymentConfigInput(companion.m146518b(str))), 15, null));
    }
}

package qk0;

import com.expedia.bookings.apollographql.Checkout.OKCCCheckoutSessionValidateMutation;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.CreditCardCheckoutSessionValidateRequestInput;
import kotlin.Metadata;

/* compiled from: OKCCNetworkService.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "sessionId", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "contextInput", "Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation;", "b", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/ContextInput;)Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.k */
/* loaded from: classes17.dex */
public final class C62530k {
    /* renamed from: b */
    public static final OKCCCheckoutSessionValidateMutation m194710b(String str, ContextInput contextInput) {
        return new OKCCCheckoutSessionValidateMutation(contextInput, new CreditCardCheckoutSessionValidateRequestInput(str));
    }
}

package qk0;

import com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation;
import com.expedia.bookings.apollographql.type.CheckoutSessionInfoInput;
import com.expedia.bookings.apollographql.type.ContextInput;
import kotlin.Metadata;

/* compiled from: AbandonBookingNetworkService.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "sessionId", "sessionToken", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "contextInput", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation;", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/ContextInput;)Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.b */
/* loaded from: classes17.dex */
public final class C62521b {
    /* renamed from: b */
    public static final AbandonBookingMutation m194692b(String str, String str2, ContextInput contextInput) {
        if (str2 == null) {
            str2 = "";
        }
        return new AbandonBookingMutation(contextInput, new CheckoutSessionInfoInput(str, str2));
    }
}

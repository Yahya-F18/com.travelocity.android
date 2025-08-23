package qk0;

import com.expedia.bookings.apollographql.Checkout.CheckoutBookMutation;
import com.expedia.bookings.apollographql.type.CheckoutDomainInfoInput;
import com.expedia.bookings.apollographql.type.CheckoutSessionInfoInput;
import com.expedia.bookings.apollographql.type.ContextInput;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import ma.AbstractC46506w0;

/* compiled from: BookMutationNetworkService.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "sessionId", "sessionToken", "trustWidgetPayload", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "contextInput", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/ContextInput;)Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.e */
/* loaded from: classes17.dex */
public final class C62524e {
    /* renamed from: b */
    public static final CheckoutBookMutation m194698b(String str, String str2, String str3, ContextInput contextInput) {
        if (str2 == null) {
            str2 = "";
        }
        return new CheckoutBookMutation(contextInput, new CheckoutSessionInfoInput(str, str2), AbstractC46506w0.INSTANCE.m146518b(C41062e.m123518e(new CheckoutDomainInfoInput("trustServicePayload", str3))));
    }
}

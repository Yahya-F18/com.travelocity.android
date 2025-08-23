package yo1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import p287hd.PaymentConflictingSheetQuery;
import p346jd.ConflictingPaymentMethods;
import p346jd.ConflictingPaymentsListItem;

/* compiled from: PaymentMethodConflictBottomSheetFallbackData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lyo1/b;", "", "<init>", "()V", "Lhd/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhd/a$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yo1.b */
/* loaded from: classes18.dex */
public final class C85797b {

    /* renamed from: a */
    @NotNull
    public static final C85797b f353854a = new C85797b();

    @NotNull
    /* renamed from: a */
    public final PaymentConflictingSheetQuery.Data m269397a() {
        return new PaymentConflictingSheetQuery.Data(new PaymentConflictingSheetQuery.PaymentConflictingSheet(C41063f.m123530q(new PaymentConflictingSheetQuery.ConflictingPaymentsList("", new ConflictingPaymentsListItem(C41063f.m123530q(new ConflictingPaymentsListItem.ConflictingPaymentMethod("", new ConflictingPaymentMethods("If you continue with a giftcard, we'll remove OneKeyCash from this booking.", "Gift cards can't be used with OneKeyCash", "urn:expe:taxo:payments:method:gift-card", "Use gift card", true, "")), new ConflictingPaymentsListItem.ConflictingPaymentMethod("", new ConflictingPaymentMethods("If you continue with PayPal, we'll remove OneKeyCash from this booking.", "PayPal can't be used with OneKeyCash", "urn:expe:taxo:payments:method:paypal", "Use PayPal", true, ""))), "urn:expe:taxo:payments:method:loyalty", "Use OneKeyCash", "")), new PaymentConflictingSheetQuery.ConflictingPaymentsList("", new ConflictingPaymentsListItem(C41063f.m123530q(new ConflictingPaymentsListItem.ConflictingPaymentMethod("", new ConflictingPaymentMethods("If you continue with OneKeyCash, we'll remove your gift card from this booking.", "OneKeyCash can't be used with gift cards", "urn:expe:taxo:payments:method:loyalty", "Use OneKeyCash", true, "")), new ConflictingPaymentsListItem.ConflictingPaymentMethod("", new ConflictingPaymentMethods("If you continue with PayPal, we'll remove your gift card from this booking.", "PayPal can't be used with gift cards", "urn:expe:taxo:payments:method:paypal", "Use PayPal", true, ""))), "urn:expe:taxo:payments:method:gift-card", "Use gift card", "")), new PaymentConflictingSheetQuery.ConflictingPaymentsList("", new ConflictingPaymentsListItem(C41063f.m123530q(new ConflictingPaymentsListItem.ConflictingPaymentMethod("", new ConflictingPaymentMethods("If you continue with OneKeyCash,we'll remove PayPal from this booking.", "OneKeyCash can't be used with PayPal", "urn:expe:taxo:payments:method:loyalty", "Use OneKeyCash", false, "")), new ConflictingPaymentsListItem.ConflictingPaymentMethod("", new ConflictingPaymentMethods("If you continue with a gift card,we'll remove PayPal from this booking.", "Gift cards can't be used with PayPal", "urn:expe:taxo:payments:method:gift-card", "Use gift card", false, ""))), "urn:expe:taxo:payments:method:paypal", "Use PayPal", ""))), C41063f.m123527n(), C41063f.m123527n()));
    }
}

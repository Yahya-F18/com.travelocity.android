package tk0;

import com.expedia.bookings.apollographql.type.CreditCardCheckoutSignalType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.EnumC37216d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: CheckoutContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;", "Ljm1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;)Ljm1/d;", "", "d", "(Ljava/lang/String;)Ljm1/d;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.q */
/* loaded from: classes17.dex */
public final class C72884q {

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.q$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f294181a;

        static {
            int[] iArr = new int[CreditCardCheckoutSignalType.values().length];
            try {
                iArr[CreditCardCheckoutSignalType.PRICE_ADJUSTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreditCardCheckoutSignalType.PRICE_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreditCardCheckoutSignalType.USER_TIER_UPGRADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreditCardCheckoutSignalType.UNKNOWN__.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreditCardCheckoutSignalType.OFFER_CHANGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f294181a = iArr;
        }
    }

    /* renamed from: c */
    public static final EnumC37216d m229520c(CreditCardCheckoutSignalType creditCardCheckoutSignalType) {
        int i14 = a.f294181a[creditCardCheckoutSignalType.ordinal()];
        if (i14 == 1) {
            return EnumC37216d.f143028n;
        }
        if (i14 == 2) {
            return EnumC37216d.f143029o;
        }
        if (i14 == 3) {
            return EnumC37216d.f143032r;
        }
        if (i14 == 4) {
            return EnumC37216d.f143030p;
        }
        if (i14 == 5) {
            return EnumC37216d.f143024j;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public static final EnumC37216d m229521d(String str) {
        try {
            return EnumC37216d.valueOf(str);
        } catch (Exception unused) {
            return EnumC37216d.f143030p;
        }
    }
}

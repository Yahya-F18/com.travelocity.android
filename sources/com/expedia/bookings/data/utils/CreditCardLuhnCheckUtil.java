package com.expedia.bookings.data.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardLuhnCheckUtil.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\tH\u0002¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/utils/CreditCardLuhnCheckUtil;", "", "<init>", "()V", "cardNumberIsValid", "", "cardNumber", "", "sumOfProducts", "", "", "sumOfProductsIsValid", "totalSum", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardLuhnCheckUtil {
    public static final int $stable = 0;

    @NotNull
    public static final CreditCardLuhnCheckUtil INSTANCE = new CreditCardLuhnCheckUtil();

    private CreditCardLuhnCheckUtil() {
    }

    private final int sumOfProducts(long cardNumber) {
        int i14 = 0;
        while (Intrinsics.m123815j(cardNumber, 0L) != 0) {
            long j14 = 10;
            int i15 = i14 + ((int) (cardNumber % j14));
            int i16 = (int) (((cardNumber / j14) % j14) * 2);
            if (i16 > 9) {
                i16 -= 9;
            }
            i14 = i15 + i16;
            cardNumber /= 100;
        }
        return i14;
    }

    private final boolean sumOfProductsIsValid(int totalSum) {
        return totalSum % 10 == 0;
    }

    public final boolean cardNumberIsValid(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        try {
            return sumOfProductsIsValid(sumOfProducts(Long.parseLong(cardNumber)));
        } catch (Exception unused) {
            return false;
        }
    }
}

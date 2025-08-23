package com.expedia.bookings.androidcommon.data.utils;

import com.expedia.bookings.data.ValidPayment;
import com.expedia.bookings.data.flights.ValidFormOfPayment;
import com.expedia.bookings.utils.currency.CurrencyUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValidFormOfPaymentUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/data/utils/ValidFormOfPaymentUtils;", "", "<init>", "()V", "createValidPaymentFromValidFormOfPayment", "Lcom/expedia/bookings/data/ValidPayment;", "newPayment", "Lcom/expedia/bookings/data/flights/ValidFormOfPayment;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ValidFormOfPaymentUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ValidFormOfPaymentUtils INSTANCE = new ValidFormOfPaymentUtils();

    private ValidFormOfPaymentUtils() {
    }

    @JvmStatic
    @NotNull
    public static final ValidPayment createValidPaymentFromValidFormOfPayment(@NotNull ValidFormOfPayment newPayment) {
        Intrinsics.checkNotNullParameter(newPayment, "newPayment");
        ValidPayment validPayment = new ValidPayment();
        String str = newPayment.name;
        validPayment.name = str;
        validPayment.setPaymentType(CurrencyUtils.parsePaymentType(str));
        return validPayment;
    }
}

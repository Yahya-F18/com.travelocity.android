package com.expedia.creditcard.p110di;

import com.expedia.creditcard.utils.CreditCardApplicationSessionTimeoutHandler;
import com.expedia.creditcard.utils.CreditCardCountDownTimer;
import com.expedia.creditcard.utils.CreditCardTimer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qt1.InterfaceC63068a;

/* compiled from: CreditCardModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/creditcard/di/CreditCardModule;", "", "Lcom/expedia/creditcard/utils/CreditCardCountDownTimer;", "impl", "Lcom/expedia/creditcard/utils/CreditCardTimer;", "provideCountDownTimer", "(Lcom/expedia/creditcard/utils/CreditCardCountDownTimer;)Lcom/expedia/creditcard/utils/CreditCardTimer;", "Lcom/expedia/creditcard/utils/CreditCardApplicationSessionTimeoutHandler;", "Lqt1/a;", "provideSessionTimeoutHandler", "(Lcom/expedia/creditcard/utils/CreditCardApplicationSessionTimeoutHandler;)Lqt1/a;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CreditCardModule {
    @NotNull
    CreditCardTimer provideCountDownTimer(@NotNull CreditCardCountDownTimer impl);

    @NotNull
    InterfaceC63068a provideSessionTimeoutHandler(@NotNull CreditCardApplicationSessionTimeoutHandler impl);
}

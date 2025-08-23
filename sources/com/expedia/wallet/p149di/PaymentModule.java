package com.expedia.wallet.p149di;

import com.expedia.wallet.domain.mapper.PaymentMapper;
import com.expedia.wallet.framework.GooglePaymentMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentModule.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/wallet/di/PaymentModule;", "", "<init>", "()V", "providePaymentMapper", "Lcom/expedia/wallet/domain/mapper/PaymentMapper;", "impl", "Lcom/expedia/wallet/framework/GooglePaymentMapper;", "providePaymentMapper$wallet_release", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PaymentModule {
    @NotNull
    public abstract PaymentMapper providePaymentMapper$wallet_release(@NotNull GooglePaymentMapper impl);
}

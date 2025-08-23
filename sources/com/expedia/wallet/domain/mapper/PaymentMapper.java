package com.expedia.wallet.domain.mapper;

import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMapper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0016\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\b\u0012\u00060\u0004j\u0002`\u00060\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/wallet/domain/mapper/PaymentMapper;", "", "getTokenProviderAndCardNetwork", "Lkotlin/Pair;", "", "Lcom/expedia/wallet/domain/mapper/TokenProvider;", "Lcom/expedia/wallet/domain/mapper/CardNetwork;", "paymentNetwork", "", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PaymentMapper {
    @NotNull
    Pair<Integer, Integer> getTokenProviderAndCardNetwork(@NotNull String paymentNetwork);
}

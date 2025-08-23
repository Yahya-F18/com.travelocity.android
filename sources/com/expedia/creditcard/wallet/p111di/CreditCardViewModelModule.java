package com.expedia.creditcard.wallet.p111di;

import com.expedia.creditcard.wallet.data.remote.service.DigitalWalletService;
import com.expedia.creditcard.wallet.data.remote.service.DigitalWalletServiceImpl;
import com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository;
import com.expedia.creditcard.wallet.domain.repository.CreditCardWalletRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardViewModelModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'¨\u0006\n"}, m122960d2 = {"Lcom/expedia/creditcard/wallet/di/CreditCardViewModelModule;", "", "provideDigitalWalletService", "Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletService;", "digitalWalletService", "Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletServiceImpl;", "provideDigitalWalletRepository", "Lcom/expedia/creditcard/wallet/domain/repository/CreditCardWalletRepository;", "repository", "Lcom/expedia/creditcard/wallet/data/repository/DigitalWalletRepository;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CreditCardViewModelModule {
    @NotNull
    CreditCardWalletRepository provideDigitalWalletRepository(@NotNull DigitalWalletRepository repository);

    @NotNull
    DigitalWalletService provideDigitalWalletService(@NotNull DigitalWalletServiceImpl digitalWalletService);
}

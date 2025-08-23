package com.expedia.wallet.domain.utils;

import android.os.Bundle;
import com.expedia.wallet.models.WalletType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WalletResultCallback.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/wallet/domain/utils/WalletResultCallback;", "", "onFailureForWallets", "", "errorCode", "", "bundle", "Landroid/os/Bundle;", "walletType", "Lcom/expedia/wallet/models/WalletType;", "onSuccessForWallets", "requestCode", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface WalletResultCallback {
    void onFailureForWallets(int errorCode, @NotNull Bundle bundle, @NotNull WalletType walletType);

    void onSuccessForWallets(int requestCode, @NotNull Bundle bundle, @NotNull WalletType walletType);
}

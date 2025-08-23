package com.expedia.bookings.itin.confirmation.common;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationWalletButtonViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationWalletButtonViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationWalletButtonViewModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/itin/confirmation/common/WalletListener;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/WalletListener;)V", "walletButtonClicked", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationWalletButtonViewModelImpl implements ItinConfirmationWalletButtonViewModel {
    public static final int $stable = 8;

    @NotNull
    private final WalletListener listener;

    public ItinConfirmationWalletButtonViewModelImpl(@NotNull WalletListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModel
    public void walletButtonClicked() {
        this.listener.walletButtonClicked();
    }
}
